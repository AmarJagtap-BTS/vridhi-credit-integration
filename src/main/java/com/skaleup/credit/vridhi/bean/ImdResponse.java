package com.skaleup.credit.vridhi.bean;

import java.util.List;

public class ImdResponse {
	private String status;
	private String message;
	private List<ImdDetail>imdDetails;
	//private ChargeCreationDetailsResponse chargeCreationResponse;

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

	public List<ImdDetail> getImdDetails() {
		return imdDetails;
	}

	public void setImdDetails(List<ImdDetail> imdDetails) {
		this.imdDetails = imdDetails;
	}

	@Override
	public String toString() {
		return "ImdResponse [status=" + status + ", message=" + message + ", imdDetails=" + imdDetails + "]";
	}

//	public ChargeCreationDetailsResponse getChargeCreationResponse() {
//		return chargeCreationResponse;
//	}
//
//	public void setChargeCreationResponse(ChargeCreationDetailsResponse chargeCreationResponse) {
//		this.chargeCreationResponse = chargeCreationResponse;
//	}
	
}
