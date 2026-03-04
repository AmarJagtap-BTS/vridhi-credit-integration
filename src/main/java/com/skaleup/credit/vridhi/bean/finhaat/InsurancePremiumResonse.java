package com.skaleup.credit.vridhi.bean.finhaat;

import java.io.Serializable;

public class InsurancePremiumResonse implements Serializable {

    private String token;

    private String message;

    private Double netPremium;

    private Double totalPremium;

    private String returnCode;

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Double getNetPremium() {
        return netPremium;
    }

    public void setNetPremium(Double netPremium) {
        this.netPremium = netPremium;
    }

    public Double getTotalPremium() {
        return totalPremium;
    }

    public void setTotalPremium(Double totalPremium) {
        this.totalPremium = totalPremium;
    }

    public String getReturnCode() {
        return returnCode;
    }

    public void setReturnCode(String returnCode) {
        this.returnCode = returnCode;
    }

    @Override
    public String toString() {
        return "LifeInsurancePremiumResonse{" +
                "token='" + token + '\'' +
                ", message='" + message + '\'' +
                ", netPremium=" + netPremium +
                ", totalPremium=" + totalPremium +
                ", returnCode='" + returnCode + '\'' +
                '}';
    }
}
