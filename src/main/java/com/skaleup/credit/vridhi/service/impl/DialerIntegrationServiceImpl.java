package com.skaleup.credit.vridhi.service.impl;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.mashape.unirest.http.HttpResponse;
import com.mashape.unirest.http.Unirest;
import com.skaleup.credit.vridhi.bean.DialerRequest;
import com.skaleup.credit.vridhi.bean.ErrorBean;
import com.skaleup.credit.vridhi.bean.ExternalApiMongodata;
import com.skaleup.credit.vridhi.bean.PartnerLoginRequest;
import com.skaleup.credit.vridhi.bean.ResponseBean;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;
import com.skaleup.credit.vridhi.bean.dialer.CallbackDetails;
import com.skaleup.credit.vridhi.bean.dialer.InitiateCallRequest;
import com.skaleup.credit.vridhi.bean.dialer.InitiateCallResponse;
import com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant;
import com.skaleup.credit.vridhi.helper.ApiCallHelper;
import com.skaleup.credit.vridhi.helper.DialerInegrationUtilty;
import com.skaleup.credit.vridhi.repository.MongoDBRepository;
import com.skaleup.credit.vridhi.service.DialerIntegrationService;

@Service
public class DialerIntegrationServiceImpl implements DialerIntegrationService {

	@Autowired
	private BFLLoggerUtilExt logger;

	private static final String CLASS_NAME = DialerIntegrationServiceImpl.class.getSimpleName();

	@Autowired
	private DialerInegrationUtilty dialerInegrationUtilty;

	@Value("${dialer.initiate.call.url}")
	private String initiateCallUrl;

	@Value("${api.authentication.partnerlogin.POST.url}")
	private String partnerLoginUrl;

	@Autowired
	private MongoDBRepository mongoDBRepository;

	@Autowired
	private ApiCallHelper apiCallHelper;

	@Autowired
	@Qualifier("dialerMongoTemplate")
	private MongoOperations dialerMongoTemplate;

	@Value("${aws.db.document.vridhidialer.collection.name}")
	private String vridhiDialerCollectionName;

	@Value("${dialer.providers}")
	private List<String> providersList;

