package com.skaleup.credit.vridhi.bean;

public class CreateCustomerResponse {

	private String status;
	private String message;
	private String customerId;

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

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	@Override
	public String toString() {
		return "CreateCustomerResponse [status=" + status + ", message=" + message + ", customerId=" + customerId + "]";
	}

}
