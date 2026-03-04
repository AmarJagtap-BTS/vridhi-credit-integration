package com.skaleup.credit.vridhi.bean;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

public class DdeFieldsBean {

	@NotNull(message="applicantType cannot be null")
	@NotEmpty(message="applicantType cannot be Empty")
	private String applicantType;

	@NotNull(message="appattrbkey cannot be null")
	@NotEmpty(message="appattrbkey cannot be Empty")
	private String appattrbkey;

	private String lstUpdatedDt;

	private String lstUpdatedBy;
	
	private String action;

	@Valid
	private DdeFields ddeFields;

	public String getApplicantType() {
		return applicantType;
	}

	public void setApplicantType(String applicantType) {
		this.applicantType = applicantType;
	}

	public String getAppattrbkey() {
		return appattrbkey;
	}

	public void setAppattrbkey(String appattrbkey) {
		this.appattrbkey = appattrbkey;
	}

	public String getLstUpdatedDt() {
		return lstUpdatedDt;
	}

	public void setLstUpdatedDt(String lstUpdatedDt) {
		this.lstUpdatedDt = lstUpdatedDt;
	}

	public String getLstUpdatedBy() {
		return lstUpdatedBy;
	}

	public void setLstUpdatedBy(String lstUpdatedBy) {
		this.lstUpdatedBy = lstUpdatedBy;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public DdeFields getDdeFields() {
		return ddeFields;
	}

	public void setDdeFields(DdeFields ddeFields) {
		this.ddeFields = ddeFields;
	}

}
