package com.skaleup.credit.vridhi.bean.dialer;

import com.fasterxml.jackson.annotation.JsonProperty;

public class InitiateCallResponse {

	private String success;
	private String message;

	@JsonProperty("call_id")
	private String callId;

	public String getSuccess() {
		return success;
	}

	public InitiateCallResponse setSuccess(String success) {
		this.success = success;
		return this;
	}

	public String getMessage() {
		return message;
	}

	public InitiateCallResponse setMessage(String message) {
		this.message = message;
		return this;
	}

	public String getCallId() {
		return callId;
	}

	public InitiateCallResponse setCallId(String callId) {
		this.callId = callId;
		return this;
	}

	@Override
	public String toString() {
		return "InitiateCallResponse [success=" + success + ", message=" + message + ", callId=" + callId + "]";
	}

}
