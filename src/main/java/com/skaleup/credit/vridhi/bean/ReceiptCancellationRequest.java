package com.skaleup.credit.vridhi.bean;

public class ReceiptCancellationRequest {

	private AuthenticationBean AUTHENTICATION;

	private ReceiptCancellationBasicInfoBean BASICINFO;

	public ReceiptCancellationRequest() {
		this.AUTHENTICATION = new AuthenticationBean();
		this.BASICINFO = new ReceiptCancellationBasicInfoBean();
	}

	public AuthenticationBean getAUTHENTICATION() {
		return AUTHENTICATION;
	}

	public void setAUTHENTICATION(AuthenticationBean aUTHENTICATION) {
		AUTHENTICATION = aUTHENTICATION;
	}

	public ReceiptCancellationBasicInfoBean getBASICINFO() {
		return BASICINFO;
	}

	public void setBASICINFO(ReceiptCancellationBasicInfoBean bASICINFO) {
		BASICINFO = bASICINFO;
	}

	@Override
	public String toString() {
		return "ReceiptCancellationRequest [AUTHENTICATION=" + AUTHENTICATION + ", BASICINFO=" + BASICINFO + "]";
	}

}
