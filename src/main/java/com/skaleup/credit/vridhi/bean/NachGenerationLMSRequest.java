package com.skaleup.credit.vridhi.bean;

import com.google.gson.annotations.SerializedName;

public class NachGenerationLMSRequest {
	@SerializedName("AUTHENTICATION")
	private AuthenticationBean authentication;
	@SerializedName("BASICINFO")
	NachGenerationLMSInfo basicInfo;
	public AuthenticationBean getAuthenticationBean() {
		return authentication;
	}
	public void setAuthenticationBean(AuthenticationBean authentication) {
		this.authentication = authentication;
	}
	public NachGenerationLMSInfo getGenerationLMSInfo() {
		return basicInfo;
	}
	public void setGenerationLMSInfo(NachGenerationLMSInfo generationLMSInfo) {
		this.basicInfo = generationLMSInfo;
	}
	
}
