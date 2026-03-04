package com.skaleup.credit.vridhi.bean;

public class CustomerDetailsApiRequest {

	private AuthenticationBean AUTHENTICATION;
	private CustomerDetailsBasicInfo BASICINFO;

	public AuthenticationBean getAUTHENTICATION() {
		return AUTHENTICATION;
	}

	public void setAUTHENTICATION(AuthenticationBean aUTHENTICATION) {
		AUTHENTICATION = aUTHENTICATION;
	}

	public CustomerDetailsBasicInfo getBASICINFO() {
		return BASICINFO;
	}

	public void setBASICINFO(CustomerDetailsBasicInfo bASICINFO) {
		BASICINFO = bASICINFO;
	}

}
