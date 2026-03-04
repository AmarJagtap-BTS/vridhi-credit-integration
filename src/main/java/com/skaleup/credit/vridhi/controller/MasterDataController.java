package com.skaleup.credit.vridhi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bajaj.markets.authentication.principal.Role;
import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.BaseRateResponse;
import com.skaleup.credit.vridhi.bean.CompletionPercentage;
import com.skaleup.credit.vridhi.bean.ErrorBean;
import com.skaleup.credit.vridhi.bean.InsuranceCompanyBean;
import com.skaleup.credit.vridhi.bean.InsurancePaymentBean;
import com.skaleup.credit.vridhi.bean.InsuranceTypeBean;
import com.skaleup.credit.vridhi.bean.NegativeList;
import com.skaleup.credit.vridhi.bean.RepaymentModeResponse;
import com.skaleup.credit.vridhi.service.MasterDataService;

import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

@RestController
public class MasterDataController {

	@Autowired
	MasterDataService service;

	@Autowired
	private BFLLoggerUtilExt logger;

	private static final String CLASSNAME = MasterDataController.class.getCanonicalName();

	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER, Role.CUSTOMER })
	@ApiOperation(value = "To Insurance details.", notes = "To get Insurance details.", httpMethod = "GET")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 200, message = "All Insurance details Fetched Successfully ", response = InsuranceCompanyBean.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
	@CrossOrigin
	@GetMapping(path = "/v1/vridhiintegration/credit/application/insurancecompany", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<InsuranceCompanyBean>> getInsuranceDetails() {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "Start Controller method getInsuranceDetails()");
		List<InsuranceCompanyBean> insuranceCompany = service.getCompanyData();
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "END Controller method getInsuranceDetails()");
		return new ResponseEntity<>(insuranceCompany, HttpStatus.OK);
	}
	
	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER })
	@ApiOperation(value = "To Insurance types.", notes = "To get Insurance types.", httpMethod = "GET")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 200, message = "All Insurance types Fetched Successfully ", response = InsuranceTypeBean.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
	@CrossOrigin
	@GetMapping(path = "/v1/vridhiintegration/credit/application/insurancetype", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<InsuranceTypeBean>> getInsuranceType() {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "Start Controller method getInsuranceType()");
		List<InsuranceTypeBean> insuranceType = service.getInsuranceType();
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "END Controller method getInsuranceType()");
		return new ResponseEntity<>(insuranceType, HttpStatus.OK);
	}
	
	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER })
	@ApiOperation(value = "To Insurance payment option.", notes = "To get Insurance payment option.", httpMethod = "GET")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 200, message = "All Insurance payment option Fetched Successfully ", response = InsurancePaymentBean.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
	@CrossOrigin
	@GetMapping(path = "/v1/vridhiintegration/credit/application/insurancepayment", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<InsurancePaymentBean>> getInsurancePayment() {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "Start Controller method getInsurancePaymentOption()");
		List<InsurancePaymentBean> insurancePayment = service.getInsurancePayment();
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "END Controller method getInsurancePaymentOption()");
		return new ResponseEntity<>(insurancePayment, HttpStatus.OK);
	}
	
	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER })
	@ApiOperation(value = "Get base rate.", notes = "To get Get base rate.", httpMethod = "GET")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 200, message = "All base rate Fetched Successfully ", response = BaseRateResponse.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
	@CrossOrigin
	@GetMapping(path = "/v1/vridhiintegration/credit/application/baserate", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<BaseRateResponse>> getBaseRate() {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "Start Controller method getBaseRate()");
		List<BaseRateResponse> baseRates = service.getBaseRate();
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "END Controller method getBaseRate()");
		return new ResponseEntity<>(baseRates, HttpStatus.OK);
	}
	
	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER })
	@ApiOperation(value = "Get repayment modes.", notes = "To get repayment modes.", httpMethod = "GET")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 200, message = "All repayment modes Fetched Successfully ", response = RepaymentModeResponse.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
	@CrossOrigin
	@GetMapping(path = "/v1/vridhiintegration/credit/application/repaymentmode", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<RepaymentModeResponse>> getRepaymentMode() {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "Start Controller method getRepaymentMode()");
		List<RepaymentModeResponse> repaymentModes = service.getRepaymentMode();
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "END Controller method getRepaymentMode()");
		return new ResponseEntity<>(repaymentModes, HttpStatus.OK);
	}

	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER })
	@ApiOperation(value = "Get negativeList", notes = "Get negativeList", httpMethod = "GET")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 200, message = "All negative list details fetch successfully ", response = NegativeList[].class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
	@CrossOrigin
	@GetMapping(path = "/v1/vridhiintegration/credit/application/negativeList", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<NegativeList>> getNegativeList(
	        @RequestParam("name") String name,
	        @RequestParam("currentaddr") String currentaddr,
	        @RequestParam("permanentaddr") String permanentaddr,
	        @RequestParam("officeaddr") String officeaddr
	) {
	    logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "Start Controller method getNegativeList()");
	    // Create a list of Negative List or defaulter match
	    List<NegativeList> negativeList = service.getNegativeList(name, currentaddr,permanentaddr,officeaddr);
	    logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "END Controller method getNegativeList()");
		return new ResponseEntity<>(negativeList, HttpStatus.OK);
	}
	
	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER, Role.CUSTOMER })
	@ApiOperation(value = "get Completion Percentage Master", notes = "get Completion Percentage Master", httpMethod = "GET")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 200, message = "Completion Percentage Master Fetched Successfully ", response = CompletionPercentage.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 404, message = "details not found", response = ErrorBean.class),
			@ApiResponse(code = 422, message = "Invalid input parameters", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
	@CrossOrigin
	@GetMapping(path = "/v1/vridhiintegration/credit/application/completionpercentage", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getCompletionPercentage(@RequestParam(required = false,defaultValue = "0") double percentage) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "Start method getCompletionPercentage()");
		List<CompletionPercentage> completionPercentage = service.getCompletionPercentage(percentage);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "End method getCompletionPercentage()");
		return new ResponseEntity<>(completionPercentage, HttpStatus.OK);
	}

}
