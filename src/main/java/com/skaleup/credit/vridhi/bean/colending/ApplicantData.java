package com.skaleup.credit.vridhi.bean.colending;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ApplicantData {

//	@JsonProperty("applicanttype")
	private int applicantType;

//	@JsonProperty("appattrbkey")
	private String attributeKey;

//	@JsonProperty("firstname")
	private String firstName;

	@JsonProperty("middlename")
	private String middleName;

//	@JsonProperty("lastname")
	private String lastName;

	private String mobile;
	private String pan;
	private String adhaar;
	private String dob;
	private String email;
	private String gender;
	private String ckyc;
	private String voterid;

//	@JsonProperty("maritalstatus")
	private String maritalStatus;

//	@JsonProperty("fathername")
	private String fatherName;

	private String qualification;
	private String religion;
	private String caste;
	private String currentEmi;

//	@JsonProperty("employmenttype")
	private String employmentType;

//	@JsonProperty("maritalstatuscode")
	private String maritalStatusCode;

//	@JsonProperty("employmenttypecode")
	private String employmentTypeCode;

//	@JsonProperty("companybusinessname")
	private String companyBusinessName;

//	@JsonProperty("businesssince")
	private String businessSince;
	private String gstn;

	private String designation;
	private String netMonthlyIncome;
	private String grossMonthlyIncome;
	private String modeofSalary;

//	@JsonProperty("officephone")
	private String officePhone;

//	@JsonProperty("totalworkexperience")
	private Integer totalWorkExperience;

//	@JsonProperty("currentworkexperience")
	private Integer currentWorkExperience;

//	@JsonProperty("incomeconsidered")
	private Integer incomeConsidered;

//	@JsonProperty("relationshipwithprimary")
	private String relationshipwithPrimary;

//	@JsonProperty("bankdetails")
	private List<BankDetail> bankDetails;

//	@JsonProperty("currentaddress")
	private List<Address> currentAddress;

//	@JsonProperty("residentialaddress")
	private List<Address> residentialAddress;

//	@JsonProperty("workaddress")
	private List<Address> workAddress;

	public int getApplicantType() {
		return applicantType;
	}

	public String getMiddleName() {
		return middleName;
	}

	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}

	public String getMaritalStatusCode() {
		return maritalStatusCode;
	}

	public void setMaritalStatusCode(String maritalStatusCode) {
		this.maritalStatusCode = maritalStatusCode;
	}

	public String getEmploymentTypeCode() {
		return employmentTypeCode;
	}

	public void setEmploymentTypeCode(String employmentTypeCode) {
		this.employmentTypeCode = employmentTypeCode;
	}

	public ApplicantData setApplicantType(int applicantType) {
		this.applicantType = applicantType;
		return this;
	}

	public String getAttributeKey() {
		return attributeKey;
	}

	public ApplicantData setAttributeKey(String attributeKey) {
		this.attributeKey = attributeKey;
		return this;
	}

	public String getFirstName() {
		return firstName;
	}

	public ApplicantData setFirstName(String firstName) {
		this.firstName = firstName;
		return this;
	}

	public String getLastName() {
		return lastName;
	}

	public ApplicantData setLastName(String lastName) {
		this.lastName = lastName;
		return this;
	}

	public String getMobile() {
		return mobile;
	}

	public ApplicantData setMobile(String mobile) {
		this.mobile = mobile;
		return this;
	}

	public String getPan() {
		return pan;
	}

	public ApplicantData setPan(String pan) {
		this.pan = pan;
		return this;
	}

	public String getAdhaar() {
		return adhaar;
	}

	public ApplicantData setAdhaar(String adhaar) {
		this.adhaar = adhaar;
		return this;
	}

	public String getDob() {
		return dob;
	}

	public ApplicantData setDob(String dob) {
		this.dob = dob;
		return this;
	}

	public String getEmail() {
		return email;
	}

	public ApplicantData setEmail(String email) {
		this.email = email;
		return this;
	}

	public String getGender() {
		return gender;
	}

	public ApplicantData setGender(String gender) {
		this.gender = gender;
		return this;
	}

	public String getCkyc() {
		return ckyc;
	}

	public ApplicantData setCkyc(String ckyc) {
		this.ckyc = ckyc;
		return this;
	}

	public String getMaritalStatus() {
		return maritalStatus;
	}

	public ApplicantData setMaritalStatus(String maritalStatus) {
		this.maritalStatus = maritalStatus;
		return this;
	}

	public String getFatherName() {
		return fatherName;
	}

	public ApplicantData setFatherName(String fatherName) {
		this.fatherName = fatherName;
		return this;
	}

	public String getQualification() {
		return qualification;
	}

	public ApplicantData setQualification(String qualification) {
		this.qualification = qualification;
		return this;
	}

	public String getReligion() {
		return religion;
	}

	public ApplicantData setReligion(String religion) {
		this.religion = religion;
		return this;
	}

	public String getCaste() {
		return caste;
	}

	public ApplicantData setCaste(String caste) {
		this.caste = caste;
		return this;
	}

	public String getCurrentEmi() {
		return currentEmi;
	}

	public ApplicantData setCurrentEmi(String currentEmi) {
		this.currentEmi = currentEmi;
		return this;
	}

	public String getEmploymentType() {
		return employmentType;
	}

	public ApplicantData setEmploymentType(String employmentType) {
		this.employmentType = employmentType;
		return this;
	}

	public String getCompanyBusinessName() {
		return companyBusinessName;
	}

	public ApplicantData setCompanyBusinessName(String companyBusinessName) {
		this.companyBusinessName = companyBusinessName;
		return this;
	}

	public String getBusinessSince() {
		return businessSince;
	}

	public ApplicantData setBusinessSince(String businessSince) {
		this.businessSince = businessSince;
		return this;
	}

	public String getGstn() {
		return gstn;
	}

	public ApplicantData setGstn(String gstn) {
		this.gstn = gstn;
		return this;
	}

	public String getDesignation() {
		return designation;
	}

	public ApplicantData setDesignation(String designation) {
		this.designation = designation;
		return this;
	}

	public String getNetMonthlyIncome() {
		return netMonthlyIncome;
	}

	public ApplicantData setNetMonthlyIncome(String netMonthlyIncome) {
		this.netMonthlyIncome = netMonthlyIncome;
		return this;
	}

	public String getGrossMonthlyIncome() {
		return grossMonthlyIncome;
	}

	public ApplicantData setGrossMonthlyIncome(String grossMonthlyIncome) {
		this.grossMonthlyIncome = grossMonthlyIncome;
		return this;
	}

	public String getModeofSalary() {
		return modeofSalary;
	}

	public ApplicantData setModeofSalary(String modeofSalary) {
		this.modeofSalary = modeofSalary;
		return this;
	}

	public String getOfficePhone() {
		return officePhone;
	}

	public ApplicantData setOfficePhone(String officePhone) {
		this.officePhone = officePhone;
		return this;
	}

	public Integer getTotalWorkExperience() {
		return totalWorkExperience;
	}

	public ApplicantData setTotalWorkExperience(Integer totalWorkExperience) {
		this.totalWorkExperience = totalWorkExperience;
		return this;
	}

	public Integer getCurrentWorkExperience() {
		return currentWorkExperience;
	}

	public ApplicantData setCurrentWorkExperience(Integer currentWorkExperience) {
		this.currentWorkExperience = currentWorkExperience;
		return this;
	}

	public Integer getIncomeConsidered() {
		return incomeConsidered;
	}

	public ApplicantData setIncomeConsidered(Integer incomeConsidered) {
		this.incomeConsidered = incomeConsidered;
		return this;
	}

	public String getRelationshipwithPrimary() {
		return relationshipwithPrimary;
	}

	public ApplicantData setRelationshipwithPrimary(String relationshipwithPrimary) {
		this.relationshipwithPrimary = relationshipwithPrimary;
		return this;
	}

	public List<BankDetail> getBankDetails() {
		return bankDetails;
	}

	public ApplicantData setBankDetails(List<BankDetail> bankDetails) {
		this.bankDetails = bankDetails;
		return this;
	}

	public List<Address> getCurrentAddress() {
		return currentAddress;
	}

	public ApplicantData setCurrentAddress(List<Address> currentAddress) {
		this.currentAddress = currentAddress;
		return this;
	}

	public List<Address> getResidentialAddress() {
		return residentialAddress;
	}

	public ApplicantData setResidentialAddress(List<Address> residentialAddress) {
		this.residentialAddress = residentialAddress;
		return this;
	}

	public List<Address> getWorkAddress() {
		return workAddress;
	}

	public ApplicantData setWorkAddress(List<Address> workAddress) {
		this.workAddress = workAddress;
		return this;
	}

	public String getVoterid() {
		return voterid;
	}

	public void setVoterid(String voterid) {
		this.voterid = voterid;
	}

}
