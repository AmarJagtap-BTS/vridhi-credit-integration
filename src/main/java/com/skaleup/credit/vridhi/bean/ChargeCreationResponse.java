package com.skaleup.credit.vridhi.bean;

public class ChargeCreationResponse {

	private String STATUS;

	private String MESSAGE;
	
	private Object PROSPECT_CODE;

	public String getSTATUS() {
		return STATUS;
	}

	public void setSTATUS(String sTATUS) {
		STATUS = sTATUS;
	}

	public String getMESSAGE() {
		return MESSAGE;
	}

	public void setMESSAGE(String mESSAGE) {
		MESSAGE = mESSAGE;
	}

	public Object getPROSPECT_CODE() {
		return PROSPECT_CODE;
	}

	public void setPROSPECT_CODE(Object pROSPECT_CODE) {
		PROSPECT_CODE = pROSPECT_CODE;
	}

}
