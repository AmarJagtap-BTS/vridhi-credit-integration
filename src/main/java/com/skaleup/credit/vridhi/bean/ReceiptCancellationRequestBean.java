package com.skaleup.credit.vridhi.bean;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

public class ReceiptCancellationRequestBean {

	@NotNull(message = "ReceiptNo cannot be null")
	private String lmsReceiptId;

	@NotNull(message = "Remarks cannot be null")
	@NotEmpty(message = "Remarks cannot be Empty")
	private String remarks;

	@Valid
	private String stage;

	@Valid
	private LocationInfo locationInfo;

	public String getLmsReceiptId() {
		return lmsReceiptId;
	}

	public void setLmsReceiptId(String lmsReceiptId) {
		this.lmsReceiptId = lmsReceiptId;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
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
		return "ReceiptCancellationRequestBean [lmsReceiptId=" + lmsReceiptId + ", remarks=" + remarks + ", stage="
				+ stage + ", locationInfo=" + locationInfo + "]";
	}

}