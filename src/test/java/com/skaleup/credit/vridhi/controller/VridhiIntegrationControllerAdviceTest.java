package com.skaleup.credit.vridhi.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.HashSet;
import java.util.Set;

import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.skaleup.credit.vridhi.bean.ErrorBean;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;

@ExtendWith(MockitoExtension.class)
class VridhiIntegrationControllerAdviceTest {

    @Mock
    private WebRequest webRequest;

    @InjectMocks
    private VridhiIntegrationControllerAdvice controllerAdvice;

    @Test
    void testHandleConflict_WithVridhiIntegrationServiceException_ReturnsResponseEntity() {
        // Arrange
        VridhiIntegrationServiceException exception = new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
                new ErrorBean("Error Code", "Error Message"));
        ResponseEntityExceptionHandler exceptionHandler = new ResponseEntityExceptionHandler() {
        };

        // Act
        ResponseEntity<?> responseEntity = controllerAdvice.handleConflict(exception, webRequest);

        // Assert
        assertEquals(HttpStatus.BAD_REQUEST, responseEntity.getStatusCode());
        assertEquals(ErrorBean.class, responseEntity.getBody().getClass());
        ErrorBean errorBean = (ErrorBean) responseEntity.getBody();
        assertEquals("Error Code", errorBean.getErrorCode());
        assertEquals("Error Message", errorBean.getErrorMessage());
       
    }

//    @Test
    void testHandleConflict_WithConstraintViolationException_ReturnsResponseEntity() {
        // Arrange
        Set<ConstraintViolation<?>> constraintViolations = new HashSet<>();
        ConstraintViolationException exception = new ConstraintViolationException("Constraint Violation Message", constraintViolations);
        ResponseEntityExceptionHandler exceptionHandler = new ResponseEntityExceptionHandler() {
        };

        // Act
        ResponseEntity<?> responseEntity = controllerAdvice.handleConflict(exception, webRequest);

        // Assert
        assertEquals(HttpStatus.UNPROCESSABLE_ENTITY, responseEntity.getStatusCode());
        assertEquals(ErrorBean.class, responseEntity.getBody().getClass());
        ErrorBean errorBean = (ErrorBean) responseEntity.getBody();
        assertEquals(HttpStatus.UNPROCESSABLE_ENTITY.name(), errorBean.getErrorCode());
        assertEquals("Constraint Violation Message", errorBean.getErrorMessage());
       
    }

    @Test
    void testHandleConflict_WithRuntimeException_ReturnsResponseEntity() {
        // Arrange
        RuntimeException exception = new RuntimeException("Runtime Exception Message");
        ResponseEntityExceptionHandler exceptionHandler = new ResponseEntityExceptionHandler() {
        };

        // Act
        ResponseEntity<?> responseEntity = controllerAdvice.handleConflict(exception, webRequest);

        // Assert
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, responseEntity.getStatusCode());
        assertEquals(ErrorBean.class, responseEntity.getBody().getClass());
        ErrorBean errorBean = (ErrorBean) responseEntity.getBody();
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR.name(), errorBean.getErrorCode());
        assertEquals("Runtime Exception Message", errorBean.getErrorMessage());
       
    }
}
