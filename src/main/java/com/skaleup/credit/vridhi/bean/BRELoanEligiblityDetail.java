package com.skaleup.credit.vridhi.bean;

import java.math.BigDecimal;

public class BRELoanEligiblityDetail {
	private String applicationId;

	private BigDecimal loanEligiblity;

	private String loanProgram;

	private Long loanEligiblityAmount;

	private Long loanRequiredAmount;

	private Float eligibleTenor;

	private Float eligibleROI;

	private Float eligibleEMI;

	private Float eligibleFOIR;

	private Float eligibleLTV;

	private Float eligibleLCR;

	private Long combinedNetIncome;

	private Long combinedNetObligation;

	private Long combinedNetValuation;

	private BigDecimal eligibilityBasedOnFOIR;

	private BigDecimal eligibilityBasedOnLCR;

	private BigDecimal eligibilityBasedOnLTV;

	public String getApplicationId() {
		return applicationId;
	}

	public void setApplicationId(String applicationId) {
		this.applicationId = applicationId;
	}

	public BigDecimal getLoanEligiblity() {
		return loanEligiblity;
	}

	public void setLoanEligiblity(BigDecimal loanEligiblity) {
		this.loanEligiblity = loanEligiblity;
	}

	public String getLoanProgram() {
		return loanProgram;
	}

	public void setLoanProgram(String loanProgram) {
		this.loanProgram = loanProgram;
	}

	public Long getLoanEligiblityAmount() {
		return loanEligiblityAmount;
	}

	public void setLoanEligiblityAmount(Long loanEligiblityAmount) {
		this.loanEligiblityAmount = loanEligiblityAmount;
	}

	public Long getLoanRequiredAmount() {
		return loanRequiredAmount;
	}

	public void setLoanRequiredAmount(Long loanRequiredAmount) {
		this.loanRequiredAmount = loanRequiredAmount;
	}

	public Float getEligibleTenor() {
		return eligibleTenor;
	}

	public void setEligibleTenor(Float eligibleTenor) {
		this.eligibleTenor = eligibleTenor;
	}

	public Float getEligibleROI() {
		return eligibleROI;
	}

	public void setEligibleROI(Float eligibleROI) {
		this.eligibleROI = eligibleROI;
	}

	public Float getEligibleEMI() {
		return eligibleEMI;
	}

	public void setEligibleEMI(Float eligibleEMI) {
		this.eligibleEMI = eligibleEMI;
	}

	public Float getEligibleFOIR() {
		return eligibleFOIR;
	}

	public void setEligibleFOIR(Float eligibleFOIR) {
		this.eligibleFOIR = eligibleFOIR;
	}

	public Float getEligibleLTV() {
		return eligibleLTV;
	}

	public void setEligibleLTV(Float eligibleLTV) {
		this.eligibleLTV = eligibleLTV;
	}

	public Float getEligibleLCR() {
		return eligibleLCR;
	}

	public void setEligibleLCR(Float eligibleLCR) {
		this.eligibleLCR = eligibleLCR;
	}

	public Long getCombinedNetIncome() {
		return combinedNetIncome;
	}

	public void setCombinedNetIncome(Long combinedNetIncome) {
		this.combinedNetIncome = combinedNetIncome;
	}

	public Long getCombinedNetObligation() {
		return combinedNetObligation;
	}

	public void setCombinedNetObligation(Long combinedNetObligation) {
		this.combinedNetObligation = combinedNetObligation;
	}

	public Long getCombinedNetValuation() {
		return combinedNetValuation;
	}

	public void setCombinedNetValuation(Long combinedNetValuation) {
		this.combinedNetValuation = combinedNetValuation;
	}

	public BigDecimal getEligibilityBasedOnFOIR() {
		return eligibilityBasedOnFOIR;
	}

	public void setEligibilityBasedOnFOIR(BigDecimal eligibilityBasedOnFOIR) {
		this.eligibilityBasedOnFOIR = eligibilityBasedOnFOIR;
	}

	public BigDecimal getEligibilityBasedOnLCR() {
		return eligibilityBasedOnLCR;
	}

	public void setEligibilityBasedOnLCR(BigDecimal eligibilityBasedOnLCR) {
		this.eligibilityBasedOnLCR = eligibilityBasedOnLCR;
	}

	public BigDecimal getEligibilityBasedOnLTV() {
		return eligibilityBasedOnLTV;
	}

	public void setEligibilityBasedOnLTV(BigDecimal eligibilityBasedOnLTV) {
		this.eligibilityBasedOnLTV = eligibilityBasedOnLTV;
	}

	@Override
	public String toString() {
		return "BRELoanEligiblityDetail [applicationId=" + applicationId + ", loanEligiblity=" + loanEligiblity
				+ ", loanProgram=" + loanProgram + ", loanEligiblityAmount=" + loanEligiblityAmount
				+ ", loanRequiredAmount=" + loanRequiredAmount + ", eligibleTenor=" + eligibleTenor + ", eligibleROI="
				+ eligibleROI + ", eligibleEMI=" + eligibleEMI + ", eligibleFOIR=" + eligibleFOIR + ", eligibleLTV="
				+ eligibleLTV + ", eligibleLCR=" + eligibleLCR + ", combinedNetIncome=" + combinedNetIncome
				+ ", combinedNetObligation=" + combinedNetObligation + ", combinedNetValuation=" + combinedNetValuation
				+ ", eligibilityBasedOnFOIR=" + eligibilityBasedOnFOIR + ", eligibilityBasedOnLCR="
				+ eligibilityBasedOnLCR + ", eligibilityBasedOnLTV=" + eligibilityBasedOnLTV + "]";
	}

}
