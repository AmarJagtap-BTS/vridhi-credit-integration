package com.skaleup.credit.vridhi.bean;

import java.math.BigDecimal;
import java.util.List;

public class LosDisbursementDataBean {

	private BigDecimal grossdisbursementamount;
	private BigDecimal grossdisbursedamount;
	private String dateOfDisbursement;
	
	private String applicationid;
	private String applicationStatus;
	private String appCreationDate;
	private String schemeType;
	private String rejectedDate; 
	private String applicantType;
	private String prospectCode;
	private String insuranceAmount;
	private List<String> rejectionReasonlist;
	
	
	
	
	

	public List<String> getRejectionReasonlist() {
		return rejectionReasonlist;
	}
	public void setRejectionReasonlist(List<String> rejectionReasonlist) {
		this.rejectionReasonlist = rejectionReasonlist;
	}
	public String getInsuranceAmount() {
		return insuranceAmount;
	}
	public void setInsuranceAmount(String insuranceAmount) {
		this.insuranceAmount = insuranceAmount;
	}
	public String getProspectCode() {
		return prospectCode;
	}
	public void setProspectCode(String prospectCode) {
		this.prospectCode = prospectCode;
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
	public BigDecimal getGrossdisbursementamount() {
		return grossdisbursementamount;
	}
	public void setGrossdisbursementamount(BigDecimal grossdisbursementamount) {
		this.grossdisbursementamount = grossdisbursementamount;
	}
	public BigDecimal getGrossdisbursedamount() {
		return grossdisbursedamount;
	}
	public void setGrossdisbursedamount(BigDecimal grossdisbursedamount) {
		this.grossdisbursedamount = grossdisbursedamount;
	}
	public String getDateOfDisbursement() {
		return dateOfDisbursement;
	}
	public void setDateOfDisbursement(String dateOfDisbursement) {
		this.dateOfDisbursement = dateOfDisbursement;
	}
	@Override
	public String toString() {
		return "LosDisbursementDataBean [grossdisbursementamount=" + grossdisbursementamount + ", grossdisbursedamount="
				+ grossdisbursedamount + ", dateOfDisbursement=" + dateOfDisbursement + ", applicationid="
				+ applicationid + ", applicationStatus=" + applicationStatus + ", appCreationDate=" + appCreationDate
				+ ", schemeType=" + schemeType + ", rejectedDate=" + rejectedDate + ", applicantType=" + applicantType
				+ ", prospectCode=" + prospectCode + ", insuranceAmount=" + insuranceAmount + ", rejectionReasonlist="
				+ rejectionReasonlist + "]";
	}
}
