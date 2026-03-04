package com.skaleup.credit.vridhi.helper;

import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.simple.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.google.gson.Gson;
import com.skaleup.credit.vridhi.bean.Charges;
import com.skaleup.credit.vridhi.bean.DocumentAttachment;
import com.skaleup.credit.vridhi.bean.Documents;
import com.skaleup.credit.vridhi.bean.ErrorBean;
import com.skaleup.credit.vridhi.bean.QualificationMaster;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;
import com.skaleup.credit.vridhi.bean.bhn.BHNResponse;
import com.skaleup.credit.vridhi.bean.bhn.BankMaster;
import com.skaleup.credit.vridhi.bean.bhn.DocumentUploadRequest;
import com.skaleup.credit.vridhi.bean.bhn.LoginRequest;
import com.skaleup.credit.vridhi.bean.bhn.LoginResponse;
import com.skaleup.credit.vridhi.bean.bhn.PincodeMaster;
import com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant;

@Component
public class CoLendingApiHelper {

	@Autowired
	private BFLLoggerUtilExt logger;
	
	@Value("${api.documentsverification.getdocuments.GET.url}")
	private String getDocumentsUrl;
	
	@Value("${vridhi.credit.integration.colending.master.qualifications}")
	private String qualificationmasterurl;
	
	@Value("${vridhi.credit.integration.colending.document}")
	private String documentUrl;
	
	@Value("${vridhi.credit.integration.colending.master.ifsc}")
	private String ifscUrl;
	
	@Value("${vridhi.credit.integration.colending.master.pincode}")
	private String pincodeUrl;
	
	@Value("${vridhi.credit.integration.colending.authtoken}")
	private String loginUrl;
	
	@Value("${vridhi.credit.integration.colending.clientId}")
	private String clientId;
	
	@Value("${vridhi.credit.integration.colending.clientSecret}")
	private String clientSecret;
	
	@Value("${vridhi.credit.integration.colending.getcharges}")
	private String getCharges;

	private static final String CLASS_NAME = CoLendingApiHelper.class.getCanonicalName();

