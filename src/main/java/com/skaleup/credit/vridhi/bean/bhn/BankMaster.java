package com.skaleup.credit.vridhi.bean.bhn;

import com.fasterxml.jackson.annotation.JsonProperty;

public class BankMaster {

	@JsonProperty("bank_id")
	private Integer bankId;

	@JsonProperty("bank")
	private String bank;

	@JsonProperty("BRANCH")
	private String branch;

	@JsonProperty("ADDRESS")
	private String address;

	@JsonProperty("STATE")
	private String state;

	@JsonProperty("CITY")
	private String city;

	@JsonProperty("DISTRICT")
	private String district;

	public Integer getBankId() {
		return bankId;
	}

	public BankMaster setBankId(Integer bankId) {
		this.bankId = bankId;
		return this;
	}

	public String getBank() {
		return bank;
	}

	public BankMaster setBank(String bank) {
		this.bank = bank;
		return this;
	}

	public String getBranch() {
		return branch;
	}

	public BankMaster setBranch(String branch) {
		this.branch = branch;
		return this;
	}

	public String getAddress() {
		return address;
	}

	public BankMaster setAddress(String address) {
		this.address = address;
		return this;
	}

	public String getState() {
		return state;
	}

	public BankMaster setState(String state) {
		this.state = state;
		return this;
	}

	public String getCity() {
		return city;
	}

	public BankMaster setCity(String city) {
		this.city = city;
		return this;
	}

	public String getDistrict() {
		return district;
	}

	public BankMaster setDistrict(String district) {
		this.district = district;
		return this;
	}
		
}
