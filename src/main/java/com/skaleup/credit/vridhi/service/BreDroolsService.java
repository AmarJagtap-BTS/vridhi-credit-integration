package com.skaleup.credit.vridhi.service;

import com.skaleup.credit.vridhi.bean.BRELoanEligiblityDetailsResponse;
import com.skaleup.credit.vridhi.bean.CalculateEligibility;

public interface BreDroolsService {

	public BRELoanEligiblityDetailsResponse getEligiblity(CalculateEligibility calculateEligibility);
	
}
