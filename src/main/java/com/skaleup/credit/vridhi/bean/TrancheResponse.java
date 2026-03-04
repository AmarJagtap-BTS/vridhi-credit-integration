package com.skaleup.credit.vridhi.bean;

import java.util.List;

public class TrancheResponse {
  
	private DisbursementDetails disbursement;
	private List<Tranches> tranches;

	public DisbursementDetails getDisbursement() {
		return disbursement;
	}

	public void setDisbursement(DisbursementDetails disbursement) {
		this.disbursement = disbursement;
	}

	public List<Tranches> getTranches() {
		return tranches;
	}

	public void setTranches(List<Tranches> tranches) {
		this.tranches = tranches;
	}

	@Override
	public String toString() {
		return "TrancheResponse [disbursement=" + disbursement + ", tranches=" + tranches + "]";
	}

}
