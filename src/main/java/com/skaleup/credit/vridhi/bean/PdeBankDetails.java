package com.skaleup.credit.vridhi.bean;

public class PdeBankDetails {

	private static final long serialVersionUID = 1L;

	private String applicationid;

	private String userAttributeKey;

	private String action;

	private String bankDetailsKey;

	private String accoutNumber;

	private String ifscCode;

	private String branchKey;

	private String holderName;

	private String bankAccountCatagory;

	private String bankAccountTypeKey;

	private String bankName;

	private String bankMasterKey;

	private String beneficiaryNames;

	private String source;

	private String disbursementMode;

	private String micrNumber;

	private String beneficiaryType;

	private Boolean isDisbursement;

	private Boolean isRepayment;

	private String impsKey;

	public String getApplicationid() {
		return applicationid;
	}

	public void setApplicationid(String applicationid) {
		this.applicationid = applicationid;
	}

	public String getAccoutNumber() {
		return accoutNumber;
	}

	public void setAccoutNumber(String accoutNumber) {
		this.accoutNumber = accoutNumber;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	public String getBranchKey() {
		return branchKey;
	}

	public void setBranchKey(String branchKey) {
		this.branchKey = branchKey;
	}

	public String getHolderName() {
		return holderName;
	}

	public void setHolderName(String holderName) {
		this.holderName = holderName;
	}

	public String getBankAccountCatagory() {
		return bankAccountCatagory;
	}

	public void setBankAccountCatagory(String bankAccountCatagory) {
		this.bankAccountCatagory = bankAccountCatagory;
	}

	public String getBankAccountTypeKey() {
		return bankAccountTypeKey;
	}

	public void setBankAccountTypeKey(String bankAccountTypeKey) {
		this.bankAccountTypeKey = bankAccountTypeKey;
	}

	public String getBankMasterKey() {
		return bankMasterKey;
	}

	public void setBankMasterKey(String bankMasterKey) {
		this.bankMasterKey = bankMasterKey;
	}

	public String getBeneficiaryNames() {
		return beneficiaryNames;
	}

	public void setBeneficiaryNames(String beneficiaryNames) {
		this.beneficiaryNames = beneficiaryNames;
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public String getDisbursementMode() {
		return disbursementMode;
	}

	public void setDisbursementMode(String disbursementMode) {
		this.disbursementMode = disbursementMode;
	}

	public String getMicrNumber() {
		return micrNumber;
	}

	public void setMicrNumber(String micrNumber) {
		this.micrNumber = micrNumber;
	}

	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public String getBankDetailsKey() {
		return bankDetailsKey;
	}

	public void setBankDetailsKey(String bankDetailsKey) {
		this.bankDetailsKey = bankDetailsKey;
	}

	public String getUserAttributeKey() {
		return userAttributeKey;
	}

	public void setUserAttributeKey(String userAttributeKey) {
		this.userAttributeKey = userAttributeKey;
	}

	public String getBeneficiaryType() {
		return beneficiaryType;
	}

	public void setBeneficiaryType(String beneficiaryType) {
		this.beneficiaryType = beneficiaryType;
	}

	public Boolean getIsDisbursement() {
		return isDisbursement;
	}

	public void setIsDisbursement(Boolean isDisbursement) {
		this.isDisbursement = isDisbursement;
	}

	public Boolean getIsRepayment() {
		return isRepayment;
	}

	public void setIsRepayment(Boolean isRepayment) {
		this.isRepayment = isRepayment;
	}

	public String getImpsKey() {
		return impsKey;
	}

	public void setImpsKey(String impsKey) {
		this.impsKey = impsKey;
	}

	@Override
	public String toString() {
		return "BankDetails [applicationid=" + applicationid + ", userAttributeKey=" + userAttributeKey + ", action="
				+ action + ", bankDetailsKey=" + bankDetailsKey + ", accoutNumber=" + accoutNumber + ", ifscCode="
				+ ifscCode + ", branchKey=" + branchKey + ", holderName=" + holderName + ", bankAccountCatagory="
				+ bankAccountCatagory + ", bankAccountTypeKey=" + bankAccountTypeKey + ", bankName=" + bankName
				+ ", bankMasterKey=" + bankMasterKey + ", beneficiaryNames=" + beneficiaryNames + ", source=" + source
				+ ", disbursementMode=" + disbursementMode + ", micrNumber=" + micrNumber + ", beneficiaryType="
				+ beneficiaryType + ", isDisbursement=" + isDisbursement + ", isRepayment=" + isRepayment + ", impsKey="
				+ impsKey + "]";
	}

}
