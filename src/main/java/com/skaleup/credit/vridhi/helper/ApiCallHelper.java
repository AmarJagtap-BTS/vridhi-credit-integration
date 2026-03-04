package com.skaleup.credit.vridhi.helper;

import com.bajaj.bfsd.security.beans.CustomDefaultHeaders;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtil;
import com.google.gson.Gson;
import com.skaleup.credit.vridhi.bean.ErrorBean;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;

import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.MultiValueMap;
import org.springframework.util.StringUtils;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Component
public class ApiCallHelper {

    @Autowired
    private BFLLoggerUtil logger;

    @Autowired
    private Environment env;

    @Autowired
    private RestTemplate restTemplate;

    private ObjectMapper mapper = new ObjectMapper();

    //Need to change
    @Value("#{'${vridhicreditintegration.validHeaderKeys}'.split(',')}")
    private List<String> validHeaderKeys;

    private static final String CLASS_NAME = ApiCallHelper.class.getCanonicalName();

    public ResponseEntity<?> invokeRestEndpoint(HttpMethod httpMethod, String url, Class<?> responseType,
                                                Map<String, String> params, String requestJson, HttpHeaders headers) {
        logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "Start invokeRestEndpoint");
        removeUnwantedHeaders(headers);
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Object> entity = null;
        ResponseEntity<?> responseEntity = null;
        try {
            entity = new HttpEntity<>(requestJson, headers);
            logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "RequestEndpoint : " + url);
            logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "Request JSON : " + requestJson);
            logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "Params : " + params);
            logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "Request Type : " + httpMethod);
            logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "Headers : " + headers);
            if (params != null) {
                responseEntity = restTemplate.exchange(url, httpMethod, entity, responseType, params);
            } else {
                responseEntity = restTemplate.exchange(url, httpMethod, entity, responseType);
            }
            logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "Response from endpoint : " + responseEntity);
            if (responseEntity != null && responseEntity.getBody() != null)
                logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY,
                        "Body == " + mapper.writeValueAsString(responseEntity.getBody()));
            logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "End excuteRestCall");
            return new ResponseEntity<>(responseEntity.getBody(), responseEntity.getHeaders(),
                    responseEntity.getStatusCode());
        } catch (HttpClientErrorException e) {
            logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, " Call failed for url: " + url + ", Error : "
                    + e.getMessage() + ", Body == " + e.getResponseBodyAsString());
            logger.error(CLASS_NAME, BFLLoggerComponent.UTILITY,
                    " HttpClientErrorException during " + url + " call for request: " + requestJson + e);
            if (e.getRawStatusCode() == 409) {
                return new ResponseEntity<>(e.getResponseBodyAsString(), e.getResponseHeaders(), e.getStatusCode());
            }
            if (e.getRawStatusCode() == 404) {
                throw new VridhiIntegrationServiceException(e.getStatusCode(), null, e.getResponseBodyAsString(), e);
            }
            if (e.getRawStatusCode() == 406) {
                throw new VridhiIntegrationServiceException(e.getStatusCode(), null, e.getResponseBodyAsString(), e);
            }
            if (e.getRawStatusCode() == 401 && null != e.getMessage() && !e.getMessage().isEmpty()
                    && e.getMessage().contains("AUTH-714") && e.getMessage().contains("Not Able to validate OTP")) {
                return new ResponseEntity<>("{\"status\":\"FAILURE\"}", e.getResponseHeaders(), HttpStatus.OK);
            }
            if (e.getRawStatusCode() == 422) {
                throw new VridhiIntegrationServiceException(e.getStatusCode(), null, e.getResponseBodyAsString(), e);
            }
            if (e.getRawStatusCode() == 400) {
                throw new VridhiIntegrationServiceException(e.getStatusCode(), null, e.getResponseBodyAsString(), e);
            }
            throw new VridhiIntegrationServiceException(e.getStatusCode(), new ErrorBean("CB_500", env.getProperty("CB_500")), null,
                    e);
        } catch (HttpStatusCodeException e) {
            logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, " Call failed " + url + ", Error : " + e.getMessage());
            logger.error(CLASS_NAME, BFLLoggerComponent.UTILITY,
                    "HttpStatusCodeException during " + url + " call for request: " + requestJson, e);
            if (e.getRawStatusCode() == 500) {
                throw new VridhiIntegrationServiceException(e.getStatusCode(), null, e.getResponseBodyAsString(), e);
            }
            throw new VridhiIntegrationServiceException(e.getStatusCode(), new ErrorBean("CB_501", env.getProperty("CB_501")), null,
                    e);
        } catch (RestClientException e) {
            logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, " Call failed " + url + ", Error : " + e.getMessage());
            logger.error(CLASS_NAME, BFLLoggerComponent.UTILITY,
                    " RestClientException during " + url + " call for request: " + requestJson, e);
            throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
                    new ErrorBean("CB_502", env.getProperty("CB_502")), null, e);
        } catch (Exception e) {
            logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, " Call failed " + url + ", Error : " + e.getMessage());
            logger.error(CLASS_NAME, BFLLoggerComponent.UTILITY,
                    " Exception during " + url + " call for request: " + requestJson, e);
            throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
                    new ErrorBean("CB_503", env.getProperty("CB_503")), null, e);
        }
    }

    public ResponseEntity<byte[]> convertedPdfIntoByteArray(String url) {
        ResponseEntity<byte[]> response = restTemplate.exchange(url, HttpMethod.GET, null, byte[].class);
        return response;
    }
    
    
	public static HttpHeaders updateHttpHeaders(HttpHeaders headers, CustomDefaultHeaders customDefaultHeaders) {
		if (headers != null) {
			headers.set("Content-Type", "application/json");
			if (null != customDefaultHeaders) {
				if (Objects.nonNull(customDefaultHeaders.getAuthtoken())) {
					headers.set(CustomDefaultHeaders.AUTH_TOKEN, customDefaultHeaders.getAuthtoken());
					headers.set(CustomDefaultHeaders.GUARD_TOKEN, customDefaultHeaders.getGuardtoken());
					headers.set(CustomDefaultHeaders.CMPTCORR_ID, customDefaultHeaders.getCmptcorrid());
					if (!StringUtils.isEmpty(customDefaultHeaders.getPlatform()))
						headers.set(CustomDefaultHeaders.PLATFORM, customDefaultHeaders.getPlatform());
				} else {
					headers.set(CustomDefaultHeaders.AUTH_TOKEN, MDC.get("authtoken"));
					headers.set(CustomDefaultHeaders.GUARD_TOKEN, MDC.get("guardtoken"));
					headers.set(CustomDefaultHeaders.CMPTCORR_ID, MDC.get("correlationId"));
					if (!StringUtils.isEmpty(MDC.get("platform")))
						headers.set(CustomDefaultHeaders.PLATFORM, MDC.get("platform"));
				}
			}
		}
		return headers;

	}

    public ResponseEntity<?> excuteDocumentPushRestCall(String url, Class<?> responseType, Map<String, String> params,
                                                        HttpEntity<MultiValueMap<String, Object>> entity) {

        logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "Start excuteDocumentPushRestCall");
        ResponseEntity<?> responseEntity = null;
        try {
            logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "URL  : " + url);
            logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "Entity  : " + entity);
            logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "Params  : " + params);
            if (params != null) {
                responseEntity = restTemplate.exchange(url, HttpMethod.POST, entity, responseType, params);
            } else {
                responseEntity = restTemplate.postForEntity(url, entity, String.class);
            }
            catchExceptions(responseEntity.getBody());
            logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "Response  : " + responseEntity);
            logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "End excuteDocumentPushRestCall");
            return responseEntity;
        } catch (HttpClientErrorException e) {
            logger.error(CLASS_NAME, BFLLoggerComponent.UTILITY,
                    "httpClientErrorException during " + url + " call. " + e);
            throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
                    new ErrorBean("OMCATGS-12", "HttpClientErrorException thrown at excuteDocumentPushRestCall"));
        } catch (RestClientException e) {
            logger.error(CLASS_NAME, BFLLoggerComponent.UTILITY,
                    "RestClientException during " + url + " call ", e);
            throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
                    new ErrorBean("OMCATGS-13", "RestClientException thrown at excuteDocumentPushRestCall"));
        } catch (Exception e) {
            logger.error(CLASS_NAME, BFLLoggerComponent.UTILITY, " : Exception during " + url + " call ", e);
            throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "Document upload Exception Exception");
        }
    }

    public void catchExceptions(Object body) {
        try {
            Gson gson = new Gson();
            ErrorBean errorBean = gson.fromJson(body.toString(), ErrorBean.class);
            if (!Objects.isNull(errorBean) && !Objects.isNull(errorBean.getErrorCode())) {
                logger.error(CLASS_NAME, BFLLoggerComponent.UTILITY,
                        "exception occured while calling external API" + body);
                throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
                        new ErrorBean(errorBean.getErrorCode(), errorBean.getErrorMessage()), body);
            }
        } catch (Exception e) {
            logger.error(CLASS_NAME, BFLLoggerComponent.UTILITY, "parsing Exception", e);
            throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "parsing Exception");
        }

    }


    private void removeUnwantedHeaders(HttpHeaders headers) {
        if (null != headers && !CollectionUtils.isEmpty(headers.keySet())) {
            Iterator<String> itr = headers.keySet().iterator();
            itr.forEachRemaining(key -> {
                if (!validHeaderKeys.stream().anyMatch(key::equalsIgnoreCase)) {
                    itr.remove();
                }
            });
        }
    }
}
