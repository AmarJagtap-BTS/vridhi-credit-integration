package com.skaleup.credit.vridhi.bean;

import javax.validation.Valid;

public class CustomerDetailsRequestBean {

	private String customerId;
	
	private String stage;

	@Valid
	private LocationInfo locationInfo;

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public String getStage() {
		return stage;
	}

	public void setStage(String stage) {
		this.stage = stage;
	}

	public LocationInfo getLocationInfo() {
		return locationInfo;
	}

	public void setLocationInfo(LocationInfo locationInfo) {
		this.locationInfo = locationInfo;
	}

	@Override
	public String toString() {
		return "CustomerDetailsRequestBean [customerId=" + customerId + ", stage=" + stage + ", locationInfo="
				+ locationInfo + "]";
	}

}
