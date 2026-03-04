package com.skaleup.credit.vridhi.bean;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

public class DemographicInformation {

	private String custId;

	private Long appAttrbKey;

	@Valid
	private Name name;

	@NotNull(message = "PhoneNumber cannot be null")
	@NotEmpty(message = "PhoneNumber cannot be Empty")
	private String phoneNumber;

	private String alternatePhoneNumber;

	@NotNull(message = "DateOfBirth cannot be null")
	@NotEmpty(message = "DateOfBirth cannot be Empty")
	private String dateOfBirth;

	@Valid
	private Reference gender;

	@Valid
	private List<Email> email;

	@Valid
	private Reference maritalStatus;

	@NotNull(message = "PersonalPanNumber cannot be null")
	@NotEmpty(message = "PersonalPanNumber cannot be Empty")
	@Pattern(regexp = "^[a-zA-Z0-9]*$", message = "Invalid Input pan")
	private String personalPanNumber;

	@NotNull(message = "NameAsPerPan cannot be null")
	private String nameAsPerPan;

	@Valid
	private Name fatherName;
	
	private Name spouseName;
	
	private String numberOfDependents;

	private Reference applicantType;

	private String voterId;

	private String drivingLicense;

	private String passportNumber;
	
	private String tanNumber;
	
	private String companyName;
	
	private Reference relation;
	
	private Reference educationQualification;
	
	private Reference religion;
	
	private String psl;

	private String applicantKey;

	private String occupationDetails;

	private String annualIncome;


	public String getAlternatePhoneNumber() {
		return alternatePhoneNumber;
	}

	public void setAlternatePhoneNumber(String alternatePhoneNumber) {
		this.alternatePhoneNumber = alternatePhoneNumber;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public Reference getRelation() {
		return relation;
	}

	public void setRelation(Reference relation) {
		this.relation = relation;
	}

	public String getTanNumber() {
		return tanNumber;
	}

	public void setTanNumber(String tanNumber) {
		this.tanNumber = tanNumber;
	}

	public String getCustId() {
		return custId;
	}

	public void setCustId(String custId) {
		this.custId = custId;
	}

	public Long getAppAttrbKey() {
		return appAttrbKey;
	}

	public void setAppAttrbKey(Long appAttrbKey) {
		this.appAttrbKey = appAttrbKey;
	}

	public Name getName() {
		return name;
	}

	public void setName(Name name) {
		this.name = name;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(String dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public Reference getGender() {
		return gender;
	}

	public void setGender(Reference gender) {
		this.gender = gender;
	}

	public List<Email> getEmail() {
		return email;
	}

	public void setEmail(List<Email> email) {
		this.email = email;
	}

	public Reference getMaritalStatus() {
		return maritalStatus;
	}

	public void setMaritalStatus(Reference maritalStatus) {
		this.maritalStatus = maritalStatus;
	}

	public String getPersonalPanNumber() {
		return personalPanNumber;
	}

	public void setPersonalPanNumber(String personalPanNumber) {
		this.personalPanNumber = personalPanNumber;
	}

	public String getNameAsPerPan() {
		return nameAsPerPan;
	}

	public void setNameAsPerPan(String nameAsPerPan) {
		this.nameAsPerPan = nameAsPerPan;
	}

	public Name getFatherName() {
		return fatherName;
	}

	public void setFatherName(Name fatherName) {
		this.fatherName = fatherName;
	}

	public Reference getApplicantType() {
		return applicantType;
	}

	public void setApplicantType(Reference applicantType) {
		this.applicantType = applicantType;
	}

	public String getVoterId() {
		return voterId;
	}

	public void setVoterId(String voterId) {
		this.voterId = voterId;
	}

	public String getDrivingLicense() {
		return drivingLicense;
	}

	public void setDrivingLicense(String drivingLicense) {
		this.drivingLicense = drivingLicense;
	}

	public String getPassportNumber() {
		return passportNumber;
	}

	public void setPassportNumber(String passportNumber) {
		this.passportNumber = passportNumber;
	}

	public Name getSpouseName() {
		return spouseName;
	}

	public void setSpouseName(Name spouseName) {
		this.spouseName = spouseName;
	}

	public String getNumberOfDependents() {
		return numberOfDependents;
	}

	public void setNumberOfDependents(String numberOfDependents) {
		this.numberOfDependents = numberOfDependents;
	}

	public String getPsl() {
		return psl;
	}

	public void setPsl(String psl) {
		this.psl = psl;
	}

	public Reference getEducationQualification() {
		return educationQualification;
	}

	public void setEducationQualification(Reference educationQualification) {
		this.educationQualification = educationQualification;
	}

	public Reference getReligion() {
		return religion;
	}

	public void setReligion(Reference religion) {
		this.religion = religion;
	}

	public String getApplicantKey() {
		return applicantKey;
	}

	public void setApplicantKey(String applicantKey) {
		this.applicantKey = applicantKey;
	}

	public String getOccupationDetails() {
		return occupationDetails;
	}

	public void setOccupationDetails(String occupationDetails) {
		this.occupationDetails = occupationDetails;
	}

	public String getAnnualIncome() {
		return annualIncome;
	}

	public void setAnnualIncome(String annualIncome) {
		this.annualIncome = annualIncome;
	}

	@Override
	public String toString() {
		return "DemographicInformation{" +
				"custId='" + custId + '\'' +
				", appAttrbKey=" + appAttrbKey +
				", name=" + name +
				", phoneNumber='" + phoneNumber + '\'' +
				", alternatePhoneNumber='" + alternatePhoneNumber + '\'' +
				", dateOfBirth='" + dateOfBirth + '\'' +
				", gender=" + gender +
				", email=" + email +
				", maritalStatus=" + maritalStatus +
				", personalPanNumber='" + personalPanNumber + '\'' +
				", nameAsPerPan='" + nameAsPerPan + '\'' +
				", fatherName=" + fatherName +
				", spouseName=" + spouseName +
				", numberOfDependents='" + numberOfDependents + '\'' +
				", applicantType=" + applicantType +
				", voterId='" + voterId + '\'' +
				", drivingLicense='" + drivingLicense + '\'' +
				", passportNumber='" + passportNumber + '\'' +
				", tanNumber='" + tanNumber + '\'' +
				", companyName='" + companyName + '\'' +
				", relation=" + relation +
				", educationQualification=" + educationQualification +
				", religion=" + religion +
				", psl='" + psl + '\'' +
				", applicantKey='" + applicantKey + '\'' +
				", occupationDetails='" + occupationDetails + '\'' +
				", annualIncome='" + annualIncome + '\'' +
				'}';
	}
}
