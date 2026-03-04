package com.skaleup.credit.vridhi.bean;

public class AssetDetails {

	private String propertyId;
	private Reference assetCategory;
	private Reference propertyType;
	private Reference propertyUsage;
	private String estimateValAmount;
	private AddressInfo assetAddress;
	private String assetCost;
	private Integer buildingAge;
	private String floor;
	private Long marketValue;

	public Reference getAssetCategory() {
		return assetCategory;
	}

	public void setAssetCategory(Reference assetCategory) {
		this.assetCategory = assetCategory;
	}

	public Reference getPropertyType() {
		return propertyType;
	}

	public void setPropertyType(Reference propertyType) {
		this.propertyType = propertyType;
	}

	public Reference getPropertyUsage() {
		return propertyUsage;
	}

	public void setPropertyUsage(Reference propertyUsage) {
		this.propertyUsage = propertyUsage;
	}

	public String getEstimateValAmount() {
		return estimateValAmount;
	}

	public void setEstimateValAmount(String estimateValAmount) {
		this.estimateValAmount = estimateValAmount;
	}

	public AddressInfo getAssetAddress() {
		return assetAddress;
	}

	public void setAssetAddress(AddressInfo assetAddress) {
		this.assetAddress = assetAddress;
	}

	public String getAssetCost() {
		return assetCost;
	}

	public void setAssetCost(String assetCost) {
		this.assetCost = assetCost;
	}

	public String getPropertyId() {
		return propertyId;
	}

	public void setPropertyId(String propertyId) {
		this.propertyId = propertyId;
	}

	public Integer getBuildingAge() {
		return buildingAge;
	}

	public void setBuildingAge(Integer buildingAge) {
		this.buildingAge = buildingAge;
	}

	public String getFloor() {
		return floor;
	}

	public void setFloor(String floor) {
		this.floor = floor;
	}

	public Long getMarketValue() {
		return marketValue;
	}

	public void setMarketValue(Long marketValue) {
		this.marketValue = marketValue;
	}

	@Override
	public String toString() {
		return "AssetDetails{" +
				"propertyId='" + propertyId + '\'' +
				", assetCategory=" + assetCategory +
				", propertyType=" + propertyType +
				", propertyUsage=" + propertyUsage +
				", estimateValAmount='" + estimateValAmount + '\'' +
				", assetAddress=" + assetAddress +
				", assetCost='" + assetCost + '\'' +
				", buildingAge=" + buildingAge +
				", floor='" + floor + '\'' +
				", marketValue=" + marketValue +
				'}';
	}
}
