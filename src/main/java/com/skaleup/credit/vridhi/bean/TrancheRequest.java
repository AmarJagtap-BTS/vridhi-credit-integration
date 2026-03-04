package com.skaleup.credit.vridhi.bean;

import java.util.List;

public class TrancheRequest {
	private DisbursementDetails disbursementDetails;
	private TrancheDetails trancheDetails;
	private List<TrancheFeesDetails> trancheFeesDetails;
	
	public DisbursementDetails getDisbursementDetails() {
		return disbursementDetails;
	}
	public void setDisbursementDetails(DisbursementDetails disbursementDetails) {
		this.disbursementDetails = disbursementDetails;
	}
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
	@Override
	public String toString() {
		return "TrancheRequest [disbursementDetails=" + disbursementDetails + ", trancheDetails=" + trancheDetails
				+ ", trancheFeesDetails=" + trancheFeesDetails + "]";
	}
	
}
