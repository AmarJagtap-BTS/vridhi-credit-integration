package com.skaleup.credit.vridhi.bean.finhaat;

import java.io.Serializable;

public class InsurancePremiumRequest implements Serializable {

    private String ApplicationId;

    private String token;

    private String userId;

    private String ic;

    private String productId;

    private String dob;

    private String sumInsured;

    private String tenure;

    private String dateOfDisbursement;

    private String loanAmount;

    private String loanTerm;

    private String param1;

    private String param2;

    private String param3;

    private String param4;

    public String getApplicationId() {
        return ApplicationId;
    }

    public void setApplicationId(String applicationId) {
        ApplicationId = applicationId;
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

    public String getIc() {
        return ic;
    }

    public void setIc(String ic) {
        this.ic = ic;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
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

    public String getDateOfDisbursement() {
        return dateOfDisbursement;
    }

    public void setDateOfDisbursement(String dateOfDisbursement) {
        this.dateOfDisbursement = dateOfDisbursement;
    }

    public String getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(String loanAmount) {
        this.loanAmount = loanAmount;
    }

    public String getLoanTerm() {
        return loanTerm;
    }

    public void setLoanTerm(String loanTerm) {
        this.loanTerm = loanTerm;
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
        return "InsurancePremiumRequest{" +
                "ApplicationId='" + ApplicationId + '\'' +
                ", token='" + token + '\'' +
                ", userId='" + userId + '\'' +
                ", ic='" + ic + '\'' +
                ", productId='" + productId + '\'' +
                ", dob='" + dob + '\'' +
                ", sumInsured='" + sumInsured + '\'' +
                ", tenure='" + tenure + '\'' +
                ", dateOfDisbursement='" + dateOfDisbursement + '\'' +
                ", loanAmount='" + loanAmount + '\'' +
                ", loanTerm='" + loanTerm + '\'' +
                ", param1='" + param1 + '\'' +
                ", param2='" + param2 + '\'' +
                ", param3='" + param3 + '\'' +
                ", param4='" + param4 + '\'' +
                '}';
    }
}
