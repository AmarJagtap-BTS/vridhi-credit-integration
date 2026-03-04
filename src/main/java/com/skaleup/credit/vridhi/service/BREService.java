package com.skaleup.credit.vridhi.service;

import javax.validation.Valid;

import org.springframework.http.HttpHeaders;

import com.skaleup.credit.vridhi.bean.BRELoanEligiblityDetailsResponse;
import com.skaleup.credit.vridhi.bean.CalculateEligibility;

public interface BREService {

	BRELoanEligiblityDetailsResponse calculateEligibility(CalculateEligibility calculateEligibility,
			String applicationId, HttpHeaders httpHeaders);

}
