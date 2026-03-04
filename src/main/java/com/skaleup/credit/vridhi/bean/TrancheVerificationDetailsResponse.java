package com.skaleup.credit.vridhi.bean;

import java.sql.Timestamp;

public class TrancheVerificationDetailsResponse {

	private Long tranchedetkey;
	private String verificationid;
	private Boolean ismanualverification;
	private Timestamp lstUpdateDt;

	public Long getTranchedetkey() {
		return tranchedetkey;
	}

	public void setTranchedetkey(Long tranchedetkey) {
		this.tranchedetkey = tranchedetkey;
	}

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

	public Timestamp getLstUpdateDt() {
		return lstUpdateDt;
	}

	public void setLstUpdateDt(Timestamp lstUpdateDt) {
		this.lstUpdateDt = lstUpdateDt;
	}

	@Override
	public String toString() {
		return "TrancheVerificationDetailsResponse [tranchedetkey=" + tranchedetkey + ", verificationid="
				+ verificationid + ", ismanualverification=" + ismanualverification + ", lstUpdateDt=" + lstUpdateDt
				+ "]";
	}

}
