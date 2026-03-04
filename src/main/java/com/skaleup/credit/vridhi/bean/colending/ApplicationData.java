package com.skaleup.credit.vridhi.bean.colending;

import java.util.List;

public class ApplicationData {

	private String applicationkey;
	private String branch;
	private String loanTypeCode;
	private String loanType;
	private String loanSubCategoryCode;
	private String loanSubCategory;
	private String loanPurposeCode;
	private String loanPurpose;
	private String loanAmount;
	private String roi;
	private String tenure;
	private String loanRefNo;
	private List<ApplicantData> applicantList;
	private BtDetail btDetail;
	private List<PropertyDetail> propertyDetails;
	private List<String> sanctionConditions;
	private List<FeeDetail> feesDetails;
	private List<Reference> references;
	private String partnerId;
	private String partnerPercentage;

	public String getLoanTypeCode() {
		return loanTypeCode;
	}

	public void setLoanTypeCode(String loanTypeCode) {
		this.loanTypeCode = loanTypeCode;
	}

	public String getLoanSubCategoryCode() {
		return loanSubCategoryCode;
	}

	public void setLoanSubCategoryCode(String loanSubCategoryCode) {
		this.loanSubCategoryCode = loanSubCategoryCode;
	}

	public String getLoanPurposeCode() {
		return loanPurposeCode;
	}

	public void setLoanPurposeCode(String loanPurposeCode) {
		this.loanPurposeCode = loanPurposeCode;
	}

	public String getPartnerId() {
		return partnerId;
	}

	public void setPartnerId(String partnerId) {
		this.partnerId = partnerId;
	}

	public String getPartnerPercentage() {
		return partnerPercentage;
	}

	public void setPartnerPercentage(String partnerPercentage) {
		this.partnerPercentage = partnerPercentage;
	}

	public String getApplicationkey() {
		return applicationkey;
	}

	public ApplicationData setApplicationkey(String applicationkey) {
		this.applicationkey = applicationkey;
		return this;
	}

	public String getBranch() {
		return branch;
	}

	public ApplicationData setBranch(String branch) {
		this.branch = branch;
		return this;
	}

	public String getLoanType() {
		return loanType;
	}

	public ApplicationData setLoanType(String loanType) {
		this.loanType = loanType;
		return this;
	}

	public String getLoanSubCategory() {
		return loanSubCategory;
	}

	public ApplicationData setLoanSubCategory(String loanSubCategory) {
		this.loanSubCategory = loanSubCategory;
		return this;
	}

	public String getLoanPurpose() {
		return loanPurpose;
	}

	public ApplicationData setLoanPurpose(String loanPurpose) {
		this.loanPurpose = loanPurpose;
		return this;
	}

	public String getLoanAmount() {
		return loanAmount;
	}

	public ApplicationData setLoanAmount(String loanAmount) {
		this.loanAmount = loanAmount;
		return this;
	}

	public String getRoi() {
		return roi;
	}

	public ApplicationData setRoi(String roi) {
		this.roi = roi;
		return this;
	}

	public String getTenure() {
		return tenure;
	}

	public ApplicationData setTenure(String tenure) {
		this.tenure = tenure;
		return this;
	}

	public String getLoanRefNo() {
		return loanRefNo;
	}

	public ApplicationData setLoanRefNo(String loanRefNo) {
		this.loanRefNo = loanRefNo;
		return this;
	}

	public List<ApplicantData> getApplicantList() {
		return applicantList;
	}

	public ApplicationData setApplicantList(List<ApplicantData> applicantList) {
		this.applicantList = applicantList;
		return this;
	}

	public BtDetail getBtDetail() {
		return btDetail;
	}

	public ApplicationData setBtDetail(BtDetail btDetail) {
		this.btDetail = btDetail;
		return this;
	}

	public List<PropertyDetail> getPropertyDetails() {
		return propertyDetails;
	}

	public ApplicationData setPropertyDetails(List<PropertyDetail> propertyDetails) {
		this.propertyDetails = propertyDetails;
		return this;
	}

	public List<String> getSanctionConditions() {
		return sanctionConditions;
	}

	public ApplicationData setSanctionConditions(List<String> sanctionConditions) {
		this.sanctionConditions = sanctionConditions;
		return this;
	}

	public List<FeeDetail> getFeesDetails() {
		return feesDetails;
	}

	public ApplicationData setFeesDetails(List<FeeDetail> feesDetails) {
		this.feesDetails = feesDetails;
		return this;
	}

	public List<Reference> getReferences() {
		return references;
	}

	public ApplicationData setReferences(List<Reference> references) {
		this.references = references;
		return this;
	}

}
