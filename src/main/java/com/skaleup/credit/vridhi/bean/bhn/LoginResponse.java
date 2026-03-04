package com.skaleup.credit.vridhi.bean.bhn;

import com.fasterxml.jackson.annotation.JsonProperty;

public class LoginResponse {

	private String token;

	@JsonProperty("token_type")
	private String tokenType;

	@JsonProperty("expires_in")
	private int expiresInMinutes;

	public String getToken() {
		return token;
	}

	public LoginResponse setToken(String token) {
		this.token = token;
		return this;
	}

	public String getTokenType() {
		return tokenType;
	}

	public LoginResponse setTokenType(String tokenType) {
		this.tokenType = tokenType;
		return this;
	}

	public int getExpiresInMinutes() {
		return expiresInMinutes;
	}

	public LoginResponse setExpiresInMinutes(int expiresInMinutes) {
		this.expiresInMinutes = expiresInMinutes;
		return this;
	}

}
