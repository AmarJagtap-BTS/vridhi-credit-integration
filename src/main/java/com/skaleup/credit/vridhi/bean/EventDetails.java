package com.skaleup.credit.vridhi.bean;

import java.sql.Timestamp;

public class EventDetails {

	private String referenceId;
	private String evntType;
	private String evntBusinessDate;
	private String remarks;
	private String triggerSource;
	private Timestamp createddt;

	public String getReferenceId() {
		return referenceId;
	}

	public void setReferenceId(String referenceId) {
		this.referenceId = referenceId;
	}

	public String getEvntType() {
		return evntType;
	}

	public void setEvntType(String evntType) {
		this.evntType = evntType;
	}

	public String getEvntBusinessDate() {
		return evntBusinessDate;
	}

	public void setEvntBusinessDate(String evntBusinessDate) {
		this.evntBusinessDate = evntBusinessDate;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getTriggerSource() {
		return triggerSource;
	}

	public void setTriggerSource(String triggerSource) {
		this.triggerSource = triggerSource;
	}

	public Timestamp getCreateddt() {
		return createddt;
	}

	public void setCreateddt(Timestamp createddt) {
		this.createddt = createddt;
	}

	@Override
	public String toString() {
		return "EventDetails [referenceId=" + referenceId + ", evntType=" + evntType + ", evntBusinessDate="
				+ evntBusinessDate + ", remarks=" + remarks + ", triggerSource=" + triggerSource + "]";
	}

}
