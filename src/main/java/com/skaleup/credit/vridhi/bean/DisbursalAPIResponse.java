package com.skaleup.credit.vridhi.bean;

import java.util.List;

public class DisbursalAPIResponse {

	private String STATUS;
	private String MESSAGE;
	private Object DISBURAL_DETAILS;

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

	public Object getDISBURAL_DETAILS() {
		return DISBURAL_DETAILS;
	}

	public void setDISBURAL_DETAILS(Object dISBURAL_DETAILS) {
		DISBURAL_DETAILS = dISBURAL_DETAILS;
	}

}
