package com.skaleup.credit.vridhi.bean;

public class BreRequest {

	// LTV
	private long requestedLoanAmount;
	private String typeOfLoan;
	private double combinedMarketValue;
	private double eligibleLTV;
	private double combinedDocumentedCost;
	private double eligibleLCR;
	private long netConsideredObligation;
	private long netIncome;
	private long monthlyIncome;
	private double emiPerLac;
	private long applicableFoirPercentage;
	private double eligibilityBasedOnFOIR;
	private double proposedFOIR;
	private double proposedLTV;
	private double proposedLCR;
	private double combinedLandValue;
	private double combinedConstructionValue;
	private double combinedPlotRegisteredValue;
	private double combinedConstructionEstimateValue;
	
	
	public long getMonthlyIncome() {
		return monthlyIncome;
	}
	public void setMonthlyIncome(long monthlyIncome) {
		this.monthlyIncome = monthlyIncome;
	}
	public long getRequestedLoanAmount() {
		return requestedLoanAmount;
	}
	public void setRequestedLoanAmount(long requestedLoanAmount) {
		this.requestedLoanAmount = requestedLoanAmount;
	}
	public String getTypeOfLoan() {
		return typeOfLoan;
	}
	public void setTypeOfLoan(String typeOfLoan) {
		this.typeOfLoan = typeOfLoan;
	}
	public double getCombinedMarketValue() {
		return combinedMarketValue;
	}
	public void setCombinedMarketValue(double combinedMarketValue) {
		this.combinedMarketValue = combinedMarketValue;
	}
	public double getEligibleLTV() {
		return eligibleLTV;
	}
	public void setEligibleLTV(double eligibleLTV) {
		this.eligibleLTV = eligibleLTV;
	}
	public double getCombinedDocumentedCost() {
		return combinedDocumentedCost;
	}
	public void setCombinedDocumentedCost(double combinedDocumentedCost) {
		this.combinedDocumentedCost = combinedDocumentedCost;
	}
	public double getEligibleLCR() {
		return eligibleLCR;
	}
	public void setEligibleLCR(double eligibleLCR) {
		this.eligibleLCR = eligibleLCR;
	}
	public long getNetConsideredObligation() {
		return netConsideredObligation;
	}
	public void setNetConsideredObligation(long netConsideredObligation) {
		this.netConsideredObligation = netConsideredObligation;
	}
	public long getNetIncome() {
		return netIncome;
	}
	public void setNetIncome(long netIncome) {
		this.netIncome = netIncome;
	}
	public double getEmiPerLac() {
		return emiPerLac;
	}
	public void setEmiPerLac(double emiPerLac) {
		this.emiPerLac = emiPerLac;
	}
	public long getApplicableFoirPercentage() {
		return applicableFoirPercentage;
	}
	public void setApplicableFoirPercentage(long applicableFoirPercentage) {
		this.applicableFoirPercentage = applicableFoirPercentage;
	}
	public double getEligibilityBasedOnFOIR() {
		return eligibilityBasedOnFOIR;
	}
	public void setEligibilityBasedOnFOIR(double eligibilityBasedOnFOIR) {
		this.eligibilityBasedOnFOIR = eligibilityBasedOnFOIR;
	}
	public double getProposedFOIR() {
		return proposedFOIR;
	}
	public void setProposedFOIR(double proposedFOIR) {
		this.proposedFOIR = proposedFOIR;
	}
	public double getProposedLTV() {
		return proposedLTV;
	}
	public void setProposedLTV(double proposedLTV) {
		this.proposedLTV = proposedLTV;
	}
	public double getProposedLCR() {
		return proposedLCR;
	}
	public void setProposedLCR(double proposedLCR) {
		this.proposedLCR = proposedLCR;
	}
	public double getCombinedLandValue() {
		return combinedLandValue;
	}
	public void setCombinedLandValue(double combinedLandValue) {
		this.combinedLandValue = combinedLandValue;
	}
	public double getCombinedConstructionValue() {
		return combinedConstructionValue;
	}
	public void setCombinedConstructionValue(double combinedConstructionValue) {
		this.combinedConstructionValue = combinedConstructionValue;
	}
	public double getCombinedPlotRegisteredValue() {
		return combinedPlotRegisteredValue;
	}
	public void setCombinedPlotRegisteredValue(double combinedPlotRegisteredValue) {
		this.combinedPlotRegisteredValue = combinedPlotRegisteredValue;
	}
	public double getCombinedConstructionEstimateValue() {
		return combinedConstructionEstimateValue;
	}
	public void setCombinedConstructionEstimateValue(double combinedConstructionEstimateValue) {
		this.combinedConstructionEstimateValue = combinedConstructionEstimateValue;
	}
	
}
