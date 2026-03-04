package com.skaleup.credit.vridhi.bean;

public class CreateCustomerAPIRequest {

	private AuthenticationBean AUTHENTICATION;
	private CreateCustomerAPIApplicantDetails APPLICANT_DETAILS;

	public AuthenticationBean getAUTHENTICATION() {
		return AUTHENTICATION;
	}

	public void setAUTHENTICATION(AuthenticationBean aUTHENTICATION) {
		AUTHENTICATION = aUTHENTICATION;
	}

	public CreateCustomerAPIApplicantDetails getAPPLICANT_DETAILS() {
		return APPLICANT_DETAILS;
	}

	public void setAPPLICANT_DETAILS(CreateCustomerAPIApplicantDetails aPPLICANT_DETAILS) {
		APPLICANT_DETAILS = aPPLICANT_DETAILS;
	}

}
