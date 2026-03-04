package com.skaleup.credit.vridhi.bean.bhn;

public class DocumentUploadRequest {

	private String caseId;
	private String applicantId;
	private String documentType;
	private String documentFor;
	private String documentLink;

	public String getCaseId() {
		return caseId;
	}

	public DocumentUploadRequest setCaseId(String caseId) {
		this.caseId = caseId;
		return this;
	}

	public String getApplicantId() {
		return applicantId;
	}

	public DocumentUploadRequest setApplicantId(String applicantId) {
		this.applicantId = applicantId;
		return this;
	}

	public String getDocumentType() {
		return documentType;
	}

	public DocumentUploadRequest setDocumentType(String documentType) {
		this.documentType = documentType;
		return this;
	}

	public String getDocumentFor() {
		return documentFor;
	}

	public DocumentUploadRequest setDocumentFor(String documentFor) {
		this.documentFor = documentFor;
		return this;
	}

	public String getDocumentLink() {
		return documentLink;
	}

	public DocumentUploadRequest setDocumentLink(String documentLink) {
		this.documentLink = documentLink;
		return this;
	}

}
