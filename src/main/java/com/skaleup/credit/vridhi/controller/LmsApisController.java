package com.skaleup.credit.vridhi.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bajaj.markets.authentication.principal.Role;
import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.ApplicationInformationBean;
import com.skaleup.credit.vridhi.bean.AssetInsuranceRequestBean;
import com.skaleup.credit.vridhi.bean.AssetInsuranceResponseBean;
import com.skaleup.credit.vridhi.bean.ChargeCreationDetailsResponse;
import com.skaleup.credit.vridhi.bean.ChargeCreationRequestBean;
import com.skaleup.credit.vridhi.bean.CreateCustomerResponse;
import com.skaleup.credit.vridhi.bean.CustomerCreateSwapResponse;
import com.skaleup.credit.vridhi.bean.CustomerDetailsRequestBean;
import com.skaleup.credit.vridhi.bean.CustomerDetailsResponseBean;
import com.skaleup.credit.vridhi.bean.CustomerSwapRequestBean;
import com.skaleup.credit.vridhi.bean.CustomerSwapResponseBean;
import com.skaleup.credit.vridhi.bean.DocumentDetailsResponseBean;
import com.skaleup.credit.vridhi.bean.DocumentRequestBean;
import com.skaleup.credit.vridhi.bean.ErrorBean;
import com.skaleup.credit.vridhi.bean.FinancialHealthRequestBean;
import com.skaleup.credit.vridhi.bean.GetEmiDetailsWithDueDays;
import com.skaleup.credit.vridhi.bean.GetEmiRequestBean;
import com.skaleup.credit.vridhi.bean.ImdMakerRequestbean;
import com.skaleup.credit.vridhi.bean.ImdResponse;
import com.skaleup.credit.vridhi.bean.NachGenerationRequestBean;
import com.skaleup.credit.vridhi.bean.NachGenerationResponseBean;
import com.skaleup.credit.vridhi.bean.NewLoanResponse;
import com.skaleup.credit.vridhi.bean.PaymentDetailsResponseBean;
import com.skaleup.credit.vridhi.bean.PaymentHistoryRequestBean;
import com.skaleup.credit.vridhi.bean.PdeRequest;
import com.skaleup.credit.vridhi.bean.PersonalInsuranceRequestBean;
import com.skaleup.credit.vridhi.bean.PersonalInsuranceResponseBean;
import com.skaleup.credit.vridhi.bean.ReceiptCancellationRequestBean;
import com.skaleup.credit.vridhi.bean.ReceiptCancellationResponseBean;
import com.skaleup.credit.vridhi.bean.RepaymentScheduleRequestBean;
import com.skaleup.credit.vridhi.bean.RepaymentScheduleResponseBean;
import com.skaleup.credit.vridhi.bean.RpsDetailsResponse;
import com.skaleup.credit.vridhi.bean.RpsRequestBean;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;
import com.skaleup.credit.vridhi.service.LmsApiIntegrationService;

import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

@RestController
public class LmsApisController {

	@Autowired
	private BFLLoggerUtilExt logger;

	@Autowired
	private LmsApiIntegrationService lmsApiIntegrationService;

