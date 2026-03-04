package com.skaleup.credit.vridhi.bean;

public class BasicInfo {
	
	private String PROSPECT_CODE;

	public String getPROSPECT_CODE() {
		return PROSPECT_CODE;
	}

	public void setPROSPECT_CODE(String pROSPECT_CODE) {
		PROSPECT_CODE = pROSPECT_CODE;
	}

	@Override
	public String toString() {
		return "BasicInfo [PROSPECT_CODE=" + PROSPECT_CODE + "]";
	}
}
