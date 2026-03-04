package com.skaleup.credit.vridhi.bean.bhn;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CreateApplicationResponse {

	@JsonProperty("case_id")
	private String caseId;
	
	@JsonProperty("platform_reference_id")
	private String platformReferenceId;

	@JsonProperty("ahfc_pri_reference")
	private String ahfcPriReference;

	@JsonProperty("ahfc_sec_reference")
	private String ahfcSecReference;

	private ApplicantResponse applicants;
	private ApplicantResponse guarantors;
	private Reference references;

	@JsonProperty("bank_details")
	private BankDetail bankDetails;

	public String getCaseId() {
		return caseId;
	}

	public CreateApplicationResponse setCaseId(String caseId) {
		this.caseId = caseId;
		return this;
	}

	public String getAhfcPriReference() {
		return ahfcPriReference;
	}

	public CreateApplicationResponse setAhfcPriReference(String ahfcPriReference) {
		this.ahfcPriReference = ahfcPriReference;
		return this;
	}

	public String getAhfcSecReference() {
		return ahfcSecReference;
	}

	public CreateApplicationResponse setAhfcSecReference(String ahfcSecReference) {
		this.ahfcSecReference = ahfcSecReference;
		return this;
	}

	public ApplicantResponse getApplicants() {
		return applicants;
	}

	public CreateApplicationResponse setApplicants(ApplicantResponse applicants) {
		this.applicants = applicants;
		return this;
	}

	public ApplicantResponse getGuarantors() {
		return guarantors;
	}

	public CreateApplicationResponse setGuarantors(ApplicantResponse guarantors) {
		this.guarantors = guarantors;
		return this;
	}

	public Reference getReferences() {
		return references;
	}

	public CreateApplicationResponse setReferences(Reference references) {
		this.references = references;
		return this;
	}

	public BankDetail getBankDetails() {
		return bankDetails;
	}

	public CreateApplicationResponse setBankDetails(BankDetail bankDetails) {
		this.bankDetails = bankDetails;
		return this;
	}

	public String getPlatformReferenceId() {
		return platformReferenceId;
	}

	public void setPlatformReferenceId(String platformReferenceId) {
		this.platformReferenceId = platformReferenceId;
	}

}
