package com.skaleup.credit.vridhi.bean;

public class RpsCalculatorDetail {

	private String dueDate;

	private String installmentNo;

	private String closingPrincipal;

	private String principal;

	private String openingPrincipal;

	private String emiAmount;

	private String interest;

	public String getDueDate() {
		return dueDate;
	}

	public void setDueDate(String dueDate) {
		this.dueDate = dueDate;
	}

	public String getInstallmentNo() {
		return installmentNo;
	}

	public void setInstallmentNo(String installmentNo) {
		this.installmentNo = installmentNo;
	}

	public String getClosingPrincipal() {
		return closingPrincipal;
	}

	public void setClosingPrincipal(String closingPrincipal) {
		this.closingPrincipal = closingPrincipal;
	}

	public String getPrincipal() {
		return principal;
	}

	public void setPrincipal(String principal) {
		this.principal = principal;
	}

	public String getOpeningPrincipal() {
		return openingPrincipal;
	}

	public void setOpeningPrincipal(String openingPrincipal) {
		this.openingPrincipal = openingPrincipal;
	}

	public String getEmiAmount() {
		return emiAmount;
	}

	public void setEmiAmount(String emiAmount) {
		this.emiAmount = emiAmount;
	}

	public String getInterest() {
		return interest;
	}

	public void setInterest(String interest) {
		this.interest = interest;
	}

	@Override
	public String toString() {
		return "RpsCalculatorDetail [dueDate=" + dueDate + ", installmentNo=" + installmentNo + ", closingPrincipal="
				+ closingPrincipal + ", principal=" + principal + ", openingPrincipal=" + openingPrincipal
				+ ", emiAmount=" + emiAmount + ", interest=" + interest + "]";
	}

}
