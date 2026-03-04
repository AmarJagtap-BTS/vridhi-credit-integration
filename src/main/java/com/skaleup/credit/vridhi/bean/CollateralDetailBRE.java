package com.skaleup.credit.vridhi.bean;

import java.util.ArrayList;
import java.util.List;

public class CollateralDetailBRE {
	private String typeOfLoan;
	private List<Property> properties = new ArrayList<>();

	public String getTypeOfLoan() {
		return typeOfLoan;
	}

	public void setTypeOfLoan(String typeOfLoan) {
		this.typeOfLoan = typeOfLoan;
	}

	public List<Property> getProperties() {
		return properties;
	}

	public void setProperties(List<Property> properties) {
		this.properties = properties;
	}

	@Override
	public String toString() {
		return "CollateralDetailBRE [typeOfLoan=" + typeOfLoan + ", properties=" + properties + "]";
	}

}
