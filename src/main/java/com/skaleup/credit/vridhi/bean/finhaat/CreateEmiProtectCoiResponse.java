package com.skaleup.credit.vridhi.bean.finhaat;

import java.io.Serializable;
import java.util.List;

public class CreateEmiProtectCoiResponse implements Serializable {
    private String token;
    private String loanAccountNumber;
    private String finhaatRefNumber;
    private String message;
    private String successCode;
    private List<PersonResponse> persons;
    private String status;
    private String returnCode;
    private String assets;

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

    public List<PersonResponse> getPersons() {
        return persons;
    }

    public void setPersons(List<PersonResponse> persons) {
        this.persons = persons;
    }

    public String getAssets() {
        return assets;
    }

    public void setAssets(String assets) {
        this.assets = assets;
    }

    public String getReturnCode() {
        return returnCode;
    }

    public void setReturnCode(String returnCode) {
        this.returnCode = returnCode;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "CreateEmiProtectCoiResponse{" +
                "token='" + token + '\'' +
                ", loanAccountNumber='" + loanAccountNumber + '\'' +
                ", finhaatRefNumber='" + finhaatRefNumber + '\'' +
                ", message='" + message + '\'' +
                ", successCode='" + successCode + '\'' +
                ", persons=" + persons +
                ", status='" + status + '\'' +
                ", returnCode='" + returnCode + '\'' +
                ", assets='" + assets + '\'' +
                '}';
    }
}
