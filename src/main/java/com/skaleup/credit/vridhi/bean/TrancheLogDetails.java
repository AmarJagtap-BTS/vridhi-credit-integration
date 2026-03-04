package com.skaleup.credit.vridhi.bean;

import java.math.BigDecimal;
import java.util.Date;

public class TrancheLogDetails {
	private Long trancheLogDetKey;
	private Long trancheDetKey;
	private BigDecimal requestedAmt;
	private BigDecimal disbursalAmt;
	private Date disbursalDate;
	private BigDecimal feeAdjustedAmt;
	private String status;
	private String docId;
	private String remarks;
	private String currentOwner;
	private String previousOwner;
	private String trancheSource;
	private Boolean isTechnicalCompleted;

	public String getTrancheSource() {
		return trancheSource;
	}

	public void setTrancheSource(String trancheSource) {
		this.trancheSource = trancheSource;
	}

	public Boolean getIsTechnicalCompleted() {
		return isTechnicalCompleted;
	}

	public void setIsTechnicalCompleted(Boolean isTechnicalCompleted) {
		this.isTechnicalCompleted = isTechnicalCompleted;
	}

	public Long getTrancheLogDetKey() {
		return trancheLogDetKey;
	}

	public void setTrancheLogDetKey(Long trancheLogDetKey) {
		this.trancheLogDetKey = trancheLogDetKey;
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

	public BigDecimal getFeeAdjustedAmt() {
		return feeAdjustedAmt;
	}

	public void setFeeAdjustedAmt(BigDecimal feeAdjustedAmt) {
		this.feeAdjustedAmt = feeAdjustedAmt;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getDocId() {
		return docId;
	}

	public void setDocId(String docId) {
		this.docId = docId;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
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

	@Override
	public String toString() {
		return "TrancheLogDetails [trancheLogDetKey=" + trancheLogDetKey + ", trancheDetKey=" + trancheDetKey
				+ ", requestedAmt=" + requestedAmt + ", disbursalAmt=" + disbursalAmt + ", disbursalDate="
				+ disbursalDate + ", feeAdjustedAmt=" + feeAdjustedAmt + ", status=" + status + ", docId=" + docId
				+ ", remarks=" + remarks + ", currentOwner=" + currentOwner + ", previousOwner=" + previousOwner
				+ ", trancheSource=" + trancheSource + ", isTechnicalCompleted=" + isTechnicalCompleted + "]";
	}

}
