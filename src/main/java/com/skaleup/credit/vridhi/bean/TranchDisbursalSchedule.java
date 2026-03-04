package com.skaleup.credit.vridhi.bean;

public class TranchDisbursalSchedule {

	private String PRE_EMI_ASCHARGE;
	private String DISBURSAL_AMOUNT;
	private String DISBURSAL_STAGE;
	private String DISBURSAL_DATE;

	public TranchDisbursalSchedule() {
		this.DISBURSAL_AMOUNT = "";
		this.DISBURSAL_DATE = "";
		this.DISBURSAL_STAGE = "";
		this.PRE_EMI_ASCHARGE = "";
	}

	public String getPRE_EMI_ASCHARGE() {
		return PRE_EMI_ASCHARGE;
	}

	public void setPRE_EMI_ASCHARGE(String pRE_EMI_ASCHARGE) {
		PRE_EMI_ASCHARGE = pRE_EMI_ASCHARGE;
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

	public String getDISBURSAL_DATE() {
		return DISBURSAL_DATE;
	}

	public void setDISBURSAL_DATE(String dISBURSAL_DATE) {
		DISBURSAL_DATE = dISBURSAL_DATE;
	}

}
