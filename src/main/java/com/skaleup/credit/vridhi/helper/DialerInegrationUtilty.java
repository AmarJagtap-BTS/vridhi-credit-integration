package com.skaleup.credit.vridhi.helper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.google.gson.Gson;
import com.skaleup.credit.vridhi.bean.ErrorBean;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;
import com.skaleup.credit.vridhi.bean.dialer.GenerateTokenRequest;
import com.skaleup.credit.vridhi.bean.dialer.GenerateTokenResponse;

@Component
public class DialerInegrationUtilty {

	@Autowired
	private BFLLoggerUtilExt logger;

	private static final String CLASS_NAME = DialerInegrationUtilty.class.getSimpleName();

	@Autowired
	private ApiCallHelper apiCallHelper;

	@Value("${dialer.create.token.url}")
	private String generateTokenUrl;

	@Value("${dialer.create.token.email}")
	private String generateTokenEmail;

	@Value("${dialer.create.token.password}")
	private String generateTokenPassword;

	private Gson gson = new Gson();

	public String generateToken() {
		logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "Start generateToken ");
		GenerateTokenResponse generateTokenResponse = new GenerateTokenResponse();
		HttpHeaders httpHeaders = new HttpHeaders();
		httpHeaders.set("Content-Type", "application/json");
		try {
			ResponseEntity<?> response = apiCallHelper.invokeRestEndpoint(HttpMethod.POST, generateTokenUrl,
					GenerateTokenResponse.class, null,
					gson.toJson(
							new GenerateTokenRequest().setEmail(generateTokenEmail).setPassword(generateTokenPassword)),
					httpHeaders);
			if (null != response.getBody())
				generateTokenResponse = (GenerateTokenResponse) response.getBody();
			logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY,
					"End generateToken with response : " + generateTokenResponse);
			return generateTokenResponse.getAccessToken();
		} catch (Exception e) {
			logger.error(CLASS_NAME, BFLLoggerComponent.UTILITY,
					"Exception while generating token, Exception : " + e.getMessage());
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"Token generation failed for Dialer API, Exception:" + e.getMessage()));
		}
	}

}
