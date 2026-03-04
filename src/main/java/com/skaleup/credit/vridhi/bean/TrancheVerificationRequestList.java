package com.skaleup.credit.vridhi.bean;

import java.util.List;

public class TrancheVerificationRequestList {
	
	List<TrancheVerificationDetailsRequest> detailsRequests;

	public List<TrancheVerificationDetailsRequest> getDetailsRequests() {
		return detailsRequests;
	}

	public void setDetailsRequests(List<TrancheVerificationDetailsRequest> detailsRequests) {
		this.detailsRequests = detailsRequests;
	}

	@Override
	public String toString() {
		return "TrancheVerificationRequestList [detailsRequests=" + detailsRequests + "]";
	}
	
	

	

}
