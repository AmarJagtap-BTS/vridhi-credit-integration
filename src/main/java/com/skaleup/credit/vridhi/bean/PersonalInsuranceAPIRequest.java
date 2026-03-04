package com.skaleup.credit.vridhi.bean;

public class PersonalInsuranceAPIRequest {

	private AuthenticationBean AUTHENTICATION;
	
	private PersonalInsuranceBasicInfo BASICINFO;

	public AuthenticationBean getAUTHENTICATION() {
		return AUTHENTICATION;
	}

	public void setAUTHENTICATION(AuthenticationBean aUTHENTICATION) {
		AUTHENTICATION = aUTHENTICATION;
	}

	public PersonalInsuranceBasicInfo getBASICINFO() {
		return BASICINFO;
	}

	public void setBASICINFO(PersonalInsuranceBasicInfo bASICINFO) {
		BASICINFO = bASICINFO;
	}
	
}
