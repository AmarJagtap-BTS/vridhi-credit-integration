package com.skaleup.credit.vridhi.service.impl;

import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.google.gson.Gson;
import com.skaleup.credit.vridhi.bean.finhaat.*;
import com.skaleup.credit.vridhi.bean.finhaat.CreateEmiProtectCoiResponse;
import com.skaleup.credit.vridhi.bean.*;
import com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant;
import com.skaleup.credit.vridhi.helper.ApiCallHelper;
import com.skaleup.credit.vridhi.helper.DocumentUploadHelper;
import com.skaleup.credit.vridhi.helper.GenerateFinhaatToken;
import com.skaleup.credit.vridhi.model.Disbursement;
import com.skaleup.credit.vridhi.model.InsuranceDetails;
import com.skaleup.credit.vridhi.model.QmGeo;
import com.skaleup.credit.vridhi.repository.DisbursementRepository;
import com.skaleup.credit.vridhi.repository.InsuranceDetailsRepository;
import com.skaleup.credit.vridhi.repository.MongoDBRepository;
import com.skaleup.credit.vridhi.repository.QmGeoRepository;
import com.skaleup.credit.vridhi.service.FinhaatApiIntegrationService;
import main.java.com.finservmarkets.b2b.platform.multipartfile.BASE64DecodedMultipartFile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.*;

import static com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant.*;

@Service
public class FinhaatApiIntegrationServiceImpl implements FinhaatApiIntegrationService {

    private static final String CLASS_NAME = FinhaatApiIntegrationServiceImpl.class.getCanonicalName();

    @Autowired
    private BFLLoggerUtilExt logger;

    @Autowired
    private ApiCallHelper apiCallHelper;

    @Autowired
    private GenerateFinhaatToken generateFinhaatToken;

    @Autowired
    private MongoDBRepository mongoDBRepository;

    @Autowired
    private InsuranceDetailsRepository insuranceDetailsRepository;

    @Autowired
    private DisbursementRepository disbursementRepository;

    @Autowired
    DocumentUploadHelper documentUploadHelper;

    @Autowired
    private QmGeoRepository qmGeoRepository;

    @Autowired
    @Qualifier("vridhiDisbursementMongoTemplate")
    private MongoOperations vridhiDisbursementMongoTemplate;

    @Value("${aws.db.document.vridhi.insurance.collection.name}")
    private String vridhiInsuranceCollectionName;

    @Value("${vridhi.credit.integration.userId}")
    private String userId;

    @Value("${vridhi.credit.integration.userName}")
    private String userName;

//    @Value("${vridhi.credit.integration.masterPolicyNoLife}")
//    private String masterPolicyNoLife;
//
//    @Value("${vridhi.credit.integration.masterPolicyNoAsset}")
//    private String masterPolicyNoAsset;
//
//    @Value("${vridhi.credit.integration.masterPolicyNoEmiProtect}")
//    private String masterPolicyNoEmiProtect;

    @Value("${vridhi.credit.integration.branchCode}")
    private String branchCode;

    @Value("#{${vridhi.credit.insurance.company.code.productId}}")
    private Map<String, String> insuranceCompanyCodeMap;

    @Value("#{${vridhi.credit.insurance.company.IC}}")
    private Map<String, String> insuranceCompanyIcMap;

    @Value("#{${vridhi.credit.insurance.masterPolicyNo}}")
    private Map<String, String> masterPolicyNoMap;

    @Value("${finhaat.calculate.premimun.url}")
    private String insurancePremiunAPIUrl;

    @Value("${finhaat.create.coi.life.url}")
    private String createCoiLifeUrl;

    @Value("${finhaat.create.coi.asset.url}")
    private String createCoiAssetUrl;

    @Value("${finhaat.create.coi.emiprotect.url}")
    private String createCoiEmiProtectUrl;

    @Value("${finhaat.cancel.coi.url}")
    private String cancelCoiUrl;

    @Value("${finhaat.fetch.life.document.url}")
    private String fetchLifeDocumentUrl;

    @Value("${finhaat.fetch.asset.document.url}")
    private String fetchAssetDocumentUrl;

    private Gson gson = new Gson();

