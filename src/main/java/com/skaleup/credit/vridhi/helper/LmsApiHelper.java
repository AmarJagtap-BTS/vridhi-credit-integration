package com.skaleup.credit.vridhi.helper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtil;
import com.mashape.unirest.http.HttpResponse;
import com.mashape.unirest.http.Unirest;
import com.skaleup.credit.vridhi.bean.ErrorBean;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;

@Component
public class LmsApiHelper {

	@Autowired
	private BFLLoggerUtil logger;

	private static final String CLASS_NAME = LmsApiHelper.class.getCanonicalName();

	public String callLmsApi(String requestJson, String url) {
		logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY,
				"Started callLmsApi to with URL -> " + url + ", Request - " + requestJson);
		HttpResponse<String> response = null;
		try {
			logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY,
					"callLmsApi() - Calling  URL -> " + url + ", Request - " + requestJson);
			Unirest.setTimeouts(0, 0);
			response = Unirest.post(url).body(requestJson).asString();
			logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "callLmsApi() - URL : " + url + ", StatusCode - "
					+ response.getStatus() + ", Response : " + response.getBody());
		} catch (Exception e) {
			logger.error(CLASS_NAME, BFLLoggerComponent.UTILITY,
					"callLmsApi() - Error occurred while calling API - " + url + ", Exception - " + e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(
					HttpStatus.INTERNAL_SERVER_ERROR.toString(),
					"callLmsApi() - Exception occurred while calling API - " + url + ", Exception - " + e.getMessage()));
		}
		logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY,
				"Exiting callLmsApi with response - " + response.getBody());
		return response.getBody();
	}
}
