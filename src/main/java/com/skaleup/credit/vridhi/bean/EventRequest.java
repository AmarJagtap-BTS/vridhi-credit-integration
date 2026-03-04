package com.skaleup.credit.vridhi.bean;

import java.io.Serializable;
import java.util.Map;

public class EventRequest implements Serializable {

	private static final long serialVersionUID = 1L;
	private String referenceId;
	private String eventType;
	private String remarks;
	private String triggerSource;
	private Map<String, String> headers;

	public String getReferenceId() {
		return referenceId;
	}

	public void setReferenceId(String referenceId) {
		this.referenceId = referenceId;
	}

	public String getEventType() {
		return eventType;
	}

	public void setEventType(String eventType) {
		this.eventType = eventType;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getTriggerSource() {
		return triggerSource;
	}

	public void setTriggerSource(String triggerSource) {
		this.triggerSource = triggerSource;
	}

	public Map<String, String> getHeaders() {
		return headers;
	}

	public void setHeaders(Map<String, String> headers) {
		this.headers = headers;
	}

	@Override
	public String toString() {
		return "EventRequest [referenceId=" + referenceId + ", eventType=" + eventType + ", remarks=" + remarks
				+ ", triggerSource=" + triggerSource + ", headers=" + headers + "]";
	}

}
