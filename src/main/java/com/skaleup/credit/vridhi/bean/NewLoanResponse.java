package com.skaleup.credit.vridhi.bean;

public class NewLoanResponse {

	private String applicationId;
	private String status;
	private String statusMessage;
	private String prospectCode;
	private String uniqueRequestId;

	public String getApplicationId() {
		return applicationId;
	}

	public void setApplicationId(String applicationId) {
		this.applicationId = applicationId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getProspectCode() {
		return prospectCode;
	}

	public void setProspectCode(String prospectCode) {
		this.prospectCode = prospectCode;
	}

	@Override
	public String toString() {
		return "NewLoanResponse [applicationId=" + applicationId + ", status=" + status + ", statusMessage="
				+ statusMessage + ", prospectCode=" + prospectCode + ", uniqueRequestId=" + uniqueRequestId + "]";
	}

	public String getStatusMessage() {
		return statusMessage;
	}

	public void setStatusMessage(String statusMessage) {
		this.statusMessage = statusMessage;
	}

	public String getUniqueRequestId() {
		return uniqueRequestId;
	}

	public void setUniqueRequestId(String uniqueRequestId) {
		this.uniqueRequestId = uniqueRequestId;
	}

}
