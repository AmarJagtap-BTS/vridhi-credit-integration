package com.skaleup.credit.vridhi.bean.bhn;

import com.fasterxml.jackson.annotation.JsonProperty;

public class LoginRequest {
	
	@JsonProperty("client_id")
	private String clientId;
	
	@JsonProperty("client_secret")
	private String clientSecret;

	public String getClientId() {
		return clientId;
	}

	public LoginRequest setClientId(String clientId) {
		this.clientId = clientId;
		return this;
	}

	public String getClientSecret() {
		return clientSecret;
	}

	public LoginRequest setClientSecret(String clientSecret) {
		this.clientSecret = clientSecret;
		return this;
	}
	
	

}
