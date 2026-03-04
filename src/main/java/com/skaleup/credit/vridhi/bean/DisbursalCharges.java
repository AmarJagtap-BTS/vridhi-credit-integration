package com.skaleup.credit.vridhi.bean;

public class DisbursalCharges {

	private String STATUS;
	private String CHARGE_NAME;
	private String CHARGE_DATE;
	private String CHARGE_AMT_CALCULATION;
	private String CHARGE_PERCENTAGE;
	private String CHARGE_AMOUNT;
	private String LOANCHARGEID;

	public DisbursalCharges() {
		this.STATUS = "";
		this.CHARGE_NAME = "";
		this.CHARGE_DATE = "";
		this.CHARGE_AMT_CALCULATION = "";
		this.CHARGE_PERCENTAGE = "";
		this.CHARGE_AMOUNT = "";
		this.LOANCHARGEID = "";
	}

	public String getSTATUS() {
		return STATUS;
	}

	public void setSTATUS(String sTATUS) {
		STATUS = sTATUS;
	}

	public String getCHARGE_NAME() {
		return CHARGE_NAME;
	}

	public void setCHARGE_NAME(String cHARGE_NAME) {
		CHARGE_NAME = cHARGE_NAME;
	}

	public String getCHARGE_DATE() {
		return CHARGE_DATE;
	}

	public void setCHARGE_DATE(String cHARGE_DATE) {
		CHARGE_DATE = cHARGE_DATE;
	}

	public String getCHARGE_AMT_CALCULATION() {
		return CHARGE_AMT_CALCULATION;
	}

	public void setCHARGE_AMT_CALCULATION(String cHARGE_AMT_CALCULATION) {
		CHARGE_AMT_CALCULATION = cHARGE_AMT_CALCULATION;
	}

	public String getCHARGE_PERCENTAGE() {
		return CHARGE_PERCENTAGE;
	}

	public void setCHARGE_PERCENTAGE(String cHARGE_PERCENTAGE) {
		CHARGE_PERCENTAGE = cHARGE_PERCENTAGE;
	}

	public String getCHARGE_AMOUNT() {
		return CHARGE_AMOUNT;
	}

	public void setCHARGE_AMOUNT(String cHARGE_AMOUNT) {
		CHARGE_AMOUNT = cHARGE_AMOUNT;
	}

	public String getLOANCHARGEID() {
		return LOANCHARGEID;
	}

	public void setLOANCHARGEID(String lOANCHARGEID) {
		LOANCHARGEID = lOANCHARGEID;
	}

}
