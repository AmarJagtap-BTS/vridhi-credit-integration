package com.skaleup.credit.vridhi.exception;

import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.ErrorBean;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

@Component
public interface ExceptionHandler {

    default void throwException(HttpStatus statusCode, String message, ErrorBean errorBean, BFLLoggerUtilExt logger, String className, BFLLoggerComponent component){
        logger.error(className, component, message);
        throw new VridhiIntegrationServiceException(statusCode,errorBean);
    }
}