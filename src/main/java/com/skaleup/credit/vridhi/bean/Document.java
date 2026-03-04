package com.skaleup.credit.vridhi.bean;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;

public class Document implements Serializable, Comparable<Document> {

	private static final long serialVersionUID = -1883406224193372768L;
	private Long documentKey;
	private String description;
	private String regnNumber;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date documentDate;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date targetDate;
	private String documentType;
	private long documentTypeKey;
	private String documentTypeCode;
	private long documentCatKey;
	private String documentCatCode;
	private String policyDocFormat;
	private String policyDocStatus;
	private Boolean isDeviant;
	private Boolean isDiscrepant;
	private Boolean isManual;
	private String docCurrentStsCode;
	private String docCurrentRemark;
	private Long docCurrentFormat;
	private List<DocumentStatus> documentStatus;
	private List<DocumentComment> documentComments;
	private List<DocumentAttachment> documentAttachments;
	private Boolean disableDelete;
	private Boolean disableUpload;
	private String barcodeValue;
	private Boolean isPhotoCheckin;
	private Boolean isGeoTagging;
	private Boolean isCreditApproved;

	public Long getDocumentKey() {
		return documentKey;
	}

	public void setDocumentKey(Long documentKey) {
		this.documentKey = documentKey;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getRegnNumber() {
		return regnNumber;
	}

	public void setRegnNumber(String regnNumber) {
		this.regnNumber = regnNumber;
	}

	public Date getDocumentDate() {
		return documentDate;
	}

	public void setDocumentDate(Date documentDate) {
		this.documentDate = documentDate;
	}

	public Date getTargetDate() {
		return targetDate;
	}

	public void setTargetDate(Date targetDate) {
		this.targetDate = targetDate;
	}

	public String getDocumentType() {
		return documentType;
	}

	public void setDocumentType(String documentType) {
		this.documentType = documentType;
	}

	public long getDocumentTypeKey() {
		return documentTypeKey;
	}

	public void setDocumentTypeKey(long documentTypeKey) {
		this.documentTypeKey = documentTypeKey;
	}

	public String getDocumentTypeCode() {
		return documentTypeCode;
	}

	public void setDocumentTypeCode(String documentTypeCode) {
		this.documentTypeCode = documentTypeCode;
	}

	public long getDocumentCatKey() {
		return documentCatKey;
	}

	public void setDocumentCatKey(long documentCatKey) {
		this.documentCatKey = documentCatKey;
	}

	public String getDocumentCatCode() {
		return documentCatCode;
	}

	public void setDocumentCatCode(String documentCatCode) {
		this.documentCatCode = documentCatCode;
	}

	public String getPolicyDocFormat() {
		return policyDocFormat;
	}

	public void setPolicyDocFormat(String policyDocFormat) {
		this.policyDocFormat = policyDocFormat;
	}

	public String getPolicyDocStatus() {
		return policyDocStatus;
	}

	public void setPolicyDocStatus(String policyDocStatus) {
		this.policyDocStatus = policyDocStatus;
	}

	public Boolean getIsDeviant() {
		return isDeviant;
	}

	public void setIsDeviant(Boolean isDeviant) {
		this.isDeviant = isDeviant;
	}

	public Boolean getIsDiscrepant() {
		return isDiscrepant;
	}

	public void setIsDiscrepant(Boolean isDiscrepant) {
		this.isDiscrepant = isDiscrepant;
	}

	public Boolean getIsManual() {
		return isManual;
	}

	public void setIsManual(Boolean isManual) {
		this.isManual = isManual;
	}

	public String getDocCurrentStsCode() {
		return docCurrentStsCode;
	}

	public void setDocCurrentStsCode(String docCurrentStsCode) {
		this.docCurrentStsCode = docCurrentStsCode;
	}

	public String getDocCurrentRemark() {
		return docCurrentRemark;
	}

	public void setDocCurrentRemark(String docCurrentRemark) {
		this.docCurrentRemark = docCurrentRemark;
	}

	public Long getDocCurrentFormat() {
		return docCurrentFormat;
	}

	public void setDocCurrentFormat(Long docCurrentFormat) {
		this.docCurrentFormat = docCurrentFormat;
	}

	public List<DocumentStatus> getDocumentStatus() {
		return documentStatus;
	}

	public void setDocumentStatus(List<DocumentStatus> documentStatus) {
		this.documentStatus = documentStatus;
	}

	public List<DocumentComment> getDocumentComments() {
		return documentComments;
	}

	public void setDocumentComments(List<DocumentComment> documentComments) {
		this.documentComments = documentComments;
	}

	public List<DocumentAttachment> getDocumentAttachments() {
		return documentAttachments;
	}

	public void setDocumentAttachments(List<DocumentAttachment> documentAttachments) {
		this.documentAttachments = documentAttachments;
	}

	public Boolean getDisableDelete() {
		return disableDelete;
	}

	public void setDisableDelete(Boolean disableDelete) {
		this.disableDelete = disableDelete;
	}

	public Boolean getDisableUpload() {
		return disableUpload;
	}

	public void setDisableUpload(Boolean disableUpload) {
		this.disableUpload = disableUpload;
	}

	public String getBarcodeValue() {
		return barcodeValue;
	}

	public void setBarcodeValue(String barcodeValue) {
		this.barcodeValue = barcodeValue;
	}

	public Boolean getIsPhotoCheckin() {
		return isPhotoCheckin;
	}

	public void setIsPhotoCheckin(Boolean isPhotoCheckin) {
		this.isPhotoCheckin = isPhotoCheckin;
	}

	public Boolean getIsGeoTagging() {
		return isGeoTagging;
	}

	public void setIsGeoTagging(Boolean isGeoTagging) {
		this.isGeoTagging = isGeoTagging;
	}

	public Boolean getIsCreditApproved() {
		return isCreditApproved;
	}

	public void setIsCreditApproved(Boolean isCreditApproved) {
		this.isCreditApproved = isCreditApproved;
	}

	@Override
	public String toString() {
		return documentKey.toString();
	}

	@Override
	public int compareTo(Document arg0) {
		return this.getDocumentType().compareTo(arg0.getDocumentType());
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((documentType == null) ? 0 : documentType.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Document other = (Document) obj;
		if (documentType == null) {
			if (other.documentType != null)
				return false;
		} else if (!documentType.equals(other.documentType))
			return false;
		return true;
	}

}
