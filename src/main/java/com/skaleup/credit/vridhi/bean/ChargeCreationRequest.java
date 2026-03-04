package com.skaleup.credit.vridhi.bean;

import java.util.List;

public class ChargeCreationRequest {

	private AuthenticationBean AUTHENTICATION;

	private ChargeCreationBasicInfoBean BASICINFO;

	private List<ChargeDetails> CHARGE_DETAILS;

	public AuthenticationBean getAUTHENTICATION() {
		return AUTHENTICATION;
	}

	public void setAUTHENTICATION(AuthenticationBean aUTHENTICATION) {
		AUTHENTICATION = aUTHENTICATION;
	}

	public ChargeCreationBasicInfoBean getBASICINFO() {
		return BASICINFO;
	}

	public void setBASICINFO(ChargeCreationBasicInfoBean bASICINFO) {
		BASICINFO = bASICINFO;
	}

	public List<ChargeDetails> getCHARGE_DETAILS() {
		return CHARGE_DETAILS;
	}

	public void setCHARGE_DETAILS(List<ChargeDetails> cHARGE_DETAILS) {
		CHARGE_DETAILS = cHARGE_DETAILS;
	}

}
