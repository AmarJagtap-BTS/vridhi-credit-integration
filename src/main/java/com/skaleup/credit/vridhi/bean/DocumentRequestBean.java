package com.skaleup.credit.vridhi.bean;

public class DocumentRequestBean {
	
	private LocationInfo locationInfo;
	private DocumentDetailsResBean documentDetailsResBean;
	
	
	public LocationInfo getLocationInfo() {
		return locationInfo;
	}


	public void setLocationInfo(LocationInfo locationInfo) {
		this.locationInfo = locationInfo;
	}


	public DocumentDetailsResBean getDocumentDetailsResBean() {
		return documentDetailsResBean;
	}


	public void setDocumentDetailsResBean(DocumentDetailsResBean documentDetailsResBean) {
		this.documentDetailsResBean = documentDetailsResBean;
	}


	@Override
	public String toString() {
		return "DocumentRequestBean [locationInfo=" + locationInfo + ", documentDetailsResBean="
				+ documentDetailsResBean + "]";
	}


	
	
}
