package com.skaleup.credit.vridhi.bean;

import java.io.Serializable;
import java.util.List;

public class CreateAssetCoiResponse implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String token;
    private String loanAccountNumber;
    private String finhaatRefNumber;
    private String message;
    private String successCode;
    private String status;
    private String returnCode;
    private List<Asset> assets;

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

    public String getFinhaatRefNumber() {
        return finhaatRefNumber;
    }

    public void setFinhaatRefNumber(String finhaatRefNumber) {
        this.finhaatRefNumber = finhaatRefNumber;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getSuccessCode() {
        return successCode;
    }

    public void setSuccessCode(String successCode) {
        this.successCode = successCode;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getReturnCode() {
        return returnCode;
    }

    public void setReturnCode(String returnCode) {
        this.returnCode = returnCode;
    }

    public List<Asset> getAssets() {
        return assets;
    }

    public void setAssets(List<Asset> assets) {
        this.assets = assets;
    }

    @Override
    public String toString() {
        return "CreateAssetCoiResponse{" +
                "token='" + token + '\'' +
                ", loanAccountNumber='" + loanAccountNumber + '\'' +
                ", finhaatRefNumber='" + finhaatRefNumber + '\'' +
                ", message='" + message + '\'' +
                ", successCode='" + successCode + '\'' +
                ", status='" + status + '\'' +
                ", returnCode='" + returnCode + '\'' +
                ", assets=" + assets +
                '}';
    }
}
