package com.skaleup.credit.vridhi.controller;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.BRELoanEligiblityDetailsResponse;
import com.skaleup.credit.vridhi.bean.CalculateEligibility;
import com.skaleup.credit.vridhi.service.impl.BreDroolsServiceImpl;

@RestController
public class BreDroolsController {
	
	@Autowired
	private BFLLoggerUtilExt logger;

	@Autowired
	private BreDroolsServiceImpl breDroolsServiceImpl;
	
	private static final String CLASSNAME = BreDroolsController.class.getCanonicalName();


	@PostMapping("/v1/vridhiintegration/applications/{applicationid}/eligibility")
	public ResponseEntity<BRELoanEligiblityDetailsResponse> calculateBreEligibilty(@RequestBody @Valid CalculateEligibility calculateEligibility,
			@PathVariable("applicationid") String applicationId, @RequestHeader HttpHeaders httpHeaders) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER,
				"Start method calculateBre, request - " + calculateEligibility);
		BRELoanEligiblityDetailsResponse bRELoanEligiblityDetailsResponse = breDroolsServiceImpl.getEligiblity(calculateEligibility, applicationId);
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "End method calculateEligibility()");
		return new ResponseEntity<>(bRELoanEligiblityDetailsResponse, HttpStatus.OK);
	}

}