package com.skaleup.credit.vridhi.bean;

import java.util.List;

public class FinancialHealthRequest {
	
	
	private String applicationid;
	private String applicationStatus;
	private String appCreationDate;
	private String schemeType;
	private String rejectedDate; 
	private String applicantType;
	private List<String> rejectionReasonlist;
	
	public List<String> getRejectionReasonlist() {
		return rejectionReasonlist;
	}
	public void setRejectionReasonlist(List<String> rejectionReasonlist) {
		this.rejectionReasonlist = rejectionReasonlist;
	}
	public String getApplicationid() {
		return applicationid;
	}
	public void setApplicationid(String applicationid) {
		this.applicationid = applicationid;
	}

	public String getApplicationStatus() {
		return applicationStatus;
	}
	public void setApplicationStatus(String applicationStatus) {
		this.applicationStatus = applicationStatus;
	}
	public String getAppCreationDate() {
		return appCreationDate;
	}
	public void setAppCreationDate(String appCreationDate) {
		this.appCreationDate = appCreationDate;
	}
	public String getSchemeType() {
		return schemeType;
	}
	public void setSchemeType(String schemeType) {
		this.schemeType = schemeType;
	}
	public String getRejectedDate() {
		return rejectedDate;
	}
	public void setRejectedDate(String rejectedDate) {
		this.rejectedDate = rejectedDate;
	}
	public String getApplicantType() {
		return applicantType;
	}
	public void setApplicantType(String applicantType) {
		this.applicantType = applicantType;
	}



	@Override
	public String toString() {
		return "FinancialHealthRequest [applicationid=" + applicationid + ", applicationStatus=" + applicationStatus
				+ ", appCreationDate=" + appCreationDate + ", schemeType=" + schemeType + ", rejectedDate="
				+ rejectedDate + ", applicantType=" + applicantType + ", rejectionReasonlist=" + rejectionReasonlist
				+ "]";
	}
	
	
}
