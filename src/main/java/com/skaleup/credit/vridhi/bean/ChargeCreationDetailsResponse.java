package com.skaleup.credit.vridhi.bean;

public class ChargeCreationDetailsResponse {

	private String status;

	private String message;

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

	@Override
	public String toString() {
		return "ChargeCreationDetailsResponse [status=" + status + ", message=" + message + "]";
	}

}
