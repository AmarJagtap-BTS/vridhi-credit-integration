package com.skaleup.credit.vridhi.bean;

public class NewLoanAPIresponse {

	private NewLoanAPIResponseDetails RECEIVE;

	public NewLoanAPIResponseDetails getRECEIVE() {
		return RECEIVE;
	}

	public void setRECEIVE(NewLoanAPIResponseDetails rECEIVE) {
		RECEIVE = rECEIVE;
	}

	@Override
	public String toString() {
		return "NewLoanAPIresponse [RECEIVE=" + RECEIVE + "]";
	}

}
