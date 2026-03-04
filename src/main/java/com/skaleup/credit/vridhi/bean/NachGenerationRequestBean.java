package com.skaleup.credit.vridhi.bean;

/**
 * @author trambakyesekar
 *
 */
public class NachGenerationRequestBean {
	private Long emandateRegKey;
	private String userKey;
	private String ipAddress;
	private String latitude;
	private String longitude;
	private String customerCode;
	private String nachRegStatus;
	private String umrn;
	private String nachStartDate;
	private String nachEndDate;
	private String bankAccountNo;
	private String ifscCode;
	private String applicationStage;
	public String getUserKey() {
		return userKey;
	}
	public void setUserKey(String userKey) {
		this.userKey = userKey;
	}
	public String getIpAddress() {
		return ipAddress;
	}
	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}
	public String getLatitude() {
		return latitude;
	}
	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}
	public String getLongitude() {
		return longitude;
	}
	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}
	public String getCustomerCode() {
		return customerCode;
	}
	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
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
	public String getApplicationStage() {
		return applicationStage;
	}
	public void setApplicationStage(String applicationStage) {
		this.applicationStage = applicationStage;
	}
	public Long getEmandateRegKey() {
		return emandateRegKey;
	}
	public void setEmandateRegKey(Long emandateRegKey) {
		this.emandateRegKey = emandateRegKey;
	}
	
}
