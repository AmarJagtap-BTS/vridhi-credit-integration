package com.skaleup.credit.vridhi.bean;

import java.util.List;

public class RepaymentScheduleResponseBean {

	private String status;
	private String message;
	private List<RepaymentSummaryResponse> repaymentSummary;
	private List<RepaymentScheduleResponse> repaymentSchedule;

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public List<RepaymentSummaryResponse> getRepaymentSummary() {
		return repaymentSummary;
	}

	public void setRepaymentSummary(List<RepaymentSummaryResponse> repaymentSummary) {
		this.repaymentSummary = repaymentSummary;
	}

	public List<RepaymentScheduleResponse> getRepaymentSchedule() {
		return repaymentSchedule;
	}

	public void setRepaymentSchedule(List<RepaymentScheduleResponse> repaymentSchedule) {
		this.repaymentSchedule = repaymentSchedule;
	}

	@Override
	public String toString() {
		return "RepaymentScheduleResponseBean [status=" + status + ", message=" + message + ", repaymentSummary="
				+ repaymentSummary + ", repaymentSchedule=" + repaymentSchedule + "]";
	}

}
