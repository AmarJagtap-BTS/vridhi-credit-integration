package com.skaleup.credit.vridhi.bean;

public class PreDisbursalAssetDetailsCostEstimation {

	private String PROPERTY_CODE;
	private String COSTING_COMPONENT;
	private String COST;

	public PreDisbursalAssetDetailsCostEstimation() {
		this.PROPERTY_CODE = "";
		this.COSTING_COMPONENT = "";
		this.COST = "";
	}

	public String getCOSTING_COMPONENT() {
		return COSTING_COMPONENT;
	}

	public void setCOSTING_COMPONENT(String cOSTING_COMPONENT) {
		COSTING_COMPONENT = cOSTING_COMPONENT;
	}

	public String getCOST() {
		return COST;
	}

	public void setCOST(String cOST) {
		COST = cOST;
	}

	public String getPROPERTY_CODE() {
		return PROPERTY_CODE;
	}

	public void setPROPERTY_CODE(String pROPERTY_CODE) {
		PROPERTY_CODE = pROPERTY_CODE;
	}

}
