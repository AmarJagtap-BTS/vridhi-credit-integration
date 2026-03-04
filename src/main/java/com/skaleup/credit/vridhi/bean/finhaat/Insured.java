package com.skaleup.credit.vridhi.bean.finhaat;

import java.io.Serializable;

public class Insured implements Serializable {

    private String partnerPersonRefNumber;

    private String firstName;

    private String lastName;

    private String dob;

    private String gender;

    private String mobile;

    private String maritalStatus;

    private String qualification;

    private String email;

    private String weight;

    private String height;

    private String documentType;

    private String documentNumber;

    private String guardianName;

    private String pincode;

    private String annualIncome;

    private String expectedPremium;

    private String natureOfWork;

    private String occupation;

    private String relationFromPrimary;

    private CoiNumber coiNumber;

    private CoiPolicyDoc coipolicyDoc;

    public String getPartnerPersonRefNumber() {
        return partnerPersonRefNumber;
    }

    public void setPartnerPersonRefNumber(String partnerPersonRefNumber) {
        this.partnerPersonRefNumber = partnerPersonRefNumber;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getMaritalStatus() {
        return maritalStatus;
    }

    public void setMaritalStatus(String maritalStatus) {
        this.maritalStatus = maritalStatus;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getWeight() {
        return weight;
    }

    public void setWeight(String weight) {
        this.weight = weight;
    }

    public String getHeight() {
        return height;
    }

    public void setHeight(String height) {
        this.height = height;
    }

    public String getDocumentType() {
        return documentType;
    }

    public void setDocumentType(String documentType) {
        this.documentType = documentType;
    }

    public String getDocumentNumber() {
        return documentNumber;
    }

    public void setDocumentNumber(String documentNumber) {
        this.documentNumber = documentNumber;
    }

    public String getGuardianName() {
        return guardianName;
    }

    public void setGuardianName(String guardianName) {
        this.guardianName = guardianName;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    public String getAnnualIncome() {
        return annualIncome;
    }

    public void setAnnualIncome(String annualIncome) {
        this.annualIncome = annualIncome;
    }

    public String getExpectedPremium() {
        return expectedPremium;
    }

    public void setExpectedPremium(String expectedPremium) {
        this.expectedPremium = expectedPremium;
    }

    public String getNatureOfWork() {
        return natureOfWork;
    }

    public void setNatureOfWork(String natureOfWork) {
        this.natureOfWork = natureOfWork;
    }

    public String getOccupation() {
        return occupation;
    }

    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }

    public String getRelationFromPrimary() {
        return relationFromPrimary;
    }

    public void setRelationFromPrimary(String relationFromPrimary) {
        this.relationFromPrimary = relationFromPrimary;
    }

    public CoiNumber getCoiNumber() {
        return coiNumber;
    }

    public void setCoiNumber(CoiNumber coiNumber) {
        this.coiNumber = coiNumber;
    }

    public CoiPolicyDoc getCoipolicyDoc() {
        return coipolicyDoc;
    }

    public void setCoipolicyDoc(CoiPolicyDoc coipolicyDoc) {
        this.coipolicyDoc = coipolicyDoc;
    }

    @Override
    public String toString() {
        return "Insured{" +
                "partnerPersonRefNumber='" + partnerPersonRefNumber + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", dob='" + dob + '\'' +
                ", gender='" + gender + '\'' +
                ", mobile='" + mobile + '\'' +
                ", maritalStatus='" + maritalStatus + '\'' +
                ", qualification='" + qualification + '\'' +
                ", email='" + email + '\'' +
                ", weight='" + weight + '\'' +
                ", height='" + height + '\'' +
                ", documentType='" + documentType + '\'' +
                ", documentNumber='" + documentNumber + '\'' +
                ", guardianName='" + guardianName + '\'' +
                ", pincode='" + pincode + '\'' +
                ", annualIncome='" + annualIncome + '\'' +
                ", expectedPremium='" + expectedPremium + '\'' +
                ", natureOfWork='" + natureOfWork + '\'' +
                ", occupation='" + occupation + '\'' +
                ", relationFromPrimary='" + relationFromPrimary + '\'' +
                ", coiNumber=" + coiNumber +
                ", coipolicyDoc=" + coipolicyDoc +
                '}';
    }
}
