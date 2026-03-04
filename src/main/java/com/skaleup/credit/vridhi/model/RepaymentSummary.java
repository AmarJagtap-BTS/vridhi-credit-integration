package com.skaleup.credit.vridhi.model;

import java.sql.Timestamp;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "repayment_summary", schema = "dmvridhi")
public class RepaymentSummary {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long repaymentsummarykey;

	private Long disbursementkey;

	private String status;

	private String statusmessage;

	private String openingprincipal;

	private String closingprincipal;

	private String duedate;

	private String duetype;

	private String principal;

	private String instlamt;

	private String instlnum;

	private String rateper;

	private String interest;

	private Integer isactive;

	private String createdby;

	private Timestamp createddt;

	private String lstupdateby;

	private Timestamp lstupdatedt;

	public Long getRepaymentsummarykey() {
		return repaymentsummarykey;
	}

	public void setRepaymentsummarykey(Long repaymentsummarykey) {
		this.repaymentsummarykey = repaymentsummarykey;
	}

	public Long getDisbursementkey() {
		return disbursementkey;
	}

	public void setDisbursementkey(Long disbursementkey) {
		this.disbursementkey = disbursementkey;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getStatusmessage() {
		return statusmessage;
	}

	public void setStatusmessage(String statusmessage) {
		this.statusmessage = statusmessage;
	}

	public String getOpeningprincipal() {
		return openingprincipal;
	}

	public void setOpeningprincipal(String openingprincipal) {
		this.openingprincipal = openingprincipal;
	}

	public String getClosingprincipal() {
		return closingprincipal;
	}

	public void setClosingprincipal(String closingprincipal) {
		this.closingprincipal = closingprincipal;
	}

	public String getDuedate() {
		return duedate;
	}

	public void setDuedate(String duedate) {
		this.duedate = duedate;
	}

	public String getDuetype() {
		return duetype;
	}

	public void setDuetype(String duetype) {
		this.duetype = duetype;
	}

	public String getPrincipal() {
		return principal;
	}

	public void setPrincipal(String principal) {
		this.principal = principal;
	}

	public String getInstlamt() {
		return instlamt;
	}

	public void setInstlamt(String instlamt) {
		this.instlamt = instlamt;
	}

	public String getInstlnum() {
		return instlnum;
	}

	public void setInstlnum(String instlnum) {
		this.instlnum = instlnum;
	}

	public String getRateper() {
		return rateper;
	}

	public void setRateper(String rateper) {
		this.rateper = rateper;
	}

	public String getInterest() {
		return interest;
	}

	public void setInterest(String interest) {
		this.interest = interest;
	}

	public Integer getIsactive() {
		return isactive;
	}

	public void setIsactive(Integer isactive) {
		this.isactive = isactive;
	}

	public String getCreatedby() {
		return createdby;
	}

	public void setCreatedby(String createdby) {
		this.createdby = createdby;
	}

	public Timestamp getCreateddt() {
		return createddt;
	}

	public void setCreateddt(Timestamp createddt) {
		this.createddt = createddt;
	}

	public String getLstupdateby() {
		return lstupdateby;
	}

	public void setLstupdateby(String lstupdateby) {
		this.lstupdateby = lstupdateby;
	}

	public Timestamp getLstupdatedt() {
		return lstupdatedt;
	}

	public void setLstupdatedt(Timestamp lstupdatedt) {
		this.lstupdatedt = lstupdatedt;
	}

}
