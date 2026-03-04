package com.skaleup.credit.vridhi.bean;

import java.util.ArrayList;
import java.util.List;

public class PreDisbursalAssetDetails {

	private String ASSET_ID;
	private String PROPERTY_CODE;
	private String ASSET_CATEGORY;
	private String TRANSACTION_TYPE;
	private String PROPERTY_TYPE;
	private String CONSTRUCTION_STATUS;
	private String ASSET_TYPE;
	private String LAND_AUTHORITY;
	private String DESCRIPTION;
	private String EST_VALUATION_AMT;
	private String ADDRESS_1;
	private String ADDRESS_2;
	private String ADDRESS_3;
	private String LOCALITY;
	private String STATE;
	private String CITY;
	private String COUNTRY;
	private String PIN_CODE;
	private String LANDMARK;
	private List<PreDisbursalAssetDetailsCostEstimation> COST_ESTIMATION;
	private List<PreDisbursalAssetDetailsValuation> LEGAL_VAL;
	private List<PreDisbursalAssetDetailsValuation> TECH_VAL;

	public PreDisbursalAssetDetails() {
		this.ASSET_ID = "";
		this.PROPERTY_CODE = "";
		this.ASSET_CATEGORY = "";
		this.TRANSACTION_TYPE = "";
		this.PROPERTY_TYPE = "";
		this.CONSTRUCTION_STATUS = "";
		this.ASSET_TYPE = "";
		this.LAND_AUTHORITY = "";
		this.DESCRIPTION = "";
		this.EST_VALUATION_AMT = "";
		this.ADDRESS_1 = "";
		this.ADDRESS_2 = "";
		this.ADDRESS_3 = "";
		this.LOCALITY = "";
		this.STATE = "";
		this.CITY = "";
		this.COUNTRY = "";
		this.PIN_CODE = "";
		this.LANDMARK = "";
		this.COST_ESTIMATION = new ArrayList<>();
		this.LEGAL_VAL = new ArrayList<>();
		this.TECH_VAL = new ArrayList<>();

	}

	public List<PreDisbursalAssetDetailsCostEstimation> getCOST_ESTIMATION() {
		return COST_ESTIMATION;
	}

	public void setCOST_ESTIMATION(List<PreDisbursalAssetDetailsCostEstimation> cOST_ESTIMATION) {
		COST_ESTIMATION = cOST_ESTIMATION;
	}

	public List<PreDisbursalAssetDetailsValuation> getLEGAL_VAL() {
		return LEGAL_VAL;
	}

	public void setLEGAL_VAL(List<PreDisbursalAssetDetailsValuation> lEGAL_VAL) {
		LEGAL_VAL = lEGAL_VAL;
	}

	public List<PreDisbursalAssetDetailsValuation> getTECH_VAL() {
		return TECH_VAL;
	}

	public void setTECH_VAL(List<PreDisbursalAssetDetailsValuation> tECH_VAL) {
		TECH_VAL = tECH_VAL;
	}

	public String getASSET_ID() {
		return ASSET_ID;
	}

	public void setASSET_ID(String aSSET_ID) {
		ASSET_ID = aSSET_ID;
	}

	public String getASSET_CATEGORY() {
		return ASSET_CATEGORY;
	}

	public void setASSET_CATEGORY(String aSSET_CATEGORY) {
		ASSET_CATEGORY = aSSET_CATEGORY;
	}

	public String getTRANSACTION_TYPE() {
		return TRANSACTION_TYPE;
	}

	public void setTRANSACTION_TYPE(String tRANSACTION_TYPE) {
		TRANSACTION_TYPE = tRANSACTION_TYPE;
	}

	public String getPROPERTY_TYPE() {
		return PROPERTY_TYPE;
	}

	public void setPROPERTY_TYPE(String pROPERTY_TYPE) {
		PROPERTY_TYPE = pROPERTY_TYPE;
	}

	public String getCONSTRUCTION_STATUS() {
		return CONSTRUCTION_STATUS;
	}

	public void setCONSTRUCTION_STATUS(String cONSTRUCTION_STATUS) {
		CONSTRUCTION_STATUS = cONSTRUCTION_STATUS;
	}

	public String getASSET_TYPE() {
		return ASSET_TYPE;
	}

	public void setASSET_TYPE(String aSSET_TYPE) {
		ASSET_TYPE = aSSET_TYPE;
	}

	public String getLAND_AUTHORITY() {
		return LAND_AUTHORITY;
	}

	public void setLAND_AUTHORITY(String lAND_AUTHORITY) {
		LAND_AUTHORITY = lAND_AUTHORITY;
	}

	public String getDESCRIPTION() {
		return DESCRIPTION;
	}

	public void setDESCRIPTION(String dESCRIPTION) {
		DESCRIPTION = dESCRIPTION;
	}

	public String getEST_VALUATION_AMT() {
		return EST_VALUATION_AMT;
	}

	public void setEST_VALUATION_AMT(String eST_VALUATION_AMT) {
		EST_VALUATION_AMT = eST_VALUATION_AMT;
	}

	public String getADDRESS_1() {
		return ADDRESS_1;
	}

	public void setADDRESS_1(String aDDRESS_1) {
		ADDRESS_1 = aDDRESS_1;
	}

	public String getADDRESS_2() {
		return ADDRESS_2;
	}

	public void setADDRESS_2(String aDDRESS_2) {
		ADDRESS_2 = aDDRESS_2;
	}

	public String getADDRESS_3() {
		return ADDRESS_3;
	}

	public void setADDRESS_3(String aDDRESS_3) {
		ADDRESS_3 = aDDRESS_3;
	}

	public String getLOCALITY() {
		return LOCALITY;
	}

	public void setLOCALITY(String lOCALITY) {
		LOCALITY = lOCALITY;
	}

	public String getSTATE() {
		return STATE;
	}

	public void setSTATE(String sTATE) {
		STATE = sTATE;
	}

	public String getCITY() {
		return CITY;
	}

	public void setCITY(String cITY) {
		CITY = cITY;
	}

	public String getCOUNTRY() {
		return COUNTRY;
	}

	public void setCOUNTRY(String cOUNTRY) {
		COUNTRY = cOUNTRY;
	}

	public String getPIN_CODE() {
		return PIN_CODE;
	}

	public void setPIN_CODE(String pIN_CODE) {
		PIN_CODE = pIN_CODE;
	}

	public String getLANDMARK() {
		return LANDMARK;
	}

	public void setLANDMARK(String lANDMARK) {
		LANDMARK = lANDMARK;
	}

	public String getPROPERTY_CODE() {
		return PROPERTY_CODE;
	}

	public void setPROPERTY_CODE(String pROPERTY_CODE) {
		PROPERTY_CODE = pROPERTY_CODE;
	}
}
