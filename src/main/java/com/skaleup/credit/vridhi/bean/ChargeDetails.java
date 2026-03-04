package com.skaleup.credit.vridhi.bean;

public class ChargeDetails {

	private String CHARGE_ID;
	private String ACTUAL_CHARGE_AMOUNT;
	private String ADJUST_WITH_IMD;
	private String AMOUNT_TO_BE_WAIVED;
	private String AMOUNT_TO_BE_DEDUCTED;

	public ChargeDetails() {
		this.CHARGE_ID="";
		this.ACTUAL_CHARGE_AMOUNT="";
		this.ADJUST_WITH_IMD="";
		this.AMOUNT_TO_BE_WAIVED="";
		this.AMOUNT_TO_BE_DEDUCTED="";
	}
	public String getCHARGE_ID() {
		return CHARGE_ID;
	}

	public void setCHARGE_ID(String cHARGE_ID) {
		CHARGE_ID = cHARGE_ID;
	}

	public String getACTUAL_CHARGE_AMOUNT() {
		return ACTUAL_CHARGE_AMOUNT;
	}

	public void setACTUAL_CHARGE_AMOUNT(String aCTUAL_CHARGE_AMOUNT) {
		ACTUAL_CHARGE_AMOUNT = aCTUAL_CHARGE_AMOUNT;
	}

	public String getADJUST_WITH_IMD() {
		return ADJUST_WITH_IMD;
	}

	public void setADJUST_WITH_IMD(String aDJUST_WITH_IMD) {
		ADJUST_WITH_IMD = aDJUST_WITH_IMD;
	}

	public String getAMOUNT_TO_BE_WAIVED() {
		return AMOUNT_TO_BE_WAIVED;
	}

	public void setAMOUNT_TO_BE_WAIVED(String aMOUNT_TO_BE_WAIVED) {
		AMOUNT_TO_BE_WAIVED = aMOUNT_TO_BE_WAIVED;
	}

	public String getAMOUNT_TO_BE_DEDUCTED() {
		return AMOUNT_TO_BE_DEDUCTED;
	}

	public void setAMOUNT_TO_BE_DEDUCTED(String aMOUNT_TO_BE_DEDUCTED) {
		AMOUNT_TO_BE_DEDUCTED = aMOUNT_TO_BE_DEDUCTED;
	}

}
