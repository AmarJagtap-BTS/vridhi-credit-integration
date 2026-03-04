package com.skaleup.credit.vridhi.bean;

public class TrancheDetail {

	private DisbursementDetails disbursement;
	private Tranches tranches;
	public DisbursementDetails getDisbursement() {
		return disbursement;
	}
	public void setDisbursement(DisbursementDetails disbursement) {
		this.disbursement = disbursement;
	}
	public Tranches getTranches() {
		return tranches;
	}
	public void setTranches(Tranches tranches) {
		this.tranches = tranches;
	}
	@Override
	public String toString() {
		return "TrancheDetail [disbursement=" + disbursement + ", tranches=" + tranches + "]";
	}
}
