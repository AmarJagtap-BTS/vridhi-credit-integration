package com.skaleup.credit.vridhi.bean;

public class CustomerSwapApiResponseBean {
	private String STATUS;
	private String MESSAGE;
	private String PROSPECT_CODE;
	private String OLD_APPLICANT_CODE;
	private String NEW_APPLICANT_CODE;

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

	public String getPROSPECT_CODE() {
		return PROSPECT_CODE;
	}

	public void setPROSPECT_CODE(String pROSPECT_CODE) {
		PROSPECT_CODE = pROSPECT_CODE;
	}

	public String getOLD_APPLICANT_CODE() {
		return OLD_APPLICANT_CODE;
	}

	public void setOLD_APPLICANT_CODE(String oLD_APPLICANT_CODE) {
		OLD_APPLICANT_CODE = oLD_APPLICANT_CODE;
	}

	public String getNEW_APPLICANT_CODE() {
		return NEW_APPLICANT_CODE;
	}

	public void setNEW_APPLICANT_CODE(String nEW_APPLICANT_CODE) {
		NEW_APPLICANT_CODE = nEW_APPLICANT_CODE;
	}

}
