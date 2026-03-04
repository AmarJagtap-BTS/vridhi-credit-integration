package com.skaleup.credit.vridhi.bean;

public class TrancheInfo {

	private Long tranchKey;
	private Boolean finalDisbursal;
	private String grossTrancheDisbursalAmount;
	private Boolean preEmiAsCharge;
	private Boolean principleRecoveryFlag;
	private String disbursalDate;

	public Boolean getFinalDisbursal() {
		return finalDisbursal;
	}

	public void setFinalDisbursal(Boolean finalDisbursal) {
		this.finalDisbursal = finalDisbursal;
	}

	public Long getTranchKey() {
		return tranchKey;
	}

	public void setTranchKey(Long tranchKey) {
		this.tranchKey = tranchKey;
	}
	
	@Override
	public String toString() {
		return "TrancheInfo [tranchKey=" + tranchKey + ", finalDisbursal=" + finalDisbursal + ", grossTrancheDisbursalAmount="
				+ grossTrancheDisbursalAmount + ", preEmiAsCharge=" + preEmiAsCharge + "]";
	}

	public Boolean getPreEmiAsCharge() {
		return preEmiAsCharge;
	}

	public void setPreEmiAsCharge(Boolean preEmiAsCharge) {
		this.preEmiAsCharge = preEmiAsCharge;
	}

	public String getGrossTrancheDisbursalAmount() {
		return grossTrancheDisbursalAmount;
	}

	public void setGrossTrancheDisbursalAmount(String grossTrancheDisbursalAmount) {
		this.grossTrancheDisbursalAmount = grossTrancheDisbursalAmount;
	}

	public Boolean getPrincipleRecoveryFlag() {
		return principleRecoveryFlag;
	}

	public void setPrincipleRecoveryFlag(Boolean principleRecoveryFlag) {
		this.principleRecoveryFlag = principleRecoveryFlag;
	}

	public String getDisbursalDate() {
		return disbursalDate;
	}

	public void setDisbursalDate(String disbursalDate) {
		this.disbursalDate = disbursalDate;
	}

}