	private static final String CLASSNAME = LmsApisController.class.getCanonicalName();

	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER })
	@ApiOperation(value = "LMS New Loan API", notes = "LMS New Loan API", httpMethod = "POST")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 201, message = "New Loan details saved successfully", response = NewLoanResponse.class),
			@ApiResponse(code = 400, message = "Bad request", response = ErrorBean.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 422, message = "Unprocessable Entity", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class),
			@ApiResponse(code = 412, message = "Precondition Failed", response = ErrorBean.class),
			})
	@CrossOrigin
	@PostMapping(path = "/v1/vridhiintegration/applications/{applicationid}/loan", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> saveNewLoanDetails(@RequestBody @Valid ApplicationInformationBean applicationInformationBean, BindingResult bindingResult,@PathVariable("applicationid") String applicationId,
			@RequestHeader HttpHeaders httpHeaders) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "Start method saveNewLoanDetails, request - " + applicationInformationBean);
		
		if (bindingResult.hasFieldErrors()) {
			logger.error(CLASSNAME, BFLLoggerComponent.CONTROLLER, "Invalid request body passed for saveNewLoanDetails : "+applicationInformationBean);
			List<ObjectError> fieldErrors = bindingResult.getAllErrors();
			String errors = "";
			for(ObjectError objectError : fieldErrors) {
				errors += objectError.getDefaultMessage();
				errors += ", ";
			}
			throw new VridhiIntegrationServiceException(HttpStatus.UNPROCESSABLE_ENTITY, new ErrorBean(HttpStatus.UNPROCESSABLE_ENTITY.toString(), errors));
		}
		applicationInformationBean.setApplicationId(applicationId);
		NewLoanResponse newLoanResponse = lmsApiIntegrationService.saveNewLoanDetails(applicationInformationBean ,httpHeaders);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "End method saveNewLoanDetails()");
		return new ResponseEntity<>(newLoanResponse, HttpStatus.OK);
	}
	
	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER,Role.B2BPARTNER })
	@ApiOperation(value = "LMS IMD maker API", notes = "LMS IMD maker API", httpMethod = "POST")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 201, message = "Imd maker details saved successfully", response = NewLoanResponse.class),
			@ApiResponse(code = 400, message = "Bad request", response = ErrorBean.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 422, message = "Unprocessable Entity", response = ErrorBean.class),
			@ApiResponse(code = 412, message = "Precondition Failed", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), 
			})
	@CrossOrigin
	@PostMapping(path = "/v1/vridhiintegration/applications/{applicationid}/imd", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> saveImdMaker(@RequestBody @Valid ImdMakerRequestbean imdMakerRequestBean, BindingResult bindingResult, @PathVariable("applicationid") Long applicationId,
			@RequestHeader HttpHeaders httpHeaders) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "Start method saveImdMakerDetails(), request - " + imdMakerRequestBean);
		
		if (bindingResult.hasFieldErrors()) {
			logger.error(CLASSNAME, BFLLoggerComponent.CONTROLLER, "Invalid request body passed for application : "+applicationId);
			List<ObjectError> fieldErrors = bindingResult.getAllErrors();
			String errors = "";
			for(ObjectError objectError : fieldErrors) {
				errors += objectError.getDefaultMessage();
				errors += ", ";
			}
			throw new VridhiIntegrationServiceException(HttpStatus.UNPROCESSABLE_ENTITY, new ErrorBean(HttpStatus.UNPROCESSABLE_ENTITY.toString(), errors));
		}
		ImdResponse imdResponse = lmsApiIntegrationService.saveImdMakerDetails(imdMakerRequestBean, applicationId, httpHeaders);
		
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "End method saveImdMakerDetails(), request - " + imdResponse);
		return new ResponseEntity<>(imdResponse, HttpStatus.CREATED);
	}

	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER,Role.B2BPARTNER })
	@ApiOperation(value = "LMS IMD maker API", notes = "LMS IMD maker API", httpMethod = "POST")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 201, message = "Imd maker details saved successfully", response = NewLoanResponse.class),
			@ApiResponse(code = 400, message = "Bad request", response = ErrorBean.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 422, message = "Unprocessable Entity", response = ErrorBean.class),
			@ApiResponse(code = 412, message = "Precondition Failed", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class),
	})

	@CrossOrigin
	@PostMapping(path = "/v2/vridhiintegration/applications/{prospectcode}/imd", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> saveImdMakerUsingProspectCode(@RequestBody @Valid ImdMakerRequestbean imdMakerRequestBean, BindingResult bindingResult, @PathVariable("prospectcode") String prospectcode,
										  @RequestHeader HttpHeaders httpHeaders) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "Start method saveImdMakerDetails(), request - " + imdMakerRequestBean);

		if (bindingResult.hasFieldErrors()) {
			logger.error(CLASSNAME, BFLLoggerComponent.CONTROLLER, "Invalid request body passed for prospectcode : "+prospectcode);
			List<ObjectError> fieldErrors = bindingResult.getAllErrors();
			String errors = "";
			for(ObjectError objectError : fieldErrors) {
				errors += objectError.getDefaultMessage();
				errors += ", ";
			}
			throw new VridhiIntegrationServiceException(HttpStatus.UNPROCESSABLE_ENTITY, new ErrorBean(HttpStatus.UNPROCESSABLE_ENTITY.toString(), errors));
		}
		ImdResponse imdResponse = lmsApiIntegrationService.saveImdMakerDetailsUsingProspectCode(imdMakerRequestBean, prospectcode, httpHeaders);

		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "End method saveImdMakerDetails(), request - " + imdResponse);
		return new ResponseEntity<>(imdResponse, HttpStatus.CREATED);
	}
		
	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER})
	@ApiOperation(value = "Get RPS details", notes = "Get RPS details", httpMethod = "POST")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 200, message = "RPS details fetched successfully", response = RpsDetailsResponse.class),
			@ApiResponse(code = 400, message = "Bad request", response = ErrorBean.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 412, message = "Precondition Failed", response = ErrorBean.class),
			@ApiResponse(code = 422, message = "Unprocessable Entity", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
	@CrossOrigin
	@PostMapping(path = "/v1/vridhiintegration/applications/{applicationid}/repaymentsummary", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> fetchRpsDetails(@RequestBody @Valid RpsRequestBean rpsRequestBean,BindingResult bindingResult, @PathVariable("applicationid") Long applicationId,
			@RequestParam(name = "module", required = true) String module, @RequestHeader HttpHeaders httpHeaders) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "Start method fetchRpsDetails()");
		if (bindingResult.hasFieldErrors()) {
			logger.error(CLASSNAME, BFLLoggerComponent.CONTROLLER, "Invalid request body passed for application : "+applicationId);
			List<ObjectError> fieldErrors = bindingResult.getAllErrors();
			String errors = "";
			for(ObjectError objectError : fieldErrors) {
				errors += objectError.getDefaultMessage();
				errors += ", ";
			}
			throw new VridhiIntegrationServiceException(HttpStatus.UNPROCESSABLE_ENTITY, new ErrorBean(HttpStatus.UNPROCESSABLE_ENTITY.toString(), errors));
		}
		RpsDetailsResponse rpsDetailsResponse = lmsApiIntegrationService.fetchRpsCalculatorDetails(rpsRequestBean, applicationId, module, httpHeaders);

		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "End controller fetchRpsDetails() - "+applicationId);
		return new ResponseEntity<>(rpsDetailsResponse, HttpStatus.OK);
	}
	
	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER })
	@ApiOperation(value = "Save Charge creation details", notes = "Save Charge creation details", httpMethod = "POST")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 200, message = "Charge creation details saved successfully", response = RpsDetailsResponse.class),
			@ApiResponse(code = 400, message = "Bad request", response = ErrorBean.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 422, message = "Unprocessable Entity", response = ErrorBean.class),
			@ApiResponse(code = 412, message = "Precondition Failed", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
	@CrossOrigin
	@PostMapping(path = "/v1/vridhiintegration/applications/{applicationid}/charges", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> saveChargeCreationDetails(@RequestBody @Valid ChargeCreationRequestBean chargeCreationRequestBean, BindingResult bindingResult,
			@PathVariable("applicationid") Long applicationId, @RequestHeader HttpHeaders httpHeaders) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "Start method saveChargeCreationDetails()");

		if (bindingResult.hasFieldErrors()) {
			logger.error(CLASSNAME, BFLLoggerComponent.CONTROLLER, "Invalid request body passed for application : "+applicationId);
			List<ObjectError> fieldErrors = bindingResult.getAllErrors();
			String errors = "";
			for(ObjectError objectError : fieldErrors) {
				errors += objectError.getDefaultMessage();
				errors += ", ";
			}
			throw new VridhiIntegrationServiceException(HttpStatus.UNPROCESSABLE_ENTITY, new ErrorBean(HttpStatus.UNPROCESSABLE_ENTITY.toString(), errors));
		}
		
		ChargeCreationDetailsResponse chargeCreationDetailsResponse = lmsApiIntegrationService.saveChargeCreationDetails(chargeCreationRequestBean,applicationId,httpHeaders);

		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "End method saveChargeCreationDetails()");
		return new ResponseEntity<>(chargeCreationDetailsResponse, HttpStatus.CREATED);
	}
	
	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER , Role.INTERNAL})
	@ApiOperation(value = "LMS Repayment Schedule API", notes = "LMS Repayment Schedule API", httpMethod = "POST")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 201, message = "Repayment Schedule fetched successfully", response = RepaymentScheduleResponseBean.class),
			@ApiResponse(code = 400, message = "Bad request", response = ErrorBean.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 422, message = "Unprocessable Entity", response = ErrorBean.class),
			@ApiResponse(code = 412, message = "Precondition Failed", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
	@CrossOrigin
	@PostMapping(path = "/v1/vridhiintegration/applications/{applicationid}/repaymentschedule", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> fetchRepaymentSchedule(@RequestBody @Valid RepaymentScheduleRequestBean repaymentScheduleRequestBean, BindingResult bindingResult, @PathVariable("applicationid") String applicationId,
			@RequestHeader HttpHeaders httpHeaders) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "Start method fetchRepaymentSchedule, request - " + repaymentScheduleRequestBean);
		
		if (bindingResult.hasFieldErrors()) {
			logger.error(CLASSNAME, BFLLoggerComponent.CONTROLLER, "Invalid request body passed for fetchRepaymentSchedule - "+repaymentScheduleRequestBean);
			List<ObjectError> fieldErrors = bindingResult.getAllErrors();
			String errors = "";
			for(ObjectError objectError : fieldErrors) {
				errors += objectError.getDefaultMessage();
				errors += ", ";
			}
			throw new VridhiIntegrationServiceException(HttpStatus.UNPROCESSABLE_ENTITY, new ErrorBean(HttpStatus.UNPROCESSABLE_ENTITY.toString(), errors));
		}
		repaymentScheduleRequestBean.setApplicationId(applicationId);
		RepaymentScheduleResponseBean newLoanResponse = lmsApiIntegrationService.fetchRepaymentSchedule(repaymentScheduleRequestBean, httpHeaders);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "End method fetchRepaymentSchedule()");
		return new ResponseEntity<>(newLoanResponse, HttpStatus.OK);

	}
	
	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER })
	@ApiOperation(value = "Personal insurance API", notes = "Personal insurance API", httpMethod = "POST")
	@ApiImplicitParams({
	@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
	@ApiResponse(code = 201, message = "Repayment Schedule fetched successfully", response = PersonalInsuranceResponseBean.class),
	@ApiResponse(code = 400, message = "Bad request", response = ErrorBean.class),
	@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
	@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
	@ApiResponse(code = 422, message = "Unprocessable Entity", response = ErrorBean.class),
	@ApiResponse(code = 412, message = "Precondition Failed", response = ErrorBean.class),
	@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
	@CrossOrigin
	@PostMapping(path = "/v1/vridhiintegration/applications/{applicationid}/personalinsurance", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> savePersonalInsurance(@RequestBody @Valid PersonalInsuranceRequestBean personalInsuranceRequestBean, BindingResult bindingResult, @PathVariable("applicationid") String applicationId,
			@RequestHeader HttpHeaders httpHeaders) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER,
				"Start method savePersonalInsurance(), request - " + personalInsuranceRequestBean);

		if (bindingResult.hasFieldErrors()) {
			logger.error(CLASSNAME, BFLLoggerComponent.CONTROLLER,
					"Invalid request body passed for saveInsurance - " + personalInsuranceRequestBean);
			List<ObjectError> fieldErrors = bindingResult.getAllErrors();
			String errors = "";
			for (ObjectError objectError : fieldErrors) {
				errors += objectError.getDefaultMessage();
				errors += ", ";
			}
			throw new VridhiIntegrationServiceException(HttpStatus.UNPROCESSABLE_ENTITY,
					new ErrorBean(HttpStatus.UNPROCESSABLE_ENTITY.toString(), errors));
		}
		PersonalInsuranceResponseBean personalInsuranceResponseBean = lmsApiIntegrationService
				.savePersonalInsuranceInfo(personalInsuranceRequestBean, applicationId, httpHeaders);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "End method savePersonalInsurance()");
		return new ResponseEntity<>(personalInsuranceResponseBean, HttpStatus.OK);

	}
	
	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER })
	@ApiOperation(value = "Asset insurance API", notes = "Asset insurance API", httpMethod = "POST")
	@ApiImplicitParams({
	@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
	@ApiResponse(code = 201, message = "Asset insurance added successfully", response = AssetInsuranceResponseBean.class),
	@ApiResponse(code = 400, message = "Bad request", response = ErrorBean.class),
	@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
	@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
	@ApiResponse(code = 422, message = "Unprocessable Entity", response = ErrorBean.class),
	@ApiResponse(code = 412, message = "Precondition Failed", response = ErrorBean.class),
	@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
	@CrossOrigin
	@PostMapping(path = "/v1/vridhiintegration/applications/{applicationid}/assetinsurance", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> saveAssetInsurance(@RequestBody @Valid AssetInsuranceRequestBean assetInsuranceRequestBean, BindingResult bindingResult, @PathVariable("applicationid") String applicationId,
			@RequestHeader HttpHeaders httpHeaders) {
		
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER,
				"Start method saveAssetInsurance(), request - " + assetInsuranceRequestBean);

		if (bindingResult.hasFieldErrors()) {
			logger.error(CLASSNAME, BFLLoggerComponent.CONTROLLER,
					"Invalid request body passed for saveInsurance - " + assetInsuranceRequestBean);
			List<ObjectError> fieldErrors = bindingResult.getAllErrors();
			String errors = "";
			for (ObjectError objectError : fieldErrors) {
				errors += objectError.getDefaultMessage();
				errors += ", ";
			}
			throw new VridhiIntegrationServiceException(HttpStatus.UNPROCESSABLE_ENTITY,
					new ErrorBean(HttpStatus.UNPROCESSABLE_ENTITY.toString(), errors));
		}
		AssetInsuranceResponseBean personalInsuranceResponseBean = lmsApiIntegrationService
				.saveAssetInsuranceInfo(assetInsuranceRequestBean, applicationId, httpHeaders);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "End method saveAssetInsurance()");
		return new ResponseEntity<>(personalInsuranceResponseBean, HttpStatus.OK);

	}
	
	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER })
	@ApiOperation(value = "To Swap the Applicant", notes = "To Swap the Applicant", httpMethod = "POST")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 201, message = "Applicant Swapped successfully", response = CustomerSwapResponseBean.class),
			@ApiResponse(code = 400, message = "Bad request", response = ErrorBean.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 422, message = "Unprocessable Entity", response = ErrorBean.class),
			@ApiResponse(code = 412, message = "Precondition Failed", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
	@CrossOrigin
	@PostMapping(path = "/v1/vridhiintegration/applications/{applicationid}/customerswap", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> customerSwap(@RequestBody @Valid CustomerSwapRequestBean customerSwapRequestBean,
			BindingResult bindingResult, @PathVariable("applicationid") String applicationId,
			@RequestHeader HttpHeaders httpHeaders) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER,
				"Start method customerSwap(), request - " + customerSwapRequestBean);

		if (bindingResult.hasFieldErrors()) {
			logger.error(CLASSNAME, BFLLoggerComponent.CONTROLLER,
					"Invalid request body passed for customerSwap - " + customerSwapRequestBean);
			List<ObjectError> fieldErrors = bindingResult.getAllErrors();
			String errors = "";
			for (ObjectError objectError : fieldErrors) {
				errors += objectError.getDefaultMessage();
				errors += ", ";
			}
			throw new VridhiIntegrationServiceException(HttpStatus.UNPROCESSABLE_ENTITY,
					new ErrorBean(HttpStatus.UNPROCESSABLE_ENTITY.toString(), errors));
		}
		CustomerSwapResponseBean customerSwapResponseBean = lmsApiIntegrationService.customerSwap(applicationId,
				customerSwapRequestBean, httpHeaders);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "End method customerSwap()");
		return new ResponseEntity<>(customerSwapResponseBean, HttpStatus.OK);

	}
	
	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER })
	@ApiOperation(value = "Get Customer Details", notes = "Get Customer Details", httpMethod = "POST")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 201, message = "Customer Details fetched successfully", response = CustomerSwapResponseBean.class),
			@ApiResponse(code = 400, message = "Bad request", response = ErrorBean.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 422, message = "Unprocessable Entity", response = ErrorBean.class),
			@ApiResponse(code = 412, message = "Precondition Failed", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
	@CrossOrigin
	@PostMapping(path = "/v1/vridhiintegration/applications/{applicationid}/customerdetails", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getCustomerDetails(
			@RequestBody @Valid CustomerDetailsRequestBean customerDetailsRequestBean, BindingResult bindingResult,
			@PathVariable("applicationid") String applicationId, @RequestHeader HttpHeaders httpHeaders) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER,
				"Start method getCustomerDetails(), request - " + customerDetailsRequestBean);

		if (bindingResult.hasFieldErrors()) {
			logger.error(CLASSNAME, BFLLoggerComponent.CONTROLLER,
					"Invalid request body passed for getCustomerDetails - " + customerDetailsRequestBean);
			List<ObjectError> fieldErrors = bindingResult.getAllErrors();
			String errors = "";
			for (ObjectError objectError : fieldErrors) {
				errors += objectError.getDefaultMessage();
				errors += ", ";
			}
			throw new VridhiIntegrationServiceException(HttpStatus.UNPROCESSABLE_ENTITY,
					new ErrorBean(HttpStatus.UNPROCESSABLE_ENTITY.toString(), errors));
		}
		CustomerDetailsResponseBean customerDetailsResponseBean = lmsApiIntegrationService
				.getCustomerDetails(applicationId, customerDetailsRequestBean, httpHeaders);

		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "End method getCustomerDetails()");
		return new ResponseEntity<>(customerDetailsResponseBean, HttpStatus.OK);

	}
	
	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER })
	@ApiOperation(value = "LMS New Loan API", notes = "LMS New Loan API", httpMethod = "POST")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 201, message = "New Loan details saved successfully", response = NewLoanResponse.class),
			@ApiResponse(code = 400, message = "Bad request", response = ErrorBean.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 422, message = "Unprocessable Entity", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class),
			@ApiResponse(code = 412, message = "Precondition Failed", response = ErrorBean.class), })
	@CrossOrigin
	@PostMapping(path = "/v1/vridhiintegration/applications/{applicationid}/createCustomer", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> saveCreateCustomerDetails(
			@RequestBody @Valid ApplicationInformationBean applicationInformationBean, BindingResult bindingResult,
			@PathVariable("applicationid") String applicationId, @RequestHeader HttpHeaders httpHeaders) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER,
				"Start method saveCreateCustomerDetails, request - " + applicationInformationBean);

		if (bindingResult.hasFieldErrors()) {
			logger.error(CLASSNAME, BFLLoggerComponent.CONTROLLER,
					"Invalid request body passed for saveCreateCustomerDetails : " + applicationInformationBean);
			List<ObjectError> fieldErrors = bindingResult.getAllErrors();
			String errors = "";
			for (ObjectError objectError : fieldErrors) {
				errors += objectError.getDefaultMessage();
				errors += ", ";
			}
			throw new VridhiIntegrationServiceException(HttpStatus.UNPROCESSABLE_ENTITY,
					new ErrorBean(HttpStatus.UNPROCESSABLE_ENTITY.toString(), errors));
		}
		applicationInformationBean.setApplicationId(applicationId);
		CreateCustomerResponse createCustomerResponse = lmsApiIntegrationService
				.saveCreateCustomerDetails(applicationInformationBean, httpHeaders);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER,
				"End method saveCreateCustomerDetails() - " + createCustomerResponse);
		return new ResponseEntity<>(createCustomerResponse, HttpStatus.OK);
	}
	
	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER , Role.B2BPARTNER})
	@ApiOperation(value = "Cancel IMD", notes = "Cancel IMD API", httpMethod = "DELETE")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 200, message = "IMD status changed successfully", response = ReceiptCancellationResponseBean.class),
			@ApiResponse(code = 400, message = "Bad request", response = ErrorBean.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class) })
	@CrossOrigin
	@DeleteMapping(path = "/v1/vridhiintegration/applications/{applicationid}/imd", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<ReceiptCancellationResponseBean> cancelIMD(
			@RequestBody @Valid ReceiptCancellationRequestBean receiptCancellationRequestBean,
			BindingResult bindingResult, @PathVariable("applicationid") Long applicationId,
			@RequestHeader HttpHeaders httpHeaders) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "Start method cancelIMD,  for applicationId "
				+ applicationId + "for request - " + receiptCancellationRequestBean);

		if (bindingResult.hasFieldErrors()) {
			logger.error(CLASSNAME, BFLLoggerComponent.CONTROLLER,
					"Invalid request body passed for cancelIMD : " + receiptCancellationRequestBean);
			List<ObjectError> fieldErrors = bindingResult.getAllErrors();
			String errors = "";
			for (ObjectError objectError : fieldErrors) {
				errors += objectError.getDefaultMessage();
				errors += ", ";
			}
			throw new VridhiIntegrationServiceException(HttpStatus.UNPROCESSABLE_ENTITY,
					new ErrorBean(HttpStatus.UNPROCESSABLE_ENTITY.toString(), errors));
		}
		ReceiptCancellationResponseBean responseBean = lmsApiIntegrationService
				.cancelIMD(receiptCancellationRequestBean, applicationId, httpHeaders);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "End method cancelIMD,  for applicationId "
				+ applicationId + "for request - " + receiptCancellationRequestBean);
		return new ResponseEntity<>(responseBean, HttpStatus.OK);
	}

	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER })
	@ApiOperation(value = "Create swap Customer", notes = "Create swap Customer API", httpMethod = "POST")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 200, message = "Customer create and swap successfully",response = CustomerCreateSwapResponse.class),
			@ApiResponse(code = 400, message = "Bad request", response = ErrorBean.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class) })
	@CrossOrigin
	@PostMapping(path = "/v1/vridhiintegration/applications/{applicationid}/customercreateswap", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<CustomerCreateSwapResponse> callCustomerCreateAndSwapAPI(
			@RequestBody @Valid ApplicationInformationBean applicationInformationBean,
			BindingResult bindingResult, @PathVariable("applicationid") Long applicationId,
			@RequestHeader HttpHeaders httpHeaders) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER,
				"Start method callCustomerCreateAndSwapAPI, request - " + applicationInformationBean);

		if (bindingResult.hasFieldErrors()) {
			logger.error(CLASSNAME, BFLLoggerComponent.CONTROLLER,
					"Invalid request body passed for callCustomerCreateAndSwapAPI : " + applicationInformationBean);
			List<ObjectError> fieldErrors = bindingResult.getAllErrors();
			String errors = "";
			for (ObjectError objectError : fieldErrors) {
				errors += objectError.getDefaultMessage();
				errors += ", ";
			}
			throw new VridhiIntegrationServiceException(HttpStatus.UNPROCESSABLE_ENTITY,
					new ErrorBean(HttpStatus.UNPROCESSABLE_ENTITY.toString(), errors));
		}
		CustomerCreateSwapResponse customerCreateSwapResponse = lmsApiIntegrationService.callCustomerCreateAndSwapAPI(applicationInformationBean, applicationId, httpHeaders);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "End method callCustomerCreateAndSwapAPI() - ");
		return new ResponseEntity<>(customerCreateSwapResponse, HttpStatus.OK);
	}
	
	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER })
	@ApiOperation(value = "financial health fetched API", notes = "financial health fetched API", httpMethod = "GET")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 200, message = "Financial health fetched successfully",response = String.class),
			@ApiResponse(code = 400, message = "Bad request", response = ErrorBean.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class) })
	@CrossOrigin
	@PostMapping(path = "/v1/vridhiintegration/applications/{applicationid}/financialhealth", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<String> getFinancialHealth(
			@PathVariable("applicationid") Long applicationId,
			@RequestBody @Valid FinancialHealthRequestBean financialHealthRequestBean,
			@RequestHeader HttpHeaders httpHeaders) {

		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "Start method getfinancialhealth() -  + " +applicationId);
		String response = lmsApiIntegrationService.getFinancialHealth(financialHealthRequestBean, applicationId, httpHeaders);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "End method getfinancialhealth() - " + response);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
	
	
	
	
	
	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER })
	@ApiOperation(value = "Post disbursment edit", notes = "Post Post disbursment edit edit", httpMethod = "POST")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 200, message = "Post disbursment edit successfully",response = String.class),
			@ApiResponse(code = 400, message = "Bad request", response = ErrorBean.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class) })
	@CrossOrigin
	@PostMapping(path = "/v1/vridhiintegration/applications/{applicationid}/pde", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<String> postDisbursmentEdit(
			@RequestBody @Valid PdeRequest pdeRequest,
			BindingResult bindingResult, @PathVariable("applicationid") Long applicationId,
			@RequestHeader HttpHeaders httpHeaders) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER,
				"Start method postDisbursmentEdit, request - " + pdeRequest);

		if (bindingResult.hasFieldErrors()) {
			logger.error(CLASSNAME, BFLLoggerComponent.CONTROLLER,
					"Invalid request body passed for postDisbursmentEdit : " + pdeRequest);
			List<ObjectError> fieldErrors = bindingResult.getAllErrors();
			String errors = "";
			for (ObjectError objectError : fieldErrors) {
				errors += objectError.getDefaultMessage();
				errors += ", ";
			}
			throw new VridhiIntegrationServiceException(HttpStatus.UNPROCESSABLE_ENTITY,
					new ErrorBean(HttpStatus.UNPROCESSABLE_ENTITY.toString(), errors));
		}
		String pdeResponse = lmsApiIntegrationService.callPdeApi(pdeRequest, applicationId, httpHeaders);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "End method postDisbursmentEdit() - ");
		return new ResponseEntity<>(pdeResponse, HttpStatus.OK);
	}
	
	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER, Role.CUSTOMER })
	@ApiOperation(value = "financial health fetched API", notes = "financial health fetched API", httpMethod = "POST")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 200, message = "Financial health fetched successfully",response = String.class),
			@ApiResponse(code = 400, message = "Bad request", response = ErrorBean.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class) })
	@CrossOrigin
	@PostMapping(path = "/v1/vridhiintegration/applications/customerportal/financialhealth", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getFinancialHealthDetails(
			@RequestBody @Valid FinancialHealthRequestBean financialHealthRequestBean,
			@RequestHeader HttpHeaders httpHeaders) {

		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "Start method getfinancialhealth() -  + " +financialHealthRequestBean.getCustomerid());
		Object response = lmsApiIntegrationService.getFinancialHealthDetails(financialHealthRequestBean, httpHeaders);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "End method getfinancialhealth() - " + response);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
	
	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER, Role.CUSTOMER })
	@ApiOperation(value = "fetch payment details", notes = "To Swap the Applicant", httpMethod = "POST")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 201, message = "Payment history fetched successfully", response = CustomerSwapResponseBean.class),
			@ApiResponse(code = 400, message = "Bad request", response = ErrorBean.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 422, message = "Unprocessable Entity", response = ErrorBean.class),
			@ApiResponse(code = 412, message = "Precondition Failed", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
	@CrossOrigin
	@PostMapping(path = "/v1/vridhiintegration/applications/{applicationid}/paymenthistory", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> fetchPaymentHistory(@RequestBody @Valid PaymentHistoryRequestBean paymentHistoryRequestBean,
			BindingResult bindingResult, @PathVariable("applicationid") Long applicationId,
			@RequestHeader HttpHeaders httpHeaders) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER,
				"Start method fetchPaymentHistory(), request - " + paymentHistoryRequestBean);

		if (bindingResult.hasFieldErrors()) {
			logger.error(CLASSNAME, BFLLoggerComponent.CONTROLLER,
					"Invalid request body passed for fetchPaymentHistory - " + paymentHistoryRequestBean);
			List<ObjectError> fieldErrors = bindingResult.getAllErrors();
			String errors = "";
			for (ObjectError objectError : fieldErrors) {
				errors += objectError.getDefaultMessage();
				errors += ", ";
			}
			throw new VridhiIntegrationServiceException(HttpStatus.UNPROCESSABLE_ENTITY,
					new ErrorBean(HttpStatus.UNPROCESSABLE_ENTITY.toString(), errors));
		}
		PaymentDetailsResponseBean paymentDetailsResponseBean = lmsApiIntegrationService.getPaymentHistoryDetails(paymentHistoryRequestBean,applicationId, httpHeaders);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "End method fetchPaymentHistory()");
		return new ResponseEntity<>(paymentDetailsResponseBean, HttpStatus.OK);

	}
	
	
	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER, Role.CUSTOMER })
	@ApiOperation(value = "fetch emi details", notes = "To fetch emi details", httpMethod = "POST")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 201, message = "Emi details fetched successfully", response = CustomerSwapResponseBean.class),
			@ApiResponse(code = 400, message = "Bad request", response = ErrorBean.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 422, message = "Unprocessable Entity", response = ErrorBean.class),
			@ApiResponse(code = 412, message = "Precondition Failed", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
	@CrossOrigin
	@PostMapping(path = "/v1/vridhiintegration/applications/{applicationid}/getemidetails", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> fetchGetEMIDetails(@RequestBody @Valid GetEmiRequestBean getEmiRequestBean,
			BindingResult bindingResult, @PathVariable("applicationid") Long applicationId,
			@RequestHeader HttpHeaders httpHeaders) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER,
				"Start method fetchGetEMIDetails(), request - " + getEmiRequestBean);

		if (bindingResult.hasFieldErrors()) {
			logger.error(CLASSNAME, BFLLoggerComponent.CONTROLLER,
					"Invalid request body passed for fetchGetEMIDetails - " + getEmiRequestBean);
			List<ObjectError> fieldErrors = bindingResult.getAllErrors();
			String errors = "";
			for (ObjectError objectError : fieldErrors) {
				errors += objectError.getDefaultMessage();
				errors += ", ";
			}
			throw new VridhiIntegrationServiceException(HttpStatus.UNPROCESSABLE_ENTITY,
					new ErrorBean(HttpStatus.UNPROCESSABLE_ENTITY.toString(), errors));
		}
		GetEmiDetailsWithDueDays getEmiDetailsResponseBean = lmsApiIntegrationService.getEmiDetails(getEmiRequestBean,applicationId, httpHeaders);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "End method fetchGetEMIDetails()");
		return new ResponseEntity<>(getEmiDetailsResponseBean, HttpStatus.OK);

	}
	
