package com.skaleup.credit.vridhi.service.impl;

import java.net.URL;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.io.IOUtils;
import org.json.simple.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.google.gson.Gson;
import com.skaleup.credit.vridhi.bean.AssetDetailCoLending;
import com.skaleup.credit.vridhi.bean.AssetLegalValidation;
import com.skaleup.credit.vridhi.bean.BHNresponse;
import com.skaleup.credit.vridhi.bean.Charges;
import com.skaleup.credit.vridhi.bean.CoLendingAssetBean;
import com.skaleup.credit.vridhi.bean.CoLendingMongoBean;
import com.skaleup.credit.vridhi.bean.DdeFields;
import com.skaleup.credit.vridhi.bean.Document;
import com.skaleup.credit.vridhi.bean.DocumentAttachment;
import com.skaleup.credit.vridhi.bean.Documents;
import com.skaleup.credit.vridhi.bean.ErrorBean;
import com.skaleup.credit.vridhi.bean.LegalAssetBoundary;
import com.skaleup.credit.vridhi.bean.LegalOwner;
import com.skaleup.credit.vridhi.bean.LoanParameter;
import com.skaleup.credit.vridhi.bean.LoanTerms;
import com.skaleup.credit.vridhi.bean.QualificationMaster;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;
import com.skaleup.credit.vridhi.bean.bhn.Applicant;
import com.skaleup.credit.vridhi.bean.bhn.BHNResponse;
import com.skaleup.credit.vridhi.bean.bhn.BankDetail;
import com.skaleup.credit.vridhi.bean.bhn.BankMaster;
import com.skaleup.credit.vridhi.bean.bhn.Condition;
import com.skaleup.credit.vridhi.bean.bhn.CreateApplicationRequest;
import com.skaleup.credit.vridhi.bean.bhn.CreateApplicationResponse;
import com.skaleup.credit.vridhi.bean.bhn.DocumentUploadRequest;
import com.skaleup.credit.vridhi.bean.bhn.PincodeMaster;
import com.skaleup.credit.vridhi.bean.bhn.Sanction;
import com.skaleup.credit.vridhi.bean.colending.Address;
import com.skaleup.credit.vridhi.bean.colending.ApplicantData;
import com.skaleup.credit.vridhi.bean.colending.ApplicationData;
import com.skaleup.credit.vridhi.bean.colending.ApplicationDataMongoBean;
import com.skaleup.credit.vridhi.bean.colending.FeeDetail;
import com.skaleup.credit.vridhi.bean.colending.IMDfeedetail;
import com.skaleup.credit.vridhi.bean.colending.InsuranceDetail;
import com.skaleup.credit.vridhi.bean.colending.Mortgagefeedetail;
import com.skaleup.credit.vridhi.bean.colending.PropertyDetail;
import com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant;
import com.skaleup.credit.vridhi.exception.ExceptionHandler;
import com.skaleup.credit.vridhi.helper.ApiCallHelper;
import com.skaleup.credit.vridhi.helper.CoLendingApiHelper;
import com.skaleup.credit.vridhi.helper.VridhiCreditIntegrationUtility;
import com.skaleup.credit.vridhi.model.ColendingEmploymentType;
import com.skaleup.credit.vridhi.model.ColendingMaritalStatus;
import com.skaleup.credit.vridhi.model.ColendingProduct;
import com.skaleup.credit.vridhi.model.ColendingProductType;
import com.skaleup.credit.vridhi.model.ColendingPurposeOfLoan;
import com.skaleup.credit.vridhi.model.ColendingQualification;
import com.skaleup.credit.vridhi.model.ColendingResidenceType;
import com.skaleup.credit.vridhi.repository.ColendingEmploymentTypeRepository;
import com.skaleup.credit.vridhi.repository.ColendingMaritalStatusRepository;
import com.skaleup.credit.vridhi.repository.ColendingProductRepository;
import com.skaleup.credit.vridhi.repository.ColendingProductTypeRepository;
import com.skaleup.credit.vridhi.repository.ColendingPurposeOfLoanRepository;
import com.skaleup.credit.vridhi.repository.ColendingQualificationRepository;
import com.skaleup.credit.vridhi.repository.ColendingResidenceTypeRepository;
import com.skaleup.credit.vridhi.repository.MongoDBRepository;
import com.skaleup.credit.vridhi.service.ColendingApiService;


/**
 * @author rohitbachhav
 *
 */
@Service
public class ColendingApiServiceImpl implements ColendingApiService, ExceptionHandler {

	@Autowired
	private BFLLoggerUtilExt logger;

	@Autowired
	CoLendingApiHelper coLendingApiHelper;

	@Autowired
	private ColendingProductRepository productRepository;

	@Autowired
	private ColendingProductTypeRepository productTypeRepository;

	@Autowired
	private ColendingPurposeOfLoanRepository purposeOfLoanRepository;

	@Autowired
	private ColendingQualificationRepository qualificationRepository;

	@Autowired
	private ColendingResidenceTypeRepository residenceTypeRepository;

	@Autowired
	private ColendingEmploymentTypeRepository employmentTypeRepository;

	@Autowired
	private ColendingMaritalStatusRepository maritalStatusRepository;

	@Autowired
	ApiCallHelper apiCallHelper;

	@Autowired
	@Qualifier("vridhiDisbursementMongoTemplate")
	private MongoOperations vridhiDisbursementMongoTemplate;

	@Autowired
	private MongoDBRepository mongoDBRepository;

	@Value("${vridhi.credit.integration.colending.asset}")
	private String colendingAsseturl;

	@Value("${vridhi.credit.integration.colending.loanterms}")
	private String colendingloantermsurl;

	@Value("${vridhi.credit.integration.colending.createapplication}")
	private String colendingcreateapplicationurl;

	@Value("${vridhi.credit.integration.colending.sanctioncondition}")
	private String colendingsanctionconditionurl;
	
	@Value("${multibureau.crif.response.html.json.path}")
	private String crifHtmlPath;

	@Value("${multibureau.cibil.response.html.json.path}")
	private String cibilHtmlPath;
	
//	@Value("${colending.pushtopartner}")
//	private String pushToPartner;

	private Gson gson = new Gson();

	private static final String CLASSNAME = ColendingApiServiceImpl.class.getCanonicalName();

