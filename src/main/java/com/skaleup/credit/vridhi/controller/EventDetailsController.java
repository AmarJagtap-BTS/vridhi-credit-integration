package com.skaleup.credit.vridhi.controller;


import com.bajaj.markets.authentication.principal.Role;
import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.ErrorBean;
import com.skaleup.credit.vridhi.bean.EventDetails;
import com.skaleup.credit.vridhi.bean.EventDetailsResponse;
import com.skaleup.credit.vridhi.bean.InsuranceDetailsResponse;
import com.skaleup.credit.vridhi.model.EventDetail;
import com.skaleup.credit.vridhi.model.InsuranceDetails;
import com.skaleup.credit.vridhi.service.EventDetailsService;
import com.skaleup.credit.vridhi.service.InsuranceDetailsService;
import io.swagger.annotations.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
public class EventDetailsController {
    @Autowired
    BFLLoggerUtilExt logger;

    @Autowired
    private EventDetailsService eventDetailsService;

    private static final String CLASSNAME = EventDetailsController.class.getCanonicalName();

    @Secured(value = { Role.EMPLOYEE, Role.PSEUDO_VERIFIED_CUSTOMER })
    @ApiOperation(value = "get Application status details.", notes = "get Application status details", httpMethod = "GET")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "authtoken", required = true, dataType = "string", paramType = "header"), })
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Application status details Fetched Successfully ", response = InsuranceDetails.class),
            @ApiResponse(code = 401, message = "Unauthenticated", response = ErrorBean.class),
            @ApiResponse(code = 403, message = "Unauthorized", response = ErrorBean.class),
            @ApiResponse(code = 404, message = "details not found", response = ErrorBean.class),
            @ApiResponse(code = 422, message = "Invalid input parameters", response = ErrorBean.class),
            @ApiResponse(code = 500, message = "Some internal error occured", response = ErrorBean.class), })
    @CrossOrigin
    @GetMapping(path = "/v1/vridhiintegration/credit/application/{applicationid}/applicationstatus", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getApplicationStatus(@PathVariable("applicationid") Long applicationid) {
        logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "Start method getApplicationStatus()");
        EventDetailsResponse eventDetails = eventDetailsService.getApplicationStatus(applicationid);
        logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "End method getApplicationStatus()");
        return new ResponseEntity<>(eventDetails, HttpStatus.OK);
    }



}
