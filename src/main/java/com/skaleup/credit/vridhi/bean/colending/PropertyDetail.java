package com.skaleup.credit.vridhi.bean.colending;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PropertyDetail {

//	@JsonProperty("assettype")
	private String assetType;

//	@JsonProperty("addressline1")
	private String addressLineOne;

//	@JsonProperty("addressline2")
	private String addressLineTwo;

	private String city;
	private String state;
	private String pincode;
	private String floors;
	private String buildername;
	private String projectname;
	private List<String> propertyowners;
//	@JsonProperty("builtuparea")
	private String builtupArea;

	private String mortgageType;
	private String agreementvalue;

//	@JsonProperty("areaconsidered")
	private String areaConsidered;

//	@JsonProperty("costofproperty")
	private String costofProperty;
	
	private String constructionArea;

	private Integer distressedValue;
	private String fairMarketValue;
	private String realisableValue;
	private String assetBoundaryEast;
	private String assetBoundaryWest;
	private String assetBoundaryNorth;
	private String assetBoundarySouth;
	private String assetPlanApprovalAuthority;

	public String getAssetType() {
		return assetType;
	}

	public PropertyDetail setAssetType(String assetType) {
		this.assetType = assetType;
		return this;
	}

	public String getAddressLineOne() {
		return addressLineOne;
	}

	public PropertyDetail setAddressLineOne(String addressLineOne) {
		this.addressLineOne = addressLineOne;
		return this;
	}

	public String getAddressLineTwo() {
		return addressLineTwo;
	}

	public PropertyDetail setAddressLineTwo(String addressLineTwo) {
		this.addressLineTwo = addressLineTwo;
		return this;
	}

	public String getCity() {
		return city;
	}

	public PropertyDetail setCity(String city) {
		this.city = city;
		return this;
	}

	public String getState() {
		return state;
	}

	public PropertyDetail setState(String state) {
		this.state = state;
		return this;
	}

	public String getPincode() {
		return pincode;
	}

	public PropertyDetail setPincode(String pincode) {
		this.pincode = pincode;
		return this;
	}

	public String getFloors() {
		return floors;
	}

	public PropertyDetail setFloors(String floors) {
		this.floors = floors;
		return this;
	}

	public String getBuildername() {
		return buildername;
	}

	public PropertyDetail setBuildername(String buildername) {
		this.buildername = buildername;
		return this;
	}

	public String getProjectname() {
		return projectname;
	}

	public PropertyDetail setProjectname(String projectname) {
		this.projectname = projectname;
		return this;
	}

	public List<String> getPropertyowners() {
		return propertyowners;
	}

	public PropertyDetail setPropertyowners(List<String> propertyowners) {
		this.propertyowners = propertyowners;
		return this;
	}

	public String getBuiltupArea() {
		return builtupArea;
	}

	public PropertyDetail setBuiltupArea(String builtupArea) {
		this.builtupArea = builtupArea;
		return this;
	}

	public String getMortgageType() {
		return mortgageType;
	}

	public PropertyDetail setMortgageType(String mortgageType) {
		this.mortgageType = mortgageType;
		return this;
	}

	public String getAgreementvalue() {
		return agreementvalue;
	}

	public PropertyDetail setAgreementvalue(String agreementvalue) {
		this.agreementvalue = agreementvalue;
		return this;
	}

	public String getAreaConsidered() {
		return areaConsidered;
	}

	public PropertyDetail setAreaConsidered(String areaConsidered) {
		this.areaConsidered = areaConsidered;
		return this;
	}

	public String getCostofProperty() {
		return costofProperty;
	}

	public PropertyDetail setCostofProperty(String costofProperty) {
		this.costofProperty = costofProperty;
		return this;
	}

	public Integer getDistressedValue() {
		return distressedValue;
	}

	public PropertyDetail setDistressedValue(Integer distressedValue) {
		this.distressedValue = distressedValue;
		return this;
	}

	public String getFairMarketValue() {
		return fairMarketValue;
	}

	public PropertyDetail setFairMarketValue(String fairMarketValue) {
		this.fairMarketValue = fairMarketValue;
		return this;
	}

	public String getRealisableValue() {
		return realisableValue;
	}

	public PropertyDetail setRealisableValue(String realisableValue) {
		this.realisableValue = realisableValue;
		return this;
	}

	public String getAssetBoundaryEast() {
		return assetBoundaryEast;
	}

	public PropertyDetail setAssetBoundaryEast(String assetBoundaryEast) {
		this.assetBoundaryEast = assetBoundaryEast;
		return this;
	}

	public String getAssetBoundaryWest() {
		return assetBoundaryWest;
	}

	public PropertyDetail setAssetBoundaryWest(String assetBoundaryWest) {
		this.assetBoundaryWest = assetBoundaryWest;
		return this;
	}

	public String getAssetBoundaryNorth() {
		return assetBoundaryNorth;
	}

	public PropertyDetail setAssetBoundaryNorth(String assetBoundaryNorth) {
		this.assetBoundaryNorth = assetBoundaryNorth;
		return this;
	}

	public String getAssetBoundarySouth() {
		return assetBoundarySouth;
	}

	public PropertyDetail setAssetBoundarySouth(String assetBoundarySouth) {
		this.assetBoundarySouth = assetBoundarySouth;
		return this;
	}

	public String getAssetPlanApprovalAuthority() {
		return assetPlanApprovalAuthority;
	}

	public PropertyDetail setAssetPlanApprovalAuthority(String assetPlanApprovalAuthority) {
		this.assetPlanApprovalAuthority = assetPlanApprovalAuthority;
		return this;
	}

	public String getConstructionArea() {
		return constructionArea;
	}

	public void setConstructionArea(String constructionArea) {
		this.constructionArea = constructionArea;
	}

}
