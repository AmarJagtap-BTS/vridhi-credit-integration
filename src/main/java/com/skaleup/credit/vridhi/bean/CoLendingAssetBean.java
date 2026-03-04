package com.skaleup.credit.vridhi.bean;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CoLendingAssetBean {
	@JsonProperty("case_id")
	public String case_id;
	
	@JsonProperty("asset_details")
	public List<AssetDetailCoLending> asset_details;

	public String getCase_id() {
		return case_id;
	}

	public void setCase_id(String case_id) {
		this.case_id = case_id;
	}

	public List<AssetDetailCoLending> getAsset_details() {
		return asset_details;
	}

	public void setAsset_details(List<AssetDetailCoLending> asset_details) {
		this.asset_details = asset_details;
	}

	@Override
	public String toString() {
		return "CoLendingAssetBean [case_id=" + case_id + ", asset_details=" + asset_details + "]";
	}

}