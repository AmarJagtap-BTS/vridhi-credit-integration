package com.skaleup.credit.vridhi.bean.finhaat;

import java.io.Serializable;
import java.util.List;

public class CreateCoiLifeRequest implements Serializable {
    private String applicationId;
    private String insuranceRefId;
    private String companyId;
    private String token;
    private String userId;
    private String userName;
    private String masterpolicyno;
    private String branchCode;
    private String country;
    private String state;
    private String city;
    private String address1;
    private String address2;
    private String pincode;
    private String construct;
    private String startDate;
    private String endDate;
    private String loanAccountNumber;
    private String loanAmount;
    private String loanInterestRate;
    private String loanType;
    private String proposerName;
    private String proposerEmail;
    private String proposerDob;
    private String proposerDocumentNumber;
    private String proposerDocumentType;
    private String proposerGender;
    private String proposerMobile;
    private String proposerOcccupation;
    private String sumInsured;
    private String tenure;
    private String premium;
    private String paymentDate;
    private String consent;
    private String paymentReference;
    private String otherProduct1Applicable;
    private String otherProduct1SumInsured;
    private String otherProduct2Applicable;
    private String otherProduct2SumInsured;
    private String otherProduct3Applicable;
    private String otherProduct3SumInsured;
    private String loanTerm;
    private String dateOfDisbursement;
    private String emiAmount;
    private String param1;
    private String param2;
    private String param3;
    private String param4;
    private List<Person> persons;
    private Integer successCode;

    public String getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(String applicationId) {
        this.applicationId = applicationId;
    }

    public String getCompanyId() {
        return companyId;
    }

