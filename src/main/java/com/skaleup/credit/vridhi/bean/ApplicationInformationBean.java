package com.skaleup.credit.vridhi.bean;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

public class ApplicationInformationBean {

	private String applicationId;

	@NotNull(message = "CustId cannot be null")
	@NotEmpty(message = "CustId cannot be Empty")
	private String custId;

	private String oldCustId;

	@NotNull(message = "Stage cannot be null")
	private String stage;

	@Valid
	private LocationInfo locationInfo;

	@Valid
	private DemographicInformation demographicInformation;

	@Valid
	private List<AddressInfo> addressInfo;

	@Valid
	private Reference productInfo;

	@Valid
	private Reference businessInfo;

	@Valid
	private Reference productTypeInfo;

	@Valid
	private Reference productSubTypeInfo;

	@Valid
	private LoanInformation loanInformation;

	@Valid
	private Reference branchInfo;

//	private String relationshipManager;
//
//	public String getRelationshipManager() {
//		return relationshipManager;
//	}
//
//	public void setRelationshipManager(String relationshipManager) {
//		this.relationshipManager = relationshipManager;
//	}

	public DemographicInformation getDemographicInformation() {
		return demographicInformation;
	}

	public String getCustId() {
		return custId;
	}

	public void setCustId(String custId) {
		this.custId = custId;
	}

	public void setDemographicInformation(DemographicInformation demographicInformation) {
		this.demographicInformation = demographicInformation;
	}

	public List<AddressInfo> getAddressInfo() {
		return addressInfo;
	}

	public void setAddressInfo(List<AddressInfo> addressInfo) {
		this.addressInfo = addressInfo;
	}

	public Reference getProductInfo() {
		return productInfo;
	}

	public void setProductInfo(Reference productInfo) {
		this.productInfo = productInfo;
	}

	public Reference getBusinessInfo() {
		return businessInfo;
	}

	public void setBusinessInfo(Reference businessInfo) {
		this.businessInfo = businessInfo;
	}

	public Reference getProductTypeInfo() {
		return productTypeInfo;
	}

	public void setProductTypeInfo(Reference productTypeInfo) {
		this.productTypeInfo = productTypeInfo;
	}

	public String getApplicationId() {
		return applicationId;
	}

	public void setApplicationId(String applicationId) {
		this.applicationId = applicationId;
	}

	public LocationInfo getLocationInfo() {
		return locationInfo;
	}

	public void setLocationInfo(LocationInfo locationInfo) {
		this.locationInfo = locationInfo;
	}

	public LoanInformation getLoanInformation() {
		return loanInformation;
	}

	public void setLoanInformation(LoanInformation loanInformation) {
		this.loanInformation = loanInformation;
	}

	public Reference getProductSubTypeInfo() {
		return productSubTypeInfo;
	}

	public void setProductSubTypeInfo(Reference productSubTypeInfo) {
		this.productSubTypeInfo = productSubTypeInfo;
	}

	public Reference getBranchInfo() {
		return branchInfo;
	}

	public void setBranchInfo(Reference branchInfo) {
		this.branchInfo = branchInfo;
	}

	public String getStage() {
		return stage;
	}

	public void setStage(String stage) {
		this.stage = stage;
	}

	public String getOldCustId() {
		return oldCustId;
	}

	public void setOldCustId(String oldCustId) {
		this.oldCustId = oldCustId;
	}

	@Override
	public String toString() {
		return "ApplicationInformationBean [applicationId=" + applicationId + ", custId=" + custId + ", stage=" + stage
				+ ", locationInfo=" + locationInfo + ", demographicInformation=" + demographicInformation
				+ ", addressInfo=" + addressInfo + ", productInfo=" + productInfo + ", businessInfo=" + businessInfo
				+ ", productTypeInfo=" + productTypeInfo + ", productSubTypeInfo=" + productSubTypeInfo
				+ ", loanInformation=" + loanInformation + ", branchInfo=" + branchInfo + "]";
	}

}
