package com.skaleup.credit.vridhi.bean;

import java.io.Serializable;

public class FinhaatTokenResponse implements Serializable {

    private Integer returnCode;

    private String token;

    public Integer getReturnCode() {
        return returnCode;
    }

    public void setReturnCode(Integer returnCode) {
        this.returnCode = returnCode;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    @Override
    public String toString() {
        return "FinhaatTokenResponse{" +
                "returnCode=" + returnCode +
                ", token='" + token + '\'' +
                '}';
    }
}
