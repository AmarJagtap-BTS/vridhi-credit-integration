package com.skaleup.credit.vridhi.bean;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

public class LoanInformation {

	@NotNull(message="RequestedLoanAmount cannot be null")
	@NotEmpty(message="RequestedLoanAmount cannot be Empty")
	private String requestedLoanAmount;
	private String sanctionLoanAmount;
	private String tenure;
	private String roi;
	private String dueDay;
	private String spread;
	private Reference baseRateType;
	private Reference repaymentMode;

	public String getRequestedLoanAmount() {
		return requestedLoanAmount;
	}

	public void setRequestedLoanAmount(String requestedLoanAmount) {
		this.requestedLoanAmount = requestedLoanAmount;
	}

	public String getSanctionLoanAmount() {
		return sanctionLoanAmount;
	}

	public void setSanctionLoanAmount(String sanctionLoanAmount) {
		this.sanctionLoanAmount = sanctionLoanAmount;
	}

	public String getDueDay() {
		return dueDay;
	}

	public void setDueDay(String dueDay) {
		this.dueDay = dueDay;
	}

	public String getSpread() {
		return spread;
	}

	public void setSpread(String spread) {
		this.spread = spread;
	}

	public Reference getBaseRateType() {
		return baseRateType;
	}

	public void setBaseRateType(Reference baseRateType) {
		this.baseRateType = baseRateType;
	}

	public Reference getRepaymentMode() {
		return repaymentMode;
	}

	public void setRepaymentMode(Reference repaymentMode) {
		this.repaymentMode = repaymentMode;
	}

	public String getTenure() {
		return tenure;
	}

	public void setTenure(String tenure) {
		this.tenure = tenure;
	}

	public String getRoi() {
		return roi;
	}

	public void setRoi(String roi) {
		this.roi = roi;
	}

	@Override
	public String toString() {
		return "LoanInformation [requestedLoanAmount=" + requestedLoanAmount + ", sanctionLoanAmount="
				+ sanctionLoanAmount + ", tenure=" + tenure + ", roi=" + roi + ", dueDay=" + dueDay + ", spread="
				+ spread + ", baseRateType=" + baseRateType + ", repaymentMode=" + repaymentMode + "]";
	}

}
