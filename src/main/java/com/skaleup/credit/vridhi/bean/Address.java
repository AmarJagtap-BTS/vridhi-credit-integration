package com.skaleup.credit.vridhi.bean;

import java.io.Serializable;
import java.util.Objects;



public class Address implements Serializable {
	private static final long serialVersionUID = 1L;

//    @NotBlank(message = "addressTypeKey can not be null")
	private String addressKey;
	private String addressTypeKey;
	private String resiType;
	private String addressLine1;
	private String addressLine2;
	private String addressLine3;
//    @NotBlank(message = "pincode can not be null")
	private String pincode;
//    @NotBlank(message = "pincodeKey can not be null")
	private String pincodeKey;
	private String cityKey;
	private String stateKey;
	private String countryKey;
	private String addressSource;
	private String numberOfMonths;
	private String localitykey;
	private String cityName;
	// private Boolean preferredFlag;
	private LocationResponseBean pinCodeBean;
	private String postOfficeName;
	private String postOfficeCode;
	private String postofficeKey;

	@Override
	public int hashCode() {
		return Objects.hash(addressLine1, addressLine2, addressLine3, pincode);
	}

//    @Override
//    public boolean equals(Object obj) {
//          if (this == obj)
//                return true;
//          if (obj == null)
//                return false;
//          if (getClass() != obj.getClass())
//                return false;
//          Address other = (Address) obj;
//          return Objects.equals(addressLine1, other.addressLine1) && Objects.equals(addressLine2, other.addressLine2)&& Objects.equals(addressLine3, other.addressLine3)
//                      && Objects.equals(pincode, other.pincode);
//    }

	public String getAddressKey() {
		return addressKey;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Address other = (Address) obj;
		return Objects.equals(addressLine1, other.addressLine1) && Objects.equals(addressLine2, other.addressLine2)
				&& Objects.equals(addressLine3, other.addressLine3) && Objects.equals(pincode, other.pincode);
	}

	public void setAddressKey(String addressKey) {
		this.addressKey = addressKey;
	}

	public String getAddressTypeKey() {
		return addressTypeKey;
	}

	public void setAddressTypeKey(String addressTypeKey) {
		this.addressTypeKey = addressTypeKey;
	}

	public String getResiType() {
		return resiType;
	}

	public void setResiType(String resiType) {
		this.resiType = resiType;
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

	public String getAddressLine3() {
		return addressLine3;
	}

	public void setAddressLine3(String addressLine3) {
		this.addressLine3 = addressLine3;
	}

	public String getPincode() {
		return pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	public String getPincodeKey() {
		return pincodeKey;
	}

	public void setPincodeKey(String pincodeKey) {
		this.pincodeKey = pincodeKey;
	}

	public String getCityKey() {
		return cityKey;
	}

	public void setCityKey(String cityKey) {
		this.cityKey = cityKey;
	}

	public String getStateKey() {
		return stateKey;
	}

	public void setStateKey(String stateKey) {
		this.stateKey = stateKey;
	}

	public String getCountryKey() {
		return countryKey;
	}

	public void setCountryKey(String countryKey) {
		this.countryKey = countryKey;
	}

	

	public String getAddressSource() {
		return addressSource;
	}

	public void setAddressSource(String addressSource) {
		this.addressSource = addressSource;
	}

	public String getNumberOfMonths() {
		return numberOfMonths;
	}

	public void setNumberOfMonths(String numberOfMonths) {
		this.numberOfMonths = numberOfMonths;
	}

	public String getLocalitykey() {
		return localitykey;
	}

	public void setLocalitykey(String localitykey) {
		this.localitykey = localitykey;
	}

	public String getCityName() {
		return cityName;
	}

	public void setCityName(String cityName) {
		this.cityName = cityName;
	}

	public LocationResponseBean getPinCodeBean() {
		return pinCodeBean;
	}

	public void setPinCodeBean(LocationResponseBean pinCodeBean) {
		this.pinCodeBean = pinCodeBean;
	}

	public String getPostofficeKey() {
		return postofficeKey;
	}

	public void setPostofficeKey(String postofficeKey) {
		this.postofficeKey = postofficeKey;
	}

	public String getPostOfficeName() {
		return postOfficeName;
	}

	public void setPostOfficeName(String postOfficeName) {
		this.postOfficeName = postOfficeName;
	}

	public String getPostOfficeCode() {
		return postOfficeCode;
	}

	public void setPostOfficeCode(String postOfficeCode) {
		this.postOfficeCode = postOfficeCode;
	}

	@Override
	public String toString() {
		return "Address [addressKey=" + addressKey + ", addressTypeKey=" + addressTypeKey + ", resiType=" + resiType
				+ ", addressLine1=" + addressLine1 + ", addressLine2=" + addressLine2 + ", addressLine3=" + addressLine3
				+ ", pincode=" + pincode + ", pincodeKey=" + pincodeKey + ", cityKey=" + cityKey + ", stateKey="
				+ stateKey + ", countryKey=" + countryKey + ", addressSource=" + addressSource + ", numberOfMonths="
				+ numberOfMonths + ", localitykey=" + localitykey + ", cityName=" + cityName + ", pinCodeBean="
				+ pinCodeBean + ", postOfficeName=" + postOfficeName + ", postOfficeCode=" + postOfficeCode
				+ ", postofficeKey=" + postofficeKey + "]";
	}


	
}
 
 