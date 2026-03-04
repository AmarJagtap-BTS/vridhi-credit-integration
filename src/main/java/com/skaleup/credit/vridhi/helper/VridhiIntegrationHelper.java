/*
 * package com.skaleup.credit.vridhi.helper;
 * 
 * import static
 * com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant.CB_500; import
 * static com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant.CB_501;
 * import static
 * com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant.CB_502; import
 * static com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant.CB_503;
 * 
 * import java.util.HashMap; import java.util.Iterator; import java.util.List;
 * import java.util.Map; import java.util.Objects; import java.util.Set; import
 * java.util.StringTokenizer;
 * 
 * import org.json.simple.JSONObject; import org.json.simple.parser.JSONParser;
 * import org.json.simple.parser.ParseException;
 * 
 * import org.slf4j.MDC; import
 * org.springframework.beans.factory.annotation.Autowired; import
 * org.springframework.beans.factory.annotation.Value; import
 * org.springframework.core.env.Environment; import
 * org.springframework.http.HttpEntity; import
 * org.springframework.http.HttpHeaders; import
 * org.springframework.http.HttpMethod; import
 * org.springframework.http.HttpStatus; import
 * org.springframework.http.ResponseEntity; import
 * org.springframework.stereotype.Component; import
 * org.springframework.util.CollectionUtils; import
 * org.springframework.util.StringUtils; import
 * org.springframework.web.client.HttpClientErrorException; import
 * org.springframework.web.client.HttpStatusCodeException; import
 * org.springframework.web.client.RestClientException; import
 * org.springframework.web.client.RestTemplate;
 * 
 * import com.bajaj.bfsd.security.beans.CustomDefaultHeaders; import
 * com.fasterxml.jackson.databind.ObjectMapper; import
 * com.finservmarkets.b2b.platform.loging.BFLLoggerComponent; import
 * com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt; import
 * com.google.gson.Gson; import com.google.gson.GsonBuilder; import
 * com.skaleup.credit.vridhi.bean.ErrorBean; import
 * com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;
 * 
 * @Component public class VridhiIntegrationHelper {
 * 
 * @Autowired private RestTemplate restTemplate;
 * 
 * @Autowired private BFLLoggerUtilExt logger;
 * 
 * @Autowired private CustomDefaultHeaders customHeaders;
 * 
 * @Autowired private Environment env;
 * 
 * @Value("#{'${vridhicreditintegration.validHeaderKeys}'.split(',')}") private
 * List<String> validHeaderKeys; private ObjectMapper mapper = new
 * ObjectMapper();
 * 
 * private static final String CLASS_NAME =
 * VridhiIntegrationHelper.class.getCanonicalName();
 * 
 * public ResponseEntity<?> invokeRestEndpoint(HttpMethod httpMethod, String
 * url, Class<?> responseType, Map<String, String> params, String requestJson,
 * HttpHeaders headers) { logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY,
 * "Start invokeRestEndpoint"); removeUnwantedHeaders(headers);
 * updateHttpHeaders(headers, customHeaders); HttpEntity<Object> entity = null;
 * ResponseEntity<?> responseEntity = null; try { entity = new
 * HttpEntity<>(requestJson, headers); logger.debug(CLASS_NAME,
 * BFLLoggerComponent.UTILITY, "RequestEndpoint : " + url);
 * logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "Request JSON : " +
 * requestJson); logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY,
 * "Params : " + params); logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY,
 * "Request Type : " + httpMethod); logger.debug(CLASS_NAME,
 * BFLLoggerComponent.UTILITY, "Headers : " + headers); if (params != null) {
 * responseEntity = restTemplate.exchange(url, httpMethod, entity, responseType,
 * params); } else { responseEntity = restTemplate.exchange(url, httpMethod,
 * entity, responseType); } logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY,
 * "Response from endpoint : " + responseEntity); if (responseEntity != null &&
 * responseEntity.getBody() != null) logger.debug(CLASS_NAME,
 * BFLLoggerComponent.UTILITY, "Body == " +
 * mapper.writeValueAsString(responseEntity.getBody()));
 * logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "End excuteRestCall");
 * return new ResponseEntity<>(responseEntity.getBody(),
 * responseEntity.getHeaders(), responseEntity.getStatusCode()); } catch
 * (HttpClientErrorException e) { logger.debug(CLASS_NAME,
 * BFLLoggerComponent.UTILITY, " Call failed for url: " + url + ", Error : " +
 * e.getMessage() + ", Body == " + e.getResponseBodyAsString());
 * logger.error(CLASS_NAME, BFLLoggerComponent.UTILITY,
 * " HttpClientErrorException during " + url + " call for request: " +
 * requestJson + e); if (e.getRawStatusCode() == 409) { return new
 * ResponseEntity<>(e.getResponseBodyAsString(), e.getResponseHeaders(),
 * e.getStatusCode()); } if (e.getRawStatusCode() == 404) { throw new
 * VridhiIntegrationServiceException(e.getStatusCode(), null,
 * e.getResponseBodyAsString(), e); } if (e.getRawStatusCode() == 406) { throw
 * new VridhiIntegrationServiceException(e.getStatusCode(), null,
 * e.getResponseBodyAsString(), e); } if (e.getRawStatusCode() == 401 && null !=
 * e.getMessage() && !e.getMessage().isEmpty() &&
 * e.getMessage().contains("AUTH-714") &&
 * e.getMessage().contains("Not Able to validate OTP")) { return new
 * ResponseEntity<>("{\"status\":\"FAILURE\"}", e.getResponseHeaders(),
 * HttpStatus.OK); } if (e.getRawStatusCode() == 422) { throw new
 * VridhiIntegrationServiceException(e.getStatusCode(), null,
 * e.getResponseBodyAsString(), e); }
 * 
 * throw new VridhiIntegrationServiceException(e.getStatusCode(), new
 * ErrorBean(CB_500, env.getProperty(CB_500)),e); } catch
 * (HttpStatusCodeException e) { logger.debug(CLASS_NAME,
 * BFLLoggerComponent.UTILITY, " Call failed " + url + ", Error : " +
 * e.getMessage()); logger.error(CLASS_NAME, BFLLoggerComponent.UTILITY,
 * "HttpStatusCodeException during " + url + " call for request: " +
 * requestJson, e); if (e.getRawStatusCode() == 500) { throw new
 * VridhiIntegrationServiceException(e.getStatusCode(), null,
 * e.getResponseBodyAsString(), e); } throw new
 * VridhiIntegrationServiceException(e.getStatusCode(), new ErrorBean(CB_501,
 * env.getProperty(CB_501)), null, e); } catch (RestClientException e) {
 * logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, " Call failed " + url +
 * ", Error : " + e.getMessage()); logger.error(CLASS_NAME,
 * BFLLoggerComponent.UTILITY, " RestClientException during " + url +
 * " call for request: " + requestJson, e); throw new
 * VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new
 * ErrorBean(CB_502, env.getProperty(CB_502)), null, e); } catch (Exception e) {
 * logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, " Call failed " + url +
 * ", Error : " + e.getMessage()); logger.error(CLASS_NAME,
 * BFLLoggerComponent.UTILITY, " Exception during " + url +
 * " call for request: " + requestJson, e); throw new
 * VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new
 * ErrorBean(CB_503, env.getProperty(CB_503)), null, e); } }
 * 
 * public static String objectToJson(Object object) { if (object != null &&
 * object instanceof String) return object.toString(); Gson gson = new
 * GsonBuilder().disableHtmlEscaping().serializeNulls().create(); return
 * gson.toJson(object); }
 * 
 * private void removeUnwantedHeaders(HttpHeaders headers) { if (null != headers
 * && !CollectionUtils.isEmpty(headers.keySet())) { Iterator<String> itr =
 * headers.keySet().iterator(); itr.forEachRemaining(key -> { if
 * (!validHeaderKeys.stream().anyMatch(key::equalsIgnoreCase)) { itr.remove(); }
 * }); } }
 * 
 * public static HttpHeaders updateHttpHeaders(HttpHeaders headers,
 * CustomDefaultHeaders customDefaultHeaders) { if (headers != null) {
 * headers.set("Content-Type", "application/json"); if (null !=
 * customDefaultHeaders) { if
 * (Objects.nonNull(customDefaultHeaders.getAuthtoken())) {
 * headers.set(CustomDefaultHeaders.AUTH_TOKEN,
 * customDefaultHeaders.getAuthtoken());
 * headers.set(CustomDefaultHeaders.GUARD_TOKEN,
 * customDefaultHeaders.getGuardtoken());
 * headers.set(CustomDefaultHeaders.CMPTCORR_ID,
 * customDefaultHeaders.getCmptcorrid()); if
 * (!StringUtils.isEmpty(customDefaultHeaders.getPlatform()))
 * headers.set(CustomDefaultHeaders.PLATFORM,
 * customDefaultHeaders.getPlatform()); } else {
 * headers.set(CustomDefaultHeaders.AUTH_TOKEN, MDC.get("authtoken"));
 * headers.set(CustomDefaultHeaders.GUARD_TOKEN, MDC.get("guardtoken"));
 * headers.set(CustomDefaultHeaders.CMPTCORR_ID, MDC.get("correlationId")); if
 * (!StringUtils.isEmpty(MDC.get("platform")))
 * headers.set(CustomDefaultHeaders.PLATFORM, MDC.get("platform")); } } } return
 * headers;
 * 
 * }
 * 
 * public Map<String, String> setrequestParams(Object requestParamsLocal) {
 * Map<String, String> map = new HashMap<>(); if (requestParamsLocal != null) {
 * StringTokenizer tokenizer = new
 * StringTokenizer(requestParamsLocal.toString(), ";"); String token = null;
 * String key; String value; while (tokenizer.hasMoreTokens()) { token =
 * tokenizer.nextToken(); key = token.substring(0, token.indexOf('=')); value =
 * token.substring(token.indexOf('=') + 1); if (null != value &&
 * value.startsWith("{") && value.endsWith("}")) { JSONParser parser = new
 * JSONParser(); JSONObject jsonObject = new JSONObject(); try { jsonObject =
 * (JSONObject) parser.parse(value); } catch (ParseException e) {
 * logger.error(CLASS_NAME, BFLLoggerComponent.WORKFLOW_DELEGATE,
 * "Exception ocurred while parsing pathvariable" + e); } map.put(key,
 * jsonObject.get(key) != null ? jsonObject.get(key).toString() : null); } else
 * { map.put(key, value); } } } return map; }
 * 
 * public static HttpHeaders updateHttpHeaders(HashMap<String, String>
 * headersToUpdate, HttpHeaders headers) { if (null != headers && null !=
 * headersToUpdate) { Set<String> keys = headersToUpdate.keySet();
 * 
 * if (!keys.isEmpty()) { keys.forEach(key -> { if (null !=
 * headersToUpdate.get(key)) { headers.set(key,
 * headersToUpdate.get(key).toString()); } }); } } return headers; }
 * 
 * }
 */