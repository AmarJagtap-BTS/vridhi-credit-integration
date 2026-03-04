package com.skaleup.credit.vridhi.bean;

public class ErrorResponse {
    private String STATUS;
    private String MESSAGE;
    private String DESC;
    private Object INSURANCE_DETAILS;

    public String getSTATUS() {
        return STATUS;
    }

    public void setSTATUS(String STATUS) {
        this.STATUS = STATUS;
    }

    public String getMESSAGE() {
        return MESSAGE;
    }

    public void setMESSAGE(String MESSAGE) {
        this.MESSAGE = MESSAGE;
    }

    public String getDESC() {
        return DESC;
    }

    public void setDESC(String DESC) {
        this.DESC = DESC;
    }

    public Object getINSURANCE_DETAILS() {
        return INSURANCE_DETAILS;
    }

    public void setINSURANCE_DETAILS(Object INSURANCE_DETAILS) {
        this.INSURANCE_DETAILS = INSURANCE_DETAILS;
    }
}
