package com.skaleup.credit.vridhi.bean;

public class PersonalInsuranceResponseDetails {

	private Long personalInsuranceId;
	private Long prospectId;
	private String prospectCode;
	private String applicantCode;

	public Long getPersonalInsuranceId() {
		return personalInsuranceId;
	}

	public void setPersonalInsuranceId(Long personalInsuranceId) {
		this.personalInsuranceId = personalInsuranceId;
	}

	public Long getProspectId() {
		return prospectId;
	}

	public void setProspectId(Long prospectId) {
		this.prospectId = prospectId;
	}

	public String getProspectCode() {
		return prospectCode;
	}

	public void setProspectCode(String prospectCode) {
		this.prospectCode = prospectCode;
	}

	public String getApplicantCode() {
		return applicantCode;
	}

	public void setApplicantCode(String applicantCode) {
		this.applicantCode = applicantCode;
	}

	@Override
	public String toString() {
		return "PersonalInsuranceResponseDetails [personalInsuranceId=" + personalInsuranceId + ", prospectId="
				+ prospectId + ", prospectCode=" + prospectCode + ", applicantCode=" + applicantCode + "]";
	}

}
