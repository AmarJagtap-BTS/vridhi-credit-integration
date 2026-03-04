package com.skaleup.credit.vridhi.bean;

public class ReceiptDetails {

	private String PROSPECT_CODE;

	private String RECIEPT_NO;

	public String getPROSPECT_CODE() {
		return PROSPECT_CODE;
	}

	public void setPROSPECT_CODE(String pROSPECT_CODE) {
		PROSPECT_CODE = pROSPECT_CODE;
	}

	public String getRECIEPT_NO() {
		return RECIEPT_NO;
	}

	public void setRECIEPT_NO(String rECIEPT_NO) {
		RECIEPT_NO = rECIEPT_NO;
	}

	@Override
	public String toString() {
		return "ReceiptDetails [PROSPECT_CODE=" + PROSPECT_CODE + ", RECIEPT_NO=" + RECIEPT_NO + "]";
	}

}
