package com.skaleup.credit.vridhi.bean;

import java.io.Serializable;

public class DocumentAttachment implements Serializable {

	private static final long serialVersionUID = 6843618852236916367L;
	private Long attachmentKey;
	private String documentName;
	private String documentFormat;
	private String documentLink;
	private Long documentSize;
	private boolean isDeleted;
	private long appdocstorekey;
	private String adsstoredt;
	private String subdomainid;
	private String categorization;
	private String categorizationid;
	private String documentType;

	public String getAdsstoredt() {
		return adsstoredt;
	}

	public void setAdsstoredt(String adsstoredt) {
		this.adsstoredt = adsstoredt;
	}

	public Long getAttachmentKey() {
		return attachmentKey;
	}

	public void setAttachmentKey(Long attachmentKey) {
		this.attachmentKey = attachmentKey;
	}

	public String getDocumentName() {
		return documentName;
	}

	public void setDocumentName(String documentName) {
		this.documentName = documentName;
	}

	public String getDocumentFormat() {
		return documentFormat;
	}

	public void setDocumentFormat(String documentFormat) {
		this.documentFormat = documentFormat;
	}

	public String getDocumentLink() {
		return documentLink;
	}

	public void setDocumentLink(String documentLink) {
		this.documentLink = documentLink;
	}

	public Long getDocumentSize() {
		return documentSize;
	}

	public void setDocumentSize(Long documentSize) {
		this.documentSize = documentSize;
	}

	public boolean isDeleted() {
		return isDeleted;
	}

	public void setDeleted(boolean isDeleted) {
		this.isDeleted = isDeleted;
	}

	public long getAppdocstorekey() {
		return appdocstorekey;
	}

	public void setAppdocstorekey(long appdocstorekey) {
		this.appdocstorekey = appdocstorekey;
	}

	public String getSubdomainid() {
		return subdomainid;
	}

	public void setSubdomainid(String subdomainid) {
		this.subdomainid = subdomainid;
	}

	public String getCategorization() {
		return categorization;
	}

	public void setCategorization(String categorization) {
		this.categorization = categorization;
	}

	public String getCategorizationid() {
		return categorizationid;
	}

	public void setCategorizationid(String categorizationid) {
		this.categorizationid = categorizationid;
	}

	public String getDocumentType() {
		return documentType;
	}

	public void setDocumentType(String documentType) {
		this.documentType = documentType;
	}

}
