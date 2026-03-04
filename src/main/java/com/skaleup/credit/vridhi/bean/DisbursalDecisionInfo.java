package com.skaleup.credit.vridhi.bean;

public class DisbursalDecisionInfo {

	private String APPLICANT_ID;
	private String ENTITY_TYPE;
	private String ENTITY_NAME;
	private String DISBURSAL_AMOUNT;
	private String INSTRUMENT_TYPE;
	private String ACCOUNT_TYPE;
	private String BANK_ID;
	private String BENEFICIARY_NAME;
	private String ACCOUNT_NO;
	private String IFSC_CODE;

	public DisbursalDecisionInfo() {

		this.ACCOUNT_NO = "";
		this.ACCOUNT_TYPE = "";
		this.APPLICANT_ID = "";
		this.BANK_ID = "";
		this.BENEFICIARY_NAME = "";
		this.DISBURSAL_AMOUNT = "";
		this.ENTITY_NAME = "";
		this.ENTITY_TYPE = "";
		this.IFSC_CODE = "";
		this.INSTRUMENT_TYPE = "";

	}

	public String getAPPLICANT_ID() {
		return APPLICANT_ID;
	}

	public void setAPPLICANT_ID(String aPPLICANT_ID) {
		APPLICANT_ID = aPPLICANT_ID;
	}

	public String getENTITY_TYPE() {
		return ENTITY_TYPE;
	}

	public void setENTITY_TYPE(String eNTITY_TYPE) {
		ENTITY_TYPE = eNTITY_TYPE;
	}

	public String getENTITY_NAME() {
		return ENTITY_NAME;
	}

	public void setENTITY_NAME(String eNTITY_NAME) {
		ENTITY_NAME = eNTITY_NAME;
	}

	public String getDISBURSAL_AMOUNT() {
		return DISBURSAL_AMOUNT;
	}

	public void setDISBURSAL_AMOUNT(String dISBURSAL_AMOUNT) {
		DISBURSAL_AMOUNT = dISBURSAL_AMOUNT;
	}

	public String getINSTRUMENT_TYPE() {
		return INSTRUMENT_TYPE;
	}

	public void setINSTRUMENT_TYPE(String iNSTRUMENT_TYPE) {
		INSTRUMENT_TYPE = iNSTRUMENT_TYPE;
	}

	public String getACCOUNT_TYPE() {
		return ACCOUNT_TYPE;
	}

	public void setACCOUNT_TYPE(String aCCOUNT_TYPE) {
		ACCOUNT_TYPE = aCCOUNT_TYPE;
	}

	public String getBANK_ID() {
		return BANK_ID;
	}

	public void setBANK_ID(String bANK_ID) {
		BANK_ID = bANK_ID;
	}

	public String getBENEFICIARY_NAME() {
		return BENEFICIARY_NAME;
	}

	public void setBENEFICIARY_NAME(String bENEFICIARY_NAME) {
		BENEFICIARY_NAME = bENEFICIARY_NAME;
	}

	public String getACCOUNT_NO() {
		return ACCOUNT_NO;
	}

	public void setACCOUNT_NO(String aCCOUNT_NO) {
		ACCOUNT_NO = aCCOUNT_NO;
	}

	public String getIFSC_CODE() {
		return IFSC_CODE;
	}

	public void setIFSC_CODE(String iFSC_CODE) {
		IFSC_CODE = iFSC_CODE;
	}

}
