package com.skaleup.credit.vridhi.bean;

import java.util.List;

public class PdeLmsRequest {

	private AuthenticationBean AUTHENTICATION;
	private BasicInfo BASICINFO;
	private List<ApplicantDetails> APPLICANT_DETAILS;
	private Insurance INSURANCE;

	public AuthenticationBean getAUTHENTICATION() {
		return AUTHENTICATION;
	}

	public void setAUTHENTICATION(AuthenticationBean aUTHENTICATION) {
		AUTHENTICATION = aUTHENTICATION;
	}

	public BasicInfo getBASICINFO() {
		return BASICINFO;
	}

	public void setBASICINFO(BasicInfo bASICINFO) {
		BASICINFO = bASICINFO;
	}

	public List<ApplicantDetails> getAPPLICANT_DETAILS() {
		return APPLICANT_DETAILS;
	}

	public void setAPPLICANT_DETAILS(List<ApplicantDetails> aPPLICANT_DETAILS) {
		APPLICANT_DETAILS = aPPLICANT_DETAILS;
	}

	public Insurance getINSURANCE() {
		return INSURANCE;
	}

	public void setINSURANCE(Insurance iNSURANCE) {
		INSURANCE = iNSURANCE;
	}

	@Override
	public String toString() {
		return "PdeRequest [AUTHENTICATION=" + AUTHENTICATION + ", BASICINFO=" + BASICINFO + ", APPLICANT_DETAILS="
				+ APPLICANT_DETAILS + ", INSURANCE=" + INSURANCE + "]";
	}

}
