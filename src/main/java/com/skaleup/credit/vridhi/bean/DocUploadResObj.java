package com.skaleup.credit.vridhi.bean;

import java.util.List;

public class DocUploadResObj {

    List<DMSResponseBean> objectUploadDetails;
    private Integer responseCode;
    private String responseMessage;

    public List<DMSResponseBean> getObjectUploadDetails() {
        return objectUploadDetails;
    }

    public void setObjectUploadDetails(List<DMSResponseBean> objectUploadDetails) {
        this.objectUploadDetails = objectUploadDetails;
    }

    public Integer getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(Integer responseCode) {
        this.responseCode = responseCode;
    }

    public String getResponseMessage() {
        return responseMessage;
    }

    public void setResponseMessage(String responseMessage) {
        this.responseMessage = responseMessage;
    }

    @Override
    public String toString() {
        return "DocUploadResObj{" +
                "objectUploadDetails=" + objectUploadDetails +
                ", responseCode=" + responseCode +
                ", responseMessage='" + responseMessage + '\'' +
                '}';
    }
}
