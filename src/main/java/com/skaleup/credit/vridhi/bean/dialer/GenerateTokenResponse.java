package com.skaleup.credit.vridhi.bean.dialer;

import com.fasterxml.jackson.annotation.JsonProperty;

public class GenerateTokenResponse {

	@JsonProperty("success")
	private Boolean success;

	@JsonProperty("access_token")
	private String accessToken;

	@JsonProperty("token_type")
	private String tokenType;

	@JsonProperty("expires_in")
	private Integer expiresIn;

	@JsonProperty("number_of_days_left")
	private Integer numberOfDaysLeft;

	@JsonProperty("message")
	private String message;

	@JsonProperty("login_failed_count")
	private Integer loginFailedCount;

	public Boolean isSuccess() {
		return success;
	}

	public GenerateTokenResponse setSuccess(Boolean success) {
		this.success = success;
		return this;
	}

	public String getAccessToken() {
		return accessToken;
	}

	public GenerateTokenResponse setAccessToken(String accessToken) {
		this.accessToken = accessToken;
		return this;
	}

	public String getTokenType() {
		return tokenType;
	}

	public GenerateTokenResponse setTokenType(String tokenType) {
		this.tokenType = tokenType;
		return this;
	}

	public Integer getExpiresIn() {
		return expiresIn;
	}

	public GenerateTokenResponse setExpiresIn(Integer expiresIn) {
		this.expiresIn = expiresIn;
		return this;
	}

	public Integer getNumberOfDaysLeft() {
		return numberOfDaysLeft;
	}

	public GenerateTokenResponse setNumberOfDaysLeft(Integer numberOfDaysLeft) {
		this.numberOfDaysLeft = numberOfDaysLeft;
		return this;
	}

	public String getMessage() {
		return message;
	}

	public GenerateTokenResponse setMessage(String message) {
		this.message = message;
		return this;
	}

	public Integer getLoginFailedCount() {
		return loginFailedCount;
	}

	public GenerateTokenResponse setLoginFailedCount(Integer loginFailedCount) {
		this.loginFailedCount = loginFailedCount;
		return this;
	}

	@Override
	public String toString() {
		return "GenerateTokenResponse [success=" + success + ", tokenType=" + tokenType
				+ ", expiresIn=" + expiresIn + ", numberOfDaysLeft=" + numberOfDaysLeft + ", message=" + message
				+ ", loginFailedCount=" + loginFailedCount + "]";
	}
	
	
}
