package com.skaleup.credit.vridhi.controller;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import com.bajaj.markets.authentication.principal.Role;
import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.BusinessDate;
import com.skaleup.credit.vridhi.bean.BusinessDateBean;
import com.skaleup.credit.vridhi.bean.BusinessDateResponse;
import com.skaleup.credit.vridhi.bean.ErrorBean;
import com.skaleup.credit.vridhi.bean.TrancheCancellationReqBean;
import com.skaleup.credit.vridhi.bean.TrancheStatusRequestBean;
import com.skaleup.credit.vridhi.bean.TrancheStatusResponseBean;
import com.skaleup.credit.vridhi.service.LosApiService;

import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

@RestController
@Validated
public class LosApisController {

	@Autowired
	private BFLLoggerUtilExt logger;
	
	@Autowired
	private LosApiService losApiService;
	
	private static final String CLASSNAME = LosApisController.class.getCanonicalName();
	
	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER, Role.B2BPARTNER, Role.CUSTOMER })
	@ApiOperation(value = "Saving Bsuiness Date", notes = "Saving Bsuiness Date", httpMethod = "POST")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 201, message = "Saving Bsuiness Date successfully", response = BusinessDateResponse.class),
			@ApiResponse(code = 400, message = "Bad request", response = ErrorBean.class),
			@ApiResponse(code = 404, message = "Not Found", response = ErrorBean.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 422, message = "Unprocessable Entity", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
	@CrossOrigin
	@PostMapping(path = "/v1/vridhiintegration/businessdate", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> saveBusinessDate(@RequestBody BusinessDateBean businessDateBean,
			@RequestHeader HttpHeaders httpHeaders) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "Start method saveBusinessDate, request - " + businessDateBean);
		BusinessDateResponse businessDateResponse = losApiService.saveBusinessDate(businessDateBean, httpHeaders);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "End method saveBusinessDate, response - " + businessDateResponse);
		return new ResponseEntity<>(businessDateResponse, HttpStatus.OK);
	}
	
	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER, Role.B2BPARTNER , Role.CUSTOMER })
	@ApiOperation(value = "Fetch Bsuiness Date", notes = "Fetch Bsuiness Date", httpMethod = "GET")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 201, message = "Fetch Bsuiness Date successfully", response = BusinessDate.class),
			@ApiResponse(code = 400, message = "Bad request", response = ErrorBean.class),
			@ApiResponse(code = 404, message = "Not Found", response = ErrorBean.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 422, message = "Unprocessable Entity", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
	@CrossOrigin
	@GetMapping(path = "/v1/vridhiintegration/businessdate", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> fetchBusinessDate(
			@RequestHeader HttpHeaders httpHeaders) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "Start method fetchBusinessDate, request");
		BusinessDate businessDate = losApiService.fetchBusinessDate(httpHeaders);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER,
				"End method fetchBusinessDate, response - " + businessDate);
		return new ResponseEntity<>(businessDate, HttpStatus.OK);
	}
	
	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER, Role.B2BPARTNER })
	@ApiOperation(value = "Update Tranche Status", notes = "Update Tranche Status", httpMethod = "PUT")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 200, message = "Updated Tranche successfully", response = TrancheStatusResponseBean.class),
			@ApiResponse(code = 400, message = "Bad request", response = ErrorBean.class),
			@ApiResponse(code = 404, message = "Not Found", response = ErrorBean.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 422, message = "Unprocessable Entity", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
	@CrossOrigin
	@PutMapping(path = "v1/vridhiintegration/status", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> updateTrancheStatus(@RequestBody TrancheStatusRequestBean trancheStatusRequestBean,
			@RequestHeader HttpHeaders httpHeaders) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER,
				"Start method updateTrancheStatus, request - " + trancheStatusRequestBean);
		TrancheStatusResponseBean trancheStatusResponseBean = losApiService
				.updateTrancheStatus(trancheStatusRequestBean, httpHeaders);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER,
				"End method updateTrancheStatus, response - " + trancheStatusResponseBean);
		return new ResponseEntity<>(trancheStatusResponseBean, HttpStatus.OK);
	}
	
	@Secured(value = { Role.EMPLOYEE,Role.B2BPARTNER })
	@ApiOperation(value = "Loan and Tranche Cancellation ", notes = "Loan and Tranche Cancellation ", httpMethod = "POST")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 200, message = "Loan or Tranche Cancelled Successfully ", response = String.class),
			@ApiResponse(code = 400, message = "Bad request", response = ErrorBean.class),
			@ApiResponse(code = 404, message = "Not Found", response = ErrorBean.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 422, message = "Unprocessable Entity", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occurred", response = ErrorBean.class), })
	@CrossOrigin
	@PostMapping(path = "/v1/vridhiintegration/loan/cancel", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<String> startTrancheOrLoanCancellation(
			@Valid @RequestBody TrancheCancellationReqBean trancheCancellationReqBean,BindingResult result,
			@RequestHeader HttpHeaders httpHeaders) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER,
				"Start method startTrancheOrLoanCancellation, request - " + trancheCancellationReqBean);
		String response = losApiService.trancheOrLoanCancellation(trancheCancellationReqBean);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER,
				"End method startTrancheOrLoanCancellation");
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
}
