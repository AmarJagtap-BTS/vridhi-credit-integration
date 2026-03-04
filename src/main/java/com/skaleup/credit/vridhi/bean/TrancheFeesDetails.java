package com.skaleup.credit.vridhi.bean;

import java.math.BigDecimal;

public class TrancheFeesDetails {
	private Long trancheFeeDetKey;
	private Long trancheDetKey;
	private Long feeId;
	private BigDecimal feeAmount;
	private Integer feeStatus;
	private String lmsReceiptId;

	public Long getTrancheFeeDetKey() {
		return trancheFeeDetKey;
	}

	public void setTrancheFeeDetKey(Long trancheFeeDetKey) {
		this.trancheFeeDetKey = trancheFeeDetKey;
	}

	public Long getTrancheDetKey() {
		return trancheDetKey;
	}

	public void setTrancheDetKey(Long trancheDetKey) {
		this.trancheDetKey = trancheDetKey;
	}

	public Long getFeeId() {
		return feeId;
	}

	public void setFeeId(Long feeId) {
		this.feeId = feeId;
	}
	
	public BigDecimal getFeeAmount() {
		return feeAmount;
	}

	public void setFeeAmount(BigDecimal feeAmount) {
		this.feeAmount = feeAmount;
	}

	public Integer getFeeStatus() {
		return feeStatus;
	}

	public void setFeeStatus(Integer feeStatus) {
		this.feeStatus = feeStatus;
	}

	public String getLmsReceiptId() {
		return lmsReceiptId;
	}

	public void setLmsReceiptId(String lmsReceiptId) {
		this.lmsReceiptId = lmsReceiptId;
	}

	@Override
	public String toString() {
		return "TrancheFeesDetails [trancheFeeDetKey=" + trancheFeeDetKey + ", trancheDetKey=" + trancheDetKey
				+ ", feeId=" + feeId + ", feeAmount=" + feeAmount + ", feeStatus=" + feeStatus + ", lmsReceiptId="
				+ lmsReceiptId + "]";
	}

}
