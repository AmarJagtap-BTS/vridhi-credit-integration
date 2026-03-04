package com.skaleup.credit.vridhi.bean.bhn;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ApplicantResponse {

	@JsonProperty("applicant_id")
	private Object applicantIds;

	@JsonProperty("applicant_type")
	private Object applicantTypes;

	@JsonProperty("ahfc_ref_id")
	private Object ahfcRefIds;

	@JsonProperty("guarantor_id")
	private Object guarantorIds;

	
	public Object getApplicantIds() {
		return applicantIds;
	}

	public Object setApplicantIds(Object applicantIds) {
		this.applicantIds = applicantIds;
		return this.applicantIds;
	}

	public Object getApplicantTypes() {
		return applicantTypes;
	}

	public Object setApplicantTypes(Object applicantTypes) {
		this.applicantTypes = applicantTypes;
		return this.applicantTypes;
	}

	public Object getAhfcRefIds() {
		return ahfcRefIds;
	}

	public Object setAhfcRefIds(Object ahfcRefIds) {
		this.ahfcRefIds = ahfcRefIds;
		return this.ahfcRefIds;
	}

	public Object getGuarantorIds() {
		return guarantorIds;
	}

	public Object setGuarantorIds(Object guarantorIds) {
		this.guarantorIds = guarantorIds;
		return this.guarantorIds;
	}

}
