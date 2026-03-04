package com.skaleup.credit.vridhi.bean;

import java.math.BigDecimal;

public class RepaymentSummaryResponse {

	private String openingPrincipal;
	private String closingPrincipal;
	private String dueDate;
	private String prospectCode;
	private String dueType;
	private String principal;
	private Long installmentNumber;
	private String installmentAmount;
	private BigDecimal ratePercent;
	private String interest;

	public String getOpeningPrincipal() {
		return openingPrincipal;
	}

	public void setOpeningPrincipal(String openingPrincipal) {
		this.openingPrincipal = openingPrincipal;
	}

	public String getClosingPrincipal() {
		return closingPrincipal;
	}

	public void setClosingPrincipal(String closingPrincipal) {
		this.closingPrincipal = closingPrincipal;
	}

	public String getDueDate() {
		return dueDate;
	}

	public void setDueDate(String dueDate) {
		this.dueDate = dueDate;
	}

	public String getProspectCode() {
		return prospectCode;
	}

	public void setProspectCode(String prospectCode) {
		this.prospectCode = prospectCode;
	}

	public String getDueType() {
		return dueType;
	}

	public void setDueType(String dueType) {
		this.dueType = dueType;
	}

	public String getPrincipal() {
		return principal;
	}

	public void setPrincipal(String principal) {
		this.principal = principal;
	}

	public Long getInstallmentNumber() {
		return installmentNumber;
	}

	public void setInstallmentNumber(Long installmentNumber) {
		this.installmentNumber = installmentNumber;
	}

	public String getInstallmentAmount() {
		return installmentAmount;
	}

	public void setInstallmentAmount(String installmentAmount) {
		this.installmentAmount = installmentAmount;
	}

	public BigDecimal getRatePercent() {
		return ratePercent;
	}

	public void setRatePercent(BigDecimal ratePercent) {
		this.ratePercent = ratePercent;
	}

	public String getInterest() {
		return interest;
	}

	public void setInterest(String interest) {
		this.interest = interest;
	}

	@Override
	public String toString() {
		return "RepaymentSummaryResponse [openingPrincipal=" + openingPrincipal + ", closingPrincipal="
				+ closingPrincipal + ", dueDate=" + dueDate + ", prospectCode=" + prospectCode + ", dueType=" + dueType
				+ ", principal=" + principal + ", installmentNumber=" + installmentNumber + ", installmentAmount="
				+ installmentAmount + ", ratePercent=" + ratePercent + ", interest=" + interest + "]";
	}

}