    @Override
    public InsurancePremiumResonse calculateInsurancePremimum(InsurancePremiumRequest insurancePremiumRequest, String insuranceCompanyCode, HttpHeaders httpHeaders) {
    	Date requestDatetime = new Date();
        logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Start method calculateInsurancePremimum() insurancePremiunRequest : " + insurancePremiumRequest);
        InsurancePremiumResonse insurancePremiunAPIresponse = null;

        try {
            setTokenAndAccessDetailsForPremimum(insurancePremiumRequest, insuranceCompanyCode);
            insurancePremiumRequest.setIc(insuranceCompanyIcMap.get(insuranceCompanyCode));
            logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "calculateInsurancePremimum() - Calling partner API - " + insurancePremiunAPIUrl);
            ResponseEntity<?> response = apiCallHelper.invokeRestEndpoint(HttpMethod.POST, insurancePremiunAPIUrl, InsurancePremiumResonse.class, null, gson.toJson(insurancePremiumRequest), httpHeaders);

            if (null != response.getBody()) {
                insurancePremiunAPIresponse = (InsurancePremiumResonse) response.getBody();
                logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "calculateInsurancePremimum() saving request response in mongo");
                saveInMongoFinhaatResponse(insurancePremiumRequest.getApplicationId(), insurancePremiumRequest, insurancePremiunAPIresponse, null, CALCULATE_PREMIUM_API, null, insurancePremiunAPIUrl, requestDatetime);
                if (("Token not valid").equalsIgnoreCase(insurancePremiunAPIresponse.getMessage()) && "002".equalsIgnoreCase(insurancePremiunAPIresponse.getReturnCode())) {
                    throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean("400", "Error occurs while calculating premium, Please calculate again."));
                }
            }
        } catch (VridhiIntegrationServiceException e) {
            logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE, "Error occurs while calling finhaat Error : ", e);
            throw e;
        } catch (Exception e) {

            logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE, "Error occurs while calculating insurance premimum insurancetype : " + insuranceCompanyCode + " Error : ", e);
            logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "calculateInsurancePremimum() saving request response in mongo");
            saveInMongoFinhaatResponse(insurancePremiumRequest.getApplicationId(), insurancePremiumRequest, insurancePremiunAPIresponse, null, CALCULATE_PREMIUM_API, null, insurancePremiunAPIUrl, requestDatetime);

            throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(), "calculateInsurancePremium() - Error occurred while calculateInsurancePremimum , Exception - " + e.getMessage()));
        }
        logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "End method calculateInsurancePremimum() insurancePremiunAPIresponse : " + insurancePremiunAPIresponse);
        return insurancePremiunAPIresponse;
    }

    @Override
    public CreateLifeCoiResponse createCoiLifeInsurance(CreateCoiLifeRequest createCoiLifeRequest, HttpHeaders httpHeaders) {
    	Date requestDatetime = new Date();
        logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Started createCoiLifeInsurance() createCoiLifeRequest : " + createCoiLifeRequest);
        CreateLifeCoiResponse createLifeCoiResponse = null;

        try {

            logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Fetching insurance details for : " + createCoiLifeRequest.getInsuranceRefId());
            InsuranceDetails insuranceDetails = insuranceDetailsRepository.findByInsurancedetkeyAndIsactive(Long.valueOf(createCoiLifeRequest.getInsuranceRefId()), 1);
            logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Insurance details response : " + insuranceDetails);

            setTokenAndAccessDetailsForLifeCOI(createCoiLifeRequest, insuranceDetails);
            String createCoiLifeReqJson = gson.toJson(createCoiLifeRequest);
            logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "createCoiLifeInsurance() - Calling partner API - " + createCoiLifeReqJson);

            ResponseEntity<?> response = apiCallHelper.invokeRestEndpoint(HttpMethod.POST, createCoiLifeUrl, CreateLifeCoiResponse.class, null, createCoiLifeReqJson, httpHeaders);

            if (null != response.getBody()) {
                createLifeCoiResponse = (CreateLifeCoiResponse) response.getBody();

                if ("created".equalsIgnoreCase(createLifeCoiResponse.getMessage()) || "data push successfully".equalsIgnoreCase(createLifeCoiResponse.getMessage())) {
                    insuranceDetails.setCoistatus(createLifeCoiResponse.getMessage());
                    insuranceDetails.setPartnerrefnumber(createLifeCoiResponse.getFinhaatRefNumber());
                    logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "createCoiLifeInsurance() saving coi status and reference number in RDBMS insuranceDetails : " + insuranceDetails);
                    insuranceDetailsRepository.saveAndFlush(insuranceDetails);
                }
                logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "createCoiLifeInsurance() saving request response in mongo");
                saveInMongoFinhaatResponse(createCoiLifeRequest.getApplicationId(), createCoiLifeRequest, createLifeCoiResponse, null, CREATE_COI_LIFE_API, null, createCoiLifeUrl, requestDatetime);

                if (createLifeCoiResponse.getMessage().equalsIgnoreCase("Token not valid") && "002".equalsIgnoreCase(createLifeCoiResponse.getSuccessCode())) {
                    throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean("400", "Error occurs while create Life Insurance COI, Please calculate again."));
                }
            }else {
                saveInMongoFinhaatResponse(createCoiLifeRequest.getApplicationId(), createCoiLifeRequest, response, null, CREATE_COI_LIFE_API, null, createCoiLifeUrl, requestDatetime);
            }
        } catch (VridhiIntegrationServiceException e) {
            logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE, "Error occurs while calling finhaat Error : ", e);
            logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "createCoiLifeInsurance() saving request response in mongo");
            saveInMongoFinhaatResponse(createCoiLifeRequest.getApplicationId(), createCoiLifeRequest, createLifeCoiResponse, null, CREATE_COI_LIFE_API, null, createCoiLifeUrl, requestDatetime);
            throw e;
        } catch (Exception e) {
            logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE, "Error occurs while create createCoiLifeInsurance()  Error : ", e);
            logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "createCoiLifeInsurance() saving request response in mongo");
            saveInMongoFinhaatResponse(createCoiLifeRequest.getApplicationId(), createCoiLifeRequest, createLifeCoiResponse, null, CREATE_COI_LIFE_API, null, createCoiLifeUrl, requestDatetime);

            throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(), "createCoiLifeInsurance() - Error occurs while calculating create COI , Exception - " + e.getMessage()));
        }
        logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "End createCoiLifeInsurance() createCoiLifeRequest : " + createLifeCoiResponse);
        return createLifeCoiResponse;
    }

    @Override
    public CreateAssetCoiResponse createCoiAssetInsurance(CreateCoiAssetRequest createCoiAssetRequest, HttpHeaders httpHeaders) {
    	Date requestDatetime = new Date();
        logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Started createCoiAssetInsurance() createCoiLifeRequest : " + createCoiAssetRequest);
        CreateAssetCoiResponse createAssetCoiResponse = null;

        try {
            logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Fetching insurance details for : " + createCoiAssetRequest.getInsuranceRefId());
            InsuranceDetails insuranceDetails = insuranceDetailsRepository.findByInsurancedetkeyAndIsactive(Long.valueOf(createCoiAssetRequest.getInsuranceRefId()), 1);
            logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Insurance details response : " + insuranceDetails);

            setTokenAndAccessDetailsForAssetCOI(createCoiAssetRequest, insuranceDetails);
            ResponseEntity<?> response = apiCallHelper.invokeRestEndpoint(HttpMethod.POST, createCoiAssetUrl, CreateAssetCoiResponse.class, null, gson.toJson(createCoiAssetRequest), httpHeaders);

            if (null != response.getBody()) {
                createAssetCoiResponse = (CreateAssetCoiResponse) response.getBody();

                if ("created".equalsIgnoreCase(createAssetCoiResponse.getMessage()) || "data push successfully".equalsIgnoreCase(createAssetCoiResponse.getMessage())) {
                    insuranceDetails.setCoistatus(createAssetCoiResponse.getMessage());
                    insuranceDetails.setPartnerrefnumber(createAssetCoiResponse.getFinhaatRefNumber());
                    logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "createCoiLifeInsurance() saving coi status and reference number in RDBMS insuranceDetails : " + insuranceDetails);
                    insuranceDetailsRepository.saveAndFlush(insuranceDetails);
                }
                logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "createCoiAssetInsurance() saving request response in mongo");
                saveInMongoFinhaatResponse(createCoiAssetRequest.getApplicationId(), createCoiAssetRequest, createAssetCoiResponse, null, CREATE_COI_ASSET_API, null, createCoiAssetUrl, requestDatetime);
                if (createAssetCoiResponse.getMessage().equalsIgnoreCase("Token not valid") && "002".equalsIgnoreCase(createAssetCoiResponse.getSuccessCode())) {
                    throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean("400", "Error occurs while call Asset Insurance COI, Please calculate again."));
                }
            }else {
                saveInMongoFinhaatResponse(createCoiAssetRequest.getApplicationId(), createCoiAssetRequest, response, null, CREATE_COI_ASSET_API, null, createCoiAssetUrl, requestDatetime);
            }
        } catch (VridhiIntegrationServiceException e) {
            logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE, "Error occurs while calling finhaat Error : ", e);
            logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "createCoiAssetInsurance() saving request response in mongo");
            saveInMongoFinhaatResponse(createCoiAssetRequest.getApplicationId(), createCoiAssetRequest, createAssetCoiResponse, null, CREATE_COI_ASSET_API, null, createCoiAssetUrl, requestDatetime);
            throw e;
        } catch (Exception e) {
            logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE, "Error occurs while call create COI Asset Error : ", e);
            logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "createCoiAssetInsurance() saving request response in mongo");
            saveInMongoFinhaatResponse(createCoiAssetRequest.getApplicationId(), createCoiAssetRequest, createAssetCoiResponse, null, CREATE_COI_ASSET_API, null, createCoiAssetUrl, requestDatetime);

            throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(), "createCoiAssetInsurance() - Error occurs while calculating create COI , Exception - " + e.getMessage()));
        }
        logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "End createCoiAssetInsurance() createAssetCoiResponse : " + createAssetCoiResponse);
        return createAssetCoiResponse;
    }

    @Override
    public CreateEmiProtectCoiResponse createCoiEmiProtect(CreateCoiEmiProtectRequest createCoiEmiProtectRequest, HttpHeaders httpHeaders){
        logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Started createCoiEmiProtect() createCoiEmiProtectRequest : " + createCoiEmiProtectRequest);
        Date requestDatetime = new Date();
        CreateEmiProtectCoiResponse createEmiProtectCoiResponse = null;
        try{
            logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Fetching insurance details for : " + createCoiEmiProtectRequest.getInsuranceRefId());
            InsuranceDetails insuranceDetails = insuranceDetailsRepository.findByInsurancedetkeyAndIsactive(Long.valueOf(createCoiEmiProtectRequest.getInsuranceRefId()), 1);
            logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Insurance details response : " + insuranceDetails);

            setTokenAndAccessDetailsForEmiProtectCOI(createCoiEmiProtectRequest, insuranceDetails);
            ResponseEntity<?> response = apiCallHelper.invokeRestEndpoint(HttpMethod.POST, createCoiEmiProtectUrl, CreateEmiProtectCoiResponse.class, null, gson.toJson(createCoiEmiProtectRequest), httpHeaders);

            if (null != response.getBody()) {
                createEmiProtectCoiResponse = (CreateEmiProtectCoiResponse) response.getBody();

                if ("created".equalsIgnoreCase(createEmiProtectCoiResponse.getMessage()) || "data push successfully".equalsIgnoreCase(createEmiProtectCoiResponse.getMessage())) {
                    insuranceDetails.setCoistatus(createEmiProtectCoiResponse.getMessage());
                    insuranceDetails.setPartnerrefnumber(createEmiProtectCoiResponse.getFinhaatRefNumber());
                    logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "createCoiEmiProtect() saving coi status and reference number in RDBMS insuranceDetails : " + insuranceDetails);
                    insuranceDetailsRepository.saveAndFlush(insuranceDetails);
                }
                logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "createCoiEmiProtect() saving request response in mongo");
                saveInMongoFinhaatResponse(createCoiEmiProtectRequest.getApplicationId(), createCoiEmiProtectRequest, createEmiProtectCoiResponse, null, CREATE_COI_EMI_PROTECT_API, null, createCoiEmiProtectUrl, requestDatetime);
                if (createEmiProtectCoiResponse.getMessage().equalsIgnoreCase("Token not valid") && "002".equalsIgnoreCase(createEmiProtectCoiResponse.getSuccessCode())) {
                    throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean("400", "Error occurs while call EMI Protect COI, Please calculate again."));
                }
                }else{
                saveInMongoFinhaatResponse(createCoiEmiProtectRequest.getApplicationId(), createCoiEmiProtectRequest, response, null, CREATE_COI_EMI_PROTECT_API, null, createCoiEmiProtectUrl, requestDatetime);
            }
        } catch (VridhiIntegrationServiceException e) {
            logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE, "Error occurs while calling finhaat Error : ", e);
            logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "createCoiEmiProtect() saving request response in mongo");
            saveInMongoFinhaatResponse(createCoiEmiProtectRequest.getApplicationId(), createCoiEmiProtectRequest, createEmiProtectCoiResponse, null, CREATE_COI_EMI_PROTECT_API, null, createCoiEmiProtectUrl, requestDatetime);
            throw e;
        } catch (Exception e) {
            logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE, "Error occurs while call create COI Asset Error : ", e);
            logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "createCoiEmiProtect() saving request response in mongo");
            saveInMongoFinhaatResponse(createCoiEmiProtectRequest.getApplicationId(), createCoiEmiProtectRequest, createEmiProtectCoiResponse, null, CREATE_COI_EMI_PROTECT_API, null, createCoiEmiProtectUrl, requestDatetime);

            throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(), "createCoiAssetInsurance() - Error occurs while calculating create COI , Exception - " + e.getMessage()));
        }
        logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "End createCoiAssetInsurance() createEmiProtectCoiResponse : " + createEmiProtectCoiResponse);
        return createEmiProtectCoiResponse;
    }

    @Override
    public CancelCoiResaponse cancelCoi(CancelCoiRequest cancelCoiRequest, HttpHeaders httpHeaders) {
    	Date requestDatetime = new Date();
        logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Started cancelCoi() createCoiLifeRequest : " + cancelCoiRequest);
        CancelCoiResaponse cancelCoiResaponse = null;

        try {

            logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Fetching insurance details for : " + cancelCoiRequest.getInsuranceRefId());
            InsuranceDetails insuranceDetails = insuranceDetailsRepository.findByInsurancedetkeyAndIsactive(Long.valueOf(cancelCoiRequest.getInsuranceRefId()), 1);
            logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Insurance details response : " + insuranceDetails);
            cancelCoiRequest.setFinhaatRefNumber(insuranceDetails.getPartnerrefnumber());

            logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Fetching prospectcode details for : " + cancelCoiRequest.getApplicationId());
            Disbursement disbursement = disbursementRepository.findByApplicationkeyAndIsactive(Long.valueOf(cancelCoiRequest.getApplicationId()), 1);
            logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Disbursement details response : " + disbursement);
            cancelCoiRequest.setLoanAccountNumber(disbursement.getProspectcode());

            setTokenAndAccessDetailsForCancelCOI(cancelCoiRequest,insuranceDetails);
            logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "cancelCoi() - Mapping started for create COI cancel COI  cancelCoiRequest : " + cancelCoiRequest);
            ResponseEntity<?> response = apiCallHelper.invokeRestEndpoint(HttpMethod.POST, cancelCoiUrl, CancelCoiResaponse.class, null, gson.toJson(cancelCoiRequest), httpHeaders);

            if (null != response.getBody()) {
                cancelCoiResaponse = (CancelCoiResaponse) response.getBody();
                logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "cancelCoi() saving request response in mongo");

                insuranceDetails.setCoistatus(cancelCoiResaponse.getMessage());
                logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Update cancel status in insuranceDetails : " + insuranceDetails);
                insuranceDetailsRepository.saveAndFlush(insuranceDetails);

                logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "cancelCoi() saving request response in mongo");
                if (cancelCoiResaponse.getMessage().equalsIgnoreCase("Token not valid") && "002".equalsIgnoreCase(cancelCoiResaponse.getReturnCode())) {
                    throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean("400", "Error occurs while Cancel COI"));
                }
                saveInMongoFinhaatResponse(cancelCoiRequest.getApplicationId(), cancelCoiRequest, cancelCoiResaponse, null, CANCEL_COI_API, null, cancelCoiUrl,requestDatetime);
            }
        } catch (VridhiIntegrationServiceException e) {
            logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE, "Error occurs while calling finhaat Error : ", e);
            logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "cancelCoi() saving request response in mongo");
            saveInMongoFinhaatResponse(cancelCoiRequest.getApplicationId(), cancelCoiRequest, cancelCoiResaponse, null, CANCEL_COI_API, null, cancelCoiUrl, requestDatetime);
            throw e;
        } catch (Exception e) {
            logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE, "Error occurs while calling cancel COI Error : ", e);
            logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "cancelCoi() saving request response in mongo");
            saveInMongoFinhaatResponse(cancelCoiRequest.getApplicationId(), cancelCoiRequest, cancelCoiResaponse, null, CANCEL_COI_API, null, cancelCoiUrl, requestDatetime);
            throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(), "cancelCoi() - Error occurs while calling create COI , Exception - " + e.getMessage()));
        }
        logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "End cancelCoi() createCoiLifeRequest : " + cancelCoiResaponse);
        return cancelCoiResaponse;
    }

    @Override
    public DocUploadResObj fetchDocumentResponse(FetchCoiDocumentRequest fetchCoiDocumentRequest, String applicationId, HttpHeaders httpHeaders){
        final DocUploadResObj[] docUploadResObj = {null};
        try {
            InsuranceDetails insuranceDetails = insuranceDetailsRepository
                    .findByInsurancedetkeyAndIsactive(Long.valueOf(fetchCoiDocumentRequest.getPartnerRefNo()), ISACTIVE);
            Disbursement disbursement = disbursementRepository
                    .findByApplicationkeyAndIsactive(Long.valueOf(applicationId), ISACTIVE);

            if (Objects.nonNull(insuranceDetails)) {
                        fetchCoiDocumentRequest.setPartnerRefNo(String.valueOf(fetchCoiDocumentRequest.getPartnerRefNo()));
                        fetchCoiDocumentRequest.setLoanAccountNumber(disbursement.getProspectcode());
                        if (insuranceDetails.getInsurancetype() != null) {
                            docUploadResObj[0] = processInsuranceDetail(insuranceDetails, fetchCoiDocumentRequest, httpHeaders);
                        }

            }else {
                logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Insurance details not found provided id"+ fetchCoiDocumentRequest.getPartnerRefNo());
            }
        } catch (VridhiIntegrationServiceException e) {
            logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE,
                    "Error occurs while fetchDocumentResponse() : " + applicationId, e);
            throw e;
        } catch (Exception e) {
            logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE,
                    "Error occurs while fetchDocumentResponse() : " + applicationId, e);
            throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "Error Occurs while fetchDocumentResponse() applicationId : " + applicationId);
        }
        return docUploadResObj[0];
    }

    private DocUploadResObj processInsuranceDetail(InsuranceDetails insuranceDetail,
                                                   FetchCoiDocumentRequest fetchCoiDocumentRequest, HttpHeaders httpHeaders) {
        switch (insuranceDetail.getInsurancetype().toUpperCase()) {
            case LIFE:
            case EMI_COVER:
                return processLifeOrEmiCoverInsurance(insuranceDetail, fetchCoiDocumentRequest, httpHeaders);
            case ASSET:
                return processAssetInsurance(insuranceDetail, fetchCoiDocumentRequest, httpHeaders);
            default:
                logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE,
                        "Insurance type is different, please check: " + insuranceDetail.getInsurancetype());
                return null;
        }
    }

    private DocUploadResObj processLifeOrEmiCoverInsurance(InsuranceDetails insuranceDetail,
                                                           FetchCoiDocumentRequest fetchCoiDocumentRequest, HttpHeaders httpHeaders) {

        CreateCoiLifeRequest fetchLifeCoiDocumentRes = Optional.ofNullable(fetchLifeCoiDoc(fetchCoiDocumentRequest)).orElse(null);

        // Need to add checks for status
        if (Objects.nonNull(fetchLifeCoiDocumentRes) && Objects.nonNull(fetchLifeCoiDocumentRes.getPersons()) && !fetchLifeCoiDocumentRes.getPersons().isEmpty()) {
            Integer successCode = fetchLifeCoiDocumentRes.getSuccessCode();
            String responseMessage = validatePolicyResponse(successCode);
            DocUploadResObj docUploadResObj = null;

            if (!successCode.equals(302) && !successCode.equals(400)) {
                String url = null;
                for (Person person : fetchLifeCoiDocumentRes.getPersons()) {
                    if (LIFE.equalsIgnoreCase(insuranceDetail.getInsurancetype())
                            && masterPolicyNoMap.get(insuranceDetail.getInsurancecompanyname()).equalsIgnoreCase(person.getMasterPolicyNumber())
                            && Objects.nonNull(person.getInsured())
                            && Objects.nonNull(person.getInsured().getCoipolicyDoc())
                            && Objects.nonNull(person.getInsured().getCoipolicyDoc().getGtl())) {
                        url = person.getInsured().getCoipolicyDoc().getGtl();
                        docUploadResObj = prepareDocumentRequest(insuranceDetail, url, httpHeaders);
                    } else if (EMI_COVER.equalsIgnoreCase(insuranceDetail.getInsurancetype())
                            && masterPolicyNoMap.get(insuranceDetail.getInsurancecompanyname()).equalsIgnoreCase(person.getMasterPolicyNumber())
                            && Objects.nonNull(person.getInsured())
                            && Objects.nonNull(person.getInsured().getCoipolicyDoc())
                            && Objects.nonNull(person.getInsured().getCoipolicyDoc().getGepi())) {
                        url = person.getInsured().getCoipolicyDoc().getGepi();
                        docUploadResObj = prepareDocumentRequest(insuranceDetail, url, httpHeaders);
                    }
                }
                docUploadResObj.setResponseCode(successCode);
                docUploadResObj.setResponseMessage(responseMessage);

                // 200 Code checks for all documents like Life and EMI both
                if ((successCode.equals(200) && Objects.nonNull(docUploadResObj) && !docUploadResObj.getObjectUploadDetails().isEmpty()) || Objects.nonNull(url)) {
                    docUploadResObj.getObjectUploadDetails().stream()
                            .filter(dmsResponseBean -> Objects.nonNull(dmsResponseBean) &&
                                    "INSURANCE_DOCUMENT_VRIDHI".equalsIgnoreCase(dmsResponseBean.getDocumentCategory()))
                            .forEach(dmsResponseBean -> {
                                insuranceDetail.setCoidocavailable(true);
                                insuranceDetailsRepository.save(insuranceDetail);
                            });
                } else {
                    insuranceDetail.setCoidocavailable(false);
                    insuranceDetailsRepository.save(insuranceDetail);
                }

            } else {
                docUploadResObj = new DocUploadResObj();
                docUploadResObj.setResponseCode(successCode);
                docUploadResObj.setResponseMessage(responseMessage);
            }
            return docUploadResObj;
        }

        return null;
    }

    public String validatePolicyResponse(Integer successCode) {

        String responseMessage = null;
        switch (successCode) {
            case 200:
                logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Policy is Inforce. Policy number and documents are generated.");
                responseMessage = "Policy is Inforce. Policy number and documents are generated.";
                break;
            case 202:
                logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Only the policy number is generated; documents are not generated.");
                responseMessage = "Policy is Inforce. Policy number and documents are generated.";
                break;
            case 302:
                logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Policy is rejected.");
                responseMessage = "Policy is rejected.";
                break;
            case 400:
                logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Policy is not generated.");
                responseMessage = "Policy is not generated.";
                break;
            default:
                logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Response Not Found");
                responseMessage = "Response Not Found";
        }
        return responseMessage;
    }

    private DocUploadResObj processAssetInsurance(InsuranceDetails insuranceDetail,
                                                  FetchCoiDocumentRequest fetchCoiDocumentRequest, HttpHeaders httpHeaders) {
        FetchAssetCoiDocumentRes fetchAssetCoiDocumentRes = Optional.ofNullable(fetchAssetCoiDoc(fetchCoiDocumentRequest, insuranceDetail)).orElse(null);

        Integer successCode = fetchAssetCoiDocumentRes.getSuccessCode();
        String responseMessage = validatePolicyResponse(successCode);
        DocUploadResObj docUploadResObj = null;

        if (!successCode.equals(302) && !successCode.equals(400)) {
            if (Objects.nonNull(fetchAssetCoiDocumentRes) && Objects.nonNull(fetchAssetCoiDocumentRes.getAssetDetails())
                    && !fetchAssetCoiDocumentRes.getAssetDetails().isEmpty()
                    && Objects.nonNull(fetchAssetCoiDocumentRes.getAssetDetails().get(0))
                    && Objects.nonNull(fetchAssetCoiDocumentRes.getAssetDetails().get(0).getCoipolicyDoc())
                    && Objects.nonNull(fetchAssetCoiDocumentRes.getAssetDetails().get(0).getCoipolicyDoc().getAssestCoi())) {
                String url = fetchAssetCoiDocumentRes.getAssetDetails().get(0).getCoipolicyDoc().getAssestCoi();
                docUploadResObj = prepareDocumentRequest(insuranceDetail, url, httpHeaders);
            }
            docUploadResObj.setResponseCode(successCode);
            docUploadResObj.setResponseMessage(responseMessage);

            // 200 Code checks for all documents like Life and EMI both
            if ((successCode.equals(200) && Objects.nonNull(docUploadResObj) && !docUploadResObj.getObjectUploadDetails().isEmpty())) {
                docUploadResObj.getObjectUploadDetails().stream()
                        .filter(dmsResponseBean -> Objects.nonNull(dmsResponseBean) &&
                                "INSURANCE_DOCUMENT_VRIDHI".equalsIgnoreCase(dmsResponseBean.getDocumentCategory()))
                        .forEach(dmsResponseBean -> {
                            insuranceDetail.setCoidocavailable(true);
                            insuranceDetailsRepository.save(insuranceDetail);
                        });
            } else {
                insuranceDetail.setCoidocavailable(false);
                insuranceDetailsRepository.save(insuranceDetail);
            }
            return docUploadResObj;
        } else {
            docUploadResObj = new DocUploadResObj();
            docUploadResObj.setResponseCode(successCode);
            docUploadResObj.setResponseMessage(responseMessage);
            return docUploadResObj;
        }
    }


    private DocUploadResObj prepareDocumentRequest(InsuranceDetails insuranceDetail, String url, HttpHeaders httpHeaders) {
        String fileName = null;
        ResponseEntity<byte[]> response = apiCallHelper.convertedPdfIntoByteArray(url);

        if (LIFE.equalsIgnoreCase(insuranceDetail.getInsurancetype())) {
            fileName = "lifeCoiDoc.pdf";
        } else if (EMI_COVER.equalsIgnoreCase(insuranceDetail.getInsurancetype())) {
            fileName = "emiCoiDoc.pdf";
        } else if (ASSET.equalsIgnoreCase(insuranceDetail.getInsurancetype())) {
            fileName = "assetCoiDoc.pdf";
        }
        BASE64DecodedMultipartFile multipartFile = new BASE64DecodedMultipartFile(response.getBody(), fileName);
        DMSUploadBean dmsUploadBean = documentUploadHelper.prepareDocumentUploadRequest(insuranceDetail, multipartFile);
        DocUploadResObj dmsResponseBean =  documentUploadHelper.saveCoiDocumentUploadFileToS3(dmsUploadBean, httpHeaders);
        logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE,
                "COI document response dmsResponseBean : " + dmsResponseBean);
        return dmsResponseBean;
    }


    public FetchAssetCoiDocumentRes fetchAssetCoiDoc(FetchCoiDocumentRequest fetchCoiDocumentRequest, InsuranceDetails insuranceDetail) {
    	Date requestDatetime = new Date();
        logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Stared fetchAssetCoiDoc() fetchCoiDocumentRequest : " + fetchCoiDocumentRequest);
        FetchAssetCoiDocumentRes fetchAssetCoiDocumentRes = null;

        String token = generateFinhaatToken.generateFinhaatToken();
        fetchCoiDocumentRequest.setToken(token);
        fetchCoiDocumentRequest.setUserId(userId);
        fetchCoiDocumentRequest.setUserName(userName);
        fetchCoiDocumentRequest.setParam1(masterPolicyNoMap.get(insuranceDetail.getInsurancecompanyname()));

        try {
            logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Calling fetchAssetCoiDoc() fetchCoiDocumentRequest : " + fetchCoiDocumentRequest + "fetchAssetDocumrntUrl : " + fetchAssetDocumentUrl);
            ResponseEntity<?> response = apiCallHelper.invokeRestEndpoint(HttpMethod.POST, fetchAssetDocumentUrl, FetchAssetCoiDocumentRes.class, null, gson.toJson(fetchCoiDocumentRequest), new HttpHeaders());
            logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Response fetchAssetDocumrntUrl : " + fetchAssetDocumentUrl + "Response : " + response);

            if (null != response.getBody()) {
                fetchAssetCoiDocumentRes = (FetchAssetCoiDocumentRes) response.getBody();
                logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "fetchAssetCoiDoc() saving request response in mongo");
                saveInMongoFinhaatResponse(fetchCoiDocumentRequest.getApplicationId(), fetchCoiDocumentRequest, fetchAssetCoiDocumentRes, null, FETCH_COI_DOCUMENT_ASSET_API, null, fetchAssetDocumentUrl, requestDatetime);
            }
        } catch (VridhiIntegrationServiceException e) {
            logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE, "Error occurs while fetchAssetCoiDoc() : ", e);
            logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "fetchAssetCoiDoc() saving request response in mongo");
            saveInMongoFinhaatResponse(fetchCoiDocumentRequest.getApplicationId(), fetchCoiDocumentRequest, fetchAssetCoiDocumentRes, null, FETCH_COI_DOCUMENT_ASSET_API, null, fetchAssetDocumentUrl, requestDatetime);
            throw e;
        } catch (Exception e) {
            logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE, "Error occurs while fetchAssetCoiDoc() : ", e);
            logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "fetchAssetCoiDoc() saving request response in mongo");
            saveInMongoFinhaatResponse(fetchCoiDocumentRequest.getApplicationId(), fetchCoiDocumentRequest, fetchAssetCoiDocumentRes, null, FETCH_COI_DOCUMENT_ASSET_API, null, fetchAssetDocumentUrl, requestDatetime);
            throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, "Error Occurs while fetchAssetCoiDoc() fetchCoiDocumentRequest : " + fetchCoiDocumentRequest);
        }

        logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Ended fetchAssetCoiDoc() fetchAssetCoiDocumentRes : " + fetchAssetCoiDocumentRes);
        return fetchAssetCoiDocumentRes;
    }

    public CreateCoiLifeRequest fetchLifeCoiDoc(FetchCoiDocumentRequest fetchCoiDocumentRequest) {
    	Date requestDatetime = new Date();
        logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Stared fetchAssetCoiDoc() fetchCoiDocumentRequest : " + fetchCoiDocumentRequest);
        CreateCoiLifeRequest createCoiLifeRequest = null;

        String token = generateFinhaatToken.generateFinhaatToken();
        fetchCoiDocumentRequest.setToken(token);
        fetchCoiDocumentRequest.setUserId(userId);
        fetchCoiDocumentRequest.setUserName(userName);

        try {
            logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Calling fetchLifeCoiDoc() fetchCoiDocumentRequest : " + fetchCoiDocumentRequest + "fetchLifeDocumrntUrl : " + fetchLifeDocumentUrl);
            ResponseEntity<?> response = apiCallHelper.invokeRestEndpoint(HttpMethod.POST, fetchLifeDocumentUrl, CreateCoiLifeRequest.class, null, gson.toJson(fetchCoiDocumentRequest), new HttpHeaders());
            logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Response fetchLifeDocumentUrl : " + fetchLifeDocumentUrl + "Response : " + response);

            if (null != response.getBody()) {
                createCoiLifeRequest = (CreateCoiLifeRequest) response.getBody();
                logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "fetchLifeCoiDoc() saving request response in mongo");
                saveInMongoFinhaatResponse(fetchCoiDocumentRequest.getApplicationId(), fetchCoiDocumentRequest, createCoiLifeRequest, null, FETCH_COI_DOCUMENT_LIFE_API, null, fetchLifeDocumentUrl, requestDatetime);
            }
        } catch (VridhiIntegrationServiceException e) {
            logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE, "Error occurs while fetchLifeCoiDoc() : ", e);
            logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "fetchLifeCoiDoc() saving request response in mongo");
            saveInMongoFinhaatResponse(fetchCoiDocumentRequest.getApplicationId(), fetchCoiDocumentRequest, createCoiLifeRequest, null, FETCH_COI_DOCUMENT_LIFE_API, null, fetchLifeDocumentUrl, requestDatetime);
            throw e;
        } catch (Exception e) {
            logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE, "Error occurs while fetchLifeCoiDoc() : ", e);
            logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "fetchLifeCoiDoc() saving request response in mongo");
            saveInMongoFinhaatResponse(fetchCoiDocumentRequest.getApplicationId(), fetchCoiDocumentRequest, createCoiLifeRequest, null, FETCH_COI_DOCUMENT_LIFE_API, null, fetchLifeDocumentUrl, requestDatetime);
            throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, "Error Occurs while fetchLifeCoiDoc() fetchCoiDocumentRequest : " + fetchCoiDocumentRequest);
        }

        logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Ended fetchLifeCoiDoc() createCoiLifeRequest : " + createCoiLifeRequest);
        return createCoiLifeRequest;
    }

    private void setTokenAndAccessDetailsForCancelCOI(CancelCoiRequest cancelCoiRequest, InsuranceDetails insuranceDetails) {
        String token = generateFinhaatToken.generateFinhaatToken();
        cancelCoiRequest.setToken(token);
        cancelCoiRequest.setUserId(userId);
        cancelCoiRequest.setMasterPolicyNumber(masterPolicyNoMap.get(insuranceDetails.getInsurancecompanyname()));
    }

    private void setTokenAndAccessDetailsForPremimum(InsurancePremiumRequest insurancePremiumRequest, String insuranceCompanyCode) {
        String token = generateFinhaatToken.generateFinhaatToken();
        insurancePremiumRequest.setToken(token);
        insurancePremiumRequest.setUserId(userId);
        if (null != insuranceCompanyCode) {
            insurancePremiumRequest.setProductId(insuranceCompanyCodeMap.get(insuranceCompanyCode));
        } else {
            throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean("400", "Insurance company code is null insurancePremiumRequest : " + insurancePremiumRequest));
        }
    }

    private void setTokenAndAccessDetailsForAssetCOI(CreateCoiAssetRequest createCoiAssetRequest, InsuranceDetails insuranceDetails) {
        String token = generateFinhaatToken.generateFinhaatToken();
        createCoiAssetRequest.setToken(token);
        createCoiAssetRequest.setUserId(userId);
        createCoiAssetRequest.setUserName(userName);
        createCoiAssetRequest.setMasterpolicyno(masterPolicyNoMap.get(insuranceDetails.getInsurancecompanyname()));
        QmGeo geo = qmGeoRepository.findByLoscodeAndIsactive(createCoiAssetRequest.getBranchCode(),
                VridhiIntegrationConstant.ISACTIVE);
        if(Objects.nonNull(geo)) {
            createCoiAssetRequest.setBranchCode(geo.getLmscode());
        }else {
            logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE,
                    "setTokenAndAccessDetailsForAssetCOI() - Geo not found for branch info code - "
                            +createCoiAssetRequest.getBranchCode());
            throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
                    new ErrorBean(HttpStatus.NOT_FOUND.toString(),
                            "setTokenAndAccessDetailsForAssetCOI() - Geo not found for branch info code - "
                                    + createCoiAssetRequest.getBranchCode()));
        }
