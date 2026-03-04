package com.skaleup.credit.vridhi.bean;

import java.io.Serializable;

public class CancelCoiRequest implements Serializable {

    private String applicationId;

    private String insuranceRefId;

    private String insuranceType;

    private String token;

    private String userId;

    private String masterPolicyNumber;

    private String loanAccountNumber;

    private String finhaatRefNumber;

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

    public String getMasterPolicyNumber() {
        return masterPolicyNumber;
    }

    public void setMasterPolicyNumber(String masterPolicyNumber) {
        this.masterPolicyNumber = masterPolicyNumber;
    }

    public String getLoanAccountNumber() {
        return loanAccountNumber;
    }

    public void setLoanAccountNumber(String loanAccountNumber) {
        this.loanAccountNumber = loanAccountNumber;
    }

    public String getFinhaatRefNumber() {
        return finhaatRefNumber;
    }

    public void setFinhaatRefNumber(String finhaatRefNumber) {
        this.finhaatRefNumber = finhaatRefNumber;
    }

    public String getInsuranceRefId() {
        return insuranceRefId;
    }

    public void setInsuranceRefId(String insuranceRefId) {
        this.insuranceRefId = insuranceRefId;
    }

    public String getInsuranceType() {
        return insuranceType;
    }

    public void setInsuranceType(String insuranceType) {
        this.insuranceType = insuranceType;
    }

    @Override
    public String toString() {
        return "CancelCoiRequest{" +
                "applicationId='" + applicationId + '\'' +
                ", insuranceRefId='" + insuranceRefId + '\'' +
                ", insuranceType='" + insuranceType + '\'' +
                ", token='" + token + '\'' +
                ", userId='" + userId + '\'' +
                ", masterPolicyNumber='" + masterPolicyNumber + '\'' +
                ", loanAccountNumber='" + loanAccountNumber + '\'' +
                ", finhaatRefNumber='" + finhaatRefNumber + '\'' +
                '}';
    }
}
