package com.skaleup.credit.vridhi.bean;

import java.util.Date;

public class CoLendingMongoBean {

	private String _id;
	private String applicationId;
//	private String customerId;
	private String providerName;
//	private String providerRefId;
	private Date dateTime;
	private Date requestTime;
	private Date responseTime;
	private String apiName;
//	private String losIdentifier;
	private String apiUrl;
	private Object request;
	private Object response;
	private Object errorResponse;

//	private String triggeredBy;
	public String get_id() {
		return _id;
	}

	
	
	public Date getDateTime() {
		return dateTime;
	}



	public void setDateTime(Date dateTime) {
		this.dateTime = dateTime;
	}



	public Date getRequestTime() {
		return requestTime;
	}



	public void setRequestTime(Date requestTime) {
		this.requestTime = requestTime;
	}



	public Date getResponseTime() {
		return responseTime;
	}



	public void setResponseTime(Date responseTime) {
		this.responseTime = responseTime;
	}



	public void set_id(String _id) {
		this._id = _id;
	}

	public String getApplicationId() {
		return applicationId;
	}

	public void setApplicationId(String applicationId) {
		this.applicationId = applicationId;
	}

	public String getProviderName() {
		return providerName;
	}

	public void setProviderName(String providerName) {
		this.providerName = providerName;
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

	public Object getErrorResponse() {
		return errorResponse;
	}

	public void setErrorResponse(Object errorResponse) {
		this.errorResponse = errorResponse;
	}

	@Override
	public String toString() {
		return "CoLendingMongoBean [_id=" + _id + ", applicationId=" + applicationId + ", providerName=" + providerName
				+ ", requestTime=" + requestTime + ", responseTime=" + responseTime + ", apiName=" + apiName
				+ ", apiUrl=" + apiUrl + ", request=" + request + ", response=" + response + ", errorResponse="
				+ errorResponse + "]";
	}

}
