package com.skaleup.credit.vridhi.bean;

public class DisbursalInterestRateSchedule {

	private String START_DATE;
	private String END_DATE;
	private String INTEREST_RATE;

	public DisbursalInterestRateSchedule() {
		this.START_DATE = "";
		this.END_DATE = "";
		this.INTEREST_RATE = "";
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

	public String getINTEREST_RATE() {
		return INTEREST_RATE;
	}

	public void setINTEREST_RATE(String iNTEREST_RATE) {
		INTEREST_RATE = iNTEREST_RATE;
	}

}
