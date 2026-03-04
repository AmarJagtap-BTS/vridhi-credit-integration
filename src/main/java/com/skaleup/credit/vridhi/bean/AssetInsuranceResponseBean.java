package com.skaleup.credit.vridhi.bean;

import java.util.List;

public class AssetInsuranceResponseBean {

	private String status;

	private String message;

	private List<AssetInsuranceInfo> assetInsuranceInfo;

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public List<AssetInsuranceInfo> getAssetInsuranceInfo() {
		return assetInsuranceInfo;
	}

	public void setAssetInsuranceInfo(List<AssetInsuranceInfo> assetInsuranceInfo) {
		this.assetInsuranceInfo = assetInsuranceInfo;
	}

	@Override
	public String toString() {
		return "AssetInsuranceResponseBean [status=" + status + ", message=" + message + ", assetInsuranceInfo="
				+ assetInsuranceInfo + "]";
	}

}
