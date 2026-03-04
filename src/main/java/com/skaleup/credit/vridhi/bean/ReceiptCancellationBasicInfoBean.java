package com.skaleup.credit.vridhi.bean;

public class ReceiptCancellationBasicInfoBean {

	private String PROSPECT_CODE;

	private String RECEIPT_NO;

	private String CANCELLATION_REMARKS;

	public ReceiptCancellationBasicInfoBean() {
		this.PROSPECT_CODE = "";
		this.RECEIPT_NO = "";
		this.CANCELLATION_REMARKS = "";
	}

	public String getPROSPECT_CODE() {
		return PROSPECT_CODE;
	}

	public void setPROSPECT_CODE(String pROSPECT_CODE) {
		PROSPECT_CODE = pROSPECT_CODE;
	}

	public String getRECEIPT_NO() {
		return RECEIPT_NO;
	}

	public void setRECEIPT_NO(String rECEIPT_NO) {
		RECEIPT_NO = rECEIPT_NO;
	}

	public String getCANCELLATION_REMARKS() {
		return CANCELLATION_REMARKS;
	}

	public void setCANCELLATION_REMARKS(String cANCELLATION_REMARKS) {
		CANCELLATION_REMARKS = cANCELLATION_REMARKS;
	}

	@Override
	public String toString() {
		return "ReceiptCancellationBasicInfoBean [PROSPECT_CODE=" + PROSPECT_CODE + ", RECEIPT_NO=" + RECEIPT_NO
				+ ", CANCELLATION_REMARKS=" + CANCELLATION_REMARKS + "]";
	}

}