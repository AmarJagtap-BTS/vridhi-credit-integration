package com.skaleup.credit.vridhi.bean;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;

public class TrancheDetails {

	private Long trancheDetKey;
	private BigDecimal requestedAmt;
	private BigDecimal disbursalAmt;
	private Date disbursalDate;
	private BigDecimal feeAdjustedAmt;
	private String status;
	private String currentOwner;
	private String previousOwner;
	private String createdDt;
	private List<Remarks> remarks;
	private String disbursementDocId;
	private String loginDocId;
	private String businessDate;
	private Boolean isPaymentRelease;
	private String lastUpdatedDt;
	private String trancheSource;
	private Boolean isTechnicalCompleted;
	private List<TrancheVerificationDetailsRequest> verificationId;
	
	
	public List<TrancheVerificationDetailsRequest> getVerificationId() {
		return verificationId;
	}

	public void setVerificationId(List<TrancheVerificationDetailsRequest> verificationId) {
		this.verificationId = verificationId;
	}

	public Boolean getIsTechnicalCompleted() {
		return isTechnicalCompleted;
	}

	public void setIsTechnicalCompleted(Boolean isTechnicalCompleted) {
		this.isTechnicalCompleted = isTechnicalCompleted;
	}

	public String getTrancheSource() {
		return trancheSource;
	}

	public void setTrancheSource(String trancheSource) {
		this.trancheSource = trancheSource;
	}

	public Long getTrancheDetKey() {
		return trancheDetKey;
	}

	public void setTrancheDetKey(Long trancheDetKey) {
		this.trancheDetKey = trancheDetKey;
	}

	public BigDecimal getRequestedAmt() {
		return requestedAmt;
	}

	public void setRequestedAmt(BigDecimal requestedAmt) {
		this.requestedAmt = requestedAmt;
	}

	public BigDecimal getDisbursalAmt() {
		return disbursalAmt;
	}

	public void setDisbursalAmt(BigDecimal disbursalAmt) {
		this.disbursalAmt = disbursalAmt;
	}

	public Date getDisbursalDate() {
		return disbursalDate;
	}

	public void setDisbursalDate(Date disbursalDate) {
		this.disbursalDate = disbursalDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getCurrentOwner() {
		return currentOwner;
	}

	public void setCurrentOwner(String currentOwner) {
		this.currentOwner = currentOwner;
	}

	public String getPreviousOwner() {
		return previousOwner;
	}

	public void setPreviousOwner(String previousOwner) {
		this.previousOwner = previousOwner;
	}

	public String getCreatedDt() {
		return createdDt;
	}

	public void setCreatedDt(String createdDt) {
		this.createdDt = createdDt;
	}

	public List<Remarks> getRemarks() {
		return remarks;
	}

	public void setRemarks(List<Remarks> remarks) {
		this.remarks = remarks;
	}

	public String getDisbursementDocId() {
		return disbursementDocId;
	}

	public void setDisbursementDocId(String disbursementDocId) {
		this.disbursementDocId = disbursementDocId;
	}

	public String getLoginDocId() {
		return loginDocId;
	}

	public void setLoginDocId(String loginDocId) {
		this.loginDocId = loginDocId;
	}

	public String getBusinessDate() {
		return businessDate;
	}

	public void setBusinessDate(String businessDate) {
		this.businessDate = businessDate;
	}

	public Boolean getIsPaymentRelease() {
		return isPaymentRelease;
	}

	public void setIsPaymentRelease(Boolean isPaymentRelease) {
		this.isPaymentRelease = isPaymentRelease;
	}

	public String getLastUpdatedDt() {
		return lastUpdatedDt;
	}

	public void setLastUpdatedDt(String lastUpdatedDt) {
		this.lastUpdatedDt = lastUpdatedDt;
	}

	public BigDecimal getFeeAdjustedAmt() {
		return feeAdjustedAmt;
	}

	public void setFeeAdjustedAmt(BigDecimal feeAdjustedAmt) {
		this.feeAdjustedAmt = feeAdjustedAmt;
	}
	
	@Override
	public String toString() {
		return "TrancheDetails [trancheDetKey=" + trancheDetKey + ", requestedAmt=" + requestedAmt + ", disbursalAmt="
				+ disbursalAmt + ", disbursalDate=" + disbursalDate + ", feeAdjustedAmt=" + feeAdjustedAmt + ", status="
				+ status + ", currentOwner=" + currentOwner + ", previousOwner=" + previousOwner + ", createdDt="
				+ createdDt + ", remarks=" + remarks + ", disbursementDocId=" + disbursementDocId + ", loginDocId="
				+ loginDocId + ", businessDate=" + businessDate + ", isPaymentRelease=" + isPaymentRelease
				+ ", lastUpdatedDt=" + lastUpdatedDt + ", trancheSource=" + trancheSource + ", isTechnicalCompleted="
				+ isTechnicalCompleted + ", verificationId=" + verificationId + "]";
	}

}
