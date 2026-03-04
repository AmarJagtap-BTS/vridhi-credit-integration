package com.skaleup.credit.vridhi.bean.bhn;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Applicant {

	@JsonInclude(JsonInclude.Include.NON_NULL)
	@JsonProperty("applicant_id")
	private String applicantId;

	@JsonInclude(JsonInclude.Include.NON_NULL)
	@JsonProperty("guarantor_id")
	private String guarantorId;

	@JsonProperty("ahfc_ref_id")
	private Integer ahfcRefId;

	@JsonProperty("applicant_type")
	private String applicantType;

	@JsonProperty("applicant_subtype")
	private String applicantSubtype;

	@JsonProperty("first_name")
	private String firstName;

	@JsonProperty("last_name")
	private String lastName;

	private String mobile;

	private String email;

	private String pan;
	
	@JsonProperty("voter_id_no")
	private String voterId;

	@JsonProperty("aadhar_number")
	private String aadharNumber;

	private String dob;

	private Integer qualification;

	private String gender;

	@JsonProperty("marital_status")
	private String maritalStatus;

	@JsonProperty("income_consideration")
	private String incomeConsideration;

	@JsonProperty("citizenship")
	private String citizenship;

	@JsonProperty("ca_line1")
	private String caLineOne;

	@JsonProperty("ca_line2")
	private String caLineTwo;

	@JsonProperty("ca_pincode")
	private String caPincode;

	@JsonProperty("ca_residence_type")
	private String caResidenceType;

	@JsonProperty("ca_residence_duration")
	private Integer caResidenceDuration;

	@JsonProperty("ca_city")
	private Integer caCity;

	@JsonProperty("ca_state")
	private Integer caState;

	@JsonProperty("pa_line1")
	private String paLineOne;

	@JsonProperty("pa_line2")
	private String paLineTwo;

	@JsonProperty("pa_pincode")
	private String paPincode;

	@JsonProperty("pa_city")
	private Integer paCity;

	@JsonProperty("pa_state")
	private Integer paState;

	@JsonProperty("pa_residence_type")
	private String paResidenceType;

	@JsonProperty("pa_residence_duration")
	private Integer paResidenceDuration;

	@JsonProperty("pp_employment_type")
	private String ppEmploymentType;

	@JsonProperty("pp_industry")
	private Integer ppIndustry;

	@JsonProperty("pp_org_address_line1")
	private String ppOrgAddressLineOne;

	@JsonProperty("pp_org_address_line2")
	private String ppOrgAddressLineTwo;

	@JsonProperty("pp_city")
	private Integer ppCity;

	@JsonProperty("pp_state")
	private Integer ppState;

	@JsonProperty("pp_pincode")
	private String ppPincode;

	@JsonProperty("pp_designation")
	private String ppDesignation; // Required for Salaried

	@JsonProperty("pp_current_exp_months")
	private Integer ppCurrentExpMonths; // Required for Salaried

	@JsonProperty("pp_total_experience_months")
	private Integer ppTotalExperienceMonths; // Required for Salaried

	@JsonProperty("pp_salaried_type")
	private String ppSalariedType; // Required for Salaried

	@JsonProperty("pp_gross_salary")
	private Integer ppGrossSalary; // Required for Salaried

	@JsonProperty("pp_net_salary")
	private String ppNetSalary;

	@JsonProperty("pp_net_income")
	private String ppNetIncome; // Will use for Self-Employed

	@JsonProperty("pp_company_name")
	private String ppCompanyName;

	@JsonProperty("pp_business_since")
	private String ppBusinessSince;

	@JsonProperty("father_name")
	private String fatherName; // Non Mandatory but captured

	@JsonProperty("community")
	private String community; // Non Mandatory but captured

	@JsonProperty("religion")
	private String religion; // Non Mandatory but captured

	@JsonProperty("pp_current_emis")
	private String ppCurrentEmis; // Non Mandatory but captured

	@JsonProperty("pp_office_phone")
	private String ppOfficePhone; // Non Mandatory but captured

	@JsonProperty("org_gstn")
	private String orgGstn; // Non Mandatory but captured

	@JsonProperty("preferred_language_code")
	private String preferredLanguageCode;

	public String getApplicantId() {
		return applicantId;
	}

	public Applicant setApplicantId(String applicantId) {
		this.applicantId = applicantId;
		return this;
	}

	public String getGuarantorId() {
		return guarantorId;
	}

	public Applicant setGuarantorId(String guarantorId) {
		this.guarantorId = guarantorId;
		return this;
	}

	public Integer getAhfcRefId() {
		return ahfcRefId;
	}

	public Applicant setAhfcRefId(Integer ahfcRefId) {
		this.ahfcRefId = ahfcRefId;
		return this;
	}

	public String getApplicantType() {
		return applicantType;
	}

	public Applicant setApplicantType(String applicantType) {
		this.applicantType = applicantType;
		return this;
	}

	public String getApplicantSubtype() {
		return applicantSubtype;
	}

	public Applicant setApplicantSubtype(String applicantSubtype) {
		this.applicantSubtype = applicantSubtype;
		return this;
	}

	public String getFirstName() {
		return firstName;
	}

	public Applicant setFirstName(String firstName) {
		this.firstName = firstName;
		return this;
	}

	public String getLastName() {
		return lastName;
	}

	public Applicant setLastName(String lastName) {
		this.lastName = lastName;
		return this;
	}

	public String getMobile() {
		return mobile;
	}

	public Applicant setMobile(String mobile) {
		this.mobile = mobile;
		return this;
	}

	public String getEmail() {
		return email;
	}

	public Applicant setEmail(String email) {
		this.email = email;
		return this;
	}

	public String getPan() {
		return pan;
	}

	public Applicant setPan(String pan) {
		this.pan = pan;
		return this;
	}

	public String getAadharNumber() {
		return aadharNumber;
	}

	public Applicant setAadharNumber(String aadharNumber) {
		this.aadharNumber = aadharNumber;
		return this;
	}

	public String getDob() {
		return dob;
	}

	public Applicant setDob(String dob) {
		this.dob = dob;
		return this;
	}

	public Integer getQualification() {
		return qualification;
	}

	public Applicant setQualification(Integer qualification) {
		this.qualification = qualification;
		return this;
	}

	public String getGender() {
		return gender;
	}

	public Applicant setGender(String gender) {
		this.gender = gender;
		return this;
	}

	public String getMaritalStatus() {
		return maritalStatus;
	}

	public Applicant setMaritalStatus(String maritalStatus) {
		this.maritalStatus = maritalStatus;
		return this;
	}

	public String getIncomeConsideration() {
		return incomeConsideration;
	}

	public Applicant setIncomeConsideration(String incomeConsideration) {
		this.incomeConsideration = incomeConsideration;
		return this;
	}

	public String getCitizenship() {
		return citizenship;
	}

	public Applicant setCitizenship(String citizenship) {
		this.citizenship = citizenship;
		return this;
	}

	public String getCaLineOne() {
		return caLineOne;
	}

	public Applicant setCaLineOne(String caLineOne) {
		this.caLineOne = caLineOne;
		return this;
	}

	public String getCaLineTwo() {
		return caLineTwo;
	}

	public Applicant setCaLineTwo(String caLineTwo) {
		this.caLineTwo = caLineTwo;
		return this;
	}

	public String getCaPincode() {
		return caPincode;
	}

	public Applicant setCaPincode(String caPincode) {
		this.caPincode = caPincode;
		return this;
	}

	public String getCaResidenceType() {
		return caResidenceType;
	}

	public Applicant setCaResidenceType(String caResidenceType) {
		this.caResidenceType = caResidenceType;
		return this;
	}

	public Integer getCaResidenceDuration() {
		return caResidenceDuration;
	}

	public Applicant setCaResidenceDuration(Integer caResidenceDuration) {
		this.caResidenceDuration = caResidenceDuration;
		return this;
	}

	public Integer getCaCity() {
		return caCity;
	}

	public Applicant setCaCity(Integer caCity) {
		this.caCity = caCity;
		return this;
	}

	public Integer getCaState() {
		return caState;
	}

	public Applicant setCaState(Integer caState) {
		this.caState = caState;
		return this;
	}

	public String getPaLineOne() {
		return paLineOne;
	}

	public Applicant setPaLineOne(String paLineOne) {
		this.paLineOne = paLineOne;
		return this;
	}

	public String getPaLineTwo() {
		return paLineTwo;
	}

	public Applicant setPaLineTwo(String paLineTwo) {
		this.paLineTwo = paLineTwo;
		return this;
	}

	public String getPaPincode() {
		return paPincode;
	}

	public Applicant setPaPincode(String paPincode) {
		this.paPincode = paPincode;
		return this;
	}

	public Integer getPaCity() {
		return paCity;
	}

	public Applicant setPaCity(Integer paCity) {
		this.paCity = paCity;
		return this;
	}

	public Integer getPaState() {
		return paState;
	}

	public Applicant setPaState(Integer paState) {
		this.paState = paState;
		return this;
	}

	public String getPaResidenceType() {
		return paResidenceType;
	}

	public Applicant setPaResidenceType(String paResidenceType) {
		this.paResidenceType = paResidenceType;
		return this;
	}

	public Integer getPaResidenceDuration() {
		return paResidenceDuration;
	}

	public Applicant setPaResidenceDuration(Integer paResidenceDuration) {
		this.paResidenceDuration = paResidenceDuration;
		return this;
	}

	public Integer getPpIndustry() {
		return ppIndustry;
	}

	public Applicant setPpIndustry(Integer ppIndustry) {
		this.ppIndustry = ppIndustry;
		return this;
	}

	public String getPpEmploymentType() {
		return ppEmploymentType;
	}

	public Applicant setPpEmploymentType(String ppEmploymentType) {
		this.ppEmploymentType = ppEmploymentType;
		return this;
	}

	public Integer getPpCity() {
		return ppCity;
	}

	public Applicant setPpCity(Integer ppCity) {
		this.ppCity = ppCity;
		return this;
	}

	public String getPpPincode() {
		return ppPincode;
	}

	public Applicant setPpPincode(String ppPincode) {
		this.ppPincode = ppPincode;
		return this;
	}

	public String getPpOrgAddressLineOne() {
		return ppOrgAddressLineOne;
	}

	public Applicant setPpOrgAddressLineOne(String ppOrgAddressLineOne) {
		this.ppOrgAddressLineOne = ppOrgAddressLineOne;
		return this;
	}

	public String getPpOrgAddressLineTwo() {
		return ppOrgAddressLineTwo;
	}

	public Applicant setPpOrgAddressLineTwo(String ppOrgAddressLineTwo) {
		this.ppOrgAddressLineTwo = ppOrgAddressLineTwo;
		return this;
	}

	public Integer getPpState() {
		return ppState;
	}

	public Applicant setPpState(Integer ppState) {
		this.ppState = ppState;
		return this;
	}

	public String getPpDesignation() {
		return ppDesignation;
	}

	public Applicant setPpDesignation(String ppDesignation) {
		this.ppDesignation = ppDesignation;
		return this;
	}

	public Integer getPpCurrentExpMonths() {
		return ppCurrentExpMonths;
	}

	public Applicant setPpCurrentExpMonths(Integer ppCurrentExpMonths) {
		this.ppCurrentExpMonths = ppCurrentExpMonths;
		return this;
	}

	public String getPpSalariedType() {
		return ppSalariedType;
	}

	public Applicant setPpSalariedType(String ppSalariedType) {
		this.ppSalariedType = ppSalariedType;
		return this;
	}

	public Integer getPpGrossSalary() {
		return ppGrossSalary;
	}

	public Applicant setPpGrossSalary(Integer ppGrossSalary) {
		this.ppGrossSalary = ppGrossSalary;
		return this;
	}

	public String getPpNetSalary() {
		return ppNetSalary;
	}

	public Applicant setPpNetSalary(String ppNetSalary) {
		this.ppNetSalary = ppNetSalary;
		return this;
	}

	public String getPpNetIncome() {
		return ppNetIncome;
	}

	public Applicant setPpNetIncome(String ppNetIncome) {
		this.ppNetIncome = ppNetIncome;
		return this;
	}

	public Integer getPpTotalExperienceMonths() {
		return ppTotalExperienceMonths;
	}

	public Applicant setPpTotalExperienceMonths(Integer ppTotalExperienceMonths) {
		this.ppTotalExperienceMonths = ppTotalExperienceMonths;
		return this;
	}

	public String getFatherName() {
		return fatherName;
	}

	public Applicant setFatherName(String fatherName) {
		this.fatherName = fatherName;
		return this;
	}

	public String getCommunity() {
		return community;
	}

	public Applicant setCommunity(String community) {
		this.community = community;
		return this;
	}

	public String getReligion() {
		return religion;
	}

	public Applicant setReligion(String religion) {
		this.religion = religion;
		return this;
	}

	public String getPpCompanyName() {
		return ppCompanyName;
	}

	public Applicant setPpCompanyName(String ppCompanyName) {
		this.ppCompanyName = ppCompanyName;
		return this;
	}

	public String getPpBusinessSince() {
		return ppBusinessSince;
	}

	public Applicant setPpBusinessSince(String ppBusinessSince) {
		this.ppBusinessSince = ppBusinessSince;
		return this;
	}

	public String getPpCurrentEmis() {
		return ppCurrentEmis;
	}

	public Applicant setPpCurrentEmis(String ppCurrentEmis) {
		this.ppCurrentEmis = ppCurrentEmis;
		return this;
	}

	public String getPpOfficePhone() {
		return ppOfficePhone;
	}

	public Applicant setPpOfficePhone(String ppOfficePhone) {
		this.ppOfficePhone = ppOfficePhone;
		return this;
	}

	public String getOrgGstn() {
		return orgGstn;
	}

	public Applicant setOrgGstn(String orgGstn) {
		this.orgGstn = orgGstn;
		return this;
	}

	public String getPreferredLanguageCode() {
		return preferredLanguageCode;
	}

	public Applicant setPreferredLanguageCode(String preferredLanguageCode) {
		this.preferredLanguageCode = preferredLanguageCode;
		return this;
	}

	public String getVoterId() {
		return voterId;
	}

	public Applicant setVoterId(String voterId) {
		this.voterId = voterId;
		return this;
	}

}
