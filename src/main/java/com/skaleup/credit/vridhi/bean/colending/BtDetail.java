package com.skaleup.credit.vridhi.bean.colending;

public class BtDetail {

	private String btBank;
	private String btLoanAccountNumber;
	private String btCustomerName;
	private String btLoanDate;
	private String btOutstandingAmount;

	public String getBtBank() {
		return btBank;
	}

	public BtDetail setBtBank(String btBank) {
		this.btBank = btBank;
		return this;
	}

	public String getBtLoanAccountNumber() {
		return btLoanAccountNumber;
	}

	public BtDetail setBtLoanAccountNumber(String btLoanAccountNumber) {
		this.btLoanAccountNumber = btLoanAccountNumber;
		return this;
	}

	public String getBtCustomerName() {
		return btCustomerName;
	}

	public BtDetail setBtCustomerName(String btCustomerName) {
		this.btCustomerName = btCustomerName;
		return this;
	}

	public String getBtLoanDate() {
		return btLoanDate;
	}

	public BtDetail setBtLoanDate(String btLoanDate) {
		this.btLoanDate = btLoanDate;
		return this;
	}

	public String getBtOutstandingAmount() {
		return btOutstandingAmount;
	}

	public BtDetail setBtOutstandingAmount(String btOutstandingAmount) {
		this.btOutstandingAmount = btOutstandingAmount;
		return this;
	}

}
