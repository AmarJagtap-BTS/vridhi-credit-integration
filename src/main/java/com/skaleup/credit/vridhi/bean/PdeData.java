package com.skaleup.credit.vridhi.bean;

public class PdeData {

	private String applicantTypeKey;
	private String applicationAttributeKey;
	private String custId;
	private Name applicantName;
	private PdePersonalDetail pdePersonalDetail;
	private PdeKYCInformation pdeKYCInformation;
	private PdeDemographicContactDetails pdeDemographicContactDetails;
	private PdeBusinessDetails pdeBusinessDetails;
	

	public PdePersonalDetail getPdePersonalDetail() {
		return pdePersonalDetail;
	}

	public void setPdePersonalDetail(PdePersonalDetail pdePersonalDetail) {
		this.pdePersonalDetail = pdePersonalDetail;
	}

	public PdeKYCInformation getPdeKYCInformation() {
		return pdeKYCInformation;
	}

	public void setPdeKYCInformation(PdeKYCInformation pdeKYCInformation) {
		this.pdeKYCInformation = pdeKYCInformation;
	}

	public PdeDemographicContactDetails getPdeDemographicContactDetails() {
		return pdeDemographicContactDetails;
	}

	public void setPdeDemographicContactDetails(PdeDemographicContactDetails pdeDemographicContactDetails) {
		this.pdeDemographicContactDetails = pdeDemographicContactDetails;
	}

	public PdeBusinessDetails getPdeBusinessDetails() {
		return pdeBusinessDetails;
	}

	public void setPdeBusinessDetails(PdeBusinessDetails pdeBusinessDetails) {
		this.pdeBusinessDetails = pdeBusinessDetails;
	}

	public String getApplicantTypeKey() {
		return applicantTypeKey;
	}

	public void setApplicantTypeKey(String applicantTypeKey) {
		this.applicantTypeKey = applicantTypeKey;
	}

	public Name getApplicantName() {
		return applicantName;
	}

	public void setApplicantName(Name applicantName) {
		this.applicantName = applicantName;
	}

	public String getApplicationAttributeKey() {
		return applicationAttributeKey;
	}

	public void setApplicationAttributeKey(String applicationAttributeKey) {
		this.applicationAttributeKey = applicationAttributeKey;
	}

	public String getCustId() {
		return custId;
	}

	public void setCustId(String custId) {
		this.custId = custId;
	}

	@Override
	public String toString() {
		return "PdeData [applicantTypeKey=" + applicantTypeKey + ", applicationAttributeKey=" + applicationAttributeKey
				+ ", custId=" + custId + ", applicantName=" + applicantName + ", pdePersonalDetail=" + pdePersonalDetail
				+ ", pdeKYCInformation=" + pdeKYCInformation + ", pdeDemographicContactDetails="
				+ pdeDemographicContactDetails + ", pdeBusinessDetails=" + pdeBusinessDetails + "]";
	}

	

}
