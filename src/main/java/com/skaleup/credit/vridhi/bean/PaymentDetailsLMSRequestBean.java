package com.skaleup.credit.vridhi.bean;

public class PaymentDetailsLMSRequestBean {
private AuthenticationBean AUTHENTICATION;
	
	private ProspeCodeDetailsForPayment BASICINFO ;

	public AuthenticationBean getAUTHENTICATION() {
		return AUTHENTICATION;
	}

	public void setAUTHENTICATION(AuthenticationBean aUTHENTICATION) {
		AUTHENTICATION = aUTHENTICATION;
	}

	public ProspeCodeDetailsForPayment getBASICINFO() {
		return BASICINFO;
	}

	public void setBASICINFO(ProspeCodeDetailsForPayment bASICINFO) {
		BASICINFO = bASICINFO;
	}

	@Override
	public String toString() {
		return "PaymentDetailsLMSRequestBean [AUTHENTICATION=" + AUTHENTICATION + ", BASICINFO=" + BASICINFO + "]";
	}

	

	
	
	
}
