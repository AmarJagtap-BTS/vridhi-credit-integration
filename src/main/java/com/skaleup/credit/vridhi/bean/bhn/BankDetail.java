package com.skaleup.credit.vridhi.bean.bhn;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class BankDetail {

	@JsonProperty("bank_id")
	private String bankId;

	@JsonProperty("account_holder_name")
	private String accountHolderName;

	@JsonProperty("account_number")
	private String accountNumber;

	@JsonProperty("confirm_account_number")
	private String confirmAccountNumber;

	@JsonProperty("ifsc")
	private String ifsc;

	@JsonProperty("account_type")
	private String accountType;

	@JsonProperty("belongs_to")
	private String belongsTo;
	
	@JsonProperty("bank_detail_id")
	private List<String> bankDetailIds;

	public String getBankId() {
		return bankId;
	}

	public BankDetail setBankId(String bankId) {
		this.bankId = bankId;
		return this;
	}

	public String getAccountHolderName() {
		return accountHolderName;
	}

	public BankDetail setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
		return this;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public BankDetail setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
		return this;
	}

	public String getConfirmAccountNumber() {
		return confirmAccountNumber;
	}

	public BankDetail setConfirmAccountNumber(String confirmAccountNumber) {
		this.confirmAccountNumber = confirmAccountNumber;
		return this;
	}

	public String getIfsc() {
		return ifsc;
	}

	public BankDetail setIfsc(String ifsc) {
		this.ifsc = ifsc;
		return this;
	}

	public String getAccountType() {
		return accountType;
	}

	public BankDetail setAccountType(String accountType) {
		this.accountType = accountType;
		return this;
	}

	public String getBelongsTo() {
		return belongsTo;
	}

	public BankDetail setBelongsTo(String belongsTo) {
		this.belongsTo = belongsTo;
		return this;
	}

	public List<String> getBankDetailIds() {
		return bankDetailIds;
	}

	public BankDetail setBankDetailIds(List<String> bankDetailIds) {
		this.bankDetailIds = bankDetailIds;
		return this;
	}

}