//        QmGeo geo = qmGeoRepository.findByLoscodeAndIsactive(createCoiAssetRequest.getBranchCode(),
//                VridhiIntegrationConstant.ISACTIVE);
//        if(Objects.nonNull(geo)) {
//            createCoiAssetRequest.setBranchCode(geo.getLmskey());
//        }else {
//            logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE,
//                    "setTokenAndAccessDetailsForAssetCOI() - Geo not found for branch info code - "
//                            +createCoiAssetRequest.getBranchCode());
//            throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
//                    new ErrorBean(HttpStatus.NOT_FOUND.toString(),
//                            "setTokenAndAccessDetailsForAssetCOI() - Geo not found for branch info code - "
//                                    + createCoiAssetRequest.getBranchCode()));
//        }
    }

    private void setTokenAndAccessDetailsForLifeCOI(CreateCoiLifeRequest createCoiLifeRequest, InsuranceDetails insuranceDetails) {
        String token = generateFinhaatToken.generateFinhaatToken();
        createCoiLifeRequest.setToken(token);
        createCoiLifeRequest.setUserId(userId);
        createCoiLifeRequest.setUserName(userName);
        createCoiLifeRequest.setMasterpolicyno(masterPolicyNoMap.get(insuranceDetails.getInsurancecompanyname()));
        QmGeo geo = qmGeoRepository.findByLoscodeAndIsactive(createCoiLifeRequest.getBranchCode(),
                VridhiIntegrationConstant.ISACTIVE);
        if(Objects.nonNull(geo)) {
            createCoiLifeRequest.setBranchCode(geo.getLmscode());
        }else {
            logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE,
                    "setTokenAndAccessDetailsForLifeCOI() - Geo not found for branch info code - "
                            +createCoiLifeRequest.getBranchCode());
            throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
                    new ErrorBean(HttpStatus.NOT_FOUND.toString(),
                            "setTokenAndAccessDetailsForLifeCOI() - Geo not found for branch info code - "
                                    + createCoiLifeRequest.getBranchCode()));
        }
