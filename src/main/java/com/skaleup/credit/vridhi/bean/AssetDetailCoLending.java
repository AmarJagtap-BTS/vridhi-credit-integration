package com.skaleup.credit.vridhi.bean;

import java.util.List;

public class AssetDetailCoLending {
	public String asset_ahfc_ref;
	public String developer_name;
	public String property_type;
	public String asset_status;
	public String type_of_asset;
	public String address_line1;
	public String address_line2;
	public String pincode;
	public int city;
	public int state;
	public String market_value;
	public String build_up_area;
	public int floor_no;
	public String project_name;
	public String asset_subcategory;
	public String asset_description;
	public List<AssetLegalValidation> asset_legal_validations;

	public String getAsset_ahfc_ref() {
		return asset_ahfc_ref;
	}

	public void setAsset_ahfc_ref(String asset_ahfc_ref) {
		this.asset_ahfc_ref = asset_ahfc_ref;
	}

	public String getDeveloper_name() {
		return developer_name;
	}

	public void setDeveloper_name(String developer_name) {
		this.developer_name = developer_name;
	}

	public String getProperty_type() {
		return property_type;
	}

	public void setProperty_type(String property_type) {
		this.property_type = property_type;
	}

	public String getAsset_status() {
		return asset_status;
	}

	public void setAsset_status(String asset_status) {
		this.asset_status = asset_status;
	}

	public String getType_of_asset() {
		return type_of_asset;
	}

	public void setType_of_asset(String type_of_asset) {
		this.type_of_asset = type_of_asset;
	}

	public String getAddress_line1() {
		return address_line1;
	}

	public void setAddress_line1(String address_line1) {
		this.address_line1 = address_line1;
	}

	public String getAddress_line2() {
		return address_line2;
	}

	public void setAddress_line2(String address_line2) {
		this.address_line2 = address_line2;
	}

	public String getPincode() {
		return pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	public int getCity() {
		return city;
	}

	public void setCity(int city) {
		this.city = city;
	}

	public int getState() {
		return state;
	}

	public void setState(int state) {
		this.state = state;
	}

	public String getMarket_value() {
		return market_value;
	}

	public void setMarket_value(String market_value) {
		this.market_value = market_value;
	}

	public String getBuild_up_area() {
		return build_up_area;
	}

	public void setBuild_up_area(String build_up_area) {
		this.build_up_area = build_up_area;
	}

	public int getFloor_no() {
		return floor_no;
	}

	public void setFloor_no(int floor_no) {
		this.floor_no = floor_no;
	}

	public String getProject_name() {
		return project_name;
	}

	public void setProject_name(String project_name) {
		this.project_name = project_name;
	}

	public String getAsset_subcategory() {
		return asset_subcategory;
	}

	public void setAsset_subcategory(String asset_subcategory) {
		this.asset_subcategory = asset_subcategory;
	}

	public String getAsset_description() {
		return asset_description;
	}

	public void setAsset_description(String asset_description) {
		this.asset_description = asset_description;
	}

	public List<AssetLegalValidation> getAsset_legal_validations() {
		return asset_legal_validations;
	}

	public void setAsset_legal_validations(List<AssetLegalValidation> asset_legal_validations) {
		this.asset_legal_validations = asset_legal_validations;
	}

	@Override
	public String toString() {
		return "AssetDetailCoLending [asset_ahfc_ref=" + asset_ahfc_ref + ", developer_name=" + developer_name
				+ ", property_type=" + property_type + ", asset_status=" + asset_status + ", type_of_asset="
				+ type_of_asset + ", address_line1=" + address_line1 + ", address_line2=" + address_line2 + ", pincode="
				+ pincode + ", city=" + city + ", state=" + state + ", market_value=" + market_value
				+ ", build_up_area=" + build_up_area + ", floor_no=" + floor_no + ", project_name=" + project_name
				+ ", asset_subcategory=" + asset_subcategory + ", asset_description=" + asset_description
				+ ", asset_legal_validations=" + asset_legal_validations + "]";
	}

}