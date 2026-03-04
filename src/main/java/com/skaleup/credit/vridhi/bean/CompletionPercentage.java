package com.skaleup.credit.vridhi.bean;

public class CompletionPercentage {

	
private long disbeligibilitykey;
	
	private long disbeligibilitycd;
	
	private double propertycomppercentage;
	
	private double maxdisbeligibilitypercentage;

	public long getDisbeligibilitykey() {
		return disbeligibilitykey;
	}

	public void setDisbeligibilitykey(long disbeligibilitykey) {
		this.disbeligibilitykey = disbeligibilitykey;
	}

	public long getDisbeligibilitycd() {
		return disbeligibilitycd;
	}

	public void setDisbeligibilitycd(long disbeligibilitycd) {
		this.disbeligibilitycd = disbeligibilitycd;
	}

	public double getPropertycomppercentage() {
		return propertycomppercentage;
	}

	public void setPropertycomppercentage(double propertycomppercentage) {
		this.propertycomppercentage = propertycomppercentage;
	}

	public double getMaxdisbeligibilitypercentage() {
		return maxdisbeligibilitypercentage;
	}

	public void setMaxdisbeligibilitypercentage(double maxdisbeligibilitypercentage) {
		this.maxdisbeligibilitypercentage = maxdisbeligibilitypercentage;
	}


	@Override
	public String toString() {
		return "CompletionPercentage [disbeligibilitykey=" + disbeligibilitykey + ", disbeligibilitycd="
				+ disbeligibilitycd + ", propertycomppercentage=" + propertycomppercentage
				+ ", maxdisbeligibilitypercentage=" + maxdisbeligibilitypercentage + "]";
	}
	
	
}
