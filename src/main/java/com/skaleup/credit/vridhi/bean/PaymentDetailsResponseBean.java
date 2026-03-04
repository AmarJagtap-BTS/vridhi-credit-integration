package com.skaleup.credit.vridhi.bean;

import java.util.List;

public class PaymentDetailsResponseBean {
	
	private String STATUS;
	private String MESSAGE;
	private String PROSPECT_CODE;
	private List<PaymentDetailsBean> PAYMENT_DETAILS;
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
	public String getPROSPECT_CODE() {
		return PROSPECT_CODE;
	}
	public void setPROSPECT_CODE(String pROSPECT_CODE) {
		PROSPECT_CODE = pROSPECT_CODE;
	}
	public List<PaymentDetailsBean> getPAYMENT_DETAILS() {
		return PAYMENT_DETAILS;
	}
	public void setPAYMENT_DETAILS(List<PaymentDetailsBean> pAYMENT_DETAILS) {
		PAYMENT_DETAILS = pAYMENT_DETAILS;
	}
	@Override
	public String toString() {
		return "PaymentDetailsResponseBean [STATUS=" + STATUS + ", MESSAGE=" + MESSAGE + ", PROSPECT_CODE="
				+ PROSPECT_CODE + ", PAYMENT_DETAILS=" + PAYMENT_DETAILS + "]";
	}
	
	
	
	

}
