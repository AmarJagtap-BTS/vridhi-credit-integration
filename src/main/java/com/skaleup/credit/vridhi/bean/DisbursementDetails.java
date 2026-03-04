package com.skaleup.credit.vridhi.bean;

import java.math.BigDecimal;
import java.sql.Date;

public class DisbursementDetails {
	private Long disbursementKey;
	private Long applicationkey;
	private String prospectCode;
	private String referenceId;
	private BigDecimal grossDisbursementAmount;
	private BigDecimal netDisbursementAmount;
	private BigDecimal totalFees;
	private BigDecimal grossDisbursedAmount;
	private String emiType;
	private String emiOn;
	private String installmentDueDate;
	private Date loanAgreementDate;
	
	public Long getDisbursementKey() {
		return disbursementKey;
	}
	public void setDisbursementKey(Long disbursementKey) {
		this.disbursementKey = disbursementKey;
	}
	public Long getApplicationkey() {
		return applicationkey;
	}
	public void setApplicationkey(Long applicationkey) {
		this.applicationkey = applicationkey;
	}
	public String getProspectCode() {
		return prospectCode;
	}
	public void setProspectCode(String prospectCode) {
		this.prospectCode = prospectCode;
	}
	public String getReferenceId() {
		return referenceId;
	}
	public void setReferenceId(String referenceId) {
		this.referenceId = referenceId;
	}
	public BigDecimal getGrossDisbursementAmount() {
		return grossDisbursementAmount;
	}
	public void setGrossDisbursementAmount(BigDecimal grossDisbursementAmount) {
		this.grossDisbursementAmount = grossDisbursementAmount;
	}
	public BigDecimal getNetDisbursementAmount() {
		return netDisbursementAmount;
	}
	public void setNetDisbursementAmount(BigDecimal netDisbursementAmount) {
		this.netDisbursementAmount = netDisbursementAmount;
	}
	public BigDecimal getTotalFees() {
		return totalFees;
	}
	public void setTotalFees(BigDecimal totalFees) {
		this.totalFees = totalFees;
	}
	public BigDecimal getGrossDisbursedAmount() {
		return grossDisbursedAmount;
	}
	public void setGrossDisbursedAmount(BigDecimal grossDisbursedAmount) {
		this.grossDisbursedAmount = grossDisbursedAmount;
	}
	public String getEmiType() {
		return emiType;
	}
	public void setEmiType(String emiType) {
		this.emiType = emiType;
	}
	public String getEmiOn() {
		return emiOn;
	}
	public void setEmiOn(String emiOn) {
		this.emiOn = emiOn;
	}
	public String getInstallmentDueDate() {
		return installmentDueDate;
	}
	public void setInstallmentDueDate(String installmentDueDate) {
		this.installmentDueDate = installmentDueDate;
	}
	public Date getLoanAgreementDate() {
		return loanAgreementDate;
	}
	public void setLoanAgreementDate(Date loanAgreementDate) {
		this.loanAgreementDate = loanAgreementDate;
	}
	@Override
	public String toString() {
		return "DisbursementDetails [disbursementKey=" + disbursementKey + ", applicationkey=" + applicationkey
				+ ", prospectCode=" + prospectCode + ", referenceId=" + referenceId + ", grossDisbursementAmount="
				+ grossDisbursementAmount + ", netDisbursementAmount=" + netDisbursementAmount + ", totalFees="
				+ totalFees + ", grossDisbursedAmount=" + grossDisbursedAmount + ", emiType=" + emiType + ", emiOn="
				+ emiOn + ", installmentDueDate=" + installmentDueDate + ", loanAgreementDate=" + loanAgreementDate + "]";
	}
}
