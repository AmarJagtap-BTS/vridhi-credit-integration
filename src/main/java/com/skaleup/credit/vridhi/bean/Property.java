package com.skaleup.credit.vridhi.bean;

import java.util.ArrayList;
import java.util.List;

public class Property {

	private String propertyReference;
	private List<PropertyValueMap> propertyValueMap = new ArrayList<>();

	public String getPropertyReference() {
		return propertyReference;
	}

	public void setPropertyReference(String propertyReference) {
		this.propertyReference = propertyReference;
	}

	public List<PropertyValueMap> getPropertyValueMap() {
		return propertyValueMap;
	}

	public void setPropertyValueMap(List<PropertyValueMap> propertyValueMap) {
		this.propertyValueMap = propertyValueMap;
	}

	@Override
	public String toString() {
		return "Property [propertyReference=" + propertyReference + ", propertyValueMap=" + propertyValueMap + "]";
	}



}
