package com.skaleup.credit.vridhi.bean.colending;

public class Address {

//	@JsonProperty("addressline1")
	private String addressLineOne;

//	@JsonProperty("addressline2")
	private String addressLineTwo;
	private String city;
	private String state;
	private String pincode;

//	@JsonProperty("residencetype")
	private String residenceType;

//	@JsonProperty("residenseduration")
	private String residenceDuration;
	
//	@JsonProperty("residencetypecode")
	private String residenceTypeCode;

	public String getResidenceTypeCode() {
		return residenceTypeCode;
	}

	public void setResidenceTypeCode(String residenceTypeCode) {
		this.residenceTypeCode = residenceTypeCode;
	}

	public String getAddressLineOne() {
		return addressLineOne;
	}

	public Address setAddressLineOne(String addressLineOne) {
		this.addressLineOne = addressLineOne;
		return this;
	}

	public String getAddressLineTwo() {
		return addressLineTwo;
	}

	public Address setAddressLineTwo(String addressLineTwo) {
		this.addressLineTwo = addressLineTwo;
		return this;
	}

	public String getCity() {
		return city;
	}

	public Address setCity(String city) {
		this.city = city;
		return this;
	}

	public String getState() {
		return state;
	}

	public Address setState(String state) {
		this.state = state;
		return this;
	}

	public String getPincode() {
		return pincode;
	}

	public Address setPincode(String pincode) {
		this.pincode = pincode;
		return this;
	}

	public String getResidenceType() {
		return residenceType;
	}

	public Address setResidenceType(String residenceType) {
		this.residenceType = residenceType;
		return this;
	}

	public String getResidenceDuration() {
		return residenceDuration;
	}

	public Address setResidenceDuration(String residenceDuration) {
		this.residenceDuration = residenceDuration;
		return this;
	}

	@Override
	public String toString() {
		return "Address [addressLineOne=" + addressLineOne + ", addressLineTwo=" + addressLineTwo + ", city=" + city
				+ ", state=" + state + ", pincode=" + pincode + ", residenceType=" + residenceType
				+ ", residenceDuration=" + residenceDuration + "]";
	}

}
