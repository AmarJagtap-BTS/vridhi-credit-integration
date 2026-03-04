package com.skaleup.credit.vridhi.bean.finhaat;

import java.io.Serializable;

public class AssetdetailsRes implements Serializable {

    private String partnerRefNo;

    private String constructionType;

    private CoiNumber coiNumber;

    private CoiPolicyDoc coipolicyDoc;

    public String getPartnerRefNo() {
        return partnerRefNo;
    }

    public void setPartnerRefNo(String partnerRefNo) {
        this.partnerRefNo = partnerRefNo;
    }

    public String getConstructionType() {
        return constructionType;
    }

    public void setConstructionType(String constructionType) {
        this.constructionType = constructionType;
    }

    public CoiNumber getCoiNumber() {
        return coiNumber;
    }

    public void setCoiNumber(CoiNumber coiNumber) {
        this.coiNumber = coiNumber;
    }

    public CoiPolicyDoc getCoipolicyDoc() {
        return coipolicyDoc;
    }

    public void setCoipolicyDoc(CoiPolicyDoc coipolicyDoc) {
        this.coipolicyDoc = coipolicyDoc;
    }

    @Override
    public String toString() {
        return "AssetdetailsRes{" +
                "partnerRefNo='" + partnerRefNo + '\'' +
                ", constructionType='" + constructionType + '\'' +
                ", coiNumber=" + coiNumber +
                ", coipolicyDoc=" + coipolicyDoc +
                '}';
    }
}
