package com.skaleup.credit.vridhi.bean.bhn;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CreateApplicationRequest {
	
//	@JsonProperty("case_id")
//	private String caseId;

	@JsonProperty(value ="loan_type")
	private String loanType;

	@JsonProperty("loan_subcategory")
	private String loanSubcategory;

	@JsonProperty("loan_purpose")
	private String loanPurpose;

	@JsonProperty("loan_amount")
	private Integer loanAmount;

	@JsonProperty("tenure_months")
	private String tenureMonths;

	@JsonProperty("market_value")
	private Integer marketValue;

	@JsonProperty("push_to_partner")
	private String pushToPartner;

	@JsonProperty("ahfc_pri_ref")
	private String ahfcPriRef;

	@JsonProperty("ahfc_sec_ref")
	private String ahfcSecRef;

	private List<Applicant> applicants;

	@JsonProperty("bt_details")
	private BtDetails btDetails;

	@JsonProperty("bank_details")
	private List<BankDetail> bankDetails;
	
	private List<Reference> references;

	private List<Applicant> guarantors;
	

//	public String getCaseId() {
//		return caseId;
//	}
//
//	public CreateApplicationRequest setCaseId(String caseId) {
//		this.caseId = caseId;
//		return this;
//	}

	public String getLoanType() {
		return loanType;
	}

	public CreateApplicationRequest setLoanType(String loanType) {
		this.loanType = loanType;
		return this;
	}

	public String getLoanSubcategory() {
		return loanSubcategory;
	}

	public CreateApplicationRequest setLoanSubcategory(String loanSubcategory) {
		this.loanSubcategory = loanSubcategory;
		return this;
	}

	public String getLoanPurpose() {
		return loanPurpose;
	}

	public CreateApplicationRequest setLoanPurpose(String loanPurpose) {
		this.loanPurpose = loanPurpose;
		return this;
	}

	public Integer getLoanAmount() {
		return loanAmount;
	}

	public CreateApplicationRequest setLoanAmount(Integer loanAmount) {
		this.loanAmount = loanAmount;
		return this;
	}

	public String getTenureMonths() {
		return tenureMonths;
	}

	public CreateApplicationRequest setTenureMonths(String tenureMonths) {
		this.tenureMonths = tenureMonths;
		return this;
	}

	public Integer getMarketValue() {
		return marketValue;
	}

	public CreateApplicationRequest setMarketValue(Integer marketValue) {
		this.marketValue = marketValue;
		return this;
	}

	public String getPushToPartner() {
		return pushToPartner;
	}

	public CreateApplicationRequest setPushToPartner(String pushToPartner) {
		this.pushToPartner = pushToPartner;
		return this;
	}

	public String getAhfcPriRef() {
		return ahfcPriRef;
	}

	public CreateApplicationRequest setAhfcPriRef(String ahfcPriRef) {
		this.ahfcPriRef = ahfcPriRef;
		return this;
	}

	public String getAhfcSecRef() {
		return ahfcSecRef;
	}

	public CreateApplicationRequest setAhfcSecRef(String ahfcSecRef) {
		this.ahfcSecRef = ahfcSecRef;
		return this;
	}

	public List<Applicant> getApplicants() {
		return applicants;
	}

	public CreateApplicationRequest setApplicants(List<Applicant> applicants) {
		this.applicants = applicants;
		return this;
	}

	public BtDetails getBtDetails() {
		return btDetails;
	}

	public CreateApplicationRequest setBtDetails(BtDetails btDetails) {
		this.btDetails = btDetails;
		return this;
	}

	public List<BankDetail> getBankDetails() {
		return bankDetails;
	}

	public CreateApplicationRequest setBankDetails(List<BankDetail> bankDetails) {
		this.bankDetails = bankDetails;
		return this;
	}
	
	public List<Reference> getReferences() {
		return references;
	}

	public CreateApplicationRequest setReferences(List<Reference> references) {
		this.references = references;
		return this;
	}

	public List<Applicant> getGuarantors() {
		return guarantors;
	}

	public CreateApplicationRequest setGuarantors(List<Applicant> guarantors) {
		this.guarantors = guarantors;
		return this;
	}

}
