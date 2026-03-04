package com.skaleup.credit.vridhi.bean.finhaat;

import java.io.Serializable;

public class InsuredResponse implements Serializable {
    private String partnerPersonRefNumber;
    private String finhaatPersonRefNumber;
    private String firstName;
    private String dob;
    private String ghcpCoiNumber;
    private String gpaCoiNumber;
    private String gtlCoiNumber;
    private String gepiCoiNumber;
    private String gepipcoipolicyDoc;

    public String getPartnerPersonRefNumber() {
        return partnerPersonRefNumber;
    }

    public void setPartnerPersonRefNumber(String partnerPersonRefNumber) {
        this.partnerPersonRefNumber = partnerPersonRefNumber;
    }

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

    public String getGhcpCoiNumber() {
        return ghcpCoiNumber;
    }

    public void setGhcpCoiNumber(String ghcpCoiNumber) {
        this.ghcpCoiNumber = ghcpCoiNumber;
    }

    public String getGpaCoiNumber() {
        return gpaCoiNumber;
    }

    public void setGpaCoiNumber(String gpaCoiNumber) {
        this.gpaCoiNumber = gpaCoiNumber;
    }

    public String getGtlCoiNumber() {
        return gtlCoiNumber;
    }

    public void setGtlCoiNumber(String gtlCoiNumber) {
        this.gtlCoiNumber = gtlCoiNumber;
    }

    public String getGepiCoiNumber() {
        return gepiCoiNumber;
    }

    public void setGepiCoiNumber(String gepiCoiNumber) {
        this.gepiCoiNumber = gepiCoiNumber;
    }

    public String getGepipcoipolicyDoc() {
        return gepipcoipolicyDoc;
    }

    public void setGepipcoipolicyDoc(String gepipcoipolicyDoc) {
        this.gepipcoipolicyDoc = gepipcoipolicyDoc;
    }

    @Override
    public String toString() {
        return "InsuredResponse{" +
                "partnerPersonRefNumber='" + partnerPersonRefNumber + '\'' +
                ", finhaatPersonRefNumber='" + finhaatPersonRefNumber + '\'' +
                ", firstName='" + firstName + '\'' +
                ", dob='" + dob + '\'' +
                ", ghcpCoiNumber='" + ghcpCoiNumber + '\'' +
                ", gpaCoiNumber='" + gpaCoiNumber + '\'' +
                ", gtlCoiNumber='" + gtlCoiNumber + '\'' +
                ", gepiCoiNumber='" + gepiCoiNumber + '\'' +
                ", gepipcoipolicyDoc='" + gepipcoipolicyDoc + '\'' +
                '}';
    }
}
