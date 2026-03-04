package com.skaleup.credit.vridhi.bean.finhaat;

import java.io.Serializable;

public class InsuredRes implements Serializable {

    private String finhaatPersonRefNumber;

    private String firstName;

    private String dob;

    public String getFinhaatPersonRefNumber() {
        return finhaatPersonRefNumber;
    }

    public void setFinhaatPersonRefNumber(String finhaatPersonRefNumber) {
        this.finhaatPersonRefNumber = finhaatPersonRefNumber;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    @Override
    public String toString() {
        return "InsuredRes{" +
                "finhaatPersonRefNumber='" + finhaatPersonRefNumber + '\'' +
                ", firstName='" + firstName + '\'' +
                ", dob='" + dob + '\'' +
                '}';
    }
}
