package com.skaleup.credit.vridhi.bean;

import java.util.ArrayList;
import java.util.List;

public class PdeRequest {
	private String applicationId;
	private List<PdeData> pdeData = new ArrayList<>();
	private List<PdeBankDetails> bankDetails;
	private LocationInfo locationInfo;

	public String getApplicationId() {
		return applicationId;
	}

	public void setApplicationId(String applicationId) {
		this.applicationId = applicationId;
	}

	public List<PdeData> getPdeData() {
		return pdeData;
	}

	public void setPdeData(List<PdeData> pdeData) {
		this.pdeData = pdeData;
	}

	public List<PdeBankDetails> getBankDetails() {
		return bankDetails;
	}

	public void setBankDetails(List<PdeBankDetails> bankDetails) {
		this.bankDetails = bankDetails;
	}

	public LocationInfo getLocationInfo() {
		return locationInfo;
	}

	public void setLocationInfo(LocationInfo locationInfo) {
		this.locationInfo = locationInfo;
	}

	@Override
	public String toString() {
		return "PdeRequest [applicationId=" + applicationId + ", pdeData=" + pdeData + ", bankDetails=" + bankDetails
				+ ", locationInfo=" + locationInfo + "]";
	}

}
