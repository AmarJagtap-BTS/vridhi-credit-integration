package com.skaleup.credit.vridhi.bean;

public class ProspeCodeDetailsForDocument {
	
	private String PROSPECT_CODE;
	private String ACTION_ID;
	
	private String FINANCIAL_YEAR;
	private String START_DATE;
	private String END_DATE;
	
	
	
	public String getPROSPECT_CODE() {
		return PROSPECT_CODE;
	}
	public void setPROSPECT_CODE(String pROSPECT_CODE) {
		PROSPECT_CODE = pROSPECT_CODE;
	}
	public String getACTION_ID() {
		return ACTION_ID;
	}
	public void setACTION_ID(String aCTION_ID) {
		ACTION_ID = aCTION_ID;
	}
	
	
	public String getFINANCIAL_YEAR() {
		return FINANCIAL_YEAR;
	}
	public void setFINANCIAL_YEAR(String fINANCIAL_YEAR) {
		FINANCIAL_YEAR = fINANCIAL_YEAR;
	}
	public String getSTART_DATE() {
		return START_DATE;
	}
	public void setSTART_DATE(String sTART_DATE) {
		START_DATE = sTART_DATE;
	}
	public String getEND_DATE() {
		return END_DATE;
	}
	public void setEND_DATE(String eND_DATE) {
		END_DATE = eND_DATE;
	}
	@Override
	public String toString() {
		return "ProspeCodeDetailsForDocument [PROSPECT_CODE=" + PROSPECT_CODE + ", ACTION_ID=" + ACTION_ID
				+ ", FINANCIAL_YEAR=" + FINANCIAL_YEAR + ", START_DATE=" + START_DATE + ", END_DATE=" + END_DATE + "]";
	}
	
	
	

}
