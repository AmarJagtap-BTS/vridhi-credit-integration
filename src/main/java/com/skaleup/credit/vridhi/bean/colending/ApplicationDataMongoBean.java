package com.skaleup.credit.vridhi.bean.colending;

import java.util.Date;

public class ApplicationDataMongoBean {

	private String applicationId;
	private Date createdDate;
	private Long createdBy;
	private ApplicationData applicationData;

	public String getApplicationId() {
		return applicationId;
	}

	public ApplicationDataMongoBean setApplicationId(String applicationId) {
		this.applicationId = applicationId;
		return this;
	}

	public Date getCreatedDate() {
		return createdDate;
	}

	public ApplicationDataMongoBean setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
		return this;
	}

	public Long getCreatedBy() {
		return createdBy;
	}

	public ApplicationDataMongoBean setCreatedBy(Long createdBy) {
		this.createdBy = createdBy;
		return this;
	}

	public ApplicationData getApplicationData() {
		return applicationData;
	}

	public ApplicationDataMongoBean setApplicationData(ApplicationData applicationData) {
		this.applicationData = applicationData;
		return this;
	}

}
