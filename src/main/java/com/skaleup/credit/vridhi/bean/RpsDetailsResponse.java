package com.skaleup.credit.vridhi.bean;

import java.util.List;

public class RpsDetailsResponse {

	private String status;

	private String message;

	private List<RpsCalculatorDetail> rpsDetails;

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

	public List<RpsCalculatorDetail> getRpsDetails() {
		return rpsDetails;
	}

	public void setRpsDetails(List<RpsCalculatorDetail> rpsDetails) {
		this.rpsDetails = rpsDetails;
	}

	@Override
	public String toString() {
		return "RpsDetailsResponse [status=" + status + ", message=" + message + ", rpsDetails=" + rpsDetails + "]";
	}

}
