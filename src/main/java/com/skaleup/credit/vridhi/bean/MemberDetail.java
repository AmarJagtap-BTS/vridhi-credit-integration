package com.skaleup.credit.vridhi.bean;

import java.io.Serializable;

public class MemberDetail implements Serializable {

    private String memberName;

    //https://mfi-demo.s3.ap-south-1.amazonaws.com/11080175_15062023coi.pdf",
    private String policydocuments;

    private String policyStatus;

    private String memberDob;

    private String coiNumber;

    private String mobileNumber;

    private String startDate;

    private String endDate;

    private String policyType;

    private String nomineeName;

    private String nomineeDob;

    public String getMemberName() {
        return memberName;
    }

    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }

    public String getPolicydocuments() {
        return policydocuments;
    }

    public void setPolicydocuments(String policydocuments) {
        this.policydocuments = policydocuments;
    }

    public String getPolicyStatus() {
        return policyStatus;
    }

    public void setPolicyStatus(String policyStatus) {
        this.policyStatus = policyStatus;
    }

    public String getMemberDob() {
        return memberDob;
    }

    public void setMemberDob(String memberDob) {
        this.memberDob = memberDob;
    }

    public String getCoiNumber() {
        return coiNumber;
    }

    public void setCoiNumber(String coiNumber) {
        this.coiNumber = coiNumber;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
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

    public String getPolicyType() {
        return policyType;
    }

    public void setPolicyType(String policyType) {
        this.policyType = policyType;
    }

    public String getNomineeName() {
        return nomineeName;
    }

    public void setNomineeName(String nomineeName) {
        this.nomineeName = nomineeName;
    }

    public String getNomineeDob() {
        return nomineeDob;
    }

    public void setNomineeDob(String nomineeDob) {
        this.nomineeDob = nomineeDob;
    }

    @Override
    public String toString() {
        return "FetchPolicyResponse{" +
                "memberName='" + memberName + '\'' +
                ", policydocuments='" + policydocuments + '\'' +
                ", policyStatus='" + policyStatus + '\'' +
                ", memberDob='" + memberDob + '\'' +
                ", coiNumber='" + coiNumber + '\'' +
                ", mobileNumber='" + mobileNumber + '\'' +
                ", startDate='" + startDate + '\'' +
                ", endDate='" + endDate + '\'' +
                ", policyType='" + policyType + '\'' +
                ", nomineeName='" + nomineeName + '\'' +
                ", nomineeDob='" + nomineeDob + '\'' +
                '}';
    }
}
