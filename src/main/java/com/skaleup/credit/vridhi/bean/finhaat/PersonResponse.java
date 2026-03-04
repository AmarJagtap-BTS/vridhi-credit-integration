package com.skaleup.credit.vridhi.bean.finhaat;

import java.io.Serializable;

public class PersonResponse implements Serializable {
    private InsuredResponse insured;

    public InsuredResponse getInsured() {
        return insured;
    }

    public void setInsured(InsuredResponse insured) {
        this.insured = insured;
    }

    @Override
    public String toString() {
        return "PersonResponse{" +
                "insured=" + insured +
                '}';
    }
}
