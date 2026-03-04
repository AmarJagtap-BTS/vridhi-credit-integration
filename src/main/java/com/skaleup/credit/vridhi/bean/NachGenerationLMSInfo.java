package com.skaleup.credit.vridhi.bean;

import com.google.gson.annotations.SerializedName;

public class NachGenerationLMSInfo {
	@SerializedName("CUSTOMER_CODE")
	private String customerCode;
	@SerializedName("PROSPECT_CODE")
	private String prospectCode;
	@SerializedName("NACH_REG_STATUS")
	private String nachRegStatus;
	@SerializedName("UMRN")
	private String umrn;
	@SerializedName("NACH_START_DATE")
	private String nachStartDate;
	@SerializedName("NACH_END_DATE")
	private String nachEndDate;
	@SerializedName("BANK_ACCOUNT_NO")
	private String bankAccountNo;
	@SerializedName("IFSC_CODE")
	private String ifscCode;
	public String getCustomerCode() {
		return customerCode;
	}
	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}
	public String getProspectCode() {
		return prospectCode;
	}
	public void setProspectCode(String prospectCode) {
		this.prospectCode = prospectCode;
	}
	public String getNachRegStatus() {
		return nachRegStatus;
	}
	public void setNachRegStatus(String nachRegStatus) {
		this.nachRegStatus = nachRegStatus;
	}
	public String getUmrn() {
		return umrn;
	}
	public void setUmrn(String umrn) {
		this.umrn = umrn;
	}
	public String getNachStartDate() {
		return nachStartDate;
	}
	public void setNachStartDate(String nachStartDate) {
		this.nachStartDate = nachStartDate;
	}
	public String getNachEndDate() {
		return nachEndDate;
	}
	public void setNachEndDate(String nachEndDate) {
		this.nachEndDate = nachEndDate;
	}
	public String getBankAccountNo() {
		return bankAccountNo;
	}
	public void setBankAccountNo(String bankAccountNo) {
		this.bankAccountNo = bankAccountNo;
	}
	public String getIfscCode() {
		return ifscCode;
	}
	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}
	
}
