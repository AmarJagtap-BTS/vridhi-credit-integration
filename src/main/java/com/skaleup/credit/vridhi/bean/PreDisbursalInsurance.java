package com.skaleup.credit.vridhi.bean;

public class PreDisbursalInsurance {

	private PreDisbursalPersonalInsurance PERSONAL_INSURANCE;
	private PreDisbursalAssetInsurance ASSET_INSURANCE;

	public PreDisbursalInsurance() {
		this.PERSONAL_INSURANCE = new PreDisbursalPersonalInsurance();
		this.ASSET_INSURANCE = new PreDisbursalAssetInsurance();
	}

	public PreDisbursalPersonalInsurance getPERSONAL_INSURANCE() {
		return PERSONAL_INSURANCE;
	}

	public void setPERSONAL_INSURANCE(PreDisbursalPersonalInsurance pERSONAL_INSURANCE) {
		PERSONAL_INSURANCE = pERSONAL_INSURANCE;
	}

	public PreDisbursalAssetInsurance getASSET_INSURANCE() {
		return ASSET_INSURANCE;
	}

	public void setASSET_INSURANCE(PreDisbursalAssetInsurance aSSET_INSURANCE) {
		ASSET_INSURANCE = aSSET_INSURANCE;
	}

}
