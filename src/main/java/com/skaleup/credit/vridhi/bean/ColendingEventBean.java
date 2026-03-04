package com.skaleup.credit.vridhi.bean;

import org.springframework.http.HttpHeaders;

public class ColendingEventBean {

	String applicationId;
	HttpHeaders headers;

	public String getApplicationId() {
		return applicationId;
	}

	public void setApplicationId(String applicationId) {
		this.applicationId = applicationId;
	}

	public HttpHeaders getHeaders() {
		return headers;
	}

	public void setHeaders(HttpHeaders headers) {
		this.headers = headers;
	}

	@Override
	public String toString() {
		return "ColendingEventBean [applicationId=" + applicationId + ", headers=" + headers + ", getApplicationId()="
				+ getApplicationId() + ", getHeaders()=" + getHeaders() + ", getClass()=" + getClass() + ", hashCode()="
				+ hashCode() + ", toString()=" + super.toString() + "]";
	}

}
