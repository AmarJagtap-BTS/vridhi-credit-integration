package com.skaleup.credit.vridhi.bean.colending;

import com.fasterxml.jackson.annotation.JsonProperty;

public class InsuranceDetail {

//	@JsonProperty("processingfees")
	private Integer processingFees;

//	@JsonProperty("propertyinsurance")
	private Integer propertyInsurance;

//	@JsonProperty("processingfeespaid")
	private Integer processingFeesPaid;

//	@JsonProperty("lifeinsuranceamount")
	private Integer lifeInsuranceAmount;

//	@JsonProperty("healthinsuranceamount")
	private Integer healthInsuranceAmount;
	
	private Integer adminFee;

	public Integer getAdminFee() {
		return adminFee;
	}

	public void setAdminFee(Integer adminFee) {
		this.adminFee = adminFee;
	}

	public Integer getProcessingFees() {
		return processingFees;
	}

	public InsuranceDetail setProcessingFees(Integer processingFees) {
		this.processingFees = processingFees;
		return this;
	}

	public Integer getPropertyInsurance() {
		return propertyInsurance;
	}

	public InsuranceDetail setPropertyInsurance(Integer propertyInsurance) {
		this.propertyInsurance = propertyInsurance;
		return this;
	}

	public Integer getProcessingFeesPaid() {
		return processingFeesPaid;
	}

	public InsuranceDetail setProcessingFeesPaid(Integer processingFeesPaid) {
		this.processingFeesPaid = processingFeesPaid;
		return this;
	}

	public Integer getLifeInsuranceAmount() {
		return lifeInsuranceAmount;
	}

	public InsuranceDetail setLifeInsuranceAmount(Integer lifeInsuranceAmount) {
		this.lifeInsuranceAmount = lifeInsuranceAmount;
		return this;
	}

	public Integer getHealthInsuranceAmount() {
		return healthInsuranceAmount;
	}

	public InsuranceDetail setHealthInsuranceAmount(Integer healthInsuranceAmount) {
		this.healthInsuranceAmount = healthInsuranceAmount;
		return this;
	}

}
