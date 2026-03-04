package com.skaleup.credit.vridhi.bean;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

public class ChargeCreationRequestBean {

	@NotNull(message = "Stage cannot be null")
	private String stage;

	@NotNull(message = "Tranche key is mandatory")
	private Long trancheKey;

	@Valid
	private List<ChargeCreationRequestDetails> chargeCreationRequestDetails;

	@Valid
	private LocationInfo locationInfo;

	public String getStage() {
		return stage;
	}

	public void setStage(String stage) {
		this.stage = stage;
	}

	public List<ChargeCreationRequestDetails> getChargeCreationRequestDetails() {
		return chargeCreationRequestDetails;
	}

	public void setChargeCreationRequestDetails(List<ChargeCreationRequestDetails> chargeCreationRequestDetails) {
		this.chargeCreationRequestDetails = chargeCreationRequestDetails;
	}

	public LocationInfo getLocationInfo() {
		return locationInfo;
	}

	public void setLocationInfo(LocationInfo locationInfo) {
		this.locationInfo = locationInfo;
	}

	public Long getTrancheKey() {
		return trancheKey;
	}

	public void setTrancheKey(Long trancheKey) {
		this.trancheKey = trancheKey;
	}

	@Override
	public String toString() {
		return "ChargeCreationRequestBean [stage=" + stage + ", trancheKey=" + trancheKey
				+ ", chargeCreationRequestDetails=" + chargeCreationRequestDetails + ", locationInfo=" + locationInfo
				+ "]";
	}

}
