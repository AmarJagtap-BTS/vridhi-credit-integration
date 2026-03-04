package com.skaleup.credit.vridhi.bean;

import java.math.BigDecimal;
import java.util.List;

public class StatusDetails {

	private String status;
	private BigDecimal feeAdjustedAmt;
	private List<Remarks> remarks;
	private String disbursementDocId;
	private String loginDocId;
	private Boolean isPaymentRelease;

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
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

	public Boolean getIsPaymentRelease() {
		return isPaymentRelease;
	}

	public void setIsPaymentRelease(Boolean isPaymentRelease) {
		this.isPaymentRelease = isPaymentRelease;
	}

	@Override
	public String toString() {
		return "StatusDetails [status=" + status + ", feeAdjustedAmt=" + feeAdjustedAmt + ", remarks=" + remarks
				+ ", disbursementDocId=" + disbursementDocId + ", loginDocId=" + loginDocId + ", isPaymentRelease="
				+ isPaymentRelease + "]";
	}

	public BigDecimal getFeeAdjustedAmt() {
		return feeAdjustedAmt;
	}

	public void setFeeAdjustedAmt(BigDecimal feeAdjustedAmt) {
		this.feeAdjustedAmt = feeAdjustedAmt;
	}

}
