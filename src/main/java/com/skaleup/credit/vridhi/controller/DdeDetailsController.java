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
import com.skaleup.credit.vridhi.bean.CopyOverDdeDetailsBean;
import com.skaleup.credit.vridhi.bean.DdeFieldsResponseBean;
import com.skaleup.credit.vridhi.bean.DdeSaveRequestBean;
import com.skaleup.credit.vridhi.bean.ErrorBean;
import com.skaleup.credit.vridhi.bean.StatusBean;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;
import com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant;
import com.skaleup.credit.vridhi.service.DdeDetailsService;

import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

@RestController
public class DdeDetailsController {

	@Autowired
	private BFLLoggerUtilExt logger;

	@Autowired
	private DdeDetailsService ddeDetailsService;

	private static final String CLASS_NAME = DdeDetailsController.class.getSimpleName();

	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_CUSTOMER, Role.PSEUDO_VERIFIED_CUSTOMER, Role.CUSTOMER,
			Role.PRINCIPAL , Role.B2BPARTNER})
	@ApiOperation(value = "Fetch DDE Details", notes = "Fetch DDE Details", httpMethod = "GET")
	@ApiImplicitParams(value = {
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header") })
	@ApiResponses(value = {
			@ApiResponse(code = 200, message = "Fetch DDE Details", response = DdeFieldsResponseBean.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 404, message = "Verification not found", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some technical error occurred", response = ErrorBean.class) })
	@GetMapping(path = "/v1/vridhiintegration/applications/{appattrbkey}/dde", produces = MediaType.APPLICATION_JSON_VALUE)
	@CrossOrigin
	public ResponseEntity<?> fetchDdeDetails(@PathVariable(name = "appattrbkey", required = true) String appAttrbKey,
			@RequestHeader HttpHeaders headers) {
		logger.debug(CLASS_NAME, BFLLoggerComponent.CONTROLLER,
				"Started fetchDdeDetails() method with appAttrbKey = " + appAttrbKey);
		DdeFieldsResponseBean ddeFieldsResponseBean = ddeDetailsService.fetchDdeDetails(appAttrbKey, headers);

		logger.debug(CLASS_NAME, BFLLoggerComponent.CONTROLLER,
				"Ended fetchDdeDetails() method with response -> " + ddeFieldsResponseBean);
		return new ResponseEntity<>(ddeFieldsResponseBean, HttpStatus.OK);
	}

	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_CUSTOMER, Role.PSEUDO_VERIFIED_CUSTOMER, Role.CUSTOMER,
			Role.PRINCIPAL })
	@ApiOperation(value = "Save DDE Details on search criteria", notes = "Save DDE Details", httpMethod = "PUT")
	@ApiImplicitParams(value = {
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header") })
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Save DDE Details", response = StatusBean.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 404, message = "Verification not found", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some technical error occurred", response = ErrorBean.class) })
	@PutMapping(path = "/v1/vridhiintegration/applications/{appattrbkey}/dde", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	@CrossOrigin
	public ResponseEntity<?> saveDdeDetails(@PathVariable(name = "appattrbkey", required = true) String appAttrbKey,
			@RequestParam(name = "action", required = true) String action,
			@RequestBody @Valid DdeSaveRequestBean ddeSaveRequestBean, BindingResult bindingResult,
			@RequestHeader HttpHeaders headers) {
		logger.debug(CLASS_NAME, BFLLoggerComponent.CONTROLLER,
				"Started saveDdeDetails method with appAttrbKey " + appAttrbKey);

		validateDdeSaveRequestBean(appAttrbKey, action, bindingResult);

		StatusBean statusBean = null;
		if (action.equalsIgnoreCase(VridhiIntegrationConstant.SAVE)
				|| action.equalsIgnoreCase(VridhiIntegrationConstant.SUBMIT)) {
			statusBean = ddeDetailsService.saveDdeDetails(ddeSaveRequestBean, appAttrbKey, action, headers);
		} else {
			logger.error(CLASS_NAME, BFLLoggerComponent.CONTROLLER, "Invalid action : " + action);
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
					new ErrorBean(HttpStatus.BAD_REQUEST.toString(), "Invalid Action"));
		}

		logger.debug(CLASS_NAME, BFLLoggerComponent.CONTROLLER,
				"Ended saveDdeDetails method  " + statusBean.getStatus());
		return new ResponseEntity<>(statusBean, HttpStatus.OK);
	}

	private void validateDdeSaveRequestBean(String appattrbkey, String action, BindingResult bindingResult) {
		if (bindingResult.hasFieldErrors()) {
			logger.error(CLASS_NAME, BFLLoggerComponent.CONTROLLER,
					"Invalid request body passed for appattrbkey : " + appattrbkey);
			List<ObjectError> fieldErrors = bindingResult.getAllErrors();
			String errors = "";
			if (action.equalsIgnoreCase(VridhiIntegrationConstant.SUBMIT)) {
				for (ObjectError objectError : fieldErrors) {
					errors = errors.concat(objectError.getDefaultMessage()).concat(", ");
				}
				logger.error(CLASS_NAME, BFLLoggerComponent.CONTROLLER, "Invalid request body passed for action : "
						+ VridhiIntegrationConstant.SUBMIT + ", Errors :" + errors);
				throw new VridhiIntegrationServiceException(HttpStatus.UNPROCESSABLE_ENTITY,
						new ErrorBean(HttpStatus.UNPROCESSABLE_ENTITY.toString(), errors));
			} else if (action.equalsIgnoreCase(VridhiIntegrationConstant.SAVE)) {
				for (ObjectError objectError : fieldErrors) {
					if (null != objectError.getCode()
							&& !(objectError.getCode().equals(VridhiIntegrationConstant.NOT_NULL)
									|| objectError.getCode().equals(VridhiIntegrationConstant.NOT_EMPTY))) {
						errors = errors.concat(objectError.getDefaultMessage()).concat(", ");
					}
				}
				if (!errors.equalsIgnoreCase("")) {
					logger.error(CLASS_NAME, BFLLoggerComponent.CONTROLLER, "Invalid request body passed for action : "
							+ VridhiIntegrationConstant.SAVE + ", Errors :" + errors);
					throw new VridhiIntegrationServiceException(HttpStatus.UNPROCESSABLE_ENTITY,
							new ErrorBean(HttpStatus.UNPROCESSABLE_ENTITY.toString(), errors));

				}
			}
		}
	}

	@Secured(value = { Role.EMPLOYEE, Role.PSEUDO_CUSTOMER, Role.PSEUDO_VERIFIED_CUSTOMER, Role.CUSTOMER,
			Role.PRINCIPAL })
	@ApiOperation(value = "Copy DDE Details", notes = "Copy DDE Details", httpMethod = "POST")
	@ApiImplicitParams(value = {
			@ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header") })
	@ApiResponses(value = { @ApiResponse(code = 201, message = "Copy DDE Details", response = String.class),
			@ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
			@ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
			@ApiResponse(code = 404, message = "Verification not found", response = ErrorBean.class),
			@ApiResponse(code = 500, message = "Some technical error occurred", response = ErrorBean.class) })
	@PostMapping(path = "/v1/vridhiintegration/dde/copy", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	@CrossOrigin
	public ResponseEntity<?> copyOverDdeDetails(@RequestBody CopyOverDdeDetailsBean ddeDetailsBean,
			BindingResult bindingResult, @RequestHeader HttpHeaders headers) {
		logger.debug(CLASS_NAME, BFLLoggerComponent.CONTROLLER,
				"Started copyOverDdeDetails method with application id " + ddeDetailsBean.getDestinationId());
		ddeDetailsService.copyOverDdeDetails(ddeDetailsBean, headers);
		logger.debug(CLASS_NAME, BFLLoggerComponent.CONTROLLER,
				"Ended copyOverDdeDetails with application id " + ddeDetailsBean.getDestinationId());
		return new ResponseEntity<>(HttpStatus.CREATED);
	}

}
