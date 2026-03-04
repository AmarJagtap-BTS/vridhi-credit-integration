package com.skaleup.credit.vridhi.bean;

import java.util.List;



public class FinancialHealthRequestBean {
	
	private List<FinancialHealthRequest> financialHealthRequestsList;
	private LocationInfo locationInfo;
	private String customerid;
	private Boolean isProspectCodeRequired;
	
	

	public Boolean getIsProspectCodeRequired() {
		return isProspectCodeRequired;
	}
	public void setIsProspectCodeRequired(Boolean isProspectCodeRequired) {
		this.isProspectCodeRequired = isProspectCodeRequired;
	}
	public List<FinancialHealthRequest> getFinancialHealthRequestsList() {
		return financialHealthRequestsList;
	}
	public void setFinancialHealthRequestsList(List<FinancialHealthRequest> financialHealthRequestsList) {
		this.financialHealthRequestsList = financialHealthRequestsList;
	}
	public LocationInfo getLocationInfo() {
		return locationInfo;
	}
	public void setLocationInfo(LocationInfo locationInfo) {
		this.locationInfo = locationInfo;
	}
	public String getCustomerid() {
		return customerid;
	}
	public void setCustomerid(String customerid) {
		this.customerid = customerid;
	}
	@Override
	public String toString() {
		return "FinancialHealthRequestBean [financialHealthRequestsList=" + financialHealthRequestsList
				+ ", locationInfo=" + locationInfo + ", customerid=" + customerid + ", isProspectCodeRequired="
				+ isProspectCodeRequired + "]";
	}

}
