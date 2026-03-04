package com.skaleup.credit.vridhi.bean.finhaat;

import java.io.Serializable;
import java.util.List;

public class CreateLifeCoiResponse implements Serializable {

    private String token;

    private String loanAccountNumber;

    private String finhaatRefNumber;

    private String message;

    private String successCode;

    private List<PersonRes> persons;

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

    public List<PersonRes> getPersons() {
        return persons;
    }

    public void setPersons(List<PersonRes> persons) {
        this.persons = persons;
    }

    @Override
    public String toString() {
        return "CreateLifeCoiResponse{" +
                "token='" + token + '\'' +
                ", loanAccountNumber='" + loanAccountNumber + '\'' +
                ", finhaatRefNumber='" + finhaatRefNumber + '\'' +
                ", message='" + message + '\'' +
                ", successCode='" + successCode + '\'' +
                ", persons=" + persons +
                '}';
    }
}
