package com.skaleup.credit.vridhi.bean;

public class InsuranceApplicantBean {
	
	private Long applicantInsuranceKey;
	
	private Long applicantkey;
	
	private Double height;

	private Double weight;

	
	public Long getApplicantkey() {
		return applicantkey;
	}

	public void setApplicantkey(Long applicantkey) {
		this.applicantkey = applicantkey;
	}

	public Double getHeight() {
		return height;
	}

	public void setHeight(Double height) {
		this.height = height;
	}

	public Double getWeight() {
		return weight;
	}

	public void setWeight(Double weight) {
		this.weight = weight;
	}

	public Long getApplicantInsuranceKey() {
		return applicantInsuranceKey;
	}

	public void setApplicantInsuranceKey(Long applicantInsuranceKey) {
		this.applicantInsuranceKey = applicantInsuranceKey;
	}

	@Override
	public String toString() {
		return "InsuranceApplicantBean [applicantInsuranceKey=" + applicantInsuranceKey + ", applicantkey="
				+ applicantkey + ", height=" + height + ", weight=" + weight + "]";
	}

}
