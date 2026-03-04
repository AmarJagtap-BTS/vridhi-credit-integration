package com.skaleup.credit.vridhi.bean;

import java.util.ArrayList;
import java.util.List;

public class BRELoanEligiblityDetailsResponse {

	private List<BRELoanEligiblityDetail> bRELoanEligiblityDetails = new ArrayList<>();
	private String finalLoanProgram;

	public List<BRELoanEligiblityDetail> getbRELoanEligiblityDetails() {
		return bRELoanEligiblityDetails;
	}

	public void setbRELoanEligiblityDetails(List<BRELoanEligiblityDetail> bRELoanEligiblityDetails) {
		this.bRELoanEligiblityDetails = bRELoanEligiblityDetails;
	}

	public String getFinalLoanProgram() {
		return finalLoanProgram;
	}

	public void setFinalLoanProgram(String finalLoanProgram) {
		this.finalLoanProgram = finalLoanProgram;
	}

	@Override
	public String toString() {
		return "BRELoanEligiblityDetailsResponse [bRELoanEligiblityDetails=" + bRELoanEligiblityDetails
				+ ", finalLoanProgram=" + finalLoanProgram + "]";
	}

}
