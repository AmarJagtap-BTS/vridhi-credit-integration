package com.skaleup.credit.vridhi.bean.colending;

public class BankDetail {

//	@JsonProperty("bankname")
	private String bankName;

//	@JsonProperty("accountnumber")
	private String accountNumber;

//	@JsonProperty("branchifsccode")
	private String branchIFSCCode;

//	@JsonProperty("bankholder")
	private String bankHolder;

//	@JsonProperty("accounttype")
	private String accountType;

	public String getBankHolder() {
		return bankHolder;
	}

	public void setBankHolder(String bankHolder) {
		this.bankHolder = bankHolder;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public String getBankName() {
		return bankName;
	}

	public BankDetail setBankName(String bankName) {
		this.bankName = bankName;
		return this;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public BankDetail setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
		return this;
	}

	public String getBranchIFSCCode() {
		return branchIFSCCode;
	}

	public BankDetail setBranchIFSCCode(String branchIFSCCode) {
		this.branchIFSCCode = branchIFSCCode;
		return this;
	}

	@Override
	public String toString() {
		return "BankDetail [bankName=" + bankName + ", accountNumber=" + accountNumber + ", branchIFSCCode="
				+ branchIFSCCode + "]";
	}

}
