package com.skaleup.credit.vridhi.bean;

public class BREDetails {

	private String applicationId;

	private Integer loanEligiblity;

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

	public String getApplicationId() {
		return applicationId;
	}

	public void setApplicationId(String applicationId) {
		this.applicationId = applicationId;
	}

	public Integer getLoanEligiblity() {
		return loanEligiblity;
	}

	public void setLoanEligiblity(Integer loanEligiblity) {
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

	@Override
	public String toString() {
		return "BREDetails [applicationId=" + applicationId + ", loanEligiblity=" + loanEligiblity + ", loanProgram="
				+ loanProgram + ", loanEligiblityAmount=" + loanEligiblityAmount + ", loanRequiredAmount="
				+ loanRequiredAmount + ", eligibleTenor=" + eligibleTenor + ", eligibleROI=" + eligibleROI
				+ ", eligibleEMI=" + eligibleEMI + ", eligibleFOIR=" + eligibleFOIR + ", eligibleLTV=" + eligibleLTV
				+ ", eligibleLCR=" + eligibleLCR + ", combinedNetIncome=" + combinedNetIncome
				+ ", combinedNetObligation=" + combinedNetObligation + ", combinedNetValuation=" + combinedNetValuation
				+ "]";
	}
	
	
}
