package com.skaleup.credit.vridhi.bean;

import java.io.Serializable;

public class CancelCoiResaponse implements Serializable {

    private String token;

    private String loanAccountNumber;

    private String finhaatRefNumber;

    private String message;

    private String returnCode;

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

    public String getReturnCode() {
        return returnCode;
    }

    public void setReturnCode(String returnCode) {
        this.returnCode = returnCode;
    }

    @Override
    public String toString() {
        return "CancelCoiResaponse{" +
                "token='" + token + '\'' +
                ", loanAccountNumber='" + loanAccountNumber + '\'' +
                ", finhaatRefNumber='" + finhaatRefNumber + '\'' +
                ", message='" + message + '\'' +
                ", returnCode='" + returnCode + '\'' +
                '}';
    }
}
