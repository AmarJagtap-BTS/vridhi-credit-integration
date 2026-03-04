package com.skaleup.credit.vridhi.bean;

import java.math.BigDecimal;

public class RepaymentScheduleResponse {

	private String branch;
	private String currency;
	private Long tenure;
	private Long assetValue;
	private String state;
	private String city;
	private String customerName;
	private String agreementNumber;
	private Long advanceEmi;
	private String loanType;
	private String frequency;
	private BigDecimal netDisbursedAmount;
	private String agreementDate;
	private BigDecimal interestRate;
	private String totalInstallment;
	private BigDecimal amountFinanced;

	public String getBranch() {
		return branch;
	}

	public void setBranch(String branch) {
		this.branch = branch;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public Long getTenure() {
		return tenure;
	}

	public void setTenure(Long tenure) {
		this.tenure = tenure;
	}

	public Long getAssetValue() {
		return assetValue;
	}

	public void setAssetValue(Long assetValue) {
		this.assetValue = assetValue;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getAgreementNumber() {
		return agreementNumber;
	}

	public void setAgreementNumber(String agreementNumber) {
		this.agreementNumber = agreementNumber;
	}

	public Long getAdvanceEmi() {
		return advanceEmi;
	}

	public void setAdvanceEmi(Long advanceEmi) {
		this.advanceEmi = advanceEmi;
	}

	public String getLoanType() {
		return loanType;
	}

	public void setLoanType(String loanType) {
		this.loanType = loanType;
	}

	public String getFrequency() {
		return frequency;
	}

	public void setFrequency(String frequency) {
		this.frequency = frequency;
	}

	public BigDecimal getNetDisbursedAmount() {
		return netDisbursedAmount;
	}

	public void setNetDisbursedAmount(BigDecimal netDisbursedAmount) {
		this.netDisbursedAmount = netDisbursedAmount;
	}

	public String getAgreementDate() {
		return agreementDate;
	}

	public void setAgreementDate(String agreementDate) {
		this.agreementDate = agreementDate;
	}

	public BigDecimal getInterestRate() {
		return interestRate;
	}

	public void setInterestRate(BigDecimal interestRate) {
		this.interestRate = interestRate;
	}

	public String getTotalInstallment() {
		return totalInstallment;
	}

	public void setTotalInstallment(String totalInstallment) {
		this.totalInstallment = totalInstallment;
	}

	public BigDecimal getAmountFinanced() {
		return amountFinanced;
	}

	public void setAmountFinanced(BigDecimal amountFinanced) {
		this.amountFinanced = amountFinanced;
	}

	@Override
	public String toString() {
		return "RepaymentScheduleResponse [branch=" + branch + ", currency=" + currency + ", tenure=" + tenure
				+ ", assetValue=" + assetValue + ", state=" + state + ", city=" + city + ", customerName="
				+ customerName + ", agreementNumber=" + agreementNumber + ", advanceEmi=" + advanceEmi + ", loanType="
				+ loanType + ", frequency=" + frequency + ", netDisbursedAmount=" + netDisbursedAmount
				+ ", agreementDate=" + agreementDate + ", interestRate=" + interestRate + ", totalInstallment="
				+ totalInstallment + ", amountFinanced=" + amountFinanced + "]";
	}

}
