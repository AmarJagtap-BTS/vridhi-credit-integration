package com.skaleup.credit.vridhi.bean;

public class RepaymentScheduleAPIRequest {

	private AuthenticationBean AUTHENTICATION;
	private RepaymentScheduleBasicInfoBean BASICINFO;

	
	
	public RepaymentScheduleAPIRequest() {
		this.AUTHENTICATION = new AuthenticationBean();
		this.BASICINFO = new RepaymentScheduleBasicInfoBean();
	}

	public AuthenticationBean getAUTHENTICATION() {
		return AUTHENTICATION;
	}

	public void setAUTHENTICATION(AuthenticationBean aUTHENTICATION) {
		AUTHENTICATION = aUTHENTICATION;
	}

	public RepaymentScheduleBasicInfoBean getBASICINFO() {
		return BASICINFO;
	}

	public void setBASICINFO(RepaymentScheduleBasicInfoBean bASICINFO) {
		BASICINFO = bASICINFO;
	}

}
