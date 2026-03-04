package com.skaleup.credit.vridhi.bean;

import java.util.List;

public class InsuranceResponseBean {
	private List<PersonalInsuranceResponseBean> personalInsuranceResponseBean;
	private List<AssetInsuranceResponseBean> assetInsuranceResponseBean;

	public List<PersonalInsuranceResponseBean> getPersonalInsuranceResponseBean() {
		return personalInsuranceResponseBean;
	}

	public void setPersonalInsuranceResponseBean(List<PersonalInsuranceResponseBean> personalInsuranceResponseBean) {
		this.personalInsuranceResponseBean = personalInsuranceResponseBean;
	}

	public List<AssetInsuranceResponseBean> getAssetInsuranceResponseBean() {
		return assetInsuranceResponseBean;
	}

	public void setAssetInsuranceResponseBean(List<AssetInsuranceResponseBean> assetInsuranceResponseBean) {
		this.assetInsuranceResponseBean = assetInsuranceResponseBean;
	}
}
