package com.skaleup.credit.vridhi.bean;

public class DMSResponseBean {

	private String fileName;
	private String awsPresignedUrl;
	private String documentCategory;
	private Long applicationDocumentId;
	private Long appDocStoreKey;

	public String getFileName() {
		return fileName;
	}

	public DMSResponseBean setFileName(String fileName) {
		this.fileName = fileName;
		return this;
	}

	public String getAwsPresignedUrl() {
		return awsPresignedUrl;
	}

	public DMSResponseBean setAwsPresignedUrl(String awsPresignedUrl) {
		this.awsPresignedUrl = awsPresignedUrl;
		return this;
	}

	public String getDocumentCategory() {
		return documentCategory;
	}

	public DMSResponseBean setDocumentCategory(String documentCategory) {
		this.documentCategory = documentCategory;
		return this;
	}

	public Long getApplicationDocumentId() {
		return applicationDocumentId;
	}

	public DMSResponseBean setApplicationDocumentId(Long applicationDocumentId) {
		this.applicationDocumentId = applicationDocumentId;
		return this;
	}

	public Long getAppDocStoreKey() {
		return appDocStoreKey;
	}

	public DMSResponseBean setAppDocStoreKey(Long appDocStoreKey) {
		this.appDocStoreKey = appDocStoreKey;
		return this;
	}

	public DMSResponseBean build() {
		return this;
	}

	@Override
	public String toString() {
		return "DMSResponseBean{" +
				"fileName='" + fileName + '\'' +
				", awsPresignedUrl='" + awsPresignedUrl + '\'' +
				", documentCategory='" + documentCategory + '\'' +
				", applicationDocumentId=" + applicationDocumentId +
				", appDocStoreKey=" + appDocStoreKey +
				'}';
	}
}