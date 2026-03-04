package com.skaleup.credit.vridhi.bean;

public class AssetInsuranceInfo {

	private Long prospectId;
	private Long insuranceId;
	public Long getProspectId() {
		return prospectId;
	}

	public void setProspectId(Long prospectId) {
		this.prospectId = prospectId;
	}

	public Long getInsuranceId() {
		return insuranceId;
	}

	public void setInsuranceId(Long insuranceId) {
		this.insuranceId = insuranceId;
	}

	@Override
	public String toString() {
		return "AssetInsuranceInfo [prospectId=" + prospectId + ", insuranceId=" + insuranceId + "]";
	}
	
}
