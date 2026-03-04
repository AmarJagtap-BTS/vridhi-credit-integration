package com.skaleup.credit.vridhi.bean;

public class CustomerSwapApiRequestBean {

	private AuthenticationBean AUTHENTICATION;
	private CustomerSwapBasicInfoBean BASICINFO;

	public AuthenticationBean getAUTHENTICATION() {
		return AUTHENTICATION;
	}

	public void setAUTHENTICATION(AuthenticationBean aUTHENTICATION) {
		AUTHENTICATION = aUTHENTICATION;
	}

	public CustomerSwapBasicInfoBean getBASICINFO() {
		return BASICINFO;
	}

	public void setBASICINFO(CustomerSwapBasicInfoBean bASICINFO) {
		BASICINFO = bASICINFO;
	}

}
