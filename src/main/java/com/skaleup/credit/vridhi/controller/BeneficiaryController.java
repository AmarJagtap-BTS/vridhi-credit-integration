package com.skaleup.credit.vridhi.controller;

import java.util.List;

import javax.validation.constraints.NotBlank;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.bajaj.markets.authentication.principal.Role;
import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.BeneficiaryDetails;
import com.skaleup.credit.vridhi.bean.ErrorBean;
import com.skaleup.credit.vridhi.service.impl.BeneficiaryServiceImpl;

import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

@RestController
public class BeneficiaryController {
	
	@Autowired
	private BFLLoggerUtilExt logger;
	
	@Autowired
	BeneficiaryServiceImpl beneficiaryServiceImpl;

	private static final String CLASSNAME = BeneficiaryController.class.getSimpleName();

	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER , Role.CUSTOMER })
	@ApiOperation(value = "Save Beneficiary", notes = "Save Beneficiary against a tranche", httpMethod = "POST")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header")})
	@ApiResponses(value = {
			@ApiResponse(code = 201, message = "Beneficiary details saved successfully", response = BeneficiaryDetails.class, responseContainer = "List"),
			@ApiResponse(code = 400, message = "Bad request", response = ErrorBean.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
	@CrossOrigin
	@PostMapping("/v1/vridhiintegration/tranches/{tranchekey}/beneficiaries")
	public ResponseEntity<List<BeneficiaryDetails>> saveBeneficiary(@PathVariable("tranchekey") @NotBlank(message = "tranchekey cannot be null or empty") Long trancheKey ,@RequestBody List<BeneficiaryDetails> beneficiaryDetails){
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "start saveBeneficiary for tranche:"+trancheKey +" request:"+beneficiaryDetails);
		List<BeneficiaryDetails> beneficiaryDetailsList = beneficiaryServiceImpl.saveBeneficiaries(trancheKey,beneficiaryDetails);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "end saveBeneficiary for tranche:"+trancheKey +" response:"+beneficiaryDetailsList);
		return new ResponseEntity<>(beneficiaryDetailsList,HttpStatus.CREATED);
	}
	
	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER , Role.CUSTOMER })
	@ApiOperation(value = "Update Beneficiary", notes = "Update beneficiary details against a tranche", httpMethod = "PUT")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header")})
	@ApiResponses(value = {
			@ApiResponse(code = 200, message = "Beneficiary details updated successfully", response = BeneficiaryDetails.class,responseContainer = "List"),
			@ApiResponse(code = 400, message = "Bad request", response = ErrorBean.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 404, message = "Not Found", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
	@CrossOrigin
	@PutMapping("/v1/vridhiintegration/tranches/{tranchekey}/beneficiaries")
	public ResponseEntity<List<BeneficiaryDetails>> updateBeneficiary(@PathVariable("tranchekey") @NotBlank(message = "tranchekey cannot be null or empty") Long trancheKey,
			@RequestBody List<BeneficiaryDetails> beneficiaryDetails){
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "start updateBeneficiary for tranche:"+trancheKey +" request:"+beneficiaryDetails);
		List<BeneficiaryDetails> beneficiaryDetailsList = beneficiaryServiceImpl.updateBeneficiaries(trancheKey, beneficiaryDetails);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "end updateBeneficiary for tranche:"+trancheKey +" response:"+beneficiaryDetailsList);
		return new ResponseEntity<>(beneficiaryDetailsList, HttpStatus.OK);
	}
	
	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER, Role.CUSTOMER  })
	@ApiOperation(value = "Delete Beneficiary", notes = "Delete beneficiary against a tranche", httpMethod = "DELETE")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header")})
	@ApiResponses(value = {
			@ApiResponse(code = 204, message = "Beneficiary deleted successfully"),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 404, message = "Not Found", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
	@CrossOrigin
	@DeleteMapping("/v1/vridhiintegration/tranches/{tranchekey}/beneficiaries/{beneficiarykey}")
	public ResponseEntity<HttpStatus> deleteBeneficiary(@PathVariable("tranchekey") Long trancheKey, @PathVariable("beneficiarykey") Long beneficiaryKey){
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "start deleteBeneficiary for tranche:"+trancheKey+" beneficiary:"+beneficiaryKey);
		beneficiaryServiceImpl.deleteBeneficiary(trancheKey,beneficiaryKey);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "end deleteBeneficiary for tranche:"+trancheKey+" beneficiary:"+beneficiaryKey);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}
	
	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER , Role.CUSTOMER })
	@ApiOperation(value = "Get Beneficiaries", notes = "Get all beneficiaries against a tranche", httpMethod = "GET")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header")})
	@ApiResponses(value = {
			@ApiResponse(code = 200, message = "Beneficiary details retreived successfully", response = BeneficiaryDetails.class, responseContainer = "List"),
			@ApiResponse(code = 400, message = "Bad request", response = ErrorBean.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 404, message = "Not Found", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
	@CrossOrigin
	@GetMapping("/v1/vridhiintegration/tranches/{tranchekey}/beneficiaries")
	public ResponseEntity<List<BeneficiaryDetails>> getBeneficiaries(@PathVariable("tranchekey") Long trancheKey){
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "start getBeneficiary:"+trancheKey);
		List<BeneficiaryDetails> beneficiaryDetails = beneficiaryServiceImpl.getBeneficiaries(trancheKey);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "end getBeneficiary:"+trancheKey);
		return new ResponseEntity<>(beneficiaryDetails,HttpStatus.OK);
	}
}
