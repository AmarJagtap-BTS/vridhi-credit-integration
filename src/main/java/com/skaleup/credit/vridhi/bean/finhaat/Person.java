package com.skaleup.credit.vridhi.bean.finhaat;

import com.skaleup.credit.vridhi.bean.Nominee;
import com.skaleup.credit.vridhi.bean.PedQuestionList;

import java.io.Serializable;

public class Person implements Serializable {

    private Insured insured;

    private Nominee nominee;

    private PedQuestionList pedquestionlist;

    private boolean PersonInGoodHealth;

    private String masterPolicyNumber;

    public Insured getInsured() {
        return insured;
    }

    public void setInsured(Insured insured) {
        this.insured = insured;
    }

    public Nominee getNominee() {
        return nominee;
    }

    public void setNominee(Nominee nominee) {
        this.nominee = nominee;
    }

    public PedQuestionList getPedquestionlist() {
        return pedquestionlist;
    }

    public void setPedquestionlist(PedQuestionList pedquestionlist) {
        this.pedquestionlist = pedquestionlist;
    }

    public boolean isPersonInGoodHealth() {
        return PersonInGoodHealth;
    }

    public void setPersonInGoodHealth(boolean personInGoodHealth) {
        PersonInGoodHealth = personInGoodHealth;
    }

    public String getMasterPolicyNumber() {
        return masterPolicyNumber;
    }

    public void setMasterPolicyNumber(String masterPolicyNumber) {
        this.masterPolicyNumber = masterPolicyNumber;
    }

    @Override
    public String toString() {
        return "Person{" +
                "insured=" + insured +
                ", nominee=" + nominee +
                ", pedquestionlist=" + pedquestionlist +
                ", PersonInGoodHealth=" + PersonInGoodHealth +
                ", masterPolicyNumber='" + masterPolicyNumber + '\'' +
                '}';
    }
}
