package com.skaleup.credit.vridhi.bean.finhaat;

import java.io.Serializable;

public class CoiPolicyDoc implements Serializable {

    private String assestCoi;

    private String gtl;

    private String gpa;

    private String ghcp;

    private String gind;

    private String gepi;

    public String getAssestCoi() {
        return assestCoi;
    }

    public void setAssestCoi(String assestCoi) {
        this.assestCoi = assestCoi;
    }

    public String getGtl() {
        return gtl;
    }

    public void setGtl(String gtl) {
        this.gtl = gtl;
    }

    public String getGpa() {
        return gpa;
    }

    public void setGpa(String gpa) {
        this.gpa = gpa;
    }

    public String getGhcp() {
        return ghcp;
    }

    public void setGhcp(String ghcp) {
        this.ghcp = ghcp;
    }

    public String getGind() {
        return gind;
    }

    public void setGind(String gind) {
        this.gind = gind;
    }

    public String getGepi() {
        return gepi;
    }

    public void setGepi(String gepi) {
        this.gepi = gepi;
    }

    @Override
    public String toString() {
        return "CoiPolicyDoc{" +
                "assestCoi='" + assestCoi + '\'' +
                ", gtl='" + gtl + '\'' +
                ", gpa='" + gpa + '\'' +
                ", ghcp='" + ghcp + '\'' +
                ", gind='" + gind + '\'' +
                ", gepi='" + gepi + '\'' +
                '}';
    }
}
