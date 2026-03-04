package com.skaleup.credit.vridhi.bean;

public class DisbursalSchedule {

	private String DISBURSAL_DATE;
	private String DISBURSAL_AMOUNT;
	private String DISBURSAL_STAGE;

	public DisbursalSchedule() {
		this.DISBURSAL_DATE = "";
		this.DISBURSAL_AMOUNT = "";
		this.DISBURSAL_STAGE = "";
	}

	public String getDISBURSAL_DATE() {
		return DISBURSAL_DATE;
	}

	public void setDISBURSAL_DATE(String dISBURSAL_DATE) {
		DISBURSAL_DATE = dISBURSAL_DATE;
	}

	public String getDISBURSAL_AMOUNT() {
		return DISBURSAL_AMOUNT;
	}

	public void setDISBURSAL_AMOUNT(String dISBURSAL_AMOUNT) {
		DISBURSAL_AMOUNT = dISBURSAL_AMOUNT;
	}

	public String getDISBURSAL_STAGE() {
		return DISBURSAL_STAGE;
	}

	public void setDISBURSAL_STAGE(String dISBURSAL_STAGE) {
		DISBURSAL_STAGE = dISBURSAL_STAGE;
	}

}
