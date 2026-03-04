package com.skaleup.credit.vridhi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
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
import com.skaleup.credit.vridhi.bean.ErrorBean;
import com.skaleup.credit.vridhi.bean.InsuranceDetail;
import com.skaleup.credit.vridhi.bean.InsuranceDetailsResponse;
import com.skaleup.credit.vridhi.model.InsuranceDetails;
import com.skaleup.credit.vridhi.service.InsuranceDetailsService;

import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

@RestController
public class InsuranceController {

	@Autowired
	private InsuranceDetailsService insuranceDetailsService;

	@Autowired
	private BFLLoggerUtilExt logger;

	private static final String CLASSNAME = InsuranceController.class.getCanonicalName();

	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER , Role.CUSTOMER })
	@ApiOperation(value = "Create Insurance details", notes = "Create Insurance details", httpMethod = "POST")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 201, message = "Insurance details saved successfully", response = InsuranceDetails.class),
			@ApiResponse(code = 400, message = "Bad request", response = ErrorBean.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 422, message = "Unprocessable Entity", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
	@CrossOrigin
	@PostMapping(path = "/v1/vridhiintegration/credit/application/{applicationid}/insurance", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> saveInsuranceDetails(@RequestBody InsuranceDetail detailRequest,
			@RequestHeader HttpHeaders httpHeaders) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "Start method saveInsuranceDetails()");
		InsuranceDetail savedInsurance = insuranceDetailsService.saveInsurace(detailRequest, httpHeaders);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "End method saveInsuranceDetails()");
		return new ResponseEntity<>(savedInsurance, HttpStatus.CREATED);
	}

	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER, Role.CUSTOMER })
	@ApiOperation(value = "get Insurance details.", notes = "get Insurance details", httpMethod = "GET")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 200, message = "All Insurance details Fetched Successfully ", response = InsuranceDetails.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 404, message = "details not found", response = ErrorBean.class),
			@ApiResponse(code = 422, message = "Invalid input parameters", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
	@CrossOrigin
	@GetMapping(path = "/v1/vridhiintegration/credit/application/{applicationid}/insurance", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getInsuranceDetails(@PathVariable("applicationid") Long applicationid,@RequestParam(required = false) String source) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "Start method getInsuranceDetails()");
		InsuranceDetailsResponse InsuranceList = insuranceDetailsService.getInsuranceData(applicationid,source);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "End method getInsuranceDetails()");
		return new ResponseEntity<>(InsuranceList, HttpStatus.OK);
	}

	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER })
	@ApiOperation(value = "update Insurance details", notes = "update Insurance details", httpMethod = "PUT")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 200, message = "Insurance details updated successfully.", response = InsuranceDetails.class),
			@ApiResponse(code = 400, message = "Bad request", response = ErrorBean.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 404, message = "Resource not found.", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
	@CrossOrigin
	@PutMapping(path = "/v1/vridhiintegration/credit/application/{applicationid}/insurance/{insuranceid}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> updateInsuranceDetails(@PathVariable("insuranceid") Long id,
			@RequestBody InsuranceDetail detailRequest) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "Start method updateInsuranceDetails()");
		InsuranceDetail savedInsurance = insuranceDetailsService.updateInsuraceDetails(id, detailRequest);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "End method updateInsuranceDetails()");
		return new ResponseEntity<>(savedInsurance, HttpStatus.OK);
	}

	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER })
	@ApiOperation(value = "delete Insurance details", notes = "delete Insurance details", httpMethod = "DELETE")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 200, message = "Insurance details deleted successfully.", response = InsuranceDetails.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 404, message = "Resource not found.", response = ErrorBean.class),
			@ApiResponse(code = 422, message = "Invalid input parameters", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
	@CrossOrigin
	@DeleteMapping(path = "/v1/vridhiintegration/credit/application/{applicationid}/insurance/{insuranceid}", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> deleteInsuranceDetails(@PathVariable("insuranceid") Long insuranceId) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "Start method deleteInsuranceDetails()");
		ResponseEntity<?> deleteInsurance = insuranceDetailsService.deleteInsuraceDetails(insuranceId);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "End method deleteInsuranceDetails()");
		return deleteInsurance;
	}
	
	
	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER })
	@ApiOperation(value = "delete Insurance nominee details", notes = "delete Insurance nominee details", httpMethod = "DELETE")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 202, message = "Insurance nominee details deleted successfully."),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 404, message = "Resource not found.", response = ErrorBean.class),
			@ApiResponse(code = 422, message = "Invalid input parameters", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
	@CrossOrigin
	@DeleteMapping(path = "/v1/vridhiintegration/credit/application/{applicationid}/insurance/{insuranceid}/nominee/{nomineeid}", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> deleteInsuranceNomineeDetails(@PathVariable("insuranceid") Long insuranceId, @PathVariable("nomineeid") Long nomineeId) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "Start method deleteInsuranceDetails()");
		ResponseEntity<?> deleteInsurance = insuranceDetailsService.deleteInsuraceNomineeDetails(insuranceId, nomineeId);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "End method deleteInsuranceDetails()");
		return deleteInsurance;
	}
}
