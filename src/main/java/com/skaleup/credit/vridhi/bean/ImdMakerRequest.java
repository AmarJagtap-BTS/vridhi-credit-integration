package com.skaleup.credit.vridhi.bean;

public class ImdMakerRequest {

	private AuthenticationBean AUTHENTICATION;
	private ImdMakerBasicInfoBean BASICINFO;

	public ImdMakerRequest() {
		this.AUTHENTICATION = new AuthenticationBean();
		this.BASICINFO = new ImdMakerBasicInfoBean();
	}

	public AuthenticationBean getAUTHENTICATION() {
		return AUTHENTICATION;
	}

	public void setAUTHENTICATION(AuthenticationBean aUTHENTICATION) {
		AUTHENTICATION = aUTHENTICATION;
	}

	public ImdMakerBasicInfoBean getBASICINFO() {
		return BASICINFO;
	}

	public void setBASICINFO(ImdMakerBasicInfoBean bASICINFO) {
		BASICINFO = bASICINFO;
	}

	@Override
	public String toString() {
		return "ImdMakerRequest [AUTHENTICATION=" + AUTHENTICATION + ", BASICINFO=" + BASICINFO + "]";
	}

}
