package com.skaleup.credit.vridhi.bean;

public class CreateCustomerAPIResponse {

	private String STATUS;
	private String MESSAGE;
	private String APPLICANTCODE;
	private String APPLICANTID;
	private Object CUSTOMER_DETAILS;

	public String getSTATUS() {
		return STATUS;
	}

	public void setSTATUS(String sTATUS) {
		STATUS = sTATUS;
	}

	public String getMESSAGE() {
		return MESSAGE;
	}

	public void setMESSAGE(String mESSAGE) {
		MESSAGE = mESSAGE;
	}

	public String getAPPLICANTCODE() {
		return APPLICANTCODE;
	}

	public void setAPPLICANTCODE(String aPPLICANTCODE) {
		APPLICANTCODE = aPPLICANTCODE;
	}

	public String getAPPLICANTID() {
		return APPLICANTID;
	}

	public void setAPPLICANTID(String aPPLICANTID) {
		APPLICANTID = aPPLICANTID;
	}

	public Object getCUSTOMER_DETAILS() {
		return CUSTOMER_DETAILS;
	}

	public void setCUSTOMER_DETAILS(Object cUSTOMER_DETAILS) {
		CUSTOMER_DETAILS = cUSTOMER_DETAILS;
	}

}
