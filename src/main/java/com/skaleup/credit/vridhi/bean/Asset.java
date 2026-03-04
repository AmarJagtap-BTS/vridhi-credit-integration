package com.skaleup.credit.vridhi.bean;

import java.io.Serializable;

public class Asset implements Serializable {

    private static final long serialVersionUID = 1L;
    
    private String partnerRefNo;
    private String assetCoiCertificate;
    private String assetCoiNumber;

    public String getPartnerRefNo() {
        return partnerRefNo;
    }

    public void setPartnerRefNo(String partnerRefNo) {
        this.partnerRefNo = partnerRefNo;
    }

    public String getAssetCoiCertificate() {
        return assetCoiCertificate;
    }

    public void setAssetCoiCertificate(String assetCoiCertificate) {
        this.assetCoiCertificate = assetCoiCertificate;
    }

    public String getAssetCoiNumber() {
        return assetCoiNumber;
    }

    public void setAssetCoiNumber(String assetCoiNumber) {
        this.assetCoiNumber = assetCoiNumber;
    }

    @Override
    public String toString() {
        return "Asset{" +
                "partnerRefNo='" + partnerRefNo + '\'' +
                ", assetCoiCertificate='" + assetCoiCertificate + '\'' +
                ", assetCoiNumber='" + assetCoiNumber + '\'' +
                '}';
    }
}
