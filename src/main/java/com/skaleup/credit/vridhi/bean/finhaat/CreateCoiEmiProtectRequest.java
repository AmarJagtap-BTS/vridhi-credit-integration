package com.skaleup.credit.vridhi.bean.finhaat;

import java.io.Serializable;
import java.util.List;

public class CreateCoiEmiProtectRequest implements Serializable {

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
    private String emiAmount;
    private String loanInterestRate;
    private String loanType;
    private String sumInsured;
    private String tenure;
    private String premium;
    private String paymentDate;
    private String consent;
    private String paymentReference;
    private String param1;
    private String param2;
    private String param3;
    private String param4;
    private List<Person> persons;

    public String getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(String applicationId) {
        this.applicationId = applicationId;
    }

    public String getInsuranceRefId() {
        return insuranceRefId;
    }

    public void setInsuranceRefId(String insuranceRefId) {
        this.insuranceRefId = insuranceRefId;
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

    public String getEmiAmount() {
        return emiAmount;
    }

    public void setEmiAmount(String emiAmount) {
        this.emiAmount = emiAmount;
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

    public List<Person> getPersons() {
        return persons;
    }

    public void setPersons(List<Person> persons) {
        this.persons = persons;
    }

    @Override
    public String toString() {
        return "CreateCoiEmiProtectRequest{" +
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
                ", emiAmount='" + emiAmount + '\'' +
                ", loanInterestRate='" + loanInterestRate + '\'' +
                ", loanType='" + loanType + '\'' +
                ", sumInsured='" + sumInsured + '\'' +
                ", tenure='" + tenure + '\'' +
                ", premium='" + premium + '\'' +
                ", paymentDate='" + paymentDate + '\'' +
                ", consent='" + consent + '\'' +
                ", paymentReference='" + paymentReference + '\'' +
                ", param1='" + param1 + '\'' +
                ", param2='" + param2 + '\'' +
                ", param3='" + param3 + '\'' +
                ", param4='" + param4 + '\'' +
                ", persons=" + persons +
                '}';
    }
}
