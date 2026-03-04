package com.skaleup.credit.vridhi.bean;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

public class CustomerSwapRequestBean {

	@NotNull(message = "Old Customer ID cannot be null")
	@NotEmpty(message = "Old Customer ID cannot be Empty")
	private String oldCustomerId;

	@NotNull(message = "New Customer ID cannot be null")
	@NotEmpty(message = "New Customer ID cannot be Empty")
	private String newCustomerId;

	@NotNull(message = "Stage cannot be null")
	@NotEmpty(message = "Stage cannot be Empty")
	private String stage;

	@Valid
	private LocationInfo locationInfo;

	public String getOldCustomerId() {
		return oldCustomerId;
	}

	public void setOldCustomerId(String oldCustomerId) {
		this.oldCustomerId = oldCustomerId;
	}

	public String getNewCustomerId() {
		return newCustomerId;
	}

	public void setNewCustomerId(String newCustomerId) {
		this.newCustomerId = newCustomerId;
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
		return "CustomerSwapRequestBean [oldCustomerId=" + oldCustomerId + ", newCustomerId=" + newCustomerId
				+ ", stage=" + stage + ", locationInfo=" + locationInfo + "]";
	}
	
}
