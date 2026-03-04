package com.skaleup.credit.vridhi.bean;

public class NewLoanAPIRequest {

	private AuthenticationBean AUTHENTICATION;
	private NewLoanBasicInfoBean BASICINFO;
	private String P_FORM60;

	public NewLoanAPIRequest() {
		this.AUTHENTICATION = new AuthenticationBean();
		this.BASICINFO = new NewLoanBasicInfoBean();
		this.P_FORM60 = "";
	}

	public AuthenticationBean getAUTHENTICATION() {
		return AUTHENTICATION;
	}

	public void setAUTHENTICATION(AuthenticationBean aUTHENTICATION) {
		AUTHENTICATION = aUTHENTICATION;
	}

	public NewLoanBasicInfoBean getBASICINFO() {
		return BASICINFO;
	}

	public void setBASICINFO(NewLoanBasicInfoBean bASICINFO) {
		BASICINFO = bASICINFO;
	}

	public String getP_FORM60() {
		return P_FORM60;
	}

	public void setP_FORM60(String p_FORM60) {
		P_FORM60 = p_FORM60;
	}

	@Override
	public String toString() {
		return "NewLoanAPIRequest [AUTHENTICATION=" + AUTHENTICATION + ", BASICINFO=" + BASICINFO + ", P_FORM60="
				+ P_FORM60 + "]";
	}

}
