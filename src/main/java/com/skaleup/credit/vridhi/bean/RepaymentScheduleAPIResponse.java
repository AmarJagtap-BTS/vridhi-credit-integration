package com.skaleup.credit.vridhi.bean;

import java.util.List;

public class RepaymentScheduleAPIResponse {

	private String STATUS;
	private String MESSAGE;
	private List<RepaymentSummaryBean> REPAYMENT_SUMMARY;
	private List<RepaymentScheduleBean> REPAYMENT_SCHEDULE;

	public String getSTATUS() {
		return STATUS;
	}

	public void setSTATUS(String sTATUS) {
		STATUS = sTATUS;
	}

	public String getMESSAGE() {
		return MESSAGE;
	}

	public void setMESSAGE(String mESSAGE) {
		MESSAGE = mESSAGE;
	}

	public List<RepaymentSummaryBean> getREPAYMENT_SUMMARY() {
		return REPAYMENT_SUMMARY;
	}

	public void setREPAYMENT_SUMMARY(List<RepaymentSummaryBean> rEPAYMENT_SUMMARY) {
		REPAYMENT_SUMMARY = rEPAYMENT_SUMMARY;
	}

	public List<RepaymentScheduleBean> getREPAYMENT_SCHEDULE() {
		return REPAYMENT_SCHEDULE;
	}

	public void setREPAYMENT_SCHEDULE(List<RepaymentScheduleBean> rEPAYMENT_SCHEDULE) {
		REPAYMENT_SCHEDULE = rEPAYMENT_SCHEDULE;
	}

}
