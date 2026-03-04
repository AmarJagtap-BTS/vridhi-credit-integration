package com.skaleup.credit.vridhi.bean;

public class AssetInsuranceAPIRequest {

	private AuthenticationBean AUTHENTICATION;
	
	private AssetInsuranceBasicInfo BASICINFO;

	public AuthenticationBean getAUTHENTICATION() {
		return AUTHENTICATION;
	}

	public void setAUTHENTICATION(AuthenticationBean aUTHENTICATION) {
		AUTHENTICATION = aUTHENTICATION;
	}

	public AssetInsuranceBasicInfo getBASICINFO() {
		return BASICINFO;
	}

	public void setBASICINFO(AssetInsuranceBasicInfo bASICINFO) {
		BASICINFO = bASICINFO;
	}
	
	
}
