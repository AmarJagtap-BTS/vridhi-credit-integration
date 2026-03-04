package com.skaleup.credit.vridhi.bean;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

public class DdeBorrowersBean {

	@NotNull(message = "fatherName cannot be null")
	@NotEmpty(message = "fatherName cannot be Empty")
	@Pattern(regexp = "[A-Za-z]+\\s[A-Za-z]+\\s[A-Za-z]+|[A-Za-z]+\\s[A-Za-z]+", message = "Invalid input fatherName")
	private String fatherName;
	@Pattern(regexp = "[A-Za-z]+\\s[A-Za-z]+\\s[A-Za-z]+|[A-Za-z]+\\s[A-Za-z]+", message = "Invalid input spouseName")
	private String spouseName;
	@NotNull(message = "religion cannot be null")
	@NotEmpty(message = "religion cannot be Empty")
	private String religion;
	@NotNull(message = "caste cannot be null")
	@NotEmpty(message = "caste cannot be Empty")
	private String caste;
	@NotNull(message = "noOfDependents cannot be null")
	@NotEmpty(message = "noOfDependents cannot be Empty")
	@Size(min = 1, max = 2, message = "minimum 1 characters, maximum 2 characters allowed for noOfDependents")
	@Pattern(regexp = "^[0-9]*$", message = "Invalid Input noOfDependents")
	private String noOfDependents;
	@NotNull(message = "countryOfBirth cannot be null")
	@NotEmpty(message = "countryOfBirth cannot be Empty")
	private String countryOfBirth;
	@NotNull(message = "nationality cannot be null")
	@NotEmpty(message = "nationality cannot be Empty")
	private String nationality;
	@NotNull(message = "citizenship cannot be null")
	@NotEmpty(message = "citizenship cannot be Empty")
	private String citizenship;
	@NotNull(message = "qualification cannot be null")
	@NotEmpty(message = "qualification cannot be Empty")
	private String qualification;

	@Pattern(regexp = "[A-Za-z]+\\s[A-Za-z]+\\s[A-Za-z]+|[A-Za-z]+\\s[A-Za-z]+", message = "Invalid input motherName")
	private String motherName;
//	@NotNull(message = "profile cannot be null")
//	@NotEmpty(message = "profile cannot be Empty")
//	@Size(min = 3, max = 15, message = "minimum 3 characters, maximum 15 characters allowed for profile")
	private String profile;
	// conditional
	private String authorizedSignatory;
//	@NotNull(message = "designation cannot be null")
//	@NotEmpty(message = "designation cannot be Empty")
	@Size(min = 3, max = 15, message = "minimum 3 characters, maximum 15 characters allowed for designation")
	private String designation;
	@Size(min = 3, max = 15, message = "minimum 3 characters, maximum 15 characters allowed for department")
	private String department;
	@Size(min = 3, max = 15, message = "minimum 3 characters, maximum 15 characters allowed for previousEmployerName")
	private String previousEmployerName;
	@Size(min = 3, max = 15, message = "minimum 3 characters, maximum 15 characters allowed for stabilityWithPreviousEmployer")
	private String stabilityWithPreviousEmployer;
//	@NotNull(message = "fixedGrossSalary cannot be null")
//	@NotEmpty(message = "fixedGrossSalary cannot be Empty")
	@Size(min = 4, max = 6, message = "minimum 4 characters, maximum 6 characters allowed for fixedGrossSalary")
	@Pattern(regexp = "^[0-9]*$", message = "Invalid Input fixedGrossSalary")
	private String fixedGrossSalary;
	@Size(min = 4, max = 6, message = "minimum 4 characters, maximum 6 characters allowed for deductions")
	@Pattern(regexp = "^[0-9]*$", message = "Invalid Input deductions")
	private String deductions;
	@Size(min = 4, max = 6, message = "minimum 4 characters, maximum 6 characters allowed for eligibleVariableIncome")
	@Pattern(regexp = "^[0-9]*$", message = "Invalid Input eligibleVariableIncome")
	private String eligibleVariableIncome;
//	@NotNull(message = "modeOfSalary cannot be null")
//	@NotEmpty(message = "modeOfSalary cannot be Empty")
	private String modeOfSalary;
	@Size(min = 4, max = 6, message = "minimum 4 characters, maximum 6 characters allowed for averageSalaryCredits")
	@Pattern(regexp = "^[0-9]*$", message = "Invalid Input averageSalaryCredits")
	private String averageSalaryCredits;
//	@NotNull(message = "modeOfPD cannot be null")
//	@NotEmpty(message = "modeOfPD cannot be Empty")
	private String modeOfPD;
//	@NotNull(message = "eligibileIncome cannot be null")
//	@NotEmpty(message = "eligibileIncome cannot be Empty")

	@NotNull(message = "incomeSubType cannot be null")
	@NotEmpty(message = "incomeSubType cannot be Empty")
	private String incomeSubType;

	@Size(min = 4, max = 6, message = "minimum 4 characters, maximum 6 characters allowed for eligibileIncome")
	@Pattern(regexp = "^[0-9]*$", message = "Invalid Input eligibileIncome")
	private String eligibileIncome;
	private String salutation;
	@Size(min = 5, max = 8, message = "minimum 5 characters, maximum 8 characters allowed for documentCost")
	@Pattern(regexp = "^[0-9]*$", message = "Invalid Input documentCost")
	private String documentCost;
	private String cKYCID;
//	@NotNull(message = "netMonthlyIncome cannot be null")
//	@NotEmpty(message = "netMonthlyIncome cannot be Empty")
	@Size(min = 4, max = 6, message = "minimum 4 characters, maximum 6 characters allowed for netMonthlyIncome")
	@Pattern(regexp = "^[0-9]*$", message = "Invalid Input netMonthlyIncome")
	private String netMonthlyIncome;
	private String natureOfBusiness;
	private String assetCategory;
	@Valid
	private DdePwdDetails ddePwdDetails;

