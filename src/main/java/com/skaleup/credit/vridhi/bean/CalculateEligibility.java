package com.skaleup.credit.vridhi.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class CalculateEligibility implements Serializable {

	private String applicationId; // Done
	private static final long serialVersionUID = 1L;
	private List<IncomeDetails> applicantIncome = new ArrayList<>();// Done
	private List<ObligationDetails> applicantObligation;// Done
	private List<CollateralDetailBRE> collateralDetailBRE = new ArrayList<>();
	private LoanParameterReqEligiblity loanParameter = new LoanParameterReqEligiblity();// Done
	private BREDetails bRELoanEligiblityDetail = new BREDetails();

	private String eligibilityComputeType;// Done
	private String securedType;// Done
	private Long topUpRequirementAmount;// Done
	private Long outstandingAmount; // Done
	private Long proposedLoanAmount; // Done
	private Integer latestLoanEligibility; // Done // Latest Loan Eligibility

	public String getApplicationId() {
		return applicationId;
	}

	public void setApplicationId(String applicationId) {
		this.applicationId = applicationId;
	}

	public List<ObligationDetails> getApplicantObligation() {
		return applicantObligation;
	}

	public void setApplicantObligation(List<ObligationDetails> applicantObligation) {
		this.applicantObligation = applicantObligation;
	}

	public List<CollateralDetailBRE> getCollateralDetailBRE() {
		return collateralDetailBRE;
	}

	public void setCollateralDetailBRE(List<CollateralDetailBRE> collateralDetailBRE) {
		this.collateralDetailBRE = collateralDetailBRE;
	}

	public LoanParameterReqEligiblity getLoanParameter() {
		return loanParameter;
	}

	public void setLoanParameter(LoanParameterReqEligiblity loanParameter) {
		this.loanParameter = loanParameter;
	}

	public String getEligibilityComputeType() {
		return eligibilityComputeType;
	}

	public void setEligibilityComputeType(String eligibilityComputeType) {
		this.eligibilityComputeType = eligibilityComputeType;
	}

	public String getSecuredType() {
		return securedType;
	}

	public void setSecuredType(String securedType) {
		this.securedType = securedType;
	}

	public Long getTopUpRequirementAmount() {
		return topUpRequirementAmount;
	}

	public void setTopUpRequirementAmount(Long topUpRequirementAmount) {
		this.topUpRequirementAmount = topUpRequirementAmount;
	}

	public Long getOutstandingAmount() {
		return outstandingAmount;
	}

	public void setOutstandingAmount(Long outstandingAmount) {
		this.outstandingAmount = outstandingAmount;
	}

	public Long getProposedLoanAmount() {
		return proposedLoanAmount;
	}

	public void setProposedLoanAmount(Long proposedLoanAmount) {
		this.proposedLoanAmount = proposedLoanAmount;
	}

	public Integer getLatestLoanEligibility() {
		return latestLoanEligibility;
	}

	public void setLatestLoanEligibility(Integer latestLoanEligibility) {
		this.latestLoanEligibility = latestLoanEligibility;
	}

	public List<IncomeDetails> getApplicantIncome() {
		return applicantIncome;
	}

	public void setApplicantIncome(List<IncomeDetails> applicantIncome) {
		this.applicantIncome = applicantIncome;
	}

	public BREDetails getbRELoanEligiblityDetail() {
		return bRELoanEligiblityDetail;
	}

	public void setbRELoanEligiblityDetail(BREDetails bRELoanEligiblityDetail) {
		this.bRELoanEligiblityDetail = bRELoanEligiblityDetail;
	}

	@Override
	public String toString() {
		return "CalculateEligibility{" +
				"applicationId='" + applicationId + '\'' +
				", applicantIncome=" + applicantIncome +
				", applicantObligation=" + applicantObligation +
				", collateralDetailBRE=" + collateralDetailBRE +
				", loanParameter=" + loanParameter +
				", bRELoanEligiblityDetail=" + bRELoanEligiblityDetail +
				", eligibilityComputeType='" + eligibilityComputeType + '\'' +
				", securedType='" + securedType + '\'' +
				", topUpRequirementAmount=" + topUpRequirementAmount +
				", outstandingAmount=" + outstandingAmount +
				", proposedLoanAmount=" + proposedLoanAmount +
				", latestLoanEligibility=" + latestLoanEligibility +
				'}';
	}
}
