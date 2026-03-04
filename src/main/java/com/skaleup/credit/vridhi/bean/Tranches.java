package com.skaleup.credit.vridhi.bean;

import java.util.List;

public class Tranches {

	private DisbursementDetails disbursementDetails;
	private TrancheDetails trancheDetails;
	private List<TrancheFeesDetails> trancheFeesDetails;
	private List<BeneficiaryDetails> beneficiaryDetails;
	

	public TrancheDetails getTrancheDetails() {
		return trancheDetails;
	}

	public void setTrancheDetails(TrancheDetails trancheDetails) {
		this.trancheDetails = trancheDetails;
	}

	public List<TrancheFeesDetails> getTrancheFeesDetails() {
		return trancheFeesDetails;
	}

	public void setTrancheFeesDetails(List<TrancheFeesDetails> trancheFeesDetails) {
		this.trancheFeesDetails = trancheFeesDetails;
	}

	public List<BeneficiaryDetails> getBeneficiaryDetails() {
		return beneficiaryDetails;
	}

	public void setBeneficiaryDetails(List<BeneficiaryDetails> beneficiaryDetails) {
		this.beneficiaryDetails = beneficiaryDetails;
	}

	public DisbursementDetails getDisbursementDetails() {
		return disbursementDetails;
	}

	public void setDisbursementDetails(DisbursementDetails disbursementDetails) {
		this.disbursementDetails = disbursementDetails;
	}

	@Override
	public String toString() {
		return "Tranches [disbursementDetails=" + disbursementDetails + ", trancheDetails=" + trancheDetails
				+ ", trancheFeesDetails=" + trancheFeesDetails + ", beneficiaryDetails=" + beneficiaryDetails + "]";
	}
}
