package com.skaleup.credit.vridhi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import com.bajaj.markets.authentication.principal.Role;
import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.DialerRequest;
import com.skaleup.credit.vridhi.bean.ErrorBean;
import com.skaleup.credit.vridhi.bean.dialer.CallbackDetails;
import com.skaleup.credit.vridhi.bean.dialer.InitiateCallResponse;
import com.skaleup.credit.vridhi.service.DialerIntegrationService;

import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

@RestController
public class DialerIntegrationController {

	@Autowired
	private BFLLoggerUtilExt logger;

	@Autowired
	private DialerIntegrationService dialerIntegrationService;

	private static final String CLASS_NAME = DialerIntegrationController.class.getSimpleName();

	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_CUSTOMER, Role.PSEUDO_VERIFIED_CUSTOMER, Role.CUSTOMER,
			Role.PRINCIPAL })
	@ApiOperation(value = "Initiate Call", notes = "Initiate Call", httpMethod = "POST")
	@ApiImplicitParams(value = {
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header") })
	@ApiResponses(value = { @ApiResponse(code = 201, message = "Call Initiated", response = InitiateCallResponse.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some technical error occurred", response = ErrorBean.class) })
	@PostMapping(path = "/v1/vridhiintegration/dialer", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> initiateCall(@RequestBody DialerRequest dialerRequest) {
		logger.debug(CLASS_NAME, BFLLoggerComponent.CONTROLLER, "Start initiateCall method");
		InitiateCallResponse initiateCallResponse = dialerIntegrationService.initiateCall(dialerRequest);
		logger.debug(CLASS_NAME, BFLLoggerComponent.CONTROLLER,
				"End initiateCall method with response -> " + initiateCallResponse);
		return new ResponseEntity<>(initiateCallResponse, HttpStatus.CREATED);
	}

	@ApiOperation(value = "Callback", notes = "Callback", httpMethod = "POST")
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Callback received", response = Object.class),
			@ApiResponse(code = 400, message = "Bad Request", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some technical error occurred", response = ErrorBean.class) })
	@PostMapping(path = "/v1/vridhiintegration/providers/{providerCode}/dialer", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> callback(@PathVariable(name = "providerCode", required = true) String providerCode,
			@RequestBody CallbackDetails callbackDetails, @RequestHeader HttpHeaders headers) {
		logger.debug(CLASS_NAME, BFLLoggerComponent.CONTROLLER,
				"Start dialer callback method for provider : " + providerCode);
		dialerIntegrationService.callBack(providerCode,callbackDetails,headers);
		logger.debug(CLASS_NAME, BFLLoggerComponent.CONTROLLER, "End callback method");
		return new ResponseEntity<>(null, HttpStatus.OK);
	}

}
