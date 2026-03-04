package com.skaleup.credit.vridhi.controller;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import com.bajaj.markets.authentication.principal.Role;
import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.BRELoanEligiblityDetailsResponse;
import com.skaleup.credit.vridhi.bean.CalculateEligibility;
import com.skaleup.credit.vridhi.bean.ErrorBean;
import com.skaleup.credit.vridhi.service.BREService;

import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

@RestController
public class BREController {

	@Autowired
	private BFLLoggerUtilExt logger;

	@Autowired
	private BREService breService;

	private static final String CLASSNAME = BREController.class.getCanonicalName();

	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER })
	@ApiOperation(value = "BRE API", notes = "BRE API", httpMethod = "POST")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 201, message = "Eligibility fetched successfully", response = BRELoanEligiblityDetailsResponse.class),
			@ApiResponse(code = 400, message = "Bad request", response = ErrorBean.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 422, message = "Unprocessable Entity", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class),
			@ApiResponse(code = 412, message = "Precondition Failed", response = ErrorBean.class), })
	@CrossOrigin
	@PostMapping(path = "/v1/vridhiintegration/applications/{applicationid}/bre", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<BRELoanEligiblityDetailsResponse> calculateEligibility(
			@RequestBody @Valid CalculateEligibility calculateEligibility,
			@PathVariable("applicationid") String applicationId, @RequestHeader HttpHeaders httpHeaders) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER,
				"Start method calculateEligibility, request - " + calculateEligibility);
		BRELoanEligiblityDetailsResponse newLoanResponse = breService.calculateEligibility(calculateEligibility,
				applicationId, httpHeaders);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "End method calculateEligibility()");
		return new ResponseEntity<>(newLoanResponse, HttpStatus.OK);
	}
}
