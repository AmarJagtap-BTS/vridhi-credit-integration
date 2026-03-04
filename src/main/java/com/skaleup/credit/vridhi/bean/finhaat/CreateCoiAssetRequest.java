package com.skaleup.credit.vridhi.bean.finhaat;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.skaleup.credit.vridhi.bean.AssetDetail;
import com.skaleup.credit.vridhi.bean.Nominee;

import java.io.Serializable;
import java.util.List;

public class CreateCoiAssetRequest implements Serializable {
    private String applicationId;
    private String insuranceRefId;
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
    private String startDate;
    private String endDate;
    private String loanAccountNumber;
    private String loanAmount;
    private String loanType;
    @JsonProperty("OwnedOrrented")
    private String OwnedOrrented;
    private String proposerName;
    private String proposerEmail;
    private String proposerGender;
    private String proposerMobile;
    private String memberGuardianName;
    private String loanTerm;
    private String dateOfDisbursement;
    private String param1;
    private String param2;
    private String param3;
    private String param4;
    private String memberRelationshipWithPrimaryInsured;
    private String valueOfCollateral;
    private String tenure;
    private String netPremium;
    private String proposerDob;
    private String paymentDate;
    private String consent;
    private String paymentReference;
    private Nominee nominee;
    private List<AssetDetail> assetDetails;

    public String getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(String applicationId) {
        this.applicationId = applicationId;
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

    public String getLoanType() {
        return loanType;
    }

    public void setLoanType(String loanType) {
        this.loanType = loanType;
    }

    public String getOwnedOrrented() {
        return OwnedOrrented;
    }

    public void setOwnedOrrented(String OwnedOrrented) {
        OwnedOrrented = OwnedOrrented;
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

    public String getValueOfCollateral() {
        return valueOfCollateral;
    }

    public void setValueOfCollateral(String valueOfCollateral) {
        this.valueOfCollateral = valueOfCollateral;
    }

    public String getTenure() {
        return tenure;
    }

    public void setTenure(String tenure) {
        this.tenure = tenure;
    }

    public String getNetPremium() {
        return netPremium;
    }

    public void setNetPremium(String netPremium) {
        this.netPremium = netPremium;
    }

    public String getProposerDob() {
        return proposerDob;
    }

    public void setProposerDob(String proposerDob) {
        this.proposerDob = proposerDob;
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

    public List<AssetDetail> getAssetDetails() {
        return assetDetails;
    }

    public void setAssetDetails(List<AssetDetail> assetDetails) {
        this.assetDetails = assetDetails;
    }

    public String getInsuranceRefId() {
        return insuranceRefId;
    }

    public void setInsuranceRefId(String insuranceRefId) {
        this.insuranceRefId = insuranceRefId;
    }

    public Nominee getNominee() {
        return nominee;
    }

    public void setNominee(Nominee nominee) {
        this.nominee = nominee;
    }

    public String getMemberGuardianName() {
        return memberGuardianName;
    }

    public void setMemberGuardianName(String memberGuardianName) {
        this.memberGuardianName = memberGuardianName;
    }

    public String getMemberRelationshipWithPrimaryInsured() {
        return memberRelationshipWithPrimaryInsured;
    }

    public void setMemberRelationshipWithPrimaryInsured(String memberRelationshipWithPrimaryInsured) {
        this.memberRelationshipWithPrimaryInsured = memberRelationshipWithPrimaryInsured;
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

    @Override
    public String toString() {
        return "CreateCoiAssetRequest{" +
                "applicationId='" + applicationId + '\'' +
                ", insuranceRefId='" + insuranceRefId + '\'' +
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
                ", startDate='" + startDate + '\'' +
                ", endDate='" + endDate + '\'' +
                ", loanAccountNumber='" + loanAccountNumber + '\'' +
                ", loanAmount='" + loanAmount + '\'' +
                ", loanType='" + loanType + '\'' +
                ", OwnedOrrented='" + OwnedOrrented + '\'' +
                ", proposerName='" + proposerName + '\'' +
                ", proposerEmail='" + proposerEmail + '\'' +
                ", proposerGender='" + proposerGender + '\'' +
                ", proposerMobile='" + proposerMobile + '\'' +
                ", memberGuardianName='" + memberGuardianName + '\'' +
                ", loanTerm='" + loanTerm + '\'' +
                ", dateOfDisbursement='" + dateOfDisbursement + '\'' +
                ", param1='" + param1 + '\'' +
                ", param2='" + param2 + '\'' +
                ", param3='" + param3 + '\'' +
                ", param4='" + param4 + '\'' +
                ", memberRelationshipWithPrimaryInsured='" + memberRelationshipWithPrimaryInsured + '\'' +
                ", valueOfCollateral='" + valueOfCollateral + '\'' +
                ", tenure='" + tenure + '\'' +
                ", netPremium='" + netPremium + '\'' +
                ", proposerDob='" + proposerDob + '\'' +
                ", paymentDate='" + paymentDate + '\'' +
                ", consent='" + consent + '\'' +
                ", paymentReference='" + paymentReference + '\'' +
                ", nominee=" + nominee +
                ", assetDetails=" + assetDetails +
                '}';
    }
}