	@Autowired
	private ApiCallHelper apiCallHelper;
	private static ObjectMapper mapper = new ObjectMapper().configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES,
			false);

	private Gson gson = new Gson();

	public String getToken() {
		try {
			logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "Generating token");
			LoginResponse response = null;
			LoginRequest loginRequest = new LoginRequest().setClientId(clientId).setClientSecret(clientSecret);
			String requestJson = mapper.writeValueAsString(loginRequest);
			ResponseEntity<?> responseEntity = apiCallHelper.invokeRestEndpoint(HttpMethod.POST, loginUrl,
					LoginResponse.class, null, requestJson, new HttpHeaders());
			if (null != responseEntity.getBody())
				response = (LoginResponse) responseEntity.getBody();
			return response.getToken();
		} catch (JsonProcessingException e) {
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean("", "JsonProcessingException " + e.getMessage()));
		} catch (Exception e) {
			throw e;
		}
	}

	public PincodeMaster getPincode(String pincode) {
		logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "Start getPincode " + pincode);
		BHNResponse response = null;
		HttpHeaders httpHeaders = new HttpHeaders();
		httpHeaders.setBearerAuth(getToken());
		ResponseEntity<?> responseEntity = apiCallHelper.invokeRestEndpoint(HttpMethod.GET, pincodeUrl,
				BHNResponse.class, Map.of("pincode", pincode), null, httpHeaders);
		if (null != responseEntity.getBody())
			response = (BHNResponse) responseEntity.getBody();
		PincodeMaster pincodeMaster = mapper.convertValue(response.getData(), PincodeMaster.class);
		logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "End getPincode " + pincode);
		return pincodeMaster;
	}
	
	public QualificationMaster getQualificationMaster(String qualification) {
		logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "Start getQualificationMaster()" + qualification);
		BHNResponse response = null;
		HttpHeaders httpHeaders = new HttpHeaders();
		httpHeaders.setBearerAuth(getToken());
		ResponseEntity<?> responseEntity = apiCallHelper.invokeRestEndpoint(HttpMethod.GET, qualificationmasterurl,
				BHNResponse.class, null, null, httpHeaders);
		if (null != responseEntity.getBody()) {
			response = (BHNResponse) responseEntity.getBody();
			if (null != response && null != response.getData()) {
				mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
				List<QualificationMaster> qualificationMasterList = mapper.convertValue(response.getData(),
						new TypeReference<List<QualificationMaster>>() {
						});
				for (QualificationMaster qualificationMaster : qualificationMasterList) {
					if (qualification.equalsIgnoreCase(qualificationMaster.getName())) {
						logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY,
								"End getQualificationMaster()" + qualification);
						return qualificationMaster;
					}
				}

			}
		}
		logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "End getQualificationMaster()" + qualification);
		return null;
	}

	public BankMaster getBank(String ifscCode) {
		logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "Start getBank for IFSC - " + ifscCode);
		BankMaster response = null;
		HttpHeaders httpHeaders = new HttpHeaders();
		httpHeaders.setBearerAuth(getToken());
		ResponseEntity<?> responseEntity = apiCallHelper.invokeRestEndpoint(HttpMethod.GET, ifscUrl, BankMaster.class,
				Map.of("ifscCode", ifscCode), null, httpHeaders);
		if (null != responseEntity.getBody())
		response = (BankMaster) responseEntity.getBody();
		
		logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "End getBank for IFSC - " + ifscCode);
		return response;
	}
	
	public BHNResponse uploadDocument(DocumentUploadRequest documentUploadRequest,
			DocumentAttachment documentAttachment) throws IOException {
		logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "Start Uploading Document");
		BHNResponse reposne = null;
		try (InputStream input = getFileInputStream(documentUploadRequest.getDocumentLink())) {
			MultipartFile multipartFile = new MockMultipartFile("file", documentAttachment.getDocumentName(),
					documentAttachment.getDocumentFormat(), input);
			MultiValueMap<String, Object> docMultipartRequest = new LinkedMultiValueMap<>();
			docMultipartRequest.add("application_uuid", documentUploadRequest.getCaseId());
			docMultipartRequest.add("applicant_id", documentUploadRequest.getApplicantId());
			docMultipartRequest.add("document_type", documentUploadRequest.getDocumentType());
			docMultipartRequest.add("documentFor", documentUploadRequest.getDocumentFor());
			docMultipartRequest.add("document", multipartFile.getResource());
			HttpHeaders headers = new HttpHeaders();
			headers.setBearerAuth(getToken());
			headers.set(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON.toString());
			headers.set(HttpHeaders.CONTENT_TYPE, MediaType.MULTIPART_FORM_DATA_VALUE);
			HttpEntity<MultiValueMap<String, Object>> docUploadHttpEntity = new HttpEntity<>(docMultipartRequest,
					headers);
			ResponseEntity<?> responseEntity = apiCallHelper.excuteDocumentPushRestCall(documentUrl, JSONObject.class,
					null, docUploadHttpEntity);
			if (null != responseEntity && null != responseEntity.getBody()) {
				reposne = gson.fromJson(responseEntity.getBody().toString(), BHNResponse.class);
			}
		}catch (Exception e) {
			logger.error(CLASS_NAME, BFLLoggerComponent.UTILITY, "Uploading Document" + e);
		}
		logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "End Uploading Document");
		return reposne;
	}
	
	private InputStream getFileInputStream(String link){	
		try {
			URL url = new URL(link);
			URLConnection urlConnection = url.openConnection();
			InputStream templateInputStream = urlConnection.getInputStream();
			return templateInputStream;
		} catch (MalformedURLException e) {
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, 
					new ErrorBean("", "MalformedURLException " + e.getMessage()));
		} catch (IOException e) {
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, 
					new ErrorBean("", "IOException " + e.getMessage()));
		}
	}
	
	@SuppressWarnings("unchecked")
	public Documents getAllDocuments(String applicationId, HttpHeaders headers) {
		logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Starting getDocuments() API -> " + this.getDocumentsUrl);
		Documents documents = null;
		String responseString = null;
		String responsePayload = null;
		org.json.JSONObject responseJson = null;
		try {
			Map<String, String> params = new HashMap<>();
			params.put("docSourceType", VridhiIntegrationConstant.ONE.toString());
			params.put("docSourceKey", applicationId);
			logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE,
					"getDocuments(): Calling get documents API -> " + this.getDocumentsUrl);
			ResponseEntity<?> responseEntity = apiCallHelper.invokeRestEndpoint(HttpMethod.GET, getDocumentsUrl,
					JSONObject.class, params, null, headers);
			logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE,
					"getDocuments :get documents api response -> " + responseEntity);
			ObjectMapper mapper = new ObjectMapper();
			mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
			if (null != responseEntity && null != responseEntity.getBody()) {
				responseString = responseEntity.getBody().toString();
				responseJson = new org.json.JSONObject(responseString);
				responsePayload = responseJson.get("payload").toString();
				documents = mapper.readValue(responsePayload, Documents.class);
			}
		} catch (Exception e) {
			logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE, "getDocuments() : Exception occurred " + e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean("OMVS_500", "getDocuments : Exception occurred "));
		}
		logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE,
				"Ending getDocuments() method with response -> " + documents);
		return documents;		
	}
	
	
	public BHNResponse uploadBureauDocument(DocumentUploadRequest documentUploadRequest, String applicationId){
		logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "Start uploadBureauDocument for applicationId : " + applicationId);
		BHNResponse response = null;
		try{
			MultipartFile multipartFile = convertHtmlToMultipartFile(documentUploadRequest.getDocumentLink(),documentUploadRequest.getDocumentType());
			MultiValueMap<String, Object> docMultipartRequest = new LinkedMultiValueMap<>();
			docMultipartRequest.add("application_uuid", documentUploadRequest.getCaseId());
			docMultipartRequest.add("applicant_id", documentUploadRequest.getApplicantId());
			docMultipartRequest.add("document_type", documentUploadRequest.getDocumentType());
			docMultipartRequest.add("documentFor", documentUploadRequest.getDocumentFor());
			docMultipartRequest.add("document",multipartFile.getResource());
			HttpHeaders headers = new HttpHeaders();
			headers.setBearerAuth(getToken());
			headers.set(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON.toString());
			headers.set(HttpHeaders.CONTENT_TYPE, MediaType.MULTIPART_FORM_DATA_VALUE);
			HttpEntity<MultiValueMap<String, Object>> docUploadHttpEntity = new HttpEntity<>(docMultipartRequest,
					headers);
			ResponseEntity<?> responseEntity = apiCallHelper.excuteDocumentPushRestCall(documentUrl, JSONObject.class,
					null, docUploadHttpEntity);
			if (null != responseEntity && null != responseEntity.getBody()) {
				response = gson.fromJson(responseEntity.getBody().toString(), BHNResponse.class);
			}
		}catch (Exception e) {
			logger.error(CLASS_NAME, BFLLoggerComponent.UTILITY, "Error while uploading bureau document of type " + documentUploadRequest.getDocumentType()+ e);
		}
		logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "End uploadBureauDocument for applicationId : " + applicationId);
		return response;
	}
	
	public static MultipartFile convertHtmlToMultipartFile(String htmlString, String fileName) {
		return new MockMultipartFile(fileName, fileName + ".html", "text/html",
				htmlString.getBytes(StandardCharsets.UTF_8));
	}
	
	public List<Charges> getcharges(String applicationId, String caseId) {
		logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "Start getcharges for applicationId : " + applicationId);
		List<Charges> chargesList = null;
		try {
			BHNResponse response = null;
			HttpHeaders httpHeaders = new HttpHeaders();
			httpHeaders.setBearerAuth(getToken());
			ResponseEntity<?> responseEntity = apiCallHelper.invokeRestEndpoint(HttpMethod.GET, getCharges,
					BHNResponse.class, Map.of("caseId", caseId), null, httpHeaders);
			if (null != responseEntity.getBody()) {
				response = (BHNResponse) responseEntity.getBody();
				if (null != response && null != response.getData()) {
					mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
					chargesList = mapper.convertValue(response.getData(), new TypeReference<List<Charges>>() {
					});
				}
			}
		} catch (Exception e) {
			logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY,
					"End uploadBureauDocument for applicationId : " + applicationId);
		}
		logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "End getcharges for applicationId : " + applicationId);
		return chargesList;
	}
}
