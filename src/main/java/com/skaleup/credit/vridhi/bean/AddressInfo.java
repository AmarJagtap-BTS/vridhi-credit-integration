package com.skaleup.credit.vridhi.bean;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

public class AddressInfo {

	@NotNull(message="AddressKey cannot be null")
	@NotEmpty(message="AddressKey cannot be Empty")
	private String addressKey;
	
	@Valid
	private Reference addressType;
	
	@NotNull(message="AddressLine1 cannot be null")
	@NotEmpty(message="AddressLine1 cannot be Empty")
	private String addressLine1;
	
	@NotNull(message="AddressLine2 cannot be null")
	@NotEmpty(message="AddressLine2 cannot be Empty")
	private String addressLine2;
	
	@Valid
	private String landmark;
	
	@NotNull(message="Pincode cannot be null")
	@NotEmpty(message="Pincode cannot be Empty")
	private String pincode;
	
	@Valid
	private Reference city;
	
	@Valid
	private Reference state;
	
	@Valid
	private Reference country;
	
	private Boolean preferredFlag;
	
	@NotNull(message="AddressSource cannot be null")
	@NotEmpty(message="AddressSource cannot be Empty")
	private String addressSource;
	
	@Valid
	private Reference residenceType;
	
	@Valid
	private String yearsAtAdd;
	
	@Valid
	private String monthsAtAdd;
	
	private String companyname;

	public String getAddressKey() {
		return addressKey;
	}

	public void setAddressKey(String addressKey) {
		this.addressKey = addressKey;
	}

	public Reference getAddressType() {
		return addressType;
	}

	public void setAddressType(Reference addressType) {
		this.addressType = addressType;
	}

	public String getAddressLine1() {
		return addressLine1;
	}

	public void setAddressLine1(String addressLine1) {
		this.addressLine1 = addressLine1;
	}

	public String getAddressLine2() {
		return addressLine2;
	}

	public void setAddressLine2(String addressLine2) {
		this.addressLine2 = addressLine2;
	}

	public String getPincode() {
		return pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	public Reference getCity() {
		return city;
	}

	public void setCity(Reference city) {
		this.city = city;
	}

	public Reference getState() {
		return state;
	}

	public void setState(Reference state) {
		this.state = state;
	}

	public Reference getCountry() {
		return country;
	}

	public void setCountry(Reference country) {
		this.country = country;
	}

	public Boolean getPreferredFlag() {
		return preferredFlag;
	}

	public void setPreferredFlag(Boolean preferredFlag) {
		this.preferredFlag = preferredFlag;
	}

	public String getAddressSource() {
		return addressSource;
	}

	public void setAddressSource(String addressSource) {
		this.addressSource = addressSource;
	}

	@Override
	public String toString() {
		return "AddressInfo [addressKey=" + addressKey + ", addressType=" + addressType + ", addressLine1="
				+ addressLine1 + ", addressLine2=" + addressLine2 + ", landmark=" + landmark + ", pincode=" + pincode
				+ ", city=" + city + ", state=" + state + ", country=" + country + ", preferredFlag=" + preferredFlag
				+ ", addressSource=" + addressSource + ", residenceType=" + residenceType + ", yearsAtAdd=" + yearsAtAdd
				+ ", monthsAtAdd=" + monthsAtAdd + ", companyname=" + companyname + "]";
	}

	public String getYearsAtAdd() {
		return yearsAtAdd;
	}

	public void setYearsAtAdd(String yearsAtAdd) {
		this.yearsAtAdd = yearsAtAdd;
	}

	public String getMonthsAtAdd() {
		return monthsAtAdd;
	}

	public void setMonthsAtAdd(String monthsAtAdd) {
		this.monthsAtAdd = monthsAtAdd;
	}

	public String getLandmark() {
		return landmark;
	}

	public void setLandmark(String landmark) {
		this.landmark = landmark;
	}

	public Reference getResidenceType() {
		return residenceType;
	}

	public void setResidenceType(Reference residenceType) {
		this.residenceType = residenceType;
	}

	public String getCompanyname() {
		return companyname;
	}

	public void setCompanyname(String companyname) {
		this.companyname = companyname;
	}

}
