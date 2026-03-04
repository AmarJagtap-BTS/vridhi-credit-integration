package com.skaleup.credit.vridhi.model;

import java.sql.Timestamp;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "disbursement_stage", schema = "dmvridhi")
public class DisbursementStage {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long disbursementstagekey;

	private Long disbursementkey;

	private Long tranchekey;

	private String stage;

	private String status;

	private String statusmessage;

	private String apiname;

	private String referenceid;

	private String prospectid;

	private String lmsapplicantid;

	private String lmsapplicantcode;

	private String resiaddressid;

	private String permaddressid;

	private String offaddressid;

	private String employmentdetailsid;

	private String receiptid;

	private String disbursalid;

	private String repaytotalinstallment;

	private String repayinterestrate;

	private String repaytenor;

	private String repayagreementno;

	private String repayloantype;

	private String repayfrequency;

	private String repaydisbursementamount;

	private String repayagreementdate;

	private String repaybranch;

	private String repayamountfinanced;

	private Integer isactive;

	private String createdby;

	private Timestamp createddt;

	private String lstupdateby;

	private Timestamp lstupdatedt;

	public Long getDisbursementstagekey() {
		return disbursementstagekey;
	}

	public void setDisbursementstagekey(Long disbursementstagekey) {
		this.disbursementstagekey = disbursementstagekey;
	}

	public Long getDisbursementkey() {
		return disbursementkey;
	}

	public void setDisbursementkey(Long disbursementkey) {
		this.disbursementkey = disbursementkey;
	}

	public Long getTranchekey() {
		return tranchekey;
	}

	public void setTranchekey(Long tranchekey) {
		this.tranchekey = tranchekey;
	}

	public String getStage() {
		return stage;
	}

	public void setStage(String stage) {
		this.stage = stage;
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

	public String getApiname() {
		return apiname;
	}

	public void setApiname(String apiname) {
		this.apiname = apiname;
	}

	public String getProspectid() {
		return prospectid;
	}

	public void setProspectid(String prospectid) {
		this.prospectid = prospectid;
	}

	public String getLmsapplicantid() {
		return lmsapplicantid;
	}

	public void setLmsapplicantid(String lmsapplicantid) {
		this.lmsapplicantid = lmsapplicantid;
	}

	public String getLmsapplicantcode() {
		return lmsapplicantcode;
	}

	public void setLmsapplicantcode(String lmsapplicantcode) {
		this.lmsapplicantcode = lmsapplicantcode;
	}

	public String getResiaddressid() {
		return resiaddressid;
	}

	public void setResiaddressid(String resiaddressid) {
		this.resiaddressid = resiaddressid;
	}

	public String getPermaddressid() {
		return permaddressid;
	}

	public void setPermaddressid(String permaddressid) {
		this.permaddressid = permaddressid;
	}

	public String getOffaddressid() {
		return offaddressid;
	}

	public void setOffaddressid(String offaddressid) {
		this.offaddressid = offaddressid;
	}

	public String getEmploymentdetailsid() {
		return employmentdetailsid;
	}

	public void setEmploymentdetailsid(String employmentdetailsid) {
		this.employmentdetailsid = employmentdetailsid;
	}

	public String getReceiptid() {
		return receiptid;
	}

	public void setReceiptid(String receiptid) {
		this.receiptid = receiptid;
	}

	public String getDisbursalid() {
		return disbursalid;
	}

	public void setDisbursalid(String disbursalid) {
		this.disbursalid = disbursalid;
	}

	public String getRepaytotalinstallment() {
		return repaytotalinstallment;
	}

	public void setRepaytotalinstallment(String repaytotalinstallment) {
		this.repaytotalinstallment = repaytotalinstallment;
	}

	public String getRepayinterestrate() {
		return repayinterestrate;
	}

	public void setRepayinterestrate(String repayinterestrate) {
		this.repayinterestrate = repayinterestrate;
	}

	public String getRepaytenor() {
		return repaytenor;
	}

	public void setRepaytenor(String repaytenor) {
		this.repaytenor = repaytenor;
	}

	public String getRepayagreementno() {
		return repayagreementno;
	}

	public void setRepayagreementno(String repayagreementno) {
		this.repayagreementno = repayagreementno;
	}

	public String getRepayloantype() {
		return repayloantype;
	}

	public void setRepayloantype(String repayloantype) {
		this.repayloantype = repayloantype;
	}

	public String getRepayfrequency() {
		return repayfrequency;
	}

	public void setRepayfrequency(String repayfrequency) {
		this.repayfrequency = repayfrequency;
	}

	public String getRepaydisbursementamount() {
		return repaydisbursementamount;
	}

	public void setRepaydisbursementamount(String repaydisbursementamount) {
		this.repaydisbursementamount = repaydisbursementamount;
	}

	public String getRepayagreementdate() {
		return repayagreementdate;
	}

	public void setRepayagreementdate(String repayagreementdate) {
		this.repayagreementdate = repayagreementdate;
	}

	public String getRepaybranch() {
		return repaybranch;
	}

	public void setRepaybranch(String repaybranch) {
		this.repaybranch = repaybranch;
	}

	public String getRepayamountfinanced() {
		return repayamountfinanced;
	}

	public void setRepayamountfinanced(String repayamountfinanced) {
		this.repayamountfinanced = repayamountfinanced;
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

	public String getReferenceid() {
		return referenceid;
	}

	public void setReferenceid(String referenceid) {
		this.referenceid = referenceid;
	}

}
