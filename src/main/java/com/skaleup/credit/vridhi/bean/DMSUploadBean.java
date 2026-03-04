package com.skaleup.credit.vridhi.bean;

import org.springframework.web.multipart.MultipartFile;

public class DMSUploadBean {
    protected String uuid;
    protected MultipartFile file;
    protected String assetType;
    private String docType;
    private String docCatCD;
    private String domain;
    private String subDomain;
    private String subDomainId;
    private String categorization;
    private String categorizationId;
    private Boolean fetchUserAttributeDetails;

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public MultipartFile getFile() {
        return file;
    }

    public void setFile(MultipartFile file) {
        this.file = file;
    }

    public String getAssetType() {
        return assetType;
    }

    public void setAssetType(String assetType) {
        this.assetType = assetType;
    }

    public String getDocType() {
        return docType;
    }

    public void setDocType(String docType) {
        this.docType = docType;
    }

    public String getDocCatCD() {
        return docCatCD;
    }

    public void setDocCatCD(String docCatCD) {
        this.docCatCD = docCatCD;
    }

    public String getDomain() {
        return domain;
    }

    public void setDomain(String domain) {
        this.domain = domain;
    }

    public String getSubDomain() {
        return subDomain;
    }

    public void setSubDomain(String subDomain) {
        this.subDomain = subDomain;
    }

    public String getSubDomainId() {
        return subDomainId;
    }

    public void setSubDomainId(String subDomainId) {
        this.subDomainId = subDomainId;
    }

    public String getCategorization() {return categorization;}

    public void setCategorization(String categorization) {this.categorization = categorization;}

    public String getCategorizationId() {
        return categorizationId;
    }

    public void setCategorizationId(String categorizationId) {
        this.categorizationId = categorizationId;
    }

    public Boolean getFetchUserAttributeDetails() {
        return fetchUserAttributeDetails;
    }

    public void setFetchUserAttributeDetails(Boolean fetchUserAttributeDetails) {
        this.fetchUserAttributeDetails = fetchUserAttributeDetails;
    }

    @Override
    public String toString() {
        return "DMSUploadBean [uuid=" + uuid + ", file=" + file + ", assetType=" + assetType + ", docType=" + docType
                + ", docCatCD=" + docCatCD + ", domain=" + domain + ", subDomain=" + subDomain + ", subDomainId="
                + subDomainId + ", categorizationId=" + categorizationId + ", fetchUserAttributeDetails="
                + fetchUserAttributeDetails + "]";
    }

}