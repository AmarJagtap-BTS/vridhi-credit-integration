package com.skaleup.credit.vridhi.bean;

public class QueueMgmtCompltTaskReqBean {

	private String actionBy;
	private String taskCode;
	private String applicationkey;
	private String referenceId;
	
	public String getActionBy() {
		return actionBy;
	}
	public void setActionBy(String actionBy) {
		this.actionBy = actionBy;
	}
	public String getTaskCode() {
		return taskCode;
	}
	public void setTaskCode(String taskCode) {
		this.taskCode = taskCode;
	}
	public String getApplicationkey() {
		return applicationkey;
	}
	public void setApplicationkey(String applicationkey) {
		this.applicationkey = applicationkey;
	}
	public String getReferenceId() {
		return referenceId;
	}
	public void setReferenceId(String referenceId) {
		this.referenceId = referenceId;
	}
	@Override
	public String toString() {
		return "QueueMgmtCompltTaskReqBean [actionBy=" + actionBy + ", taskCode=" + taskCode + ", applicationkey="
				+ applicationkey + ", referenceId=" + referenceId + "]";
	}
	
	

}
