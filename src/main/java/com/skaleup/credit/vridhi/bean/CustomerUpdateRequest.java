package com.skaleup.credit.vridhi.bean;

import java.util.List;
import java.util.Map;

public class CustomerUpdateRequest {

    private String applicationKey;

    private List<Map<String,String>> applicantKeyAppAttrKeys;

    public String getApplicationKey() {
        return applicationKey;
    }

    public void setApplicationKey(String applicationKey) {
        this.applicationKey = applicationKey;
    }

    public List<Map<String, String>> getApplicantKeyAppAttrKeys() {
        return applicantKeyAppAttrKeys;
    }

    public void setApplicantKeyAppAttrKeys(List<Map<String, String>> applicantKeyAppAttrKeys) {
        this.applicantKeyAppAttrKeys = applicantKeyAppAttrKeys;
    }

    @Override
    public String toString() {
        return "CustomerUpdateRequest{" +
                "applicationKey='" + applicationKey + '\'' +
                ", applicantKeyAppAttrKeys=" + applicantKeyAppAttrKeys +
                '}';
    }
}
