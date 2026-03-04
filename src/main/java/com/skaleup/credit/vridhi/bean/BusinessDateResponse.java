package com.skaleup.credit.vridhi.bean;

public class BusinessDateResponse {

	private String status;
	private String statusMessage;

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getStatusMessage() {
		return statusMessage;
	}

	public void setStatusMessage(String statusMessage) {
		this.statusMessage = statusMessage;
	}

	@Override
	public String toString() {
		return "BusinessDateResponse [status=" + status + ", statusMessage=" + statusMessage + "]";
	}

}
