package com.skaleup.credit.vridhi.bean;

import java.util.List;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

public class DisbursementBean {

	@NotNull(message = "AppId cannot be null")
	@NotEmpty(message = "AppId cannot be Empty")
	private String applicationId;
	private String custId;
	private String stage;
	private LocationInfo locationInfo;
	private List<CustomerBasicInfo> customerBasicInfos;
	private Reference productInfo;
	private Reference businessInfo;
	private Reference productTypeInfo;
	private Reference productSubTypeInfo;
	private Reference schemeType;
	private LoanInformation loanInformation;
	private Reference branchInfo;
	private List<BankDetail> bankDetails;
	private List<AssetDetails> assetDetials;
	private TrancheInfo trancheInfo;
	private String l3ProductCode;
	private String emiAmount;

	public List<CustomerBasicInfo> getCustomerBasicInfos() {
		return customerBasicInfos;
	}

	public void setCustomerBasicInfos(List<CustomerBasicInfo> customerBasicInfos) {
		this.customerBasicInfos = customerBasicInfos;
	}

	public String getApplicationId() {
		return applicationId;
	}

	public void setApplicationId(String applicationId) {
		this.applicationId = applicationId;
	}

	public String getCustId() {
		return custId;
	}

	public void setCustId(String custId) {
		this.custId = custId;
	}

	public String getStage() {
		return stage;
	}

	public void setStage(String stage) {
		this.stage = stage;
	}

	public LocationInfo getLocationInfo() {
		return locationInfo;
	}

	public void setLocationInfo(LocationInfo locationInfo) {
		this.locationInfo = locationInfo;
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

	public Reference getProductSubTypeInfo() {
		return productSubTypeInfo;
	}

	public void setProductSubTypeInfo(Reference productSubTypeInfo) {
		this.productSubTypeInfo = productSubTypeInfo;
	}

	public LoanInformation getLoanInformation() {
		return loanInformation;
	}

	public void setLoanInformation(LoanInformation loanInformation) {
		this.loanInformation = loanInformation;
	}

	public Reference getBranchInfo() {
		return branchInfo;
	}

	public void setBranchInfo(Reference branchInfo) {
		this.branchInfo = branchInfo;
	}

	public List<BankDetail> getBankDetails() {
		return bankDetails;
	}

	public void setBankDetails(List<BankDetail> bankDetails) {
		this.bankDetails = bankDetails;
	}

	public List<AssetDetails> getAssetDetials() {
		return assetDetials;
	}

	public void setAssetDetials(List<AssetDetails> assetDetials) {
		this.assetDetials = assetDetials;
	}

	public TrancheInfo getTrancheInfo() {
		return trancheInfo;
	}

	public void setTrancheInfo(TrancheInfo trancheInfo) {
		this.trancheInfo = trancheInfo;
	}

	public Reference getSchemeType() {
		return schemeType;
	}

	public void setSchemeType(Reference schemeType) {
		this.schemeType = schemeType;
	}

	public String getL3ProductCode() {
		return l3ProductCode;
	}

	public void setL3ProductCode(String l3ProductCode) {
		this.l3ProductCode = l3ProductCode;
	}

	public String getEmiAmount() {
		return emiAmount;
	}

	public void setEmiAmount(String emiAmount) {
		this.emiAmount = emiAmount;
	}

	@Override
	public String toString() {
		return "DisbursementBean{" +
				"applicationId='" + applicationId + '\'' +
				", custId='" + custId + '\'' +
				", stage='" + stage + '\'' +
				", locationInfo=" + locationInfo +
				", customerBasicInfos=" + customerBasicInfos +
				", productInfo=" + productInfo +
				", businessInfo=" + businessInfo +
				", productTypeInfo=" + productTypeInfo +
				", productSubTypeInfo=" + productSubTypeInfo +
				", schemeType=" + schemeType +
				", loanInformation=" + loanInformation +
				", branchInfo=" + branchInfo +
				", bankDetails=" + bankDetails +
				", assetDetials=" + assetDetials +
				", trancheInfo=" + trancheInfo +
				", l3ProductCode='" + l3ProductCode + '\'' +
				", emiAmount='" + emiAmount + '\'' +
				'}';
	}
}
