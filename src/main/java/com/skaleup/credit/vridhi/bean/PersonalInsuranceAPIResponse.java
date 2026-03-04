package com.skaleup.credit.vridhi.bean;

import java.util.List;

public class PersonalInsuranceAPIResponse {

	private String STATUS;
	
	private String MESSAGE;

	private ErrorResponse errorResponse;
	
	private List<PersonalInsuranceDetails> INSURANCE_DETAILS;

	public String getSTATUS() {
		return STATUS;
	}

	public void setSTATUS(String sTATUS) {
		STATUS = sTATUS;
	}

	public String getMESSAGE() {
		return MESSAGE;
	}

	public void setMESSAGE(String mESSAGE) {
		MESSAGE = mESSAGE;
	}

	public ErrorResponse getErrorResponse() {
		return errorResponse;
	}

	public void setErrorResponse(ErrorResponse errorResponse) {
		this.errorResponse = errorResponse;
	}

	public List<PersonalInsuranceDetails> getINSURANCE_DETAILS() {
		return INSURANCE_DETAILS;
	}

	public void setINSURANCE_DETAILS(List<PersonalInsuranceDetails> iNSURANCE_DETAILS) {
		INSURANCE_DETAILS = iNSURANCE_DETAILS;
	}
	
}