//        QmGeo geo = qmGeoRepository.findByLoscodeAndIsactive(createCoiLifeRequest.getBranchCode(),
//                VridhiIntegrationConstant.ISACTIVE);
//        if(Objects.nonNull(geo)) {
//            createCoiLifeRequest.setBranchCode(geo.getLmskey());
//        }else {
//            logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE,
//                    "setTokenAndAccessDetailsForLifeCOI() - Geo not found for branch info code - "
//                            +createCoiLifeRequest.getBranchCode());
//            throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
//                    new ErrorBean(HttpStatus.NOT_FOUND.toString(),
//                            "setTokenAndAccessDetailsForLifeCOI() - Geo not found for branch info code - "
//                                    + createCoiLifeRequest.getBranchCode()));
//        }
    }

    private void setTokenAndAccessDetailsForEmiProtectCOI(CreateCoiEmiProtectRequest createCoiEmiProtectRequest, InsuranceDetails insuranceDetails) {
        String token = generateFinhaatToken.generateFinhaatToken();
        createCoiEmiProtectRequest.setToken(token);
        createCoiEmiProtectRequest.setUserId(userId);
        createCoiEmiProtectRequest.setUserName(userName);
        createCoiEmiProtectRequest.setMasterpolicyno(masterPolicyNoMap.get(insuranceDetails.getInsurancecompanyname()));
        QmGeo geo = qmGeoRepository.findByLoscodeAndIsactive(createCoiEmiProtectRequest.getBranchCode(),
                VridhiIntegrationConstant.ISACTIVE);
        if(Objects.nonNull(geo)) {
            logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "setTokenAndAccessDetailsForEmiProtectCOI() - Geo found for branch info code - " +createCoiEmiProtectRequest.getBranchCode());
            createCoiEmiProtectRequest.setBranchCode(geo.getLmscode());
        }else {
            logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE,
                    "setTokenAndAccessDetailsForEmiProtectCOI() - Geo not found for branch info code - "
                            +createCoiEmiProtectRequest.getBranchCode());
            throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
                    new ErrorBean(HttpStatus.NOT_FOUND.toString(),
                            "setTokenAndAccessDetailsForEmiProtectCOI() - Geo not found for branch info code - "
                                    + createCoiEmiProtectRequest.getBranchCode()));
        }
