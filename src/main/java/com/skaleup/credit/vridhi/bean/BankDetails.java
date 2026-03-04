package com.skaleup.credit.vridhi.bean;

public class BankDetails {

	private Reference bankName;
	
	private Reference branchName;
	
	private String ifscCode;
	
	private String accountNumber;

	public Reference getBankName() {
		return bankName;
	}

	public void setBankName(Reference bankName) {
		this.bankName = bankName;
	}

	public Reference getBranchName() {
		return branchName;
	}

	public void setBranchName(Reference branchName) {
		this.branchName = branchName;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

}
