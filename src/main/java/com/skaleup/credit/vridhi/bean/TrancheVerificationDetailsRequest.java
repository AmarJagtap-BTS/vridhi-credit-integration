package com.skaleup.credit.vridhi.bean;

public class TrancheVerificationDetailsRequest {
	
	private String verificationid;
	private Boolean ismanualverification;
	
	public String getVerificationid() {
		return verificationid;
	}
	public void setVerificationid(String verificationid) {
		this.verificationid = verificationid;
	}
	
	
	public Boolean getIsmanualverification() {
		return ismanualverification;
	}
	public void setIsmanualverification(Boolean ismanualverification) {
		this.ismanualverification = ismanualverification;
	}
	@Override
	public String toString() {
		return "TrancheVerificationDetailsRequest [verificationid=" + verificationid + ", ismanualverification="
				+ ismanualverification + "]";
	}

}
