/**
 * 
 */
package com.skaleup.credit.vridhi.controller;

import java.util.List;

import javax.validation.constraints.NotNull;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bajaj.markets.authentication.principal.Role;
import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.ErrorBean;
import com.skaleup.credit.vridhi.bean.TechnicalVerificationDetails;
import com.skaleup.credit.vridhi.bean.TrancheVerificationDetailsRequest;
import com.skaleup.credit.vridhi.bean.TrancheVerificationDetailsResponse;
import com.skaleup.credit.vridhi.service.impl.TrancheDetailsServiceImpl;

import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

/**
 * @author madhumatitotre
 *
 */
@RestController
@Validated
public class TrancheVerificationController {
	
	private static final String CLASSNAME = TrancheVerificationController.class.getSimpleName();

	@Autowired
	private TrancheDetailsServiceImpl trancheDetailsServiceImpl;

	@Autowired
	private BFLLoggerUtilExt logger;
	
	@Secured(value = { Role.PSEUDO_CUSTOMER, Role.PSEUDO_VERIFIED_CUSTOMER, Role.EMPLOYEE, Role.CUSTOMER })
	@ApiOperation(value = "Fetch trancheVerification details", notes = "Fetch trancheVerification details", httpMethod = "GET")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 200, message = "TrancheVerification details fetched successfully", response = TrancheVerificationDetailsResponse.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 422, message = "Unprocessable Entity", response = ErrorBean.class),
			@ApiResponse(code = 404, message = "Data not found", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
	@CrossOrigin
	@GetMapping(path = "/v1/vridhiintegration/tranches/{tranchekey}/trancheverification", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<TrancheVerificationDetailsResponse>> getTrancheVerificationDetails(
			@PathVariable(name = "tranchekey") @NotNull(message = "tranchekey cannot be null") Long tranchekey,
			@RequestParam(name = "applicationId", required = false) Long applicationId,
			@RequestHeader HttpHeaders headers) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Start getTrancheVerificationDetails() for: tranchekey" + tranchekey + " & appId " + applicationId);

		List<TrancheVerificationDetailsResponse> response = trancheDetailsServiceImpl
				.getTrancheVerificationDetails(tranchekey, applicationId);
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"End getTrancheVerificationDetails() ends for: tranchekey " + tranchekey + "with response" + response);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
	
	@Secured(value = { Role.PSEUDO_CUSTOMER, Role.PSEUDO_VERIFIED_CUSTOMER, Role.EMPLOYEE, Role.CUSTOMER })
	@ApiOperation(value = "Add Verificationid for tranche", notes = "Add Verificationid for tranche", httpMethod = "POST")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header")})
	@ApiResponses(value = {
			@ApiResponse(code = 201, message = "verification added successfully", response = TrancheVerificationDetailsResponse.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 404, message = "Resource not found", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some technical error occurred", response = ErrorBean.class) })
	@CrossOrigin
	@PostMapping("/v1/vridhiintegration/tranches/{tranchekey}/trancheverification")
	public ResponseEntity<List<TrancheVerificationDetailsResponse>> addVerification(
			@PathVariable("tranchekey") @NotNull(message = "tranchekey cannot be null or empty") Long trancheKey,
			@RequestBody List<TrancheVerificationDetailsRequest> requestLists) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER,
				"start addVerification for tranche:" + trancheKey + " request:" + requestLists);
		List<TrancheVerificationDetailsResponse> trancheVerificationRequestLists = trancheDetailsServiceImpl
				.addVerification(trancheKey, requestLists);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER,
				"end addVerification for tranche:" + trancheKey + " response:" + trancheVerificationRequestLists);
		return new ResponseEntity<>(trancheVerificationRequestLists, HttpStatus.CREATED);
	}
	
	@Secured(value = { Role.PSEUDO_CUSTOMER, Role.PSEUDO_VERIFIED_CUSTOMER, Role.EMPLOYEE, Role.CUSTOMER })
	@ApiOperation(value = "Update Technical Verification details for tranche", notes = "Update Technical Verification details for tranche", httpMethod = "PUT")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header")})
	@ApiResponses(value = {
			@ApiResponse(code = 201, message = "Technical verification Details Updated successfully", response = TechnicalVerificationDetails.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 404, message = "Resource not found", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some technical error occurred", response = ErrorBean.class) })
	@CrossOrigin
	@PutMapping("/v1/vridhiintegration/tranches/{tranchekey}/technicalverification")
	public ResponseEntity<TechnicalVerificationDetails> updateTechnicalVerificationDetails(
			@PathVariable("tranchekey") @NotNull(message = "tranchekey cannot be null or empty") Long trancheKey,
			@RequestParam(name = "isInvalid", required = false) Boolean isInvalid,
			@RequestBody TechnicalVerificationDetails technicalVerificationRequest) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "start updateTechnicalVerificationDetails for tranche:"
				+ trancheKey + " & request:" + technicalVerificationRequest);
		TechnicalVerificationDetails trancheVerificationLists = trancheDetailsServiceImpl
				.updateTechnicalVerification(trancheKey, technicalVerificationRequest, isInvalid);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "end updateTechnicalVerificationDetails for tranche:"
				+ trancheKey + " & response:" + trancheVerificationLists);
		return new ResponseEntity<>(technicalVerificationRequest, HttpStatus.OK);
	}
	
}
