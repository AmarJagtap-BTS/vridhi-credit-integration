package com.skaleup.credit.vridhi.bean.finhaat;

import java.io.Serializable;

public class FetchCoiDocumentRequest implements Serializable {

    private String applicationId;
    private String userId;
    private String userName;
    private String token;
    private String loanAccountNumber;
    private String partnerRefNo;
    private String param1;

    public String getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(String applicationId) {
        this.applicationId = applicationId;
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

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getLoanAccountNumber() {
        return loanAccountNumber;
    }

    public void setLoanAccountNumber(String loanAccountNumber) {
        this.loanAccountNumber = loanAccountNumber;
    }

    public String getPartnerRefNo() {
        return partnerRefNo;
    }

    public void setPartnerRefNo(String partnerRefNo) {
        this.partnerRefNo = partnerRefNo;
    }

    public String getParam1() {return param1; }

    public void setParam1(String param1) {this.param1 = param1; }

    @Override
    public String toString() {
        return "FetchCoiDocumentRequest{" +
                "applicationId='" + applicationId + '\'' +
                ", userId='" + userId + '\'' +
                ", userName='" + userName + '\'' +
                ", token='" + token + '\'' +
                ", loanAccountNumber='" + loanAccountNumber + '\'' +
                ", partnerRefNo='" + partnerRefNo + '\'' +
                ", param1='" + param1 + '\'' +
                '}';
    }
}
