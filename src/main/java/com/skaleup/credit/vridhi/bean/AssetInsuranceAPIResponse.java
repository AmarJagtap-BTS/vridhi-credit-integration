package com.skaleup.credit.vridhi.bean;

import java.util.List;

public class AssetInsuranceAPIResponse {

	private String STATUS;
	
	private String MESSAGE;

	private ErrorResponse errorResponse;
	
	private List<AssetInsuranceDetails> ASSET_INSURANCE_INFO;

	public String getSTATUS() {
		return STATUS;
	}

	public void setSTATUS(String sTATUS) {
		STATUS = sTATUS;
	}

	public ErrorResponse getErrorResponse() {
		return errorResponse;
	}

	public void setErrorResponse(ErrorResponse errorResponse) {
		this.errorResponse = errorResponse;
	}

	public String getMESSAGE() {
		return MESSAGE;
	}

	public void setMESSAGE(String mESSAGE) {
		MESSAGE = mESSAGE;
	}

	public List<AssetInsuranceDetails> getASSET_INSURANCE_INFO() {
		return ASSET_INSURANCE_INFO;
	}

	public void setASSET_INSURANCE_INFO(List<AssetInsuranceDetails> aSSET_INSURANCE_INFO) {
		ASSET_INSURANCE_INFO = aSSET_INSURANCE_INFO;
	}
	
	
}
