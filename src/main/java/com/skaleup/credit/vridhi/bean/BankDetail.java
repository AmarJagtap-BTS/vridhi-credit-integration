package com.skaleup.credit.vridhi.bean;

public class BankDetail {

	private Long appAttrbKey;
	private Reference entityType;
	private String bankAccountNumber;
	private String ifscCode;
	private String micr;
	private Reference accountType;
	private Reference accountCategory;
	private String appBankDetailKey;
	private String beneficiaryName;

	public String getBankAccountNumber() {
		return bankAccountNumber;
	}

	public void setBankAccountNumber(String bankAccountNumber) {
		this.bankAccountNumber = bankAccountNumber;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	public String getMicr() {
		return micr;
	}

	public void setMicr(String micr) {
		this.micr = micr;
	}

	public Reference getAccountType() {
		return accountType;
	}

	public void setAccountType(Reference accountType) {
		this.accountType = accountType;
	}

	public Reference getAccountCategory() {
		return accountCategory;
	}

	public void setAccountCategory(Reference accountCategory) {
		this.accountCategory = accountCategory;
	}

	public String getAppBankDetailKey() {
		return appBankDetailKey;
	}

	public void setAppBankDetailKey(String appBankDetailKey) {
		this.appBankDetailKey = appBankDetailKey;
	}

	public String getBeneficiaryName() {
		return beneficiaryName;
	}

	public void setBeneficiaryName(String beneficiaryName) {
		this.beneficiaryName = beneficiaryName;
	}

	public Reference getEntityType() {
		return entityType;
	}

	public void setEntityType(Reference entityType) {
		this.entityType = entityType;
	}

	public Long getAppAttrbKey() {
		return appAttrbKey;
	}

	public void setAppAttrbKey(Long appAttrbKey) {
		this.appAttrbKey = appAttrbKey;
	}

	@Override
	public String toString() {
		return "BankDetail [appAttrbKey=" + appAttrbKey + ", entityType=" + entityType + ", bankAccountNumber="
				+ bankAccountNumber + ", ifscCode=" + ifscCode + ", micr=" + micr + ", accountType=" + accountType
				+ ", accountCategory=" + accountCategory + ", appBankDetailKey=" + appBankDetailKey
				+ ", beneficiaryName=" + beneficiaryName + "]";
	}
}
