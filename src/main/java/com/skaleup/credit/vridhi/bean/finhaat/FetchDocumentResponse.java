package com.skaleup.credit.vridhi.bean.finhaat;

import java.io.Serializable;

public class FetchDocumentResponse implements Serializable {

    private String applicationId;
    private String partnerRefNo;
    private CreateCoiLifeRequest createCoiLifeRequest;
    private FetchAssetCoiDocumentRes fetchAssetCoiDocumentRes;

    public String getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(String applicationId) {
        this.applicationId = applicationId;
    }

    public String getPartnerRefNo() {
        return partnerRefNo;
    }

    public void setPartnerRefNo(String partnerRefNo) {
        this.partnerRefNo = partnerRefNo;
    }

    public CreateCoiLifeRequest getCreateCoiLifeRequest() {
        return createCoiLifeRequest;
    }

    public void setCreateCoiLifeRequest(CreateCoiLifeRequest createCoiLifeRequest) {
        this.createCoiLifeRequest = createCoiLifeRequest;
    }

    public FetchAssetCoiDocumentRes getFetchAssetCoiDocumentRes() {
        return fetchAssetCoiDocumentRes;
    }

    public void setFetchAssetCoiDocumentRes(FetchAssetCoiDocumentRes fetchAssetCoiDocumentRes) {
        this.fetchAssetCoiDocumentRes = fetchAssetCoiDocumentRes;
    }

    @Override
    public String toString() {
        return "FetchDocumentResponse{" +
                "applicationId='" + applicationId + '\'' +
                ", partnerRefNo='" + partnerRefNo + '\'' +
                ", createCoiLifeRequest=" + createCoiLifeRequest +
                ", fetchAssetCoiDocumentRes=" + fetchAssetCoiDocumentRes +
                '}';
    }
}
