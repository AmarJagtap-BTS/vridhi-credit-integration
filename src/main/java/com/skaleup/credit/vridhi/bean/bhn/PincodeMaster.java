package com.skaleup.credit.vridhi.bean.bhn;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PincodeMaster {

	private String pincode;

	@JsonProperty("state_id")
	private Integer stateId;

	@JsonProperty("state_name")
	private String stateName;

	@JsonProperty("state_short_code")
	private String stateShortCode;

	private String taluka;

	private String district;

	private Integer tier;

	@JsonProperty("is_aspire")
	private Integer isAspire;

	@JsonProperty("city_id")
	private Integer cityId;

	@JsonProperty("city_name")
	private String cityName;

	@JsonProperty("location_name")
	private String locationName;

	public String getPincode() {
		return pincode;
	}

	public PincodeMaster setPincode(String pincode) {
		this.pincode = pincode;
		return this;
	}

	public Integer getStateId() {
		return stateId;
	}

	public PincodeMaster setStateId(Integer stateId) {
		this.stateId = stateId;
		return this;
	}

	public String getStateName() {
		return stateName;
	}

	public PincodeMaster setStateName(String stateName) {
		this.stateName = stateName;
		return this;
	}

	public String getStateShortCode() {
		return stateShortCode;
	}

	public PincodeMaster setStateShortCode(String stateShortCode) {
		this.stateShortCode = stateShortCode;
		return this;
	}

	public String getTaluka() {
		return taluka;
	}

	public PincodeMaster setTaluka(String taluka) {
		this.taluka = taluka;
		return this;
	}

	public String getDistrict() {
		return district;
	}

	public PincodeMaster setDistrict(String district) {
		this.district = district;
		return this;
	}

	public Integer getTier() {
		return tier;
	}

	public PincodeMaster setTier(Integer tier) {
		this.tier = tier;
		return this;
	}

	public Integer getIsAspire() {
		return isAspire;
	}

	public PincodeMaster setIsAspire(Integer isAspire) {
		this.isAspire = isAspire;
		return this;
	}

	public Integer getCityId() {
		return cityId;
	}

	public PincodeMaster setCityId(Integer cityId) {
		this.cityId = cityId;
		return this;
	}

	public String getCityName() {
		return cityName;
	}

	public PincodeMaster setCityName(String cityName) {
		this.cityName = cityName;
		return this;
	}

	public String getLocationName() {
		return locationName;
	}

	public PincodeMaster setLocationName(String locationName) {
		this.locationName = locationName;
		return this;
	}

}
