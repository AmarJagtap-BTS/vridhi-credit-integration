package com.skaleup.credit.vridhi.bean;

public class CustomerSwapResponseBean {
	
	private String status;
	private String message;
	private String prospectCode;
	private String oldApplicantCode;
	private String newApplicantCode;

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

	public String getProspectCode() {
		return prospectCode;
	}

	public void setProspectCode(String prospectCode) {
		this.prospectCode = prospectCode;
	}

	public String getOldApplicantCode() {
		return oldApplicantCode;
	}

	public void setOldApplicantCode(String oldApplicantCode) {
		this.oldApplicantCode = oldApplicantCode;
	}

	public String getNewApplicantCode() {
		return newApplicantCode;
	}

	public void setNewApplicantCode(String newApplicantCode) {
		this.newApplicantCode = newApplicantCode;
	}

	@Override
	public String toString() {
		return "CustomerSwapResponseBean [status=" + status + ", message=" + message + ", prospectCode=" + prospectCode
				+ ", oldApplicantCode=" + oldApplicantCode + ", newApplicantCode=" + newApplicantCode + "]";
	}

}
