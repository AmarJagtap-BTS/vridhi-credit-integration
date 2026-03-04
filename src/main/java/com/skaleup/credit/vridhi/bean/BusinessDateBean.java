package com.skaleup.credit.vridhi.bean;

public class BusinessDateBean {

	private Boolean lmsBlockedFlag;
	private String currentBusinessDate;
	private String newBusinessDate;

	public Boolean getLmsBlockedFlag() {
		return lmsBlockedFlag;
	}

	public void setLmsBlockedFlag(Boolean lmsBlockedFlag) {
		this.lmsBlockedFlag = lmsBlockedFlag;
	}

	public String getCurrentBusinessDate() {
		return currentBusinessDate;
	}

	public void setCurrentBusinessDate(String currentBusinessDate) {
		this.currentBusinessDate = currentBusinessDate;
	}

	public String getNewBusinessDate() {
		return newBusinessDate;
	}

	public void setNewBusinessDate(String newBusinessDate) {
		this.newBusinessDate = newBusinessDate;
	}

	@Override
	public String toString() {
		return "BusinessDateBean [lmsBlockedFlag=" + lmsBlockedFlag + ", currentBusinessDate=" + currentBusinessDate
				+ ", newBusinessDate=" + newBusinessDate + "]";
	}

}
