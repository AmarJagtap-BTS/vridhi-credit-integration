package com.skaleup.credit.vridhi.bean;

public class PdePersonalDetail {

	private String salutation;
	private Long maritalStatusKey;
	private String firstNameSpouse;
	private String middleNameSpouse;
	private String lastNameSpouse;
	private String educationQualification;
	private String caste;
	private String religion;
	private String nameAsPerAadhar;
	private String maritalCode;
	private Boolean isUpdate;

	public String getSalutation() {
		return salutation;
	}

	public void setSalutation(String salutation) {
		this.salutation = salutation;
	}

	public Long getMaritalStatusKey() {
		return maritalStatusKey;
	}

	public void setMaritalStatusKey(Long maritalStatusKey) {
		this.maritalStatusKey = maritalStatusKey;
	}

	public String getFirstNameSpouse() {
		return firstNameSpouse;
	}

	public void setFirstNameSpouse(String firstNameSpouse) {
		this.firstNameSpouse = firstNameSpouse;
	}

	public String getMiddleNameSpouse() {
		return middleNameSpouse;
	}

	public void setMiddleNameSpouse(String middleNameSpouse) {
		this.middleNameSpouse = middleNameSpouse;
	}

	public String getLastNameSpouse() {
		return lastNameSpouse;
	}

	public void setLastNameSpouse(String lastNameSpouse) {
		this.lastNameSpouse = lastNameSpouse;
	}

	public String getEducationQualification() {
		return educationQualification;
	}

	public void setEducationQualification(String educationQualification) {
		this.educationQualification = educationQualification;
	}

	public String getCaste() {
		return caste;
	}

	public void setCaste(String caste) {
		this.caste = caste;
	}

	public String getReligion() {
		return religion;
	}

	public void setReligion(String religion) {
		this.religion = religion;
	}

	public String getNameAsPerAadhar() {
		return nameAsPerAadhar;
	}

	public void setNameAsPerAadhar(String nameAsPerAadhar) {
		this.nameAsPerAadhar = nameAsPerAadhar;
	}

	public Boolean getIsUpdate() {
		return isUpdate;
	}

	public void setIsUpdate(Boolean isUpdate) {
		this.isUpdate = isUpdate;
	}

	public String getMaritalCode() {
		return maritalCode;
	}

	public void setMaritalCode(String maritalCode) {
		this.maritalCode = maritalCode;
	}

	@Override
	public String toString() {
		return "PdePersonalDetail [salutation=" + salutation + ", maritalStatusKey=" + maritalStatusKey
				+ ", firstNameSpouse=" + firstNameSpouse + ", middleNameSpouse=" + middleNameSpouse
				+ ", lastNameSpouse=" + lastNameSpouse + ", educationQualification=" + educationQualification
				+ ", caste=" + caste + ", religion=" + religion + ", nameAsPerAadhar=" + nameAsPerAadhar
				+ ", maritalCode=" + maritalCode + ", isUpdate=" + isUpdate + "]";
	}

}