	private static ObjectMapper mapper = new ObjectMapper().configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES,
			false);

	@Override
	public String createApplication(String applicationId) {
		ApplicationData applicationData = this.getApplicationDataFromMongo(applicationId);
		if (null == applicationData)
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean("500",
					"Application Data is not present in Mongo for application ID " + applicationId));
		String token = coLendingApiHelper.getToken();
		HttpHeaders header = this.generateHeader(token,new HttpHeaders());
		CreateApplicationRequest applicationRequest = this.getCreateApplicationRequest(applicationData);
		CreateApplicationResponse createApplicationResponse = this
				.createApplication(applicationData.getApplicationkey(), applicationRequest, header);
		return createApplicationResponse.getPlatformReferenceId();
	}

	private ApplicationData getApplicationDataFromMongo(String applicationId) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Fetching Colending data from Mongo for " + applicationId);
		List<ApplicationDataMongoBean> applicationDataMongoBeanList = null;
		Object mongoResponse = mongoDBRepository.fetchSingleObjectFromMongo(vridhiDisbursementMongoTemplate,
				Map.of("applicationId", applicationId), "colending");
		applicationDataMongoBeanList = mapper.convertValue(mongoResponse,
				new TypeReference<List<ApplicationDataMongoBean>>() {
				});
		if (null == applicationDataMongoBeanList || applicationDataMongoBeanList.isEmpty())
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean("500",
					"Application Data is not present in Mongo for application ID " + applicationId));
		return applicationDataMongoBeanList.get(0).getApplicationData();
	}

	@Override
	public void callColendingApis(String applicationId, HttpHeaders headers) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Start callColendingApis for applicationId - " + applicationId);
		try {
			String token = coLendingApiHelper.getToken();
			HttpHeaders header = this.generateHeader(token, headers);
			ApplicationData applicationData = this.getApplicationDataFromMongo(applicationId);
			List<CoLendingMongoBean> createApplicationRecords = mongoDBRepository
					.fetchObjectByApplicationIdAndLosIdentifierAndApiName(vridhiDisbursementMongoTemplate,
							applicationId, VridhiIntegrationConstant.CREATE_APPLICATION_API,
							VridhiIntegrationConstant.COLENDING);
			CoLendingMongoBean coLendingMongoBean = createApplicationRecords.get(createApplicationRecords.size() - 1);
			BHNResponse bhnResponse = mapper.convertValue(coLendingMongoBean.getResponse(), BHNResponse.class);
			CreateApplicationResponse createApplicationResponse = mapper.convertValue(bhnResponse.getData(),
					CreateApplicationResponse.class);
			this.addSanction(createApplicationResponse.getCaseId(), applicationId,
					applicationData.getSanctionConditions(), header);
			colendingAssetApi(applicationData, applicationId, header, createApplicationResponse);
			colendingLoanTerms(applicationData, applicationId, header, createApplicationResponse);
			getDocuments(applicationId, header, createApplicationResponse);
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"callColendingApis() - Technical exception occured, applicationId - " + applicationId
							+ ", exception - " + e);
			throw e;
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Start callColendingApis for applicationId - " + applicationId);
	}

	private HttpHeaders generateHeader(String bearerToken,HttpHeaders headers) {
		headers.setBearerAuth(bearerToken);
		return headers;
	}

	private CreateApplicationResponse createApplication(String applicationId,
			CreateApplicationRequest applicationRequest, HttpHeaders header) {
		try {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Start createApplication for applicationId - " + applicationId);
			List<CoLendingMongoBean> oldRecord = mongoDBRepository.fetchObjectByApplicationIdAndLosIdentifierAndApiName(
					vridhiDisbursementMongoTemplate, applicationId, VridhiIntegrationConstant.CREATE_APPLICATION_API,
					VridhiIntegrationConstant.COLENDING);
			if (checkSuccessRecord(oldRecord)) {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"createApplication() - Create application already exists for applicationID : " + applicationId);
				CoLendingMongoBean oldMongoBean = oldRecord.get(oldRecord.size() - 1);
				BHNResponse response = mapper.convertValue(oldMongoBean.getResponse(), BHNResponse.class);
				return mapper.convertValue(response.getData(), CreateApplicationResponse.class);
			}
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"createApplication() - Saving data in mongo, applicationId - " + applicationId);
			String request = mapper.writeValueAsString(applicationRequest);
			saveInMongo(applicationId, applicationRequest, null, null, VridhiIntegrationConstant.CREATE_APPLICATION_API,
					colendingcreateapplicationurl);
			ResponseEntity<?> responseEntity = apiCallHelper.invokeRestEndpoint(HttpMethod.POST,
					colendingcreateapplicationurl, BHNresponse.class, null, request, header);
			if (null != responseEntity && null != responseEntity.getBody()) {
				BHNResponse response = mapper.convertValue(responseEntity.getBody(), BHNResponse.class);
				CreateApplicationResponse createApplicationResponse = mapper.convertValue(response.getData(),
						CreateApplicationResponse.class);
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"createApplication() - Fetching latest record for update in mongo, applicationId - "
								+ applicationId);
				List<CoLendingMongoBean> assetRecords = mongoDBRepository
						.fetchObjectByApplicationIdAndLosIdentifierAndApiName(vridhiDisbursementMongoTemplate,
								applicationId, VridhiIntegrationConstant.CREATE_APPLICATION_API,
								VridhiIntegrationConstant.COLENDING);
				CoLendingMongoBean coLendingMongoBean = assetRecords.get(assetRecords.size() - 1);
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"createApplication() - Updating data in mongo, applicationId - " + applicationId);
				updateInMongo(applicationId, applicationRequest, response, null,
						VridhiIntegrationConstant.CREATE_APPLICATION_API, colendingcreateapplicationurl,
						coLendingMongoBean.get_id());
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"End createApplication for applicationId - " + applicationId);
				return createApplicationResponse;
			}
		} catch (VridhiIntegrationServiceException e) {
			BHNResponse bhnResponse = mapper.convertValue(gson.fromJson(e.getPayload().toString(), JSONObject.class),
					BHNResponse.class);
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"createApplication() - Fetching latest record for update in mongo, applicationId - "
							+ applicationId);
			List<CoLendingMongoBean> assetRecords = mongoDBRepository
					.fetchObjectByApplicationIdAndLosIdentifierAndApiName(vridhiDisbursementMongoTemplate,
							applicationId, VridhiIntegrationConstant.CREATE_APPLICATION_API,
							VridhiIntegrationConstant.COLENDING);
			CoLendingMongoBean coLendingMongoBean = assetRecords.get(assetRecords.size() - 1);
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"createApplication() - updating error response in mongo, applicationId - " + applicationId
							+ ", errorResponse - " + bhnResponse);
			bhnResponse.setErrors(null != bhnResponse.getErrors() ? bhnResponse.getErrors().toString() : null);
			updateInMongo(applicationId, applicationRequest, null, bhnResponse,
					VridhiIntegrationConstant.CREATE_APPLICATION_API, colendingcreateapplicationurl,
					coLendingMongoBean.get_id());
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"createApplication() - Technical exception occured, applicationId - " + applicationId
							+ ", exception - " + e);
			throw e;
		} catch (JsonProcessingException e) {

		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"createApplication() - Technical exception occured, applicationId - " + applicationId
							+ ", exception - " + e);
			throw e;
		}
		return null;
	}

	private void addSanction(String caseId, String applicationId, List<String> conditions, HttpHeaders headers) {
		BHNResponse response = new BHNResponse();
		try {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Start addSanction() for applicationId - " + applicationId);
			List<CoLendingMongoBean> oldRecord = mongoDBRepository.fetchObjectByApplicationIdAndLosIdentifierAndApiName(
					vridhiDisbursementMongoTemplate, applicationId, VridhiIntegrationConstant.ADD_SANCTION_API,
					VridhiIntegrationConstant.COLENDING);
			if (checkSuccessRecord(oldRecord) || CollectionUtils.isEmpty(conditions))
				return;

			List<Condition> conditionList = conditions.stream().map(this::mapCondition).collect(Collectors.toList());
			Sanction sanction = new Sanction().setType("credit").setConditions(conditionList);
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"addSanction() - Saving data in mongo, applicationId - " + applicationId);
			saveInMongo(applicationId, sanction, null, null, VridhiIntegrationConstant.ADD_SANCTION_API,
					colendingsanctionconditionurl);
			String requestJson = gson.toJson(sanction);
			ResponseEntity<?> responseEntity = apiCallHelper.invokeRestEndpoint(HttpMethod.POST,
					colendingsanctionconditionurl, BHNResponse.class, Map.of("caseId", caseId), requestJson, headers);
			response = mapper.convertValue(responseEntity.getBody(), BHNResponse.class);
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"addSanction() - Fetching latest record for update in mongo, applicationId - " + applicationId);
			List<CoLendingMongoBean> sanctionRecords = mongoDBRepository
					.fetchObjectByApplicationIdAndLosIdentifierAndApiName(vridhiDisbursementMongoTemplate,
							applicationId, VridhiIntegrationConstant.ADD_SANCTION_API,
							VridhiIntegrationConstant.COLENDING);
			CoLendingMongoBean coLendingMongoBean = sanctionRecords.get(sanctionRecords.size() - 1);
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"addSanction() - Updating data in mongo, applicationId - " + applicationId);
			updateInMongo(applicationId, sanction, response, null, VridhiIntegrationConstant.ADD_SANCTION_API,
					colendingsanctionconditionurl, coLendingMongoBean.get_id());
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"End addSanction() for applicationId - " + applicationId);
		} catch (VridhiIntegrationServiceException e) {
			BHNResponse bhnResponse = mapper.convertValue(gson.fromJson(e.getPayload().toString(), JSONObject.class),
					BHNResponse.class);
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"addSanction() - Fetching latest record for update in mongo, applicationId - " + applicationId);
			List<CoLendingMongoBean> assetRecords = mongoDBRepository
					.fetchObjectByApplicationIdAndLosIdentifierAndApiName(vridhiDisbursementMongoTemplate,
							applicationId, VridhiIntegrationConstant.ADD_SANCTION_API,
							VridhiIntegrationConstant.COLENDING);
			CoLendingMongoBean coLendingMongoBean = assetRecords.get(assetRecords.size() - 1);
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"addSanction() - updating error response in mongo, applicationId - " + applicationId
							+ ", errorResponse - " + bhnResponse);
			bhnResponse.setErrors(null != bhnResponse.getErrors() ? bhnResponse.getErrors().toString() : null);
			updateInMongo(applicationId, coLendingMongoBean.getRequest(), null, bhnResponse,
					VridhiIntegrationConstant.ADD_SANCTION_API, colendingcreateapplicationurl,
					coLendingMongoBean.get_id());
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"addSanction() - Technical exception occured, applicationId - " + applicationId + ", exception - "
							+ e);
			throw e;
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"addSanction() - Technical exception occured, applicationId - " + applicationId + ", exception - "
							+ e);
		}
	}

	private Condition mapCondition(String condition) {
		return new Condition().setType("orgignal").setStatus("pending").setCondition(condition);
	}

	private void colendingAssetApi(ApplicationData applicationData, String applicationId, HttpHeaders header,
			CreateApplicationResponse createApplicationResponse) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Start colendingAssetApi() for applicationId - " + applicationId);
		CoLendingAssetBean coLendingAssetBean = new CoLendingAssetBean();
		try {
			List<CoLendingMongoBean> oldRecord = mongoDBRepository.fetchObjectByApplicationIdAndLosIdentifierAndApiName(
					vridhiDisbursementMongoTemplate, applicationId, VridhiIntegrationConstant.ASSET_API,
					VridhiIntegrationConstant.COLENDING);
			if (checkSuccessRecord(oldRecord) || CollectionUtils.isEmpty(applicationData.getPropertyDetails()))
				return;

			List<PropertyDetail> propertyDetails = applicationData.getPropertyDetails();
			mapAssetRequest(createApplicationResponse, propertyDetails, coLendingAssetBean,applicationData);
			String request = gson.toJson(coLendingAssetBean);
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"colendingAssetApi() - Saving data in mongo, applicationId - " + applicationId);
			saveInMongo(applicationId, coLendingAssetBean, null, null, VridhiIntegrationConstant.ASSET_API,
					colendingAsseturl);
			ResponseEntity<?> assetResponse = apiCallHelper.invokeRestEndpoint(HttpMethod.POST, colendingAsseturl,
					BHNresponse.class, null, request, header);
			BHNResponse bhNresponse = mapper.convertValue(assetResponse.getBody(), BHNResponse.class);
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"colendingAssetApi() - Fetching latest record for update in mongo, applicationId - "
							+ applicationId);
			List<CoLendingMongoBean> assetRecords = mongoDBRepository
					.fetchObjectByApplicationIdAndLosIdentifierAndApiName(vridhiDisbursementMongoTemplate,
							applicationId, VridhiIntegrationConstant.ASSET_API, VridhiIntegrationConstant.COLENDING);
			CoLendingMongoBean coLendingMongoBean = assetRecords.get(assetRecords.size() - 1);
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"colendingAssetApi() - Updating data in mongo, applicationId - " + applicationId);
			updateInMongo(applicationId, coLendingAssetBean, bhNresponse, null, VridhiIntegrationConstant.ASSET_API,
					colendingAsseturl, coLendingMongoBean.get_id());
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"End colendingAssetApi() for applicationId - " + applicationId);
		} catch (VridhiIntegrationServiceException e) {
			BHNResponse bhnResponse = mapper.convertValue(gson.fromJson(e.getPayload().toString(), JSONObject.class),
					BHNResponse.class);
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"colendingAssetApi() - Fetching latest record for update in mongo, applicationId - "
							+ applicationId);
			List<CoLendingMongoBean> assetRecords = mongoDBRepository
					.fetchObjectByApplicationIdAndLosIdentifierAndApiName(vridhiDisbursementMongoTemplate,
							applicationId, VridhiIntegrationConstant.ASSET_API, VridhiIntegrationConstant.COLENDING);
			CoLendingMongoBean coLendingMongoBean = assetRecords.get(assetRecords.size() - 1);
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"colendingAssetApi() - updating error response in mongo, applicationId - " + applicationId
							+ ", errorResponse - " + bhnResponse);
			bhnResponse.setErrors(null != bhnResponse.getErrors() ? bhnResponse.getErrors().toString() : null);
			updateInMongo(applicationId, coLendingMongoBean.getRequest(), null, bhnResponse,
					VridhiIntegrationConstant.ASSET_API, colendingAsseturl, coLendingMongoBean.get_id());
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"colendingAssetApi() - Technical exception occured, applicationId - " + applicationId
							+ ", exception - " + e);
			throw e;
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"colendingAssetApi() - Technical exception occured, applicationId - " + applicationId
							+ ", exception - " + e);
			throw e;
		}
	}

	private boolean checkSuccessRecord(List<CoLendingMongoBean> oldRecord) {
		if (!CollectionUtils.isEmpty(oldRecord)) {
			CoLendingMongoBean oldMongoBean = oldRecord.get(oldRecord.size() - 1);
			BHNResponse response = null != oldMongoBean && null != oldMongoBean.getResponse()
					? mapper.convertValue(oldMongoBean.getResponse(), BHNResponse.class)
					: null;
			if (null != response && null != response.getStatus() && "success".equals(response.getStatus()))
				return true;
		}
		return false;
	}

	private void mapAssetRequest(CreateApplicationResponse createApplicationResponse,
			List<PropertyDetail> propertyDetails, CoLendingAssetBean coLendingAssetBean,
			ApplicationData applicationData) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Start mapAssetRequest() for applicationId - " + applicationData.getApplicationkey());
		try {
			coLendingAssetBean.setCase_id(createApplicationResponse.getCaseId());
			Map<Integer, Integer> applicantKeys = new HashMap<>();
			int i = 0;
			if (createApplicationResponse.getApplicants().getAhfcRefIds() instanceof Integer) {
				applicantKeys.put((Integer)createApplicationResponse.getApplicants().getAhfcRefIds(),
						(Integer) createApplicationResponse.getApplicants().getApplicantIds());
			} else {
				List<Integer> ahfcRefIds = mapper.convertValue(
						createApplicationResponse.getApplicants().getAhfcRefIds(), new TypeReference<List<Integer>>() {
						});
				List<Integer> applicantIds = mapper.convertValue(
						createApplicationResponse.getApplicants().getApplicantIds(),
						new TypeReference<List<Integer>>() {
						});
				for (Integer applicant : ahfcRefIds) {
					applicantKeys.put(applicant, applicantIds.get(i++));
				}
			}
			int j = 0;
			if (null != createApplicationResponse.getGuarantors()) {
				if (createApplicationResponse.getGuarantors().getGuarantorIds() instanceof Integer) {
					applicantKeys.put((Integer) createApplicationResponse.getGuarantors().getAhfcRefIds(),
							(Integer) createApplicationResponse.getGuarantors().getGuarantorIds());
				} else {
					List<Integer> ahfcRefIds = mapper.convertValue(
							createApplicationResponse.getGuarantors().getAhfcRefIds(),
							new TypeReference<List<Integer>>() {
							});
					List<Integer> guarantorId = mapper.convertValue(
							createApplicationResponse.getGuarantors().getGuarantorIds(),
							new TypeReference<List<Integer>>() {
							});
					for (Integer applicant : ahfcRefIds) {
						applicantKeys.put(applicant, guarantorId.get(j++));
					}
				}
			}
			List<AssetDetailCoLending> assetDetailCoLendingList = new ArrayList<>();
			for (PropertyDetail propertyDetail : propertyDetails) {
				AssetDetailCoLending assetDetails = new AssetDetailCoLending();
				assetDetails.setDeveloper_name(propertyDetail.getBuildername());
				assetDetails.setProperty_type("new");
				ColendingPurposeOfLoan purposeOfLoan = purposeOfLoanRepository.findByLoscodeAndPartneridAndIsactive(
						applicationData.getLoanPurposeCode(), VridhiIntegrationConstant.COLENDING_PARTNER_GODREJ,
						VridhiIntegrationConstant.ISACTIVE);
				if (null == purposeOfLoan) {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							"Mapping not found for Purpose Of Loan" + applicationData.getLoanPurposeCode());
					throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean("400",
							"Mapping not found for Purpose Of Loan" + applicationData.getLoanPurposeCode()));
				}
				assetDetails.setAsset_status(purposeOfLoan.getAssetstatus());
				assetDetails.setType_of_asset("structure_with_land");
				assetDetails.setAddress_line1(propertyDetail.getAddressLineOne());
				if (null != propertyDetail.getAddressLineTwo()) {
					String address = propertyDetail.getAddressLineTwo();
					String[] arr = address.split(" #Landmark: ");
					propertyDetail.setAddressLineTwo(arr.length >= 1 ? arr[0] : null);
					propertyDetail.setAddressLineTwo(
							arr.length >= 2 ? arr[0].concat(arr[1]) : arr.length >= 1 ? arr[0] : null);
				}
				assetDetails.setAddress_line2(propertyDetail.getAddressLineTwo());
				assetDetails.setPincode(propertyDetail.getPincode());//
				PincodeMaster pincode = coLendingApiHelper.getPincode(propertyDetail.getPincode());
				assetDetails.setCity(pincode.getCityId());
				assetDetails.setState(pincode.getStateId());
				assetDetails.setMarket_value(propertyDetail.getFairMarketValue());
				assetDetails.setBuild_up_area(propertyDetail.getConstructionArea());
				assetDetails.setFloor_no(Integer.parseInt(propertyDetail.getFloors()));
				assetDetails.setProject_name(propertyDetail.getProjectname());
				assetDetails.setAsset_subcategory("residential");
				assetDetails.setAsset_description("house");
				AssetLegalValidation assetLegalValidation = new AssetLegalValidation();
				LegalAssetBoundary assetBoundary = new LegalAssetBoundary();
				assetBoundary.setEast(VridhiIntegrationConstant.ASSETBOUNDARY);
				assetBoundary.setWest(VridhiIntegrationConstant.ASSETBOUNDARY);
				assetBoundary.setSouth(VridhiIntegrationConstant.ASSETBOUNDARY);
				assetBoundary.setNorth(VridhiIntegrationConstant.ASSETBOUNDARY);
				List<LegalOwner> legalOwners = new ArrayList<>();
				for (String owner : propertyDetail.getPropertyowners()) {
					LegalOwner legalOwner = new LegalOwner();
					legalOwner.setId(applicantKeys.get(Integer.parseInt(owner)));
					legalOwners.add(legalOwner);
				}
				assetLegalValidation.setLegal_asset_boundary(assetBoundary);
				assetLegalValidation.setLegal_owners(legalOwners);
				assetDetails.setAsset_legal_validations(List.of(assetLegalValidation));
				assetDetailCoLendingList.add(assetDetails);
			}
			coLendingAssetBean.setAsset_details(assetDetailCoLendingList);
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapAssetRequest() - Technical exception occured, applicationId - "
							+ applicationData.getApplicationkey() + ", exception - " + e);
			throw e;
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"End mapAssetRequest() for applicationId - " + applicationData.getApplicationkey());
	}

	private void colendingLoanTerms(ApplicationData applicationData, String applicationId, HttpHeaders header,
			CreateApplicationResponse createApplicationResponse) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Start colendingLoanTerms() for applicationId - " + applicationId);
		LoanTerms loan = new LoanTerms();
		try {
			List<CoLendingMongoBean> oldRecord = mongoDBRepository.fetchObjectByApplicationIdAndLosIdentifierAndApiName(
					vridhiDisbursementMongoTemplate, applicationId, VridhiIntegrationConstant.LOAN_TERMS_API,
					VridhiIntegrationConstant.COLENDING);
			if (checkSuccessRecord(oldRecord))
				return;

			mapLoanTermsRequest(applicationData, createApplicationResponse, loan);
			String request = gson.toJson(loan);
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"colendingLoanTerms() - Saving data in mongo, applicationId - " + applicationId);
			saveInMongo(applicationId, loan, null, null, VridhiIntegrationConstant.LOAN_TERMS_API,
					colendingloantermsurl);
			ResponseEntity<?> loanTermsResponse = apiCallHelper.invokeRestEndpoint(HttpMethod.POST,
					colendingloantermsurl, BHNresponse.class, null, request, header);
			BHNResponse bhNresponse = mapper.convertValue(loanTermsResponse.getBody(), BHNResponse.class);
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"colendingLoanTerms() - Fetching latest record for update in mongo, applicationId - "
							+ applicationId);
			List<CoLendingMongoBean> assetRecords = mongoDBRepository
					.fetchObjectByApplicationIdAndLosIdentifierAndApiName(vridhiDisbursementMongoTemplate,
							applicationId, VridhiIntegrationConstant.LOAN_TERMS_API,
							VridhiIntegrationConstant.COLENDING);
			CoLendingMongoBean coLendingMongoBean = assetRecords.get(assetRecords.size() - 1);
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"colendingLoanTerms() - Updating data in mongo, applicationId - " + applicationId);
			updateInMongo(applicationId, loan, bhNresponse, null, VridhiIntegrationConstant.LOAN_TERMS_API,
					colendingloantermsurl, coLendingMongoBean.get_id());
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"End colendingLoanTerms() for applicationId - " + applicationId);
		} catch (VridhiIntegrationServiceException e) {
			BHNResponse bhNresponse = mapper.convertValue(gson.fromJson(e.getPayload().toString(), JSONObject.class),
					BHNResponse.class);
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"colendingLoanTerms() - Fetching latest record for update in mongo, applicationId - "
							+ applicationId);
			List<CoLendingMongoBean> assetRecords = mongoDBRepository
					.fetchObjectByApplicationIdAndLosIdentifierAndApiName(vridhiDisbursementMongoTemplate,
							applicationId, VridhiIntegrationConstant.LOAN_TERMS_API,
							VridhiIntegrationConstant.COLENDING);
			CoLendingMongoBean coLendingMongoBean = assetRecords.get(assetRecords.size() - 1);
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"colendingLoanTerms() - Updating data in mongo, applicationId - " + applicationId);
			bhNresponse.setErrors(null != bhNresponse.getErrors() ? bhNresponse.getErrors().toString() : null);
			updateInMongo(applicationId, loan, null, bhNresponse, VridhiIntegrationConstant.LOAN_TERMS_API,
					colendingloantermsurl, coLendingMongoBean.get_id());
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"colendingLoanTerms() - Technical exception occured, applicationId - " + applicationId
							+ ", exception - " + e);
			throw e;
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"colendingLoanTerms() - Technical exception occured, applicationId - " + applicationId
							+ ", exception - " + e);
			throw e;
		}
	}

	@SuppressWarnings("unchecked")
	private void mapLoanTermsRequest(ApplicationData applicationData,
			CreateApplicationResponse createApplicationResponse, LoanTerms loan) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Start mapLoanTermsRequest() for applicationId - " + applicationData.getApplicationkey());
		try {
			loan.setCase_id(createApplicationResponse.getCaseId());
			loan.setLoan_percentage(100 - Math.round(Float.parseFloat(applicationData.getPartnerPercentage())));
			loan.setCust_roi(Float.parseFloat(applicationData.getRoi()));
			loan.setTenure(Integer.parseInt(applicationData.getTenure()));
			loan.setDsra_count(0);
			loan.setEmi_day(5);
			String roiType = fetchROIType(applicationData.getApplicationkey(),applicationData.getApplicantList().get(0).getAttributeKey());
			loan.setRoi_type(roiType.toLowerCase());
			loan.setMoratorium(0);
			loan.setSet_to(1);
			FeeDetail feeDetail = !CollectionUtils.isEmpty(applicationData.getFeesDetails())
					? applicationData.getFeesDetails().get(0)
					: new FeeDetail();
			InsuranceDetail insurancedetail = feeDetail.getInsurancedetail();
			Mortgagefeedetail mortgagefeedetail = feeDetail.getMortgagefeedetail();
			IMDfeedetail imdfeedetails = feeDetail.getImdfeedetails();
			JSONObject charges = new JSONObject();
			List<String> fees = List.of("processing_fee", "life_insurance_amount", "cersai_charges", "other_charges",
					"health_insurance_amount", "property_insurance_amount", "administrative_charges", "login_fee");
			charges.put("health_insurance_amount",
					null != insurancedetail ? insurancedetail.getHealthInsuranceAmount() : 0);
			charges.put("life_insurance_amount",
					null != insurancedetail ? insurancedetail.getLifeInsuranceAmount() : 0);
			charges.put("processing_fee", null != insurancedetail ? insurancedetail.getProcessingFees() : 0);
			charges.put("property_insurance_amount",
					null != insurancedetail ? insurancedetail.getPropertyInsurance() : 0);
			charges.put("administrative_charges", null != insurancedetail ? insurancedetail.getAdminFee() : 0);
			charges.put("cersai_charges", null != mortgagefeedetail ? mortgagefeedetail.getCersaiCharges() : 0);
			charges.put("other_charges", null != mortgagefeedetail ? mortgagefeedetail.getOthercharges() : 0);
			charges.put("login_fee", null != imdfeedetails ? imdfeedetails.getLoginFee() : 0);
			List<Charges> getcharges = coLendingApiHelper.getcharges(applicationData.getApplicationkey(),
					createApplicationResponse.getCaseId());
			List<String> allCharges = getcharges.stream().map(Charges::getIden_key).collect(Collectors.toList());
			allCharges.removeAll(fees);
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"All Charges" + allCharges + " for applicationId - " + applicationData.getApplicationkey());
			for (String fee : allCharges) {
				charges.put(fee, 0);
			}
			loan.setCharges(charges);
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapLoanTermsRequest() - Exception occured, applicationId - " + applicationData.getApplicationkey()
							+ ", exception - " + e);
			throw e;
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"End mapLoanTermsRequest() for applicationId - " + applicationData.getApplicationkey());
	}

	private String fetchROIType(String applicationId, String appattrbkey) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"fetchROIType() - Started for Applicationkey :" + applicationId);
		List<LoanParameter> fetchObjectFromPdeByApplicationId = mongoDBRepository
				.fetchObjectFromPdeByApplicationId(vridhiDisbursementMongoTemplate, applicationId, "loan");
		LoanParameter loanParameter = null;
		if (!CollectionUtils.isEmpty(fetchObjectFromPdeByApplicationId))
			loanParameter = fetchObjectFromPdeByApplicationId.get(0);
		if (loanParameter != null && null != loanParameter.getTypeOfROI())
			return loanParameter.getTypeOfROI();

		List<org.json.simple.JSONObject> fetchObjectByIsParentDDE = mongoDBRepository
				.fetchObjectByDDE(vridhiDisbursementMongoTemplate, "appattrbkey", appattrbkey, "dde");
		DdeFields ddeFields = null;
		if (null != fetchObjectByIsParentDDE && !fetchObjectByIsParentDDE.isEmpty()
				&& null != fetchObjectByIsParentDDE.get(0)
				&& null != fetchObjectByIsParentDDE.get(0).get("ddeFields")) {
			org.json.simple.JSONObject ddeField = VridhiCreditIntegrationUtility
					.getJSONObject(fetchObjectByIsParentDDE.get(0).get("ddeFields"));
			ddeFields = gson.fromJson(ddeField.toString(), DdeFields.class);
		}
		if (null == ddeFields || null == ddeFields.getDdeApplicationBean()
				|| !StringUtils.hasLength(ddeFields.getDdeApplicationBean().getTypeOfROI())) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"fetchROIType() - Type Of ROI not found for applicationId : " + applicationId + ", appAttrbKey : "
							+ appattrbkey);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(
					HttpStatus.INTERNAL_SERVER_ERROR.toString(),
					"Type Of ROI not found for applicationId : " + applicationId + ", appAttrbKey : " + appattrbkey));
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"fetchROIType() - end for Applicationkey :" + applicationId);
		return ddeFields.getDdeApplicationBean().getTypeOfROI();
	}

	private void saveInMongo(String applicationId, Object request, Object response, String errorResponse,
			String apiName, String url) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Start saveInMongo method.");
		CoLendingMongoBean mongoBean = new CoLendingMongoBean();
		mongoBean.setApplicationId(applicationId);
		mongoBean.setApiName(apiName);
		mongoBean.setApiUrl(url);
		mongoBean.setProviderName(VridhiIntegrationConstant.PROVIDER_NAME_BHN);
		mongoBean.setDateTime(new Date());
		if (null == response) {
			mongoBean.setRequestTime(new Date());
		}
		mongoBean.setRequest(request);
		mongoBean.setResponse(response);
		mongoBean.setErrorResponse(errorResponse);
		mongoDBRepository.insertMongoDB(vridhiDisbursementMongoTemplate, mongoBean,
				VridhiIntegrationConstant.COLENDING);
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Start saveInMongo method.");
	}

	private void updateInMongo(String applicationId, Object request, Object response, Object errorResponse,
			String apiName, String url, String id) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Start updateInMongo method.");
		CoLendingMongoBean mongoBean = new CoLendingMongoBean();
		mongoBean.setApplicationId(applicationId);
		mongoBean.setApiName(apiName);
		mongoBean.setApiUrl(url);
		mongoBean.setProviderName(VridhiIntegrationConstant.PROVIDER_NAME_BHN);
		mongoBean.setDateTime(new Date());
		mongoBean.setRequest(request);
		mongoBean.setResponseTime(new Date());
		mongoBean.setResponse(response);
		mongoBean.setErrorResponse(errorResponse);
		mongoDBRepository.updateDocumentDB(vridhiDisbursementMongoTemplate, mongoBean,
				VridhiIntegrationConstant.COLENDING, id);
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "End updateInMongo method.");
	}

	private CreateApplicationRequest getCreateApplicationRequest(ApplicationData applicationData) {
		CreateApplicationRequest request = new CreateApplicationRequest();
		try {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Start getCreateApplicationRequest method" + applicationData.getApplicationkey());
			ColendingProduct colendingProduct = productRepository.findByLoscodeAndPartneridAndIsactive(
					applicationData.getLoanSubCategoryCode(), VridhiIntegrationConstant.COLENDING_PARTNER_GODREJ,
					VridhiIntegrationConstant.ISACTIVE);
			if (null == colendingProduct) {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"Mapping not found for product - " + applicationData.getLoanSubCategoryCode());
				throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean("400",
						"Mapping not found for product - " + applicationData.getLoanSubCategoryCode()));
			}
			request.setLoanType(colendingProduct.getPartnercode());
			ColendingProductType productType = productTypeRepository.findByLoscodeAndPartneridAndIsactive(
					applicationData.getLoanSubCategoryCode(), VridhiIntegrationConstant.COLENDING_PARTNER_GODREJ,
					VridhiIntegrationConstant.ISACTIVE);
			if (null == productType) {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"Mapping not found for product Type - " + applicationData.getLoanSubCategoryCode());
				throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean("400",
						"Mapping not found for product Type - " + applicationData.getLoanSubCategoryCode()));
			}
			request.setLoanSubcategory(productType.getPartnercode());
			ColendingPurposeOfLoan purposeOfLoan = purposeOfLoanRepository.findByLoscodeAndPartneridAndIsactive(
					applicationData.getLoanPurposeCode(), VridhiIntegrationConstant.COLENDING_PARTNER_GODREJ,
					VridhiIntegrationConstant.ISACTIVE);
			if (null == purposeOfLoan) {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"Mapping not found for Purpose Of Loan - " + applicationData.getLoanPurposeCode());
				throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean("400",
						"Mapping not found for Purpose Of Loan - " + applicationData.getLoanPurposeCode()));
			}
			request.setLoanPurpose(purposeOfLoan.getPartnercode());
			request.setLoanAmount(Math.round(Float.parseFloat(applicationData.getLoanAmount())));
			request.setTenureMonths(applicationData.getTenure());
			request.setMarketValue(Integer.valueOf(applicationData.getPropertyDetails().get(0).getFairMarketValue()));
			request.setPushToPartner(applicationData.getPartnerId());
			request.setAhfcPriRef(applicationData.getLoanRefNo());
			request.setAhfcSecRef(applicationData.getApplicationkey());
			List<Applicant> applicants = new ArrayList<>();
			List<Applicant> guarantors = new ArrayList<>();
			applicationData.getApplicantList().forEach(aplicantData -> {
				Applicant applicant = new Applicant();
				applicant.setAhfcRefId(Integer.valueOf(aplicantData.getAttributeKey()));
				applicant.setFirstName(aplicantData.getFirstName());
				applicant.setLastName(aplicantData.getLastName());
				applicant.setMobile(aplicantData.getMobile());
				applicant.setEmail(null != aplicantData.getEmail() ? aplicantData.getEmail() : "dummy@gmail.com");
				applicant.setPan(aplicantData.getPan());
				applicant.setVoterId(aplicantData.getVoterid()); 
				applicant.setAadharNumber("XXXXXXXX" + aplicantData.getAdhaar());
				applicant.setDob(aplicantData.getDob());
				ColendingQualification colendingQualification = qualificationRepository
						.findByLoscodeAndPartneridAndIsactive(aplicantData.getQualification(),
								VridhiIntegrationConstant.COLENDING_PARTNER_GODREJ, VridhiIntegrationConstant.ISACTIVE);
				if (null == colendingQualification) {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							"Mapping not found for Qualification - " + aplicantData.getQualification());
					throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean("400",
							"Mapping not found for Qualification - " + aplicantData.getQualification()));
				}
				QualificationMaster qualificationMaster = coLendingApiHelper
						.getQualificationMaster(colendingQualification.getPartnercode());
				if (null == qualificationMaster) {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							"Mapping not found for Qualification in BHN master for partner code - "
									+ colendingQualification.getPartnercode());
					throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
							new ErrorBean("400", "Mapping not found for Qualification in BHN master for partner code - "
									+ colendingQualification.getPartnercode()));
				}
				applicant.setQualification(qualificationMaster.getId());
				applicant.setGender(
						"Others".equals(aplicantData.getGender()) ? "male" : aplicantData.getGender().toLowerCase());
				ColendingMaritalStatus maritalStatus = maritalStatusRepository.findByLoscodeAndPartneridAndIsactive(
						aplicantData.getMaritalStatusCode(), VridhiIntegrationConstant.COLENDING_PARTNER_GODREJ,
						VridhiIntegrationConstant.ISACTIVE);
				if (null == maritalStatus) {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							"Mapping not found for Marital Status - " + aplicantData.getMaritalStatus());
					throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean("400",
							"Mapping not found for Marital Status - " + aplicantData.getMaritalStatus()));
				}
				applicant.setMaritalStatus(maritalStatus.getPartnercode());
				applicant.setFatherName(aplicantData.getFatherName());
				applicant.setCommunity(
						"Others".equals(aplicantData.getCaste()) ? "other" : aplicantData.getCaste().toLowerCase());
				applicant.setReligion(aplicantData.getReligion().toLowerCase());
				applicant.setCitizenship("indian");
				Address currentAddress = aplicantData.getCurrentAddress().get(0);
				if (null != currentAddress.getAddressLineTwo()) {
					String address = currentAddress.getAddressLineTwo();
					String[] arr = address.split(" #Landmark: ");
					currentAddress.setAddressLineTwo(arr.length >= 1 ? arr[0] : null);
					currentAddress.setAddressLineTwo(
							arr.length >= 2 ? arr[0].concat(arr[1]) : arr.length >= 1 ? arr[0] : null);
				}
				applicant.setCaLineOne(
						currentAddress.getAddressLineOne().concat(" ").concat(currentAddress.getAddressLineTwo()));
				applicant.setCaPincode(currentAddress.getPincode());
				ColendingResidenceType currentResidenceType = residenceTypeRepository
						.findByLoscodeAndPartneridAndIsactive(currentAddress.getResidenceTypeCode(),
								VridhiIntegrationConstant.COLENDING_PARTNER_GODREJ, VridhiIntegrationConstant.ISACTIVE);
				if (null == currentResidenceType) {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							"Mapping not found for Residence Type for current address - "
									+ currentAddress.getResidenceType());
					throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
							new ErrorBean("400", "Mapping not found for Residence Type for current address - "
									+ currentAddress.getResidenceType()));
				}
				applicant.setCaResidenceType(currentResidenceType.getPartnercode());
				applicant.setCaResidenceDuration(Integer.valueOf(currentAddress.getResidenceDuration()));
				PincodeMaster currentAddressPincodeMaster = coLendingApiHelper.getPincode(currentAddress.getPincode());
				applicant.setCaCity(currentAddressPincodeMaster.getCityId());
				applicant.setCaState(currentAddressPincodeMaster.getStateId());
				Address permanentAddress = aplicantData.getResidentialAddress().get(0);
				if (null != permanentAddress.getAddressLineTwo()) {
					String address = permanentAddress.getAddressLineTwo();
					String[] arr = address.split(" #Landmark: ");
					permanentAddress.setAddressLineTwo(arr.length >= 1 ? arr[0] : null);
					permanentAddress.setAddressLineTwo(
							arr.length >= 2 ? arr[0].concat(arr[1]) : arr.length >= 1 ? arr[0] : null);
				}
				applicant.setPaLineOne(
						permanentAddress.getAddressLineOne().concat(" ").concat(permanentAddress.getAddressLineTwo()));
				applicant.setPaPincode(permanentAddress.getPincode());
				ColendingResidenceType permanantResidenceType = residenceTypeRepository
						.findByLoscodeAndPartneridAndIsactive(permanentAddress.getResidenceTypeCode(),
								VridhiIntegrationConstant.COLENDING_PARTNER_GODREJ, VridhiIntegrationConstant.ISACTIVE);
				if (null == permanantResidenceType) {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							"Mapping not found for Residence Type for permanant address - "
									+ permanentAddress.getResidenceType());
					throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
							new ErrorBean("400", "Mapping not found for Residence Type for permanant address - "
									+ permanentAddress.getResidenceType()));
				}
				applicant.setPaResidenceType(permanantResidenceType.getPartnercode());
				applicant.setPaResidenceDuration(Integer.valueOf(currentAddress.getResidenceDuration()));
				PincodeMaster permanentAddressPincodeMaster = coLendingApiHelper
						.getPincode(permanentAddress.getPincode());
				applicant.setPaCity(permanentAddressPincodeMaster.getCityId());
				applicant.setPaState(permanentAddressPincodeMaster.getStateId());
				applicant.setPpCurrentEmis(aplicantData.getCurrentEmi());
				if ("Salaried".equals(aplicantData.getEmploymentType())) {
					ColendingEmploymentType employmentType = fetchEmploymentType(aplicantData);
					applicant.setPpEmploymentType(employmentType.getPartnercode());
					applicant.setPpIndustry(149); // Others (Default Value)
					applicant.setPpDesignation(aplicantData.getDesignation());
					applicant.setPpCurrentExpMonths(null != aplicantData.getCurrentWorkExperience()
							? Integer.valueOf(aplicantData.getCurrentWorkExperience().toString())
							: 0);
					applicant.setPpTotalExperienceMonths(null != aplicantData.getTotalWorkExperience()
							? Integer.valueOf(aplicantData.getTotalWorkExperience().toString())
							: 0);
					applicant.setPpSalariedType(
							null != aplicantData.getModeofSalary() && "bank".equals(aplicantData.getModeofSalary())
									? "bank_salaried"
									: "cash_salaried");
					applicant.setPpGrossSalary(Integer.valueOf(aplicantData.getGrossMonthlyIncome()));
					applicant.setPpNetSalary(aplicantData.getNetMonthlyIncome());
				} else if ("Self Employed".equals(aplicantData.getEmploymentType())) {
					ColendingEmploymentType employmentType = fetchEmploymentType(aplicantData);
					applicant.setPpEmploymentType(employmentType.getPartnercode());
					applicant.setPpIndustry(149); // Master Mapping Needed
					applicant.setPpBusinessSince(
							null != aplicantData.getBusinessSince() ? aplicantData.getBusinessSince() : "1980-01-01");
					applicant.setPpNetIncome(aplicantData.getNetMonthlyIncome());
					applicant.setOrgGstn(aplicantData.getGstn());
				}
				if (null != aplicantData.getIncomeConsidered() && 0 == aplicantData.getIncomeConsidered()) {
					aplicantData.setEmploymentTypeCode("NWG");
					ColendingEmploymentType employmentType = fetchEmploymentType(aplicantData);
					applicant.setPpEmploymentType(employmentType.getPartnercode());
				}
				applicant.setPpCompanyName(aplicantData.getCompanyBusinessName());
				Address workAddress = aplicantData.getWorkAddress().get(0);
				applicant.setPpOrgAddressLineOne(
						null != workAddress.getAddressLineOne() ? workAddress.getAddressLineOne()
								: currentAddress.getAddressLineOne());
				applicant.setPpOrgAddressLineOne(null != workAddress.getAddressLineTwo()
						? workAddress.getAddressLineOne().concat(workAddress.getAddressLineTwo())
						: currentAddress.getAddressLineOne().concat(currentAddress.getAddressLineTwo()));
				applicant.setPpPincode(workAddress.getPincode());
				PincodeMaster workAddressPincodeMaster = coLendingApiHelper.getPincode(currentAddress.getPincode());
				applicant.setPpCity(workAddressPincodeMaster.getCityId());
				applicant.setPpState(workAddressPincodeMaster.getStateId());
				applicant.setPpOfficePhone(aplicantData.getOfficePhone()); // Where It is Stored

				if (1 == aplicantData.getApplicantType()) {
					applicant.setApplicantType("individual");
					applicant.setApplicantSubtype("primary");
					applicants.add(applicant);
				} else if (2 == aplicantData.getApplicantType()) {
					applicant.setApplicantType("individual");
					applicant.setApplicantSubtype("co-applicant");
					applicants.add(applicant);
				} else if (3 == aplicantData.getApplicantType()) {
					applicant.setApplicantType("individual");
					applicant.setApplicantSubtype("guarantor");
					guarantors.add(applicant);
				}
			});
			request.setApplicants(applicants);
			request.setGuarantors(guarantors);

			List<BankDetail> bankDetailList = new ArrayList<>();
			for (ApplicantData applicantData : applicationData.getApplicantList()) {
				if (null != applicantData.getBankDetails()) {
					for (com.skaleup.credit.vridhi.bean.colending.BankDetail bankDetail : applicantData
							.getBankDetails()) {
						BankMaster bank = coLendingApiHelper.getBank(bankDetail.getBranchIFSCCode());
						BankDetail detail = new BankDetail();
						detail.setBankId(bank.getBankId().toString());
						detail.setAccountHolderName(applicantData.getFirstName() + " " + applicantData.getLastName());
						detail.setAccountNumber(bankDetail.getAccountNumber());
						detail.setConfirmAccountNumber(bankDetail.getAccountNumber());
						detail.setIfsc(bankDetail.getBranchIFSCCode());
						detail.setAccountType(
								"Savings Account".equals(bankDetail.getAccountType()) ? "savings" : "current");
						detail.setBelongsTo("BUILDER".equals(bankDetail.getBankHolder()) ? "third_party" : "self");
						bankDetailList.add(detail);
					}
				}
			}
			request.setBankDetails(bankDetailList);
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"getCreateApplicationRequest() - Technical exception occured, applicationId - "
							+ applicationData.getApplicationkey() + ", exception - " + e);
			throw e;
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"End getCreateApplicationRequest method" + applicationData.getApplicationkey());
		return request;
	}

	private ColendingEmploymentType fetchEmploymentType(ApplicantData aplicantData) {
		ColendingEmploymentType employmentType = employmentTypeRepository
				.findByLoscodeAndPartneridAndIsactive(aplicantData.getEmploymentTypeCode(),
						VridhiIntegrationConstant.COLENDING_PARTNER_GODREJ,
						VridhiIntegrationConstant.ISACTIVE);
		if (null == employmentType) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Mapping not found for employment Type - " + aplicantData.getEmploymentType());
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean("400",
					"Mapping not found for employment Type - " + aplicantData.getEmploymentType()));
		}
		return employmentType;
	}

	public void getDocuments(String applicationId, HttpHeaders headers,
			CreateApplicationResponse createApplicationResponse) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Start getDocuments method" + applicationId);
		List<DocumentUploadRequest> requestList = new ArrayList<>();
		try {
			List<CoLendingMongoBean> oldRecord = mongoDBRepository.fetchObjectByApplicationIdAndLosIdentifierAndApiName(
					vridhiDisbursementMongoTemplate, applicationId, VridhiIntegrationConstant.BHN_UPLOAD_DOCUMENTS,
					VridhiIntegrationConstant.COLENDING);
			if (!CollectionUtils.isEmpty(oldRecord)) {
				CoLendingMongoBean oldMongoBean = oldRecord.get(oldRecord.size() - 1);
				if (null != oldMongoBean && null != oldMongoBean.getResponse()
						&& oldMongoBean.getResponse() instanceof List) {
					List<BHNResponse> documentRes = mapper.convertValue(oldMongoBean.getResponse(),
							new TypeReference<List<BHNResponse>>() {
							});
					if (!CollectionUtils.isEmpty(documentRes) && null != documentRes.get(0)
							&& "success".equals(documentRes.get(0).getStatus())) {
						return;
					}
				}
			}
			Documents documents = coLendingApiHelper.getAllDocuments(applicationId, headers);
			List<DocumentAttachment> updatedInnerList = documents.getDocumentList().stream().filter(this::isCondition)
					.flatMap(mainObj -> mainObj.getDocumentAttachments().stream()
							.peek(innerObj -> innerObj.setDocumentType(mainObj.getDocumentType())))
					.collect(Collectors.toList());
			Map<Integer, Integer> applicantKeys = new HashMap<>();
			int i = 0;
			if (createApplicationResponse.getApplicants().getAhfcRefIds() instanceof Integer) {
				applicantKeys.put((Integer) createApplicationResponse.getApplicants().getAhfcRefIds(),
						(Integer) createApplicationResponse.getApplicants().getApplicantIds());
			} else {
				List<Integer> ahfcRefIds = mapper.convertValue(
						createApplicationResponse.getApplicants().getAhfcRefIds(), new TypeReference<List<Integer>>() {
						});
				List<Integer> applicantIds = mapper.convertValue(
						createApplicationResponse.getApplicants().getApplicantIds(),
						new TypeReference<List<Integer>>() {
						});
				for (Integer applicant : ahfcRefIds) {
					applicantKeys.put(applicant, applicantIds.get(i++));
				}
			}
			int j =0;
			if (null != createApplicationResponse.getGuarantors()) {
				if (createApplicationResponse.getGuarantors().getGuarantorIds() instanceof Integer) {
					applicantKeys.put((Integer) createApplicationResponse.getGuarantors().getAhfcRefIds(),
							(Integer) createApplicationResponse.getGuarantors().getGuarantorIds());
				} else {
					List<Integer> ahfcRefIds = mapper.convertValue(
							createApplicationResponse.getGuarantors().getAhfcRefIds(),
							new TypeReference<List<Integer>>() {
							});
					List<Integer> guarantorId = mapper.convertValue(
							createApplicationResponse.getGuarantors().getGuarantorIds(),
							new TypeReference<List<Integer>>() {
							});
					for (Integer applicant : ahfcRefIds) {
						applicantKeys.put(applicant, guarantorId.get(j++));
					}
				}
			}
			List<BHNResponse> list = new ArrayList<>();
			updatedInnerList.stream().forEach(doc -> {
				DocumentUploadRequest documentUploadRequest = new DocumentUploadRequest();
				documentUploadRequest.setApplicantId(!"APPLICATION".equals(doc.getCategorization())
						? String.valueOf(applicantKeys.get(Integer.parseInt(doc.getCategorizationid())))
						: null);
				documentUploadRequest.setCaseId(createApplicationResponse.getCaseId());
				documentUploadRequest.setDocumentFor(getDocumentFor(doc.getCategorization()));
				documentUploadRequest.setDocumentLink(doc.getDocumentLink());
				documentUploadRequest.setDocumentType(doc.getDocumentType());
				try {
					BHNResponse uploadDocument = null;
					if (doc.getDocumentType().contains("Crif") || doc.getDocumentType().contains("Cibil")) {
						getBureauDoc(applicationId, doc, documentUploadRequest);
						uploadDocument = coLendingApiHelper.uploadBureauDocument(documentUploadRequest, applicationId);

					} else
						uploadDocument = coLendingApiHelper.uploadDocument(documentUploadRequest, doc);
					list.add(uploadDocument);

				} catch (Exception e) {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							"getDocuments() - Exception occured while calling BHN document, applicationId - "
									+ applicationId + ", exception - " + e + ", Request - " + documentUploadRequest);
				}
				documentUploadRequest.setDocumentLink(null);
				requestList.add(documentUploadRequest);
			});
			saveInMongo(applicationId, requestList, list, null, VridhiIntegrationConstant.BHN_UPLOAD_DOCUMENTS,
					colendingloantermsurl);
		} catch (VridhiIntegrationServiceException e) {
			BHNResponse bhNresponse = mapper.convertValue(gson.fromJson(e.getPayload().toString(), JSONObject.class),
					BHNResponse.class);
			bhNresponse.setErrors(null != bhNresponse.getErrors() ? bhNresponse.getErrors().toString() : null);
			saveInMongo(applicationId, requestList, null, bhNresponse.toString(),
					VridhiIntegrationConstant.BHN_UPLOAD_DOCUMENTS, colendingloantermsurl);
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"getDocuments() - Technical exception occured, applicationId - " + applicationId + ", exception - "
							+ e);
			throw e;
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"getDocuments() - Technical exception occured, applicationId - " + applicationId + ", exception - "
							+ e);
			throw e;
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "End getDocuments method" + applicationId);
	}

	private void getBureauDoc(String applicationId, DocumentAttachment doc,
			DocumentUploadRequest documentUploadRequest) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Start getBureauDoc method" + applicationId);
		try {
			String documentUrl = doc.getDocumentLink();
			if (doc.getDocumentType().contains("Crif"))
				extractHtml(crifHtmlPath, documentUrl, documentUploadRequest, applicationId);
			else
				extractHtml(cibilHtmlPath, documentUrl, documentUploadRequest,applicationId);
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "End getBureauDoc method" + applicationId);
		} catch (Exception ex) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Error converting S3 document to JSON, applicationId - " + applicationId + ", exception - " + ex);
			throw ex;
		}
	}

	public String getDocumentFor(String documentFor) {
		if ("APPLICATION".equals(documentFor)) {
			return "application";
		} else if ("APPLICANT".equals(documentFor)) {
			return "applicant";
		} else if ("COAPPLICANT".equals(documentFor)) {
			return "co-applicant";
		}
		return "guarantor";
	}

	private boolean isCondition(Document document) {
		List<String> listCatCode = List.of("WELCOME_LETTER", "VIDEO_SECTION_VRIDHI", "TVR_VRIDHI",
				"TECHNICAL_VERIFICATION_DOCUMENT_VRIDHI", "SUBSEQUENT_TECHNICAL_VRIDHI", "SR_DOCS",
				"SPECIAL_CONDITIONS_VRIDHI", "SPDC_VRIDHI", "SIGNED_SANCTION_LETTER_VRIDHI", "SIGNED_DOCS",
				"SELLER_DOCUMENTS_VRIDHI", "SANCTION_VRIDHI", "SANCTION_APPROVAL_MAIL_VRIDHI",
				"REVIVAL_SUPPORTING_DOCUMENTS_VRIDHI", "REFERENCE_VRIDHI", "RECORDING", "RCU_REPORT_VRIDHI",
				"PHOTO_SECTION_VRIDHI", "PDE", "PD_DOCUMENTS_VRIDHI", "PDD", "PAYMENT_RECEIPTS_VRIDHI",
				"OTHER_DOCS_VRIDHI", "OTC", "OCR_VRIDHI", "NACH_SCREEN_SHOT_VRIDHI", "NACH_SCREENSHOT",
				"MODTD_IN_FAVOUR_OF_VRIDHI", "LOAN_DOCUMENTS", "LOAN_AGREEMENT_VRIDHI", "LOAN_AGREEMENT",
				"LEGAL_REPORT_VERIFICATION_DOC_VRIDHI", "KYC_DOC_VRIDHI", "KFS", "INSURANCE_DOCUMENT_VRIDHI",
				"INCOME_DOCUMENT_VRIDHI", "GUARANTOR_DEED", "END_USE_LETTER_VRIDHI", "DISBURSEMENT_VRIDHI",
				"CERSAI_VRIDHI", "CASHFLOW_VRIDHI", "CAM_VRIDHI", "BUREAU_REPORT_VRIDHI", "BT_DOCUMENT_VRIDHI",
				"BHN_REPORTS_VRIDHI", "APPLICATION_FORM", "APP_FORM_VRIDHI", "ANY_OTHER_APPROVAL_TAKEN_ON_MAIL_VRIDHI");
		List<String> listTypeCode = List.of("BANK_STATEMENT_VRIDHI", "PAYSLIP_VRIDHI", "KACHA_RECORD_VRIDHI",
				"INTERNAL_TECHNICAL_REPORT_VRIDHI", "LEGAL_APPROVAL_MAIL_VRIDHI", "LEGAL_REPORT_VRIDHI",
				"VETTING_REPORT_VRIDHI", "AAFFIDAVIT_UNDERTAKINGS_VRIDHI", "SIGNED_LOAN_AGREEMENT", "LOAN_AGREEMENT",
				"RCU_APPROVAL_MAIL_VRIDHI", "TECHNICAL_APPROVAL_MAIL_VRIDHI", "SIGNED_SANCTION_LETTER_VRIDHI",
				"EXTERNAL_RCU_REPORT_VRIDHI", "INTERNAL_RCU_REPORT_VRIDHI", "PD_REPORT_VRIDHI");
		return listCatCode.contains(document.getDocumentCatCode())
				|| listTypeCode.contains(document.getDocumentTypeCode());
	}
	
	private void extractHtml(String path, String presignedUrl, DocumentUploadRequest documentUploadRequest ,String applicationId) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Start extractHtml method for applicationId" + applicationId);
		ObjectMapper mapper = new ObjectMapper();
		try {
			if (null != presignedUrl && !presignedUrl.isBlank()) {
				URL url = new URL(presignedUrl);
				byte[] data = IOUtils.toByteArray(url);
				JsonNode crifResponse = mapper.readValue(data, JsonNode.class);
				if (crifResponse.fields().hasNext()) {
					JsonNode htmlPathNode = crifResponse.at(path);
					if (!htmlPathNode.asText().isBlank()) {
						String htmlString = htmlPathNode.asText();
						htmlString = htmlString.replaceAll("[\\n\\t]", "");
						documentUploadRequest.setDocumentLink(htmlString);
					} else
						logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "HTML Node not found in the given path for applicationId : " + applicationId);
				}
			} else
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "bureau report url is invalid for applicationId : "+ applicationId + " and presignsed url : " + presignedUrl);

			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"End extractHtml method for applicationId" + applicationId);
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Technical exception occurred while fetching bureau document :", e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"Technical exception occurred while fetching bureau document :" + null != e.getMessage()
									? e.getMessage()
									: ""));
		}
	}
	
}