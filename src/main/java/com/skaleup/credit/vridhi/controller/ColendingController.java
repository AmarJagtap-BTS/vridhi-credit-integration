package com.skaleup.credit.vridhi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bajaj.markets.authentication.principal.Role;
import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.ErrorBean;
import com.skaleup.credit.vridhi.service.ColendingApiService;

import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

@RestController
public class ColendingController {

	@Autowired
	private BFLLoggerUtilExt logger;

	@Autowired
	private ColendingApiService colendingApiService;

	private static final String CLASS_NAME = ColendingController.class.getSimpleName();

	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_CUSTOMER, Role.PSEUDO_VERIFIED_CUSTOMER, Role.CUSTOMER,
			Role.PRINCIPAL })
	@ApiOperation(value = "Create Colending Application", notes = "Create Colending Application", httpMethod = "POST")
	@ApiImplicitParams(value = {
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header") })
	@ApiResponses(value = {
			@ApiResponse(code = 201, message = "Colending Application Created Successfully", response = String.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some technical error occurred", response = ErrorBean.class) })
	@PostMapping(path = "/v1/vridhiintegration/applications/{applicationid}/colending", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> initiateColending(@PathVariable String applicationid) {
		logger.debug(CLASS_NAME, BFLLoggerComponent.CONTROLLER,
				"Start Create Colending Application for applicationid" + applicationid);
		String caseId = colendingApiService.createApplication(applicationid);
		logger.debug(CLASS_NAME, BFLLoggerComponent.CONTROLLER,
				"Application created successfully with caseID" + caseId);
		return new ResponseEntity<>(caseId, HttpStatus.CREATED);
	}

}
