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
import org.springframework.web.bind.annotation.DeleteMapping;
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
import com.skaleup.credit.vridhi.bean.DisbursementDetails;
import com.skaleup.credit.vridhi.bean.ErrorBean;
import com.skaleup.credit.vridhi.bean.StatusDetails;
import com.skaleup.credit.vridhi.bean.TrancheDetail;
import com.skaleup.credit.vridhi.bean.TrancheDetails;
import com.skaleup.credit.vridhi.bean.TrancheRequest;
import com.skaleup.credit.vridhi.bean.TrancheResponse;
import com.skaleup.credit.vridhi.bean.Tranches;
import com.skaleup.credit.vridhi.helper.VridhiCreditIntegrationUtility;
import com.skaleup.credit.vridhi.model.DisbursementStage;
import com.skaleup.credit.vridhi.model.Tranche;
import com.skaleup.credit.vridhi.service.impl.TrancheDetailsServiceImpl;

import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

@RestController
@Validated
public class TrancheDetailsController {

	private static final String CLASSNAME = TrancheDetailsController.class.getSimpleName();

	@Autowired
	private TrancheDetailsServiceImpl trancheDetailsServiceImpl;

	@Autowired
	private BFLLoggerUtilExt logger;
	
	@Autowired
	private VridhiCreditIntegrationUtility utility;

	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER, Role.B2BPARTNER , Role.CUSTOMER })
	@ApiOperation(value = "Fetch all tranche details", notes = "Fetch all tranche details", httpMethod = "GET")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 200, message = "All Tranche details fetched successfully", response = TrancheResponse.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 404, message = "Data not found", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
	@CrossOrigin
	@GetMapping(path = "/v1/vridhiintegration/tranches", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<TrancheResponse> fetchTrancheDetails(
			@RequestParam(name = "applicationid", required = false) String applicationid,
			@RequestParam(name = "prospectcode", required = false) String prospectCode,
			@RequestParam(name = "status", required = false) String status, @RequestHeader HttpHeaders headers) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "Inside fetchTrancheDetails() for:" + applicationid);
		TrancheResponse response = trancheDetailsServiceImpl.fetchTrancheDetails(applicationid, prospectCode, status);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "fetchTrancheDetails() ends for:" + applicationid);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
	
	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER, Role.CUSTOMER })
	@ApiOperation(value = "Add tranche for applicationId", notes = "Add tranche for applicationId", httpMethod = "POST")
	@ApiImplicitParams(value = {
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header") })
	@ApiResponses(value = {
			@ApiResponse(code = 201, message = "tranche added successfully", response = Tranches.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 404, message = "Resource not found", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some technical error occurred", response = ErrorBean.class) })
	@CrossOrigin
	@PostMapping(value = "/v1/vridhiintegration/tranches", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Tranches> addTranche(@RequestBody TrancheRequest trancheRequest,
			@RequestParam(name = "applicationid") @NotNull(message = "applicationid cannot be null") Long applicationId) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "addTranche method start with applicationid : " + applicationId+" request:"+trancheRequest);
		Tranches tranches = trancheDetailsServiceImpl.addTranche(trancheRequest, applicationId);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "addTranche method end with applicationid : " + applicationId);
		return new ResponseEntity<>(tranches, HttpStatus.CREATED);
	}
	
	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER, Role.CUSTOMER })
	@ApiOperation(value = "update tranche for applicationId", notes = "update tranche for applicationId", httpMethod = "PUT")
	@ApiImplicitParams(value = {
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header") })
	@ApiResponses(value = {
			@ApiResponse(code = 200, message = "tranche updated successfully", response = Tranches.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 422, message = "Unprocessable Entity", response = ErrorBean.class),
			@ApiResponse(code = 404, message = "Resource not found", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some technical error occurred", response = ErrorBean.class) })
	@CrossOrigin
	@PutMapping(value = "/v1/vridhiintegration/tranches/{tranchekey}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Tranches> updateTranche(@RequestBody TrancheRequest trancheRequest,
			@RequestParam(name = "applicationid")@NotNull(message = "applicationid cannot be null") Long applicationId,
			@PathVariable(name = "tranchekey") @NotNull(message = "tranchekey cannot be null") Long trancheKey) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "updateTranche method start with applicationid : " + applicationId);
		utility.validateApplicationAndTranche(applicationId, trancheKey);
		Tranches tranches = trancheDetailsServiceImpl.updateTranche(trancheRequest, applicationId, trancheKey);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "updateTranche method end with applicationid : " + applicationId);
		return new ResponseEntity<>(tranches, HttpStatus.OK);
	}
	
	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER })
	@ApiOperation(value = "update status for a tranche", notes = "update status for a tranche", httpMethod = "PUT")
	@ApiImplicitParams(value = {
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header") })
	@ApiResponses(value = {
			@ApiResponse(code = 200, message = "status updated successfully", response = TrancheDetails.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 404, message = "Resource not found", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some technical error occurred", response = ErrorBean.class) })
	@CrossOrigin
	@PutMapping(value = "/v1/vridhiintegration/tranches/{tranchekey}/status", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<TrancheDetails> updateStatus(@PathVariable(name = "tranchekey", required = true) Long trancheKey , @RequestBody StatusDetails statusDetails) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "updateStatus method start with trancheKey : " + trancheKey);
		TrancheDetails trancheDetails = trancheDetailsServiceImpl.updateStatusAndRemarks(statusDetails, trancheKey);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "updateStatus method end with trancheKey : " + trancheKey);
		return new ResponseEntity<>(trancheDetails, HttpStatus.OK);
	}
	
	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER, Role.INTERNAL, Role.CUSTOMER })
	@ApiOperation(value = "Fetch tranche details", notes = "Fetch tranche details", httpMethod = "GET")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 200, message = "Tranche details fetched successfully", response = TrancheDetail.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 422, message = "Unprocessable Entity", response = ErrorBean.class),
			@ApiResponse(code = 404, message = "Data not found", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
	@CrossOrigin
	@GetMapping(path = "/v1/vridhiintegration/tranches/{tranchekey}", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<TrancheDetail> retrieveTranche(
			@RequestParam(name = "applicationid") @NotNull(message = "applicationid cannot be null") Long applicationid,
			@PathVariable(name = "tranchekey") @NotNull(message = "tranchekey cannot be null") Long trancheKey, @RequestHeader HttpHeaders headers) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside retrieveTranche() for:" + applicationid);
//		utility.validateApplicationAndTranche(applicationid, trancheKey);
		TrancheDetail response = trancheDetailsServiceImpl.retrieveTrancheDetails(applicationid,trancheKey);
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "retrieveTranche() ends for:" + applicationid);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
	
	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER })
	@ApiOperation(value = "Delete Tranche Details", notes = "Delete Tranche Details", httpMethod = "DELETE")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 204, message = "Tranche details deleted successfully.", response = Tranche.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 404, message = "Resource not found", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
	@CrossOrigin
	@DeleteMapping(path = "/v1/vridhiintegration/tranches/{tranchekey}")
	public ResponseEntity<Object> deleteTrancheDetails(@PathVariable(name = "tranchekey") @NotNull(message = "tranchekey cannot be null") Long trancheKey) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "Start method deleteTrancheDetails()");
		trancheDetailsServiceImpl.deleteTrancheDetails(trancheKey);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "End method deleteTrancheDetails()");
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}
	
	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER, Role.INTERNAL })
	@ApiOperation(value = "Fetch Disbursement stage details", notes = "Fetch Disbursement stage details", httpMethod = "GET")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 200, message = "Disbursement stage details fetched successfully", response = DisbursementStage.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 422, message = "Unprocessable Entity", response = ErrorBean.class),
			@ApiResponse(code = 404, message = "Data not found", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
	@CrossOrigin
	@GetMapping(path = "/v1/vridhiintegration/disbursementstage/{applicationid}", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<DisbursementStage>> getDisbursementStage(
			@PathVariable(name = "applicationid") @NotNull(message = "applicationid cannot be null") Long applicationid,
			@RequestParam(name = "apitype") @NotNull(message = "apitype cannot be null") List<String> apitype,
			@RequestParam(name = "tranchekey") Long trancheKey,
			@RequestHeader HttpHeaders headers) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Start getDisbursementStage() for:" + applicationid + "and tranchekey" + trancheKey);
		utility.validateApplicationAndTranche(applicationid, trancheKey);
		List<DisbursementStage> response = trancheDetailsServiceImpl.getDisbursementStage(applicationid, trancheKey,
				apitype);
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"End getDisbursementStage() ends for:" + applicationid + "with response" + response);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
	
	@Secured(value = { Role.B2BPARTNER })
	@ApiOperation(value = "Save disbursement details", notes = "Save disbursement details", httpMethod = "POST")
	@ApiImplicitParams(value = {
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header") })
	@ApiResponses(value = {
			@ApiResponse(code = 201, message = "Disbursement record added successfully", response = DisbursementDetails.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 404, message = "Resource not found", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some technical error occurred", response = ErrorBean.class) })
	@CrossOrigin
	@PostMapping(value = "/v1/vridhiintegration/applications/{applicationid}/newloan", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<DisbursementDetails> saveNewLoanDetails(@RequestBody DisbursementDetails disbursementDetails,
			@PathVariable(name = "applicationid") @NotNull(message = "applicationid cannot be null") Long applicationId) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "saveNewLoanDetails method start with applicationid : " + applicationId+" request:"+disbursementDetails);
		DisbursementDetails disbursement = trancheDetailsServiceImpl.saveNewLoanDetails(disbursementDetails, applicationId);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "saveNewLoanDetails method end with applicationid : " + applicationId);
		return new ResponseEntity<>(disbursement, HttpStatus.CREATED);
	}
}
