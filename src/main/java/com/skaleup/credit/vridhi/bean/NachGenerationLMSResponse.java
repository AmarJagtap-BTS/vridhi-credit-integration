package com.skaleup.credit.vridhi.bean;

import com.google.gson.annotations.SerializedName;

public class NachGenerationLMSResponse {
	@SerializedName("STATUS")
	private String status;
	@SerializedName("MESSAGE")
	private String message;
	@SerializedName("RESPONSE")
	private NachGenerationResponse nachGenerationResponse;
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public NachGenerationResponse getNachGenerationResponse() {
		return nachGenerationResponse;
	}
	public void setNachGenerationResponse(NachGenerationResponse nachGenerationResponse) {
		this.nachGenerationResponse = nachGenerationResponse;
	}
	
}
