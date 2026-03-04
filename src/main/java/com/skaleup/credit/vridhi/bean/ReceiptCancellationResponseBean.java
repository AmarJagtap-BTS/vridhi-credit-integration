package com.skaleup.credit.vridhi.bean;

public class ReceiptCancellationResponseBean {

	private String STATUS;
	
	private String MESSAGE;
	
	private ReceiptDetails RECEIPT_DETAILS;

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

	public ReceiptDetails getRECEIPT_DETAILS() {
		return RECEIPT_DETAILS;
	}

	public void setRECEIPT_DETAILS(ReceiptDetails rECEIPT_DETAILS) {
		RECEIPT_DETAILS = rECEIPT_DETAILS;
	}

	@Override
	public String toString() {
		return "ReceiptCancellationResponseBean [STATUS=" + STATUS + ", MESSAGE=" + MESSAGE + ", RECEIPT_DETAILS="
				+ RECEIPT_DETAILS + "]";
	}
	
}
