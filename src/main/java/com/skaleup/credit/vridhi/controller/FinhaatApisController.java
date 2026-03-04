package com.skaleup.credit.vridhi.controller;

import com.bajaj.markets.authentication.principal.Role;
import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.finhaat.*;
import com.skaleup.credit.vridhi.bean.*;
import com.skaleup.credit.vridhi.service.FinhaatApiIntegrationService;
import io.swagger.annotations.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.websocket.server.PathParam;
import java.util.List;

@RestController
public class FinhaatApisController {

    private static final String CLASS_NAME = FinhaatApisController.class.getCanonicalName();

    @Autowired
    private BFLLoggerUtilExt logger;

    @Autowired
    private FinhaatApiIntegrationService finhaatApiIntegrationService;

    @Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER })
    @ApiOperation(value = "Calculate Insurance Premium", notes = "Calculate Insurance Premium", httpMethod = "POST")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "Premium Calculated successfully", response = InsurancePremiumResonse.class),
            @ApiResponse(code = 400, message = "Bad request", response = ErrorBean.class),
            @ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
            @ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
            @ApiResponse(code = 422, message = "Unprocessable Entity", response = ErrorBean.class),
            @ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class),
    })
    @CrossOrigin
    @PostMapping(path = "/v1/vridhiintegration/applications/{applicationid}/calculatepremium", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> callCalculateInsurancePremimum(@RequestBody @Valid InsurancePremiumRequest insurancePremiunRequest, BindingResult bindingResult, @PathVariable("applicationid") String applicationId,
                                                            @PathParam(value = "insuranceCompanyCode") String insuranceCompanyCode, @RequestHeader HttpHeaders httpHeaders) {
        logger.debug(CLASS_NAME, BFLLoggerComponent.CONTROLLER, "Start method callCalculateInsurancePremimum, request - " + insurancePremiunRequest);

        if (bindingResult.hasFieldErrors()) {
            logger.error(CLASS_NAME, BFLLoggerComponent.CONTROLLER, "Invalid request body passed for callCalculateInsurancePremimum : "+insurancePremiunRequest);
            List<ObjectError> fieldErrors = bindingResult.getAllErrors();
            String errors = "";
            for(ObjectError objectError : fieldErrors) {
                errors += objectError.getDefaultMessage();
                errors += ", ";
            }
            throw new VridhiIntegrationServiceException(HttpStatus.UNPROCESSABLE_ENTITY, new ErrorBean(HttpStatus.UNPROCESSABLE_ENTITY.toString(), errors));
        }
        insurancePremiunRequest.setApplicationId(applicationId);
        InsurancePremiumResonse lifeInsurancePremiumResonse = finhaatApiIntegrationService.calculateInsurancePremimum(insurancePremiunRequest, insuranceCompanyCode, httpHeaders);
        logger.debug(CLASS_NAME, BFLLoggerComponent.CONTROLLER, "End method callCalculateInsurancePremimum() lifeInsurancePremiumResonse : "+lifeInsurancePremiumResonse);
        return new ResponseEntity<>(lifeInsurancePremiumResonse, HttpStatus.OK);
    }

    @Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER })
    @ApiOperation(value = "Create COI Life Insurance", notes = "Create COI Life Insurance", httpMethod = "POST")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "Life COI Creataed successfully", response = CreateLifeCoiResponse.class),
            @ApiResponse(code = 400, message = "Bad request", response = ErrorBean.class),
            @ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
            @ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
            @ApiResponse(code = 422, message = "Unprocessable Entity", response = ErrorBean.class),
            @ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class),
    })
    @CrossOrigin
    @PostMapping(path = "/v1/vridhiintegration/applications/{applicationid}/createcoilife", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> createCoiLifeInsurance(@RequestBody @Valid CreateCoiLifeRequest createCoiLifeRequest, BindingResult bindingResult,
                                                    @PathVariable("applicationid") String applicationId, @RequestHeader HttpHeaders httpHeaders) {

        logger.debug(CLASS_NAME, BFLLoggerComponent.CONTROLLER, "Start method createCoiLifeInsurance(), request - " + createCoiLifeRequest);

        if (bindingResult.hasFieldErrors()) {
            logger.error(CLASS_NAME, BFLLoggerComponent.CONTROLLER, "Invalid request body passed for createCoiLifeInsurance() : "+createCoiLifeRequest);
            List<ObjectError> fieldErrors = bindingResult.getAllErrors();
            String errors = "";
            for(ObjectError objectError : fieldErrors) {
                errors += objectError.getDefaultMessage();
                errors += ", ";
            }
            throw new VridhiIntegrationServiceException(HttpStatus.UNPROCESSABLE_ENTITY, new ErrorBean(HttpStatus.UNPROCESSABLE_ENTITY.toString(), errors));
        }
        createCoiLifeRequest.setApplicationId(applicationId);
        CreateLifeCoiResponse createLifeCoiResponse = finhaatApiIntegrationService.createCoiLifeInsurance(createCoiLifeRequest, httpHeaders);
        logger.debug(CLASS_NAME, BFLLoggerComponent.CONTROLLER, "End method createCoiLifeInsurance() createLifeCoiResponse : "+ createLifeCoiResponse);
        return new ResponseEntity<>(createLifeCoiResponse, HttpStatus.OK);
    }

    @Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER })
    @ApiOperation(value = "Create COI Assset Insurance", notes = "Create COI Assset Insurance", httpMethod = "POST")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "Asset COI Creataed successfully", response = CreateAssetCoiResponse.class),
            @ApiResponse(code = 400, message = "Bad request", response = ErrorBean.class),
            @ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
            @ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
            @ApiResponse(code = 422, message = "Unprocessable Entity", response = ErrorBean.class),
            @ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class),
    })
    @CrossOrigin
    @PostMapping(path = "/v1/vridhiintegration/applications/{applicationid}/createcoiasset", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> createCoiAssetInsurance(@RequestBody @Valid CreateCoiAssetRequest createCoiAssetRequest, BindingResult bindingResult,
                                                    @PathVariable("applicationid") String applicationId, @RequestHeader HttpHeaders httpHeaders) {

        logger.debug(CLASS_NAME, BFLLoggerComponent.CONTROLLER, "Start method createCoiAssetInsurance(), request - " + createCoiAssetRequest);

        if (bindingResult.hasFieldErrors()) {
            logger.error(CLASS_NAME, BFLLoggerComponent.CONTROLLER, "Invalid request body passed for createCoiAssetInsurance() : "+createCoiAssetRequest);
            List<ObjectError> fieldErrors = bindingResult.getAllErrors();
            String errors = "";
            for(ObjectError objectError : fieldErrors) {
                errors += objectError.getDefaultMessage();
                errors += ", ";
            }
            throw new VridhiIntegrationServiceException(HttpStatus.UNPROCESSABLE_ENTITY, new ErrorBean(HttpStatus.UNPROCESSABLE_ENTITY.toString(), errors));
        }
        createCoiAssetRequest.setApplicationId(applicationId);
        CreateAssetCoiResponse createAssetCoiResponse = finhaatApiIntegrationService.createCoiAssetInsurance(createCoiAssetRequest, httpHeaders);
        logger.debug(CLASS_NAME, BFLLoggerComponent.CONTROLLER, "End method createCoiAssetInsurance() createLifeCoiResponse : "+ createAssetCoiResponse);
        return new ResponseEntity<>(createAssetCoiResponse, HttpStatus.OK);
    }

    @Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER })
    @ApiOperation(value = "Create COI EMI Protect", notes = "Create COI EMI Protect", httpMethod = "POST")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "Create COI EMI Protect successfully", response = CreateCoiEmiProtectRequest.class),
            @ApiResponse(code = 400, message = "Bad request", response = ErrorBean.class),
            @ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
            @ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
            @ApiResponse(code = 422, message = "Unprocessable Entity", response = ErrorBean.class),
            @ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class),
    })
    @CrossOrigin
    @PostMapping(path = "/v1/vridhiintegration/applications/{applicationid}/createcoiemiprotect", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> createCoiEmiProtect(@RequestBody @Valid CreateCoiEmiProtectRequest createCoiEmiProtectRequest, BindingResult bindingResult,
                                                    @PathVariable("applicationid") String applicationId, @RequestHeader HttpHeaders httpHeaders) {

        logger.debug(CLASS_NAME, BFLLoggerComponent.CONTROLLER, "Start method createCoiEmiProtect(), request - " + createCoiEmiProtectRequest);

        if (bindingResult.hasFieldErrors()) {
            logger.error(CLASS_NAME, BFLLoggerComponent.CONTROLLER, "Invalid request body passed for createCoiEmiProtect() : "+createCoiEmiProtectRequest);
            List<ObjectError> fieldErrors = bindingResult.getAllErrors();
            String errors = "";
            for(ObjectError objectError : fieldErrors) {
                errors += objectError.getDefaultMessage();
                errors += ", ";
            }
            throw new VridhiIntegrationServiceException(HttpStatus.UNPROCESSABLE_ENTITY, new ErrorBean(HttpStatus.UNPROCESSABLE_ENTITY.toString(), errors));
        }
        createCoiEmiProtectRequest.setApplicationId(applicationId);
        CreateEmiProtectCoiResponse createEmiProtectCoiResponse = finhaatApiIntegrationService.createCoiEmiProtect(createCoiEmiProtectRequest, httpHeaders);
        logger.debug(CLASS_NAME, BFLLoggerComponent.CONTROLLER, "End method createCoiEmiProtect() createEmiProtectCoiResponse : "+ createEmiProtectCoiResponse);
        return new ResponseEntity<>(createEmiProtectCoiResponse, HttpStatus.OK);
    }

    @Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER })
    @ApiOperation(value = "Cancel COI API", notes = "Cancel COI API", httpMethod = "POST")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "COI cancel successfully", response = CancelCoiResaponse.class),
            @ApiResponse(code = 400, message = "Bad request", response = ErrorBean.class),
            @ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
            @ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
            @ApiResponse(code = 422, message = "Unprocessable Entity", response = ErrorBean.class),
            @ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class),
    })
    @CrossOrigin
    @PostMapping(path = "/v1/vridhiintegration/applications/{applicationid}/cancelcoi", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> cancelCoi(@RequestBody @Valid CancelCoiRequest cancelCoiRequest, BindingResult bindingResult,
                                                     @PathVariable("applicationid") String applicationId, @RequestHeader HttpHeaders httpHeaders) {

        logger.debug(CLASS_NAME, BFLLoggerComponent.CONTROLLER, "Start method calcelCoi(), request - " + cancelCoiRequest);

        if (bindingResult.hasFieldErrors()) {
            logger.error(CLASS_NAME, BFLLoggerComponent.CONTROLLER, "Invalid request body passed for calcelCoi() : "+cancelCoiRequest);
            List<ObjectError> fieldErrors = bindingResult.getAllErrors();
            String errors = "";
            for(ObjectError objectError : fieldErrors) {
                errors += objectError.getDefaultMessage();
                errors += ", ";
            }
            throw new VridhiIntegrationServiceException(HttpStatus.UNPROCESSABLE_ENTITY, new ErrorBean(HttpStatus.UNPROCESSABLE_ENTITY.toString(), errors));
        }
        cancelCoiRequest.setApplicationId(applicationId);
        CancelCoiResaponse createAssetCoiResponse = finhaatApiIntegrationService.cancelCoi(cancelCoiRequest, httpHeaders);
        logger.debug(CLASS_NAME, BFLLoggerComponent.CONTROLLER, "End method calcelCoi() createLifeCoiResponse : "+ createAssetCoiResponse);
        return new ResponseEntity<>(createAssetCoiResponse, HttpStatus.OK);
    }

    @Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER })
    @ApiOperation(value = "Fetch COI Document API", notes = "Fetch COI Document API", httpMethod = "POST")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "Fetch COI Document successfully", response = CancelCoiResaponse.class),
            @ApiResponse(code = 400, message = "Bad request", response = ErrorBean.class),
            @ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
            @ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
            @ApiResponse(code = 422, message = "Unprocessable Entity", response = ErrorBean.class),
            @ApiResponse(code = 500, message = "Some internal error occurs", response = ErrorBean.class),
    })
    @CrossOrigin
    @PostMapping(path = "/v1/vridhiintegration/applications/{applicationid}/fetchcoidoc", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> fetchCoiDocument(@RequestBody @Valid FetchCoiDocumentRequest fetchCoiDocumentRequest, BindingResult bindingResult,
                                              @PathVariable("applicationid") String applicationId, @RequestHeader HttpHeaders httpHeaders) {

        logger.debug(CLASS_NAME, BFLLoggerComponent.CONTROLLER, "Start method fetchCoiDocument(), request - " + fetchCoiDocumentRequest);

        if (bindingResult.hasFieldErrors()) {
            logger.error(CLASS_NAME, BFLLoggerComponent.CONTROLLER, "Invalid request body passed for fetchCoiDocument() : "+fetchCoiDocumentRequest);
            List<ObjectError> fieldErrors = bindingResult.getAllErrors();
            String errors = "";
            for(ObjectError objectError : fieldErrors) {
                errors += objectError.getDefaultMessage();
                errors += ", ";
            }
            throw new VridhiIntegrationServiceException(HttpStatus.UNPROCESSABLE_ENTITY, new ErrorBean(HttpStatus.UNPROCESSABLE_ENTITY.toString(), errors));
        }
        fetchCoiDocumentRequest.setApplicationId(applicationId);
        DocUploadResObj docUploadResObj = finhaatApiIntegrationService.fetchDocumentResponse(fetchCoiDocumentRequest, applicationId, httpHeaders);
        logger.debug(CLASS_NAME, BFLLoggerComponent.CONTROLLER, "End method fetchCoiDocument() docUploadResObj : "+ docUploadResObj);
        return new ResponseEntity<>(docUploadResObj, HttpStatus.OK);
    }
}