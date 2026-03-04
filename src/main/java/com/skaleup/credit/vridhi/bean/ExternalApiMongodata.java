package com.skaleup.credit.vridhi.bean;

import java.util.Date;

public class ExternalApiMongodata {
	private String _id;
	private String applicationId;
	private String customerId;
	private String providerName;
	private String providerRefId;
	private Date dateTime;
	private String apiName;
	private String losIdentifier;
	private String apiUrl;
	private Object request;
	private Object response;
	private String errorResponse;
	private String triggeredBy;
	private Date requestDatetime;

	public Date getRequestDatetime() {
		return requestDatetime;
	}

	public void setRequestDatetime(Date requestDatetime) {
		this.requestDatetime = requestDatetime;
	}

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public String getProviderName() {
		return providerName;
	}

	public void setProviderName(String providerName) {
		this.providerName = providerName;
	}

	public String getProviderRefId() {
		return providerRefId;
	}

	public void setProviderRefId(String providerRefId) {
		this.providerRefId = providerRefId;
	}

	public String getTriggeredBy() {
		return triggeredBy;
	}

	public void setTriggeredBy(String triggeredBy) {
		this.triggeredBy = triggeredBy;
	}

	public String getApplicationId() {
		return applicationId;
	}

	public void setApplicationId(String applicationId) {
		this.applicationId = applicationId;
	}

	public String getApiName() {
		return apiName;
	}

	public void setApiName(String apiName) {
		this.apiName = apiName;
	}

	public String getApiUrl() {
		return apiUrl;
	}

	public void setApiUrl(String apiUrl) {
		this.apiUrl = apiUrl;
	}

	public Object getRequest() {
		return request;
	}

	public void setRequest(Object request) {
		this.request = request;
	}

	public Object getResponse() {
		return response;
	}

	public void setResponse(Object response) {
		this.response = response;
	}

	public String getErrorResponse() {
		return errorResponse;
	}

	public void setErrorResponse(String errorResponse) {
		this.errorResponse = errorResponse;
	}

	public Date getDateTime() {
		return dateTime;
	}

	public void setDateTime(Date dateTime) {
		this.dateTime = dateTime;
	}

	public String getLosIdentifier() {
		return losIdentifier;
	}

	public void setLosIdentifier(String losIdentifier) {
		this.losIdentifier = losIdentifier;
	}

	@Override
	public String toString() {
		return "VridhiLmsApiMongodata{" +
				"applicationId='" + applicationId + '\'' +
				", customerId='" + customerId + '\'' +
				", providerName='" + providerName + '\'' +
				", providerRefId='" + providerRefId + '\'' +
				", dateTime=" + dateTime +
				", apiName='" + apiName + '\'' +
				", losIdentifier='" + losIdentifier + '\'' +
				", apiUrl='" + apiUrl + '\'' +
				", request=" + request +
				", response=" + response +
				", errorResponse='" + errorResponse + '\'' +
				", triggeredBy='" + triggeredBy + '\'' +
				'}';
	}

	public String get_id() {
		return _id;
	}

	public void set_id(String _id) {
		this._id = _id;
	}
}
