package com.skaleup.credit.vridhi.bean;

import java.sql.Timestamp;

public class BusinessDate {

	private Long lmsBusinessDtKey;

	private Boolean lmsBlockedFlag;

	private Timestamp eodStartDateTime;

	private Timestamp eodEndDateTime;

	private String businessDate;

	private String oldBusinessDate;

	public Long getLmsBusinessDtKey() {
		return lmsBusinessDtKey;
	}

	public void setLmsBusinessDtKey(Long lmsBusinessDtKey) {
		this.lmsBusinessDtKey = lmsBusinessDtKey;
	}

	public Boolean getLmsBlockedFlag() {
		return lmsBlockedFlag;
	}

	public void setLmsBlockedFlag(Boolean lmsBlockedFlag) {
		this.lmsBlockedFlag = lmsBlockedFlag;
	}

	public Timestamp getEodStartDateTime() {
		return eodStartDateTime;
	}

	public void setEodStartDateTime(Timestamp eodStartDateTime) {
		this.eodStartDateTime = eodStartDateTime;
	}

	public Timestamp getEodEndDateTime() {
		return eodEndDateTime;
	}

	public void setEodEndDateTime(Timestamp eodEndDateTime) {
		this.eodEndDateTime = eodEndDateTime;
	}

	public String getBusinessDate() {
		return businessDate;
	}

	public void setBusinessDate(String businessDate) {
		this.businessDate = businessDate;
	}

	public String getOldBusinessDate() {
		return oldBusinessDate;
	}

	public void setOldBusinessDate(String oldBusinessDate) {
		this.oldBusinessDate = oldBusinessDate;
	}

}
