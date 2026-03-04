package com.skaleup.credit.vridhi.bean.finhaat;

import java.io.Serializable;

public class PersonRes implements Serializable {

    private InsuredRes insured;

    public InsuredRes getInsured() {
        return insured;
    }

    public void setInsured(InsuredRes insured) {
        this.insured = insured;
    }

    @Override
    public String toString() {
        return "PersonRes{" +
                "insured=" + insured +
                '}';
    }
}