//        QmGeo geo = qmGeoRepository.findByLoscodeAndIsactive(createCoiEmiProtectRequest.getBranchCode(),
//                VridhiIntegrationConstant.ISACTIVE);
//        if(Objects.nonNull(geo)) {
//            logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "setTokenAndAccessDetailsForEmiProtectCOI() - Geo found for branch info code - " +createCoiEmiProtectRequest.getBranchCode());
//            createCoiEmiProtectRequest.setBranchCode(geo.getLmskey());
//        }else {
//            logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE,
//                    "setTokenAndAccessDetailsForEmiProtectCOI() - Geo not found for branch info code - "
//                            +createCoiEmiProtectRequest.getBranchCode());
//            throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
//                    new ErrorBean(HttpStatus.NOT_FOUND.toString(),
//                            "setTokenAndAccessDetailsForEmiProtectCOI() - Geo not found for branch info code - "
//                                    + createCoiEmiProtectRequest.getBranchCode()));
//        }
    }

    private void saveInMongoFinhaatResponse(String applicationId, Object request, Object response, String errorResponse, String apiName, String providerReference, String url,Date requestDatetime) {
        logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Inside saveInMongoFinhaatResponse method.");
        ExternalApiMongodata vridhiFibhaatApiMongodata = new ExternalApiMongodata();
        Date date = new Date();
        vridhiFibhaatApiMongodata.setApplicationId(applicationId);
        vridhiFibhaatApiMongodata.setProviderName(VridhiIntegrationConstant.FINHAAT);
        vridhiFibhaatApiMongodata.setProviderRefId(providerReference);
        vridhiFibhaatApiMongodata.setDateTime(date);
        vridhiFibhaatApiMongodata.setApiName(apiName);
//        vridhiFibhaatApiMongodata.setLosIdentifier(losIdentifier);
        vridhiFibhaatApiMongodata.setApiUrl(url);
        vridhiFibhaatApiMongodata.setRequest(request);
        vridhiFibhaatApiMongodata.setResponse(response);
        vridhiFibhaatApiMongodata.setErrorResponse(errorResponse);
        vridhiFibhaatApiMongodata.setRequestDatetime(requestDatetime);        
        logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "saveInMongoFinhaatResponse() - Inserting data in mongo for API - " + apiName + ", applicationId - " + applicationId);
        mongoDBRepository.insertMongoDB(vridhiDisbursementMongoTemplate, vridhiFibhaatApiMongodata, vridhiInsuranceCollectionName);

    }

}
