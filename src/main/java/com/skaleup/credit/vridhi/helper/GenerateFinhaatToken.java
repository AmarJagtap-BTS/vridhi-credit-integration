package com.skaleup.credit.vridhi.helper;

import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.google.gson.Gson;
import com.skaleup.credit.vridhi.bean.ErrorBean;
import com.skaleup.credit.vridhi.bean.FinhaatTokenRequest;
import com.skaleup.credit.vridhi.bean.FinhaatTokenResponse;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class GenerateFinhaatToken {

    private static final String CLASS_NAME = GenerateFinhaatToken.class.getCanonicalName();

    @Value("${finhaat.generate.token.url}")
    private String generateTokenURL;

    @Value("${vridhi.credit.integration.userId}")
    private String userId;

    @Value("${vridhi.credit.integration.totpSecretKey}")
    private String password;

    @Autowired
    private ApiCallHelper apiCallHelper;

    @Autowired
    private BFLLoggerUtilExt logger;

    private final Gson gson = new Gson();

    public String generateFinhaatToken() {
        logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Start generateFinhaatToken()");

        try {
            // Prepare the token request
            FinhaatTokenRequest generateTokenRequest = new FinhaatTokenRequest();
            generateTokenRequest.setUserId(userId);
            generateTokenRequest.setPassword(password);

            logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE,
                    "generateFinhaatToken() - Calling partner API - " + generateTokenURL);

            // Invoke the API
            ResponseEntity<?> response = apiCallHelper.invokeRestEndpoint(
                    HttpMethod.POST,
                    generateTokenURL,
                    FinhaatTokenResponse.class,
                    null,
                    gson.toJson(generateTokenRequest),
                    new HttpHeaders()
            );

            // Process the response
            if (response.getBody() != null) {
                FinhaatTokenResponse finhaatTokenResponse = (FinhaatTokenResponse) response.getBody();
                return finhaatTokenResponse.getToken();
            } else {
                logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE,
                        "Generate token response not found");
                throw new VridhiIntegrationServiceException(
                        HttpStatus.BAD_REQUEST,
                        new ErrorBean("400", "Token details not found")
                );
            }
        } catch (VridhiIntegrationServiceException e) {
            logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE,
                    "Error occurred while getting Finhaat token", e);
            throw e;
        } catch (Exception e) {
            logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE,
                    "Unexpected error occurred while getting Finhaat token", e);
            throw new VridhiIntegrationServiceException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    new ErrorBean("500", "Unexpected error occurred while getting Finhaat token")
            );
        }
    }
}
