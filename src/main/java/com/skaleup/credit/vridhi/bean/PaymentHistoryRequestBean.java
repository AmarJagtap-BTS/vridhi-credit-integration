package com.skaleup.credit.vridhi.bean;

public class PaymentHistoryRequestBean {
	private LocationInfo locationInfo;
	private String prospectcode;
	public LocationInfo getLocationInfo() {
		return locationInfo;
	}
	public void setLocationInfo(LocationInfo locationInfo) {
		this.locationInfo = locationInfo;
	}
	public String getProspectcode() {
		return prospectcode;
	}
	public void setProspectcode(String prospectcode) {
		this.prospectcode = prospectcode;
	}
	@Override
	public String toString() {
		return "PaymentHistoryRequestBean [locationInfo=" + locationInfo + ", prospectcode=" + prospectcode + "]";
	}
	
}
