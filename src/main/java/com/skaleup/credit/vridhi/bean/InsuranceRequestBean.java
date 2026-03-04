package com.skaleup.credit.vridhi.bean;


import java.util.List;

public class InsuranceRequestBean {
	
	private List<PersonalInsuranceRequestBean> personalInsuranceRequestBean;
	private List<AssetInsuranceRequestBean> assetInsuranceRequestBean;
	
	public List<PersonalInsuranceRequestBean> getPersonalInsuranceRequestBean() {
		return personalInsuranceRequestBean;
	}
	public void setPersonalInsuranceRequestBean(List<PersonalInsuranceRequestBean> personalInsuranceRequestBean) {
		this.personalInsuranceRequestBean = personalInsuranceRequestBean;
	}
	public List<AssetInsuranceRequestBean> getAssetInsuranceRequestBean() {
		return assetInsuranceRequestBean;
	}
	public void setAssetInsuranceRequestBean(List<AssetInsuranceRequestBean> assetInsuranceRequestBean) {
		this.assetInsuranceRequestBean = assetInsuranceRequestBean;
	}

	
}