	public String getFatherName() {
		return fatherName;
	}

	public void setFatherName(String fatherName) {
		this.fatherName = fatherName;
	}

	public String getSpouseName() {
		return spouseName;
	}

	public void setSpouseName(String spouseName) {
		this.spouseName = spouseName;
	}

	public String getReligion() {
		return religion;
	}

	public void setReligion(String religion) {
		this.religion = religion;
	}

	public String getCaste() {
		return caste;
	}

	public void setCaste(String caste) {
		this.caste = caste;
	}

	public String getNoOfDependents() {
		return noOfDependents;
	}

	public void setNoOfDependents(String noOfDependents) {
		this.noOfDependents = noOfDependents;
	}

	public String getCountryOfBirth() {
		return countryOfBirth;
	}

	public void setCountryOfBirth(String countryOfBirth) {
		this.countryOfBirth = countryOfBirth;
	}

	public String getNationality() {
		return nationality;
	}

	public void setNationality(String nationality) {
		this.nationality = nationality;
	}

	public String getCitizenship() {
		return citizenship;
	}

	public void setCitizenship(String citizenship) {
		this.citizenship = citizenship;
	}

	public String getQualification() {
		return qualification;
	}

	public void setQualification(String qualification) {
		this.qualification = qualification;
	}

	public String getMotherName() {
		return motherName;
	}

	public void setMotherName(String motherName) {
		this.motherName = motherName;
	}

	public String getProfile() {
		return profile;
	}

	public void setProfile(String profile) {
		this.profile = profile;
	}

	public String getAuthorizedSignatory() {
		return authorizedSignatory;
	}

	public void setAuthorizedSignatory(String authorizedSignatory) {
		this.authorizedSignatory = authorizedSignatory;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getPreviousEmployerName() {
		return previousEmployerName;
	}

	public void setPreviousEmployerName(String previousEmployerName) {
		this.previousEmployerName = previousEmployerName;
	}

	public String getStabilityWithPreviousEmployer() {
		return stabilityWithPreviousEmployer;
	}

	public void setStabilityWithPreviousEmployer(String stabilityWithPreviousEmployer) {
		this.stabilityWithPreviousEmployer = stabilityWithPreviousEmployer;
	}

	public String getFixedGrossSalary() {
		return fixedGrossSalary;
	}

	public void setFixedGrossSalary(String fixedGrossSalary) {
		this.fixedGrossSalary = fixedGrossSalary;
	}

	public String getDeductions() {
		return deductions;
	}

	public void setDeductions(String deductions) {
		this.deductions = deductions;
	}

	public String getEligibleVariableIncome() {
		return eligibleVariableIncome;
	}

	public void setEligibleVariableIncome(String eligibleVariableIncome) {
		this.eligibleVariableIncome = eligibleVariableIncome;
	}

	public String getModeOfSalary() {
		return modeOfSalary;
	}

	public void setModeOfSalary(String modeOfSalary) {
		this.modeOfSalary = modeOfSalary;
	}

	public String getAverageSalaryCredits() {
		return averageSalaryCredits;
	}

	public void setAverageSalaryCredits(String averageSalaryCredits) {
		this.averageSalaryCredits = averageSalaryCredits;
	}

	public String getModeOfPD() {
		return modeOfPD;
	}

	public void setModeOfPD(String modeOfPD) {
		this.modeOfPD = modeOfPD;
	}

	public String getIncomeSubType() {
		return incomeSubType;
	}

	public void setIncomeSubType(String incomeSubType) {
		this.incomeSubType = incomeSubType;
	}

	public String getEligibileIncome() {
		return eligibileIncome;
	}

	public void setEligibileIncome(String eligibileIncome) {
		this.eligibileIncome = eligibileIncome;
	}

	public String getSalutation() {
		return salutation;
	}

	public void setSalutation(String salutation) {
		this.salutation = salutation;
	}

	public String getDocumentCost() {
		return documentCost;
	}

	public void setDocumentCost(String documentCost) {
		this.documentCost = documentCost;
	}

	public String getcKYCID() {
		return cKYCID;
	}

	public void setcKYCID(String cKYCID) {
		this.cKYCID = cKYCID;
	}

	public String getNetMonthlyIncome() {
		return netMonthlyIncome;
	}

	public void setNetMonthlyIncome(String netMonthlyIncome) {
		this.netMonthlyIncome = netMonthlyIncome;
	}

	public String getNatureOfBusiness() {
		return natureOfBusiness;
	}

	public void setNatureOfBusiness(String natureOfBusiness) {
		this.natureOfBusiness = natureOfBusiness;
	}

	public String getAssetCategory() {
		return assetCategory;
	}

	public void setAssetCategory(String assetCategory) {
		this.assetCategory = assetCategory;
	}

	public DdePwdDetails getDdePwdDetails() {
		return ddePwdDetails;
	}

	public void setDdePwdDetails(DdePwdDetails ddePwdDetails) {
		this.ddePwdDetails = ddePwdDetails;
	}

}
