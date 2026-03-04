package com.skaleup.credit.vridhi.bean;

import java.util.List;

public class PublishQueueMsg {

	private String applicationKey;
	private Long trancheDetKey;
	private Boolean isDisbursementComplete;
	private List<TrancheFeeDetails> trancheFeeDetailsList;
	private Boolean isIMD;
	private String appStatus;
	private String eventType;

	public String getApplicationKey() {
		return applicationKey;
	}

	public void setApplicationKey(String applicationKey) {
		this.applicationKey = applicationKey;
	}

	public Boolean getIsDisbursementComplete() {
		return isDisbursementComplete;
	}

	public void setIsDisbursementComplete(Boolean isDisbursementComplete) {
		this.isDisbursementComplete = isDisbursementComplete;
	}

	public List<TrancheFeeDetails> getTrancheFeeDetailsList() {
		return trancheFeeDetailsList;
	}

	public void setTrancheFeeDetailsList(List<TrancheFeeDetails> trancheFeeDetailsList) {
		this.trancheFeeDetailsList = trancheFeeDetailsList;
	}
	
	public Long getTrancheDetKey() {
		return trancheDetKey;
	}

	public void setTrancheDetKey(Long trancheDetKey) {
		this.trancheDetKey = trancheDetKey;
	}
	
	public Boolean getIsIMD() {
		return isIMD;
	}

	public void setIsIMD(Boolean isIMD) {
		this.isIMD = isIMD;
	}

	public String getAppStatus() {
		return appStatus;
	}

	public void setAppStatus(String appStatus) {
		this.appStatus = appStatus;
	}

	public String getEventType() {
		return eventType;
	}

	public void setEventType(String eventType) {
		this.eventType = eventType;
	}
	
	@Override
	public String toString() {
		return "PublishQueueMsg [applicationKey=" + applicationKey + ", trancheDetKey=" + trancheDetKey
				+ ", isDisbursementComplete=" + isDisbursementComplete + ", trancheFeeDetailsList="
				+ trancheFeeDetailsList + ", isIMD=" + isIMD + ", appStatus=" + appStatus + ", eventType=" + eventType
				+ "]";
	}

}