/////DOCUMENT CALL
	
	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER, Role.CUSTOMER })
	@ApiOperation(value = "fetch Document details", notes = "To Swap the Applicant", httpMethod = "POST")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
	@ApiResponses(value = {
			@ApiResponse(code = 201, message = "Document history fetched successfully", response = CustomerSwapResponseBean.class),
			@ApiResponse(code = 400, message = "Bad request", response = ErrorBean.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 422, message = "Unprocessable Entity", response = ErrorBean.class),
			@ApiResponse(code = 412, message = "Precondition Failed", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
	@CrossOrigin
	@PostMapping(path = "/v1/vridhiintegration/applications/{applicationid}/documents", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> fetchDocument(@RequestBody @Valid DocumentRequestBean documentRequestBean,
			BindingResult bindingResult, @PathVariable("applicationid") Long applicationId,
			@RequestHeader HttpHeaders httpHeaders) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER,
				"Start method fetchDocument(), request - " + documentRequestBean);

		if (bindingResult.hasFieldErrors()) {
			logger.error(CLASSNAME, BFLLoggerComponent.CONTROLLER,
					"Invalid request body passed for fetchDocument - " + documentRequestBean);
			List<ObjectError> fieldErrors = bindingResult.getAllErrors();
			String errors = "";
			for (ObjectError objectError : fieldErrors) {
				errors += objectError.getDefaultMessage();
				errors += ", ";
			}
			throw new VridhiIntegrationServiceException(HttpStatus.UNPROCESSABLE_ENTITY,
					new ErrorBean(HttpStatus.UNPROCESSABLE_ENTITY.toString(), errors));
		}
		DocumentDetailsResponseBean documentDetailsResponseBean = lmsApiIntegrationService.getDocumentDetails(documentRequestBean,applicationId, httpHeaders);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "End method fetchDocument()");
		return new ResponseEntity<>(documentDetailsResponseBean, HttpStatus.OK);

	}
	
	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER, Role.CUSTOMER, Role.INTERNAL })
	@ApiOperation(value = "Nach generation", notes = "Nach generation", httpMethod = "POST")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header")})
	@ApiResponses(value = {
			@ApiResponse(code = 201, message = "Nach generated successfully", response = NachGenerationResponseBean.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 404, message = "Not Found", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
	@CrossOrigin
	@PostMapping(path = "/v1/vridhiintegration/applications/{applicationid}/nachgeneration", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<NachGenerationResponseBean> nachGeneration(@PathVariable("applicationid") String applicationId,
			@RequestBody NachGenerationRequestBean nachGenerationRequestBean) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "nachGeneration() start:" + applicationId);
		NachGenerationResponseBean nach = lmsApiIntegrationService.generateNach(applicationId, nachGenerationRequestBean);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "nachGeneration() start:" + applicationId);
		return new ResponseEntity<>(nach, HttpStatus.CREATED);
	}
	
}
