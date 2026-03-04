/**
 * 
 */
package com.skaleup.credit.vridhi.bean;

import java.util.List;

/**
 * @author madhumatitotre
 *
 */
public class TechnicalVerificationDetails {

	private TrancheDetails trancheDetails;
	private List<TrancheVerificationDetailsRequest> verificationList;

	public TrancheDetails getTrancheDetails() {
		return trancheDetails;
	}

	public void setTrancheDetails(TrancheDetails trancheDetails) {
		this.trancheDetails = trancheDetails;
	}

	public List<TrancheVerificationDetailsRequest> getVerificationList() {
		return verificationList;
	}

	public void setVerificationList(List<TrancheVerificationDetailsRequest> verificationList) {
		this.verificationList = verificationList;
	}

	@Override
	public String toString() {
		return "TechnicalVerificationDetails [trancheDetails=" + trancheDetails + ", verificationList="
				+ verificationList + "]";
	}

}
