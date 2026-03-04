package com.skaleup.credit.vridhi.bean;

public class FinicialHealthRequest {
	
	private String prospectcode;
	private String customercode;
	private String applicationid;
	private LocationInfo locationInfo;
	
	public String getProspectcode() {
		return prospectcode;
	}
	public void setProspectcode(String prospectcode) {
		this.prospectcode = prospectcode;
	}
	public String getCustomercode() {
		return customercode;
	}
	public void setCustomercode(String customercode) {
		this.customercode = customercode;
	}
	public String getApplicationid() {
		return applicationid;
	}
	public void setApplicationid(String applicationid) {
		this.applicationid = applicationid;
	}
	public LocationInfo getLocationInfo() {
		return locationInfo;
	}
	public void setLocationInfo(LocationInfo locationInfo) {
		this.locationInfo = locationInfo;
	}
	@Override
	public String toString() {
		return "FinicialHealthRequest [prospectcode=" + prospectcode + ", customercode=" + customercode
				+ ", applicationid=" + applicationid + ", locationInfo=" + locationInfo + "]";
	}
	
	

	
	

}
