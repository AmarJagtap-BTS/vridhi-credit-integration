package com.skaleup.credit.vridhi.bean;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

public class RpsRequestBean {
	
	@Valid
	private LocationInfo locationInfo;
	
	@NotNull(message="Loan amount cannot be null")
	@NotEmpty(message="Loan amount cannot be Empty")
	private String loanAmount;
	
	@NotNull(message="Roi cannot be null")
	@NotEmpty(message="Roi cannot be Empty")
	private String roi;
	
	@NotNull(message="Tenure cannot be null")
	@NotEmpty(message="Tenure cannot be Empty")
	private String tenure;
	
	@NotNull(message="Due day cannot be null")
	@NotEmpty(message="Due day cannot be Empty")
	private String dueDay;
	
	@NotNull(message="Disbursal date cannot be null")
	@NotEmpty(message="Disbursal date cannot be Empty")
	private String disbursalDate;
	
	@NotNull(message="Applicant attrb key cannot be null")
	private Long applicantUserAttrbKey;

	public LocationInfo getLocationInfo() {
		return locationInfo;
	}

	public void setLocationInfo(LocationInfo locationInfo) {
		this.locationInfo = locationInfo;
	}

	public String getLoanAmount() {
		return loanAmount;
	}

	public void setLoanAmount(String loanAmount) {
		this.loanAmount = loanAmount;
	}

	public String getRoi() {
		return roi;
	}

	public void setRoi(String roi) {
		this.roi = roi;
	}

	public String getTenure() {
		return tenure;
	}

	public void setTenure(String tenure) {
		this.tenure = tenure;
	}

	public String getDisbursalDate() {
		return disbursalDate;
	}

	public void setDisbursalDate(String disbursalDate) {
		this.disbursalDate = disbursalDate;
	}

	public String getDueDay() {
		return dueDay;
	}

	public void setDueDay(String dueDay) {
		this.dueDay = dueDay;
	}

	public Long getApplicantUserAttrbKey() {
		return applicantUserAttrbKey;
	}

	public void setApplicantUserAttrbKey(Long applicantUserAttrbKey) {
		this.applicantUserAttrbKey = applicantUserAttrbKey;
	}

	@Override
	public String toString() {
		return "RpsRequestBean [locationInfo=" + locationInfo + ", loanAmount=" + loanAmount + ", roi=" + roi
				+ ", tenure=" + tenure + ", dueDay=" + dueDay + ", disbursalDate=" + disbursalDate
				+ ", applicantUserAttrbKey=" + applicantUserAttrbKey + "]";
	}

}
