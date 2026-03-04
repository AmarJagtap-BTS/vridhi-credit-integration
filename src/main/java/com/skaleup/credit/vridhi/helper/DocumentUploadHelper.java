package com.skaleup.credit.vridhi.helper;

import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.google.gson.Gson;
import com.skaleup.credit.vridhi.bean.*;
import com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant;
import com.skaleup.credit.vridhi.model.InsuranceDetails;
import main.java.com.finservmarkets.b2b.platform.multipartfile.BASE64DecodedMultipartFile;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

import static com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant.*;

@Component
public class DocumentUploadHelper {

    private static final String CLASS_NAME = DocumentUploadHelper.class.getCanonicalName();

    @Autowired
    private BFLLoggerUtilExt logger;

    @Autowired
    private ApiCallHelper apiCallHelper;

    @Value("${aws.db.document.trustStore}")
    private String trustStore;

    @Value("${aws.db.document.trustStorePassword}")
    private String trustStorePassword;

    @Value("${api.docs.upload.service.url}")
    private String dmsDocumentUploadURL;

    public DMSUploadBean prepareDocumentUploadRequest(InsuranceDetails insuranceDetails, BASE64DecodedMultipartFile base64DecodedMultipartFile) {

        logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "prepareDocumentUploadRequest - started");

        DMSUploadBean dmsUploadBean = new DMSUploadBean();
        dmsUploadBean.setFile(base64DecodedMultipartFile);
        dmsUploadBean.setUuid(String.valueOf(UUID.randomUUID()));
        dmsUploadBean.setDocCatCD("INSURANCE_DOCUMENT_VRIDHI");
        dmsUploadBean.setDomain("CREDIT");
        dmsUploadBean.setSubDomain("INSURANCE");
        dmsUploadBean.setSubDomainId(insuranceDetails.getInsurancedetkey().toString());
        dmsUploadBean.setCategorization("APPLICATION");
        dmsUploadBean.setCategorizationId(String.valueOf(insuranceDetails.getApplicationkey()));
        dmsUploadBean.setFetchUserAttributeDetails(Boolean.FALSE);
        String docType = getDocumentType(insuranceDetails.getInsurancetype());
        dmsUploadBean.setDocType(docType);
        dmsUploadBean.setAssetType(docType);

        logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "prepareDocumentUploadRequest - ended with response: " + dmsUploadBean);
        return dmsUploadBean;
    }

    private String getDocumentType(String insuranceType) {

        String docType = null;
        switch (insuranceType.toUpperCase()) {
            case LIFE:
                docType = VridhiIntegrationConstant.LIFE_INSURANCE;
                break;
            case ASSET:
                docType = VridhiIntegrationConstant.ASSET_INSURANCE;
                break;
            case EMI_COVER:
                docType = VridhiIntegrationConstant.EMI_PROTECT;
                break;
            default:
                logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Insurance type not match with existing " + insuranceType);
        }
        if (null == docType) {
            logger.error(CLASS_NAME, BFLLoggerComponent.PROCESSOR, "Invalid insurance type.");
            throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
                    new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(), "Invalid insurance type."));
        }
        return docType;
    }

    public DocUploadResObj saveCoiDocumentUploadFileToS3(DMSUploadBean documentUploadRequestBean, HttpHeaders httpHeaders) {
        logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "Inside prepareDocumentUploadRequest with file - " + documentUploadRequestBean.getCategorizationId());
        ResponseEntity<?> responseEntity = null;
        String responseString = null;
        JSONObject responseJson = null;
        DocUploadResObj uploadDocumentBean = null;
        Gson gson = new Gson();
        try {
            final MultiValueMap<String, Object> docMultipartRequest = new LinkedMultiValueMap<>();

            final HttpHeaders theJsonHeader = new HttpHeaders();
            theJsonHeader.setContentType(MediaType.APPLICATION_JSON);
            docMultipartRequest.add("docCatCD", new org.springframework.http.HttpEntity<>(documentUploadRequestBean.getDocCatCD(), theJsonHeader));
            docMultipartRequest.add("docType", new org.springframework.http.HttpEntity<>(documentUploadRequestBean.getDocType(), theJsonHeader));
            docMultipartRequest.add("assetType", new org.springframework.http.HttpEntity<>(documentUploadRequestBean.getAssetType(), theJsonHeader));
            docMultipartRequest.add("uuid", new org.springframework.http.HttpEntity<>(documentUploadRequestBean.getUuid(), theJsonHeader));
            docMultipartRequest.add("applicationId", new org.springframework.http.HttpEntity<>(String.valueOf(documentUploadRequestBean.getCategorizationId()), theJsonHeader));
            docMultipartRequest.add("domain", new org.springframework.http.HttpEntity<>(documentUploadRequestBean.getDomain(), theJsonHeader));
            docMultipartRequest.add("subdomain", new org.springframework.http.HttpEntity<>(documentUploadRequestBean.getSubDomain(), theJsonHeader));
            docMultipartRequest.add("subdomainid", new org.springframework.http.HttpEntity<>(documentUploadRequestBean.getSubDomainId(), theJsonHeader));
            docMultipartRequest.add("categorization", new org.springframework.http.HttpEntity<>(documentUploadRequestBean.getCategorization(), theJsonHeader));
            docMultipartRequest.add("categorizationid", new org.springframework.http.HttpEntity<>(documentUploadRequestBean.getCategorizationId(), theJsonHeader));
            docMultipartRequest.add("fetchUserAttributeDetails", new org.springframework.http.HttpEntity<>(documentUploadRequestBean.getFetchUserAttributeDetails(), theJsonHeader));

            final HttpHeaders uploadingFileHeader = new HttpHeaders();

            if (null != documentUploadRequestBean.getFile()) {
                MultipartFile file = documentUploadRequestBean.getFile();
                if (StringUtils.hasText(file.getContentType())) {
                    uploadingFileHeader.add(HttpHeaders.CONTENT_TYPE, file.getContentType());
                }
                String fileNames = documentUploadRequestBean.getDocType()
                        + file.getOriginalFilename()
                        .substring(file.getOriginalFilename().lastIndexOf("."));
                uploadingFileHeader.add(HttpHeaders.CONTENT_DISPOSITION,
                        String.format("form-data; name=\"file\"; filename=\"%s\"", fileNames));

                docMultipartRequest.add("file",
                        new org.springframework.http.HttpEntity<>(file.getBytes(), uploadingFileHeader));
            }

            final HttpHeaders headers = new HttpHeaders();
            headers.put(AUTHTOKEN, httpHeaders.get(AUTHTOKEN));
            headers.set(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON.toString());
            headers.set(HttpHeaders.CONTENT_TYPE, MediaType.MULTIPART_FORM_DATA_VALUE);

            final org.springframework.http.HttpEntity<MultiValueMap<String, Object>> docUploadHttpEntity = new HttpEntity<>(docMultipartRequest,
                    headers);
            logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "uploading file to DMS");
            responseEntity = apiCallHelper.excuteDocumentPushRestCall(dmsDocumentUploadURL,
                    DMSResponseBean.class, null, docUploadHttpEntity);
            if (null != responseEntity && null != responseEntity.getBody()) {
                responseString = responseEntity.getBody().toString();
                responseJson = new JSONObject(responseString);
                responseString = responseJson.get("payload").toString();
                uploadDocumentBean = gson.fromJson(responseString, DocUploadResObj.class);
            }
        } catch (Exception e) {
            logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE, "Exception while parsing response ", e);
            throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, "Exception occurs while saving file to S3");
        }
        return uploadDocumentBean;
    }
}