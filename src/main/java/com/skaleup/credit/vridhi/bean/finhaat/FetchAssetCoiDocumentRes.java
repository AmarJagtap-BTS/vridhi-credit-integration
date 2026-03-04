package com.skaleup.credit.vridhi.bean.finhaat;

import java.io.Serializable;
import java.util.List;

public class FetchAssetCoiDocumentRes implements Serializable {

    private String userId;

    private String token;

    private String finhaatRefNumber;

    private String loanAccountNumber;

    private String loanAmount;

    private String proposerName;

    private String proposerDob;

    private String proposerGender;

    private String proposerMobile;

    private String proposerEmail;

    private int successCode;

    private List<AssetdetailsRes> assetDetails;

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getFinhaatRefNumber() {
        return finhaatRefNumber;
    }

    public void setFinhaatRefNumber(String finhaatRefNumber) {
        this.finhaatRefNumber = finhaatRefNumber;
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

    public String getProposerName() {
        return proposerName;
    }

    public void setProposerName(String proposerName) {
        this.proposerName = proposerName;
    }

    public String getProposerDob() {
        return proposerDob;
    }

    public void setProposerDob(String proposerDob) {
        this.proposerDob = proposerDob;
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

    public String getProposerEmail() {
        return proposerEmail;
    }

    public void setProposerEmail(String proposerEmail) {
        this.proposerEmail = proposerEmail;
    }

    public int getSuccessCode() {
        return successCode;
    }

    public void setSuccessCode(int successCode) {
        this.successCode = successCode;
    }

    public List<AssetdetailsRes> getAssetDetails() {
        return assetDetails;
    }

    public void setAssetDetails(List<AssetdetailsRes> assetDetails) {
        this.assetDetails = assetDetails;
    }

    @Override
    public String toString() {
        return "FetchAssetCoiDocumentRes{" +
                "userId='" + userId + '\'' +
                ", token='" + token + '\'' +
                ", finhaatRefNumber='" + finhaatRefNumber + '\'' +
                ", loanAccountNumber='" + loanAccountNumber + '\'' +
                ", loanAmount='" + loanAmount + '\'' +
                ", proposerName='" + proposerName + '\'' +
                ", proposerDob='" + proposerDob + '\'' +
                ", proposerGender='" + proposerGender + '\'' +
                ", proposerMobile='" + proposerMobile + '\'' +
                ", proposerEmail='" + proposerEmail + '\'' +
                ", successCode=" + successCode +
                ", assetDetails=" + assetDetails +
                '}';
    }
}
