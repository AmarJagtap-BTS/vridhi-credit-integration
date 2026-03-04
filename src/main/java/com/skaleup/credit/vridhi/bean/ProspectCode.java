package com.skaleup.credit.vridhi.bean;

public class ProspectCode {

	
	private String CUSTOMER_CODE;
	private String PROSPECT_CODE;
	
	
	
	public String getPROSPECT_CODE() {
		return PROSPECT_CODE;
	}
	public void setPROSPECT_CODE(String pROSPECT_CODE) {
		PROSPECT_CODE = pROSPECT_CODE;
	}
	public String getCUSTOMER_CODE() {
		return CUSTOMER_CODE;
	}
	public void setCUSTOMER_CODE(String cUSTOMER_CODE) {
		CUSTOMER_CODE = cUSTOMER_CODE;
	}
	@Override
	public String toString() {
		return "ProspectCode [CUSTOMER_CODE=" + CUSTOMER_CODE + ", PROSPECT_CODE=" + PROSPECT_CODE + "]";
	}

	

}
