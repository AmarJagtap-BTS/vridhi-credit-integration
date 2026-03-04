package com.skaleup.credit.vridhi.bean;

public class Insurance {

	private PersonalInsurance PERSONAL_INSURANCE;
	private AssetInsurance ASSET_INSURANCE;

	public PersonalInsurance getPERSONAL_INSURANCE() {
		return PERSONAL_INSURANCE;
	}

	public void setPERSONAL_INSURANCE(PersonalInsurance pERSONAL_INSURANCE) {
		PERSONAL_INSURANCE = pERSONAL_INSURANCE;
	}

	public AssetInsurance getASSET_INSURANCE() {
		return ASSET_INSURANCE;
	}

	public void setASSET_INSURANCE(AssetInsurance aSSET_INSURANCE) {
		ASSET_INSURANCE = aSSET_INSURANCE;
	}

	@Override
	public String toString() {
		return "Insurance [PERSONAL_INSURANCE=" + PERSONAL_INSURANCE + ", ASSET_INSURANCE=" + ASSET_INSURANCE + "]";
	}

}
