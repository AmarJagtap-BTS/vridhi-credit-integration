package com.skaleup.credit.vridhi.bean;

public class PreDisbursalAssetDetailsValuation {

	private String AGENCY;
	private String AGENT_ID;
	private String PROPERTY_CODE;
	private String FLAG;
	private String LEGALVALID;

	public PreDisbursalAssetDetailsValuation() {
		this.AGENCY = "";
		this.AGENT_ID = "";
		this.setPROPERTY_CODE("");
		this.FLAG = "";
		this.LEGALVALID = "";
	}

	public String getAGENCY() {
		return AGENCY;
	}

	public void setAGENCY(String aGENCY) {
		AGENCY = aGENCY;
	}

	public String getAGENT_ID() {
		return AGENT_ID;
	}

	public void setAGENT_ID(String aGENT_ID) {
		AGENT_ID = aGENT_ID;
	}

	public String getFLAG() {
		return FLAG;
	}

	public void setFLAG(String fLAG) {
		FLAG = fLAG;
	}

	public String getLEGALVALID() {
		return LEGALVALID;
	}

	public void setLEGALVALID(String lEGALVALID) {
		LEGALVALID = lEGALVALID;
	}

	public String getPROPERTY_CODE() {
		return PROPERTY_CODE;
	}

	public void setPROPERTY_CODE(String pROPERTY_CODE) {
		PROPERTY_CODE = pROPERTY_CODE;
	}

}
