package com.skaleup.credit.vridhi.bean;

import javax.validation.Valid;

public class RepaymentScheduleRequestBean {

	private String applicationId;
	
	@Valid
	private LocationInfo locationInfo;

	public String getApplicationId() {
		return applicationId;
	}

	public void setApplicationId(String applicationId) {
		this.applicationId = applicationId;
	}

	public LocationInfo getLocationInfo() {
		return locationInfo;
	}

	public void setLocationInfo(LocationInfo locationInfo) {
		this.locationInfo = locationInfo;
	}

	@Override
	public String toString() {
		return "RepaymentScheduleRequestBean [applicationId=" + applicationId + ", locationInfo=" + locationInfo + "]";
	}

	
}
