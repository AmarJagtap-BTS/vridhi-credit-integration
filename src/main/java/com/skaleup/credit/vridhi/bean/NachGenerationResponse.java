package com.skaleup.credit.vridhi.bean;

import com.google.gson.annotations.SerializedName;

public class NachGenerationResponse {
	@SerializedName("STATUS")
	private String status;
	@SerializedName("MESSAGE")
	private String message;
	@SerializedName("PROSPECTID")
	private String prospectId;
	@SerializedName("PROSPECTCODE")
	private String prospectCode;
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
	public String getProspectId() {
		return prospectId;
	}
	public void setProspectId(String prospectId) {
		this.prospectId = prospectId;
	}
	public String getProspectCode() {
		return prospectCode;
	}
	public void setProspectCode(String prospectCode) {
		this.prospectCode = prospectCode;
	}
}