    public void setCompanyId(String companyId) {
        this.companyId = companyId;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getMasterpolicyno() {
        return masterpolicyno;
    }

    public void setMasterpolicyno(String masterpolicyno) {
        this.masterpolicyno = masterpolicyno;
    }

    public String getBranchCode() {
        return branchCode;
    }

    public void setBranchCode(String branchCode) {
        this.branchCode = branchCode;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getAddress1() {
        return address1;
    }

    public void setAddress1(String address1) {
        this.address1 = address1;
    }

    public String getAddress2() {
        return address2;
    }

    public void setAddress2(String address2) {
        this.address2 = address2;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    public String getConstruct() {
        return construct;
    }

    public void setConstruct(String construct) {
        this.construct = construct;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public String getLoanAccountNumber() {
        return loanAccountNumber;
    }

    public void setLoanAccountNumber(String loanAccountNumber) {
        this.loanAccountNumber = loanAccountNumber;
    }

    public String getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(String loanAmount) {
        this.loanAmount = loanAmount;
    }

    public String getLoanInterestRate() {
        return loanInterestRate;
    }

    public void setLoanInterestRate(String loanInterestRate) {
        this.loanInterestRate = loanInterestRate;
    }

    public String getLoanType() {
        return loanType;
    }

    public void setLoanType(String loanType) {
        this.loanType = loanType;
    }

    public String getProposerName() {
        return proposerName;
    }

    public void setProposerName(String proposerName) {
        this.proposerName = proposerName;
    }

    public String getProposerEmail() {
        return proposerEmail;
    }

    public void setProposerEmail(String proposerEmail) {
        this.proposerEmail = proposerEmail;
    }

    public String getProposerDob() {
        return proposerDob;
    }

    public void setProposerDob(String proposerDob) {
        this.proposerDob = proposerDob;
    }

    public String getProposerDocumentNumber() {
        return proposerDocumentNumber;
    }

    public void setProposerDocumentNumber(String proposerDocumentNumber) {
        this.proposerDocumentNumber = proposerDocumentNumber;
    }

    public String getProposerDocumentType() {
        return proposerDocumentType;
    }

    public void setProposerDocumentType(String proposerDocumentType) {
        this.proposerDocumentType = proposerDocumentType;
    }

    public String getProposerGender() {
        return proposerGender;
    }

    public void setProposerGender(String proposerGender) {
        this.proposerGender = proposerGender;
    }

    public String getProposerMobile() {
        return proposerMobile;
    }

    public void setProposerMobile(String proposerMobile) {
        this.proposerMobile = proposerMobile;
    }

    public String getProposerOcccupation() {
        return proposerOcccupation;
    }

    public void setProposerOcccupation(String proposerOcccupation) {
        this.proposerOcccupation = proposerOcccupation;
    }

    public String getSumInsured() {
        return sumInsured;
    }

    public void setSumInsured(String sumInsured) {
        this.sumInsured = sumInsured;
    }

    public String getTenure() {
        return tenure;
    }

    public void setTenure(String tenure) {
        this.tenure = tenure;
    }

    public String getPremium() {
        return premium;
    }

    public void setPremium(String premium) {
        this.premium = premium;
    }

    public String getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(String paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getConsent() {
        return consent;
    }

    public void setConsent(String consent) {
        this.consent = consent;
    }

    public String getPaymentReference() {
        return paymentReference;
    }

    public void setPaymentReference(String paymentReference) {
        this.paymentReference = paymentReference;
    }

    public String getOtherProduct1Applicable() {
        return otherProduct1Applicable;
    }

    public void setOtherProduct1Applicable(String otherProduct1Applicable) {
        this.otherProduct1Applicable = otherProduct1Applicable;
    }

    public String getOtherProduct1SumInsured() {
        return otherProduct1SumInsured;
    }

    public void setOtherProduct1SumInsured(String otherProduct1SumInsured) {
        this.otherProduct1SumInsured = otherProduct1SumInsured;
    }

    public String getOtherProduct2Applicable() {
        return otherProduct2Applicable;
    }

    public void setOtherProduct2Applicable(String otherProduct2Applicable) {
        this.otherProduct2Applicable = otherProduct2Applicable;
    }

    public String getOtherProduct2SumInsured() {
        return otherProduct2SumInsured;
    }

    public void setOtherProduct2SumInsured(String otherProduct2SumInsured) {
        this.otherProduct2SumInsured = otherProduct2SumInsured;
    }

    public String getOtherProduct3Applicable() {
        return otherProduct3Applicable;
    }

    public void setOtherProduct3Applicable(String otherProduct3Applicable) {
        this.otherProduct3Applicable = otherProduct3Applicable;
    }

    public String getOtherProduct3SumInsured() {
        return otherProduct3SumInsured;
    }

    public void setOtherProduct3SumInsured(String otherProduct3SumInsured) {
        this.otherProduct3SumInsured = otherProduct3SumInsured;
    }

    public List<Person> getPersons() {
        return persons;
    }

    public void setPersons(List<Person> persons) {
        this.persons = persons;
    }


    public String getInsuranceRefId() {
        return insuranceRefId;
    }

    public void setInsuranceRefId(String insuranceRefId) {
        this.insuranceRefId = insuranceRefId;
    }

    public String getLoanTerm() {
        return loanTerm;
    }

    public void setLoanTerm(String loanTerm) {
        this.loanTerm = loanTerm;
    }

    public String getDateOfDisbursement() {
        return dateOfDisbursement;
    }

    public void setDateOfDisbursement(String dateOfDisbursement) {
        this.dateOfDisbursement = dateOfDisbursement;
    }

    public String getEmiAmount() {
        return emiAmount;
    }

    public void setEmiAmount(String emiAmount) {
        this.emiAmount = emiAmount;
    }

    public String getParam1() {
        return param1;
    }

    public void setParam1(String param1) {
        this.param1 = param1;
    }

    public String getParam2() {
        return param2;
    }

    public void setParam2(String param2) {
        this.param2 = param2;
    }

    public String getParam3() {
        return param3;
    }

    public void setParam3(String param3) {
        this.param3 = param3;
    }

    public String getParam4() {
        return param4;
    }

    public void setParam4(String param4) {
        this.param4 = param4;
    }

    public Integer getSuccessCode() {
        return successCode;
    }

    public void setSuccessCode(Integer successCode) {
        this.successCode = successCode;
    }

    @Override
    public String toString() {
        return "CreateCoiLifeRequest{" +
                "applicationId='" + applicationId + '\'' +
                ", insuranceRefId='" + insuranceRefId + '\'' +
                ", companyId='" + companyId + '\'' +
                ", token='" + token + '\'' +
                ", userId='" + userId + '\'' +
                ", userName='" + userName + '\'' +
                ", masterpolicyno='" + masterpolicyno + '\'' +
                ", branchCode='" + branchCode + '\'' +
                ", country='" + country + '\'' +
                ", state='" + state + '\'' +
                ", city='" + city + '\'' +
                ", address1='" + address1 + '\'' +
                ", address2='" + address2 + '\'' +
                ", pincode='" + pincode + '\'' +
                ", construct='" + construct + '\'' +
                ", startDate='" + startDate + '\'' +
                ", endDate='" + endDate + '\'' +
                ", loanAccountNumber='" + loanAccountNumber + '\'' +
                ", loanAmount='" + loanAmount + '\'' +
                ", loanInterestRate='" + loanInterestRate + '\'' +
                ", loanType='" + loanType + '\'' +
                ", proposerName='" + proposerName + '\'' +
                ", proposerEmail='" + proposerEmail + '\'' +
                ", proposerDob='" + proposerDob + '\'' +
                ", proposerDocumentNumber='" + proposerDocumentNumber + '\'' +
                ", proposerDocumentType='" + proposerDocumentType + '\'' +
                ", proposerGender='" + proposerGender + '\'' +
                ", proposerMobile='" + proposerMobile + '\'' +
                ", proposerOcccupation='" + proposerOcccupation + '\'' +
                ", sumInsured='" + sumInsured + '\'' +
                ", tenure='" + tenure + '\'' +
                ", premium='" + premium + '\'' +
                ", paymentDate='" + paymentDate + '\'' +
                ", consent='" + consent + '\'' +
                ", paymentReference='" + paymentReference + '\'' +
                ", otherProduct1Applicable='" + otherProduct1Applicable + '\'' +
                ", otherProduct1SumInsured='" + otherProduct1SumInsured + '\'' +
                ", otherProduct2Applicable='" + otherProduct2Applicable + '\'' +
                ", otherProduct2SumInsured='" + otherProduct2SumInsured + '\'' +
                ", otherProduct3Applicable='" + otherProduct3Applicable + '\'' +
                ", otherProduct3SumInsured='" + otherProduct3SumInsured + '\'' +
                ", loanTerm='" + loanTerm + '\'' +
                ", dateOfDisbursement='" + dateOfDisbursement + '\'' +
                ", emiAmount='" + emiAmount + '\'' +
                ", param1='" + param1 + '\'' +
                ", param2='" + param2 + '\'' +
                ", param3='" + param3 + '\'' +
                ", param4='" + param4 + '\'' +
                ", persons=" + persons +
                ", successCode='" + successCode + '\'' +
                '}';
    }
}
