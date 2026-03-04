package com.skaleup.credit.vridhi.bean;

public class PropertyValueMap {

	private String propertyType;
	private Long propertyValue;

	public String getPropertyType() {
		return propertyType;
	}

	public void setPropertyType(String propertyType) {
		this.propertyType = propertyType;
	}

	public Long getPropertyValue() {
		return propertyValue;
	}

	public void setPropertyValue(Long propertyValue) {
		this.propertyValue = propertyValue;
	}

	@Override
	public String toString() {
		return "PropertyValueMap [propertyType=" + propertyType + ", propertyValue=" + propertyValue + "]";
	}



}