	@Override
	public InitiateCallResponse initiateCall(DialerRequest dialerRequest) {
		logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Start initiateCall for DialerRequest : " + dialerRequest);
		InitiateCallRequest initiateCallRequest = new InitiateCallRequest();
		InitiateCallResponse initiateCallResponse = null;
		try {
			initiateCallRequest.setAgentNumber(dialerRequest.getAgentNumber())
					.setDestinationNumber(dialerRequest.getDestinationNumber())
					.setCustomIdentifier(dialerRequest.getReferneceId()).setGetCallId(1);
			ObjectMapper mapper = new ObjectMapper();
			mapper.setSerializationInclusion(Include.NON_NULL);
			String request = mapper.writeValueAsString(initiateCallRequest);
			Map<String, String> headers = new HashMap<>();
			headers.put("Content-Type", "application/json");
			headers.put("Authorization", dialerInegrationUtilty.generateToken());
			HttpResponse<String> response = null;
			response = Unirest.post(initiateCallUrl).headers(headers).body(request).asString();
			initiateCallResponse = mapper.readValue(response.getBody(), InitiateCallResponse.class);
			saveInMongo(dialerRequest.getReferneceId(), initiateCallResponse.getCallId(), initiateCallRequest,
					initiateCallResponse, VridhiIntegrationConstant.DIALER_INITIATE_CALL);
			return initiateCallResponse;
		} catch (VridhiIntegrationServiceException e) {
			logger.error(CLASS_NAME, BFLLoggerComponent.UTILITY,
					"VridhiIntegrationServiceException while Initiating Call, Exception : " + e.getMessage());
			throw e;
		} catch (Exception e) {
			logger.error(CLASS_NAME, BFLLoggerComponent.UTILITY,
					"Exception while Initiating Call, Exception : " + e.getMessage());
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"Exception while Initiating Call , Exception:" + e.getMessage()));
		}
	}

	@Override
	public void callBack(String providerCode, CallbackDetails callbackDetails, HttpHeaders headers) {
		logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Start callBack, CallbackDetails : " + callbackDetails);

		if (null == headers.get("Authorization") || headers.get("Authorization").isEmpty())
			throw new VridhiIntegrationServiceException(HttpStatus.UNAUTHORIZED,
					new ErrorBean(HttpStatus.UNAUTHORIZED.toString(), "Authorisation not found in header"));

		if (!headers.get("Authorization").get(0).startsWith("Basic"))
			throw new VridhiIntegrationServiceException(HttpStatus.UNAUTHORIZED,
					new ErrorBean(HttpStatus.UNAUTHORIZED.toString(), "Invalid Authorisation in header"));

		final String authorization = headers.get("Authorization").get(0);

		String credentials;
		String[] values = null;
		try {
			String base64Credentials = authorization.substring("Basic".length()).trim();
			byte[] credDecoded = Base64.getDecoder().decode(base64Credentials);
			credentials = new String(credDecoded, StandardCharsets.UTF_8);
			values = credentials.split(":", 2);

		} catch (Exception e) {
			logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE,
					"Exception while decoding credential: " + e.getMessage());
			throw new VridhiIntegrationServiceException(HttpStatus.UNAUTHORIZED,
					new ErrorBean(HttpStatus.UNAUTHORIZED.toString(), "Invalid Authorisation in header"));
		}

		if (null == values || values.length < 2)
			throw new VridhiIntegrationServiceException(HttpStatus.UNAUTHORIZED,
					new ErrorBean(HttpStatus.UNAUTHORIZED.toString(), "Invalid Authorisation in header"));
		authenticate(values[0], values[1]);

		if (!providersList.contains(providerCode))
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
					new ErrorBean(HttpStatus.BAD_REQUEST.toString(), "Invalid Provider Code : " + providerCode));

		saveInMongo(callbackDetails.getCustomIdentifier(), callbackDetails.getCallId(), callbackDetails, null,
				VridhiIntegrationConstant.DIALER_CALL_STATUS_ANSWERED.equals(callbackDetails.getCallStatus()) ? VridhiIntegrationConstant.DIALER_CALLBACK_RECEIVED : VridhiIntegrationConstant.DIALER_CALLBACK_MISSED);

	}

	private void authenticate(String username, String password) {
		try {
			ObjectMapper mapper = new ObjectMapper();
			mapper.setSerializationInclusion(Include.NON_NULL);
			HttpHeaders headers = new HttpHeaders();
			headers.set("Content-Type", "application/json");
			String request = mapper
					.writeValueAsString(new PartnerLoginRequest().setPartnerKey(username).setSecretKey(password));
			ResponseBean response = mapper.convertValue(apiCallHelper
					.invokeRestEndpoint(HttpMethod.POST, partnerLoginUrl, ResponseBean.class, null, request, headers)
					.getBody(), ResponseBean.class);
			if ("FAILURE".equals(response.getStatus()))
				throw new VridhiIntegrationServiceException(HttpStatus.UNAUTHORIZED,
						new ErrorBean(HttpStatus.UNAUTHORIZED.toString(), "Invalid Credentials"));
		} catch (Exception e) {
			logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE,
					"Exception while saving authenticating : " + e.getMessage());
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(
					HttpStatus.INTERNAL_SERVER_ERROR.toString(), "Exception while authenticating : " + e.getMessage()));
		}
	}

	private void saveInMongo(String applicationId, String callId, Object request, Object response, String apiName) {
		logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Start saveInMongo");
		try {
			ExternalApiMongodata externalApiMongodata = new ExternalApiMongodata();
			Date date = new Date();
			externalApiMongodata.setApplicationId(applicationId);
			externalApiMongodata.setProviderName(VridhiIntegrationConstant.DIALER_PROVIDER_TATA);
			externalApiMongodata.setProviderRefId(callId);
			externalApiMongodata.setDateTime(date);
			externalApiMongodata.setApiName(apiName);
			externalApiMongodata.setApiUrl(initiateCallUrl);
			externalApiMongodata.setRequest(request);
			externalApiMongodata.setResponse(response);
			logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE,
					"Inserting data in mongo for API - " + apiName + ", applicationId - " + applicationId);
			mongoDBRepository.insertMongoDB(dialerMongoTemplate, externalApiMongodata, vridhiDialerCollectionName);
			logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Data saved successfully");
		} catch (Exception e) {
			logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE,
					"Exception while saving data in mongo : " + e.getMessage());
		}

	}

}
