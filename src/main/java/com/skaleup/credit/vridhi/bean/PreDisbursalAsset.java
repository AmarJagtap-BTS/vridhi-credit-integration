package com.skaleup.credit.vridhi.bean;

import java.util.ArrayList;
import java.util.List;

public class PreDisbursalAsset {

	private PreDisbursalAssetDetails ASSET_DETAILS;
	private List<PreDisbursalLegalValuation> LEGAL_VALUATION;
	private List<PreDisbursalTechnicalValuation> TECHNICAL_VALUATION;

	public PreDisbursalAsset() {
		this.ASSET_DETAILS = new PreDisbursalAssetDetails();
		this.LEGAL_VALUATION = new ArrayList<>();
		this.TECHNICAL_VALUATION = new ArrayList<>();
	}

	public PreDisbursalAssetDetails getASSET_DETAILS() {
		return ASSET_DETAILS;
	}

	public void setASSET_DETAILS(PreDisbursalAssetDetails aSSET_DETAILS) {
		ASSET_DETAILS = aSSET_DETAILS;
	}

	public List<PreDisbursalLegalValuation> getLEGAL_VALUATION() {
		return LEGAL_VALUATION;
	}

	public void setLEGAL_VALUATION(List<PreDisbursalLegalValuation> lEGAL_VALUATION) {
		LEGAL_VALUATION = lEGAL_VALUATION;
	}

	public List<PreDisbursalTechnicalValuation> getTECHNICAL_VALUATION() {
		return TECHNICAL_VALUATION;
	}

	public void setTECHNICAL_VALUATION(List<PreDisbursalTechnicalValuation> tECHNICAL_VALUATION) {
		TECHNICAL_VALUATION = tECHNICAL_VALUATION;
	}

}
