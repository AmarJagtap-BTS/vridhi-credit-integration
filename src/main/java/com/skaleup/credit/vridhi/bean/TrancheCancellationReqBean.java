package com.skaleup.credit.vridhi.bean;

import javax.validation.constraints.NotBlank;

import javax.validation.constraints.Pattern;


public class TrancheCancellationReqBean {
	
    @Pattern(regexp = "^(LOAN|TRANCHE)_CANCELLATION$", message = "Invalid cancellation type")
    @NotBlank
	private String cancellationType;
    @NotBlank
	private String prospectCode;
    
	public String getCancellationType() {
		return cancellationType;
	}
	public void setCancellationType(String cancellationType) {
		this.cancellationType = cancellationType;
	}
	public String getProspectCode() {
		return prospectCode;
	}
	public void setProspectCode(String prospectCode) {
		this.prospectCode = prospectCode;
	}
	
	@Override
	public String toString() {
		return "TrancheCancellationReqBean [cancellationType=" + cancellationType + ", prospectCode=" + prospectCode
				+ "]";
	}

}
