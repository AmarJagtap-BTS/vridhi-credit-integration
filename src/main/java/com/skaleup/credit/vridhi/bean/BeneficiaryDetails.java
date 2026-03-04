package com.skaleup.credit.vridhi.bean;

import java.math.BigDecimal;

public class BeneficiaryDetails {
	private Long beneficiaryDetKey;
	private Long trancheDetKey;
	private String beneficiaryName;
	private String beneficiaryType;
	private String disbursementMode;
	private BigDecimal netAmount;
	private String accHolderName;
	private String lenderName;
	private String accNumber;
	private String ifscCode;
	private Long appAttrbKey;

	public Long getBeneficiaryDetKey() {
		return beneficiaryDetKey;
	}

	public void setBeneficiaryDetKey(Long beneficiaryDetKey) {
		this.beneficiaryDetKey = beneficiaryDetKey;
	}

	public Long getTrancheDetKey() {
		return trancheDetKey;
	}

	public void setTrancheDetKey(Long trancheDetKey) {
		this.trancheDetKey = trancheDetKey;
	}

	public String getBeneficiaryName() {
		return beneficiaryName;
	}

	public void setBeneficiaryName(String beneficiaryName) {
		this.beneficiaryName = beneficiaryName;
	}

	public String getBeneficiaryType() {
		return beneficiaryType;
	}

	public void setBeneficiaryType(String beneficiaryType) {
		this.beneficiaryType = beneficiaryType;
	}

	public String getDisbursementMode() {
		return disbursementMode;
	}

	public void setDisbursementMode(String disbursementMode) {
		this.disbursementMode = disbursementMode;
	}

	public BigDecimal getNetAmount() {
		return netAmount;
	}

	public void setNetAmount(BigDecimal netAmount) {
		this.netAmount = netAmount;
	}

	public String getAccHolderName() {
		return accHolderName;
	}

	public void setAccHolderName(String accHolderName) {
		this.accHolderName = accHolderName;
	}

	public String getLenderName() {
		return lenderName;
	}

	public void setLenderName(String lenderName) {
		this.lenderName = lenderName;
	}

	public String getAccNumber() {
		return accNumber;
	}

	public void setAccNumber(String accNumber) {
		this.accNumber = accNumber;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	public Long getAppAttrbKey() {
		return appAttrbKey;
	}

	public void setAppAttrbKey(Long appAttrbKey) {
		this.appAttrbKey = appAttrbKey;
	}

	@Override
	public String toString() {
		return "BeneficiaryDetails [beneficiaryDetKey=" + beneficiaryDetKey + ", trancheDetKey=" + trancheDetKey
				+ ", beneficiaryName=" + beneficiaryName + ", beneficiaryType=" + beneficiaryType
				+ ", disbursementMode=" + disbursementMode + ", netAmount=" + netAmount + ", accHolderName="
				+ accHolderName + ", lenderName=" + lenderName + ", accNumber=" + accNumber + ", ifscCode=" + ifscCode
				+ ", appAttrbKey=" + appAttrbKey + "]";
	}

}
