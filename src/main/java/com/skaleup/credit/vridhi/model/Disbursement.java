package com.skaleup.credit.vridhi.model;


import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "disbursement", schema = "dmvridhi")
public class Disbursement {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long disbursementkey;

	private Long applicationkey;

	private String prospectcode;

	private BigDecimal grossdisbursementamount;

	private BigDecimal netdisbursementamount;

	private BigDecimal totalfees;

	private BigDecimal totalfeesadjusted;

	private BigDecimal grossdisbursedamount;

	private String emitype;

	private String emion;

	private String installmentduedate;
	
	private Date loanagreementdate;

	private Integer isactive;

	private String createdby;

	private Timestamp createddt;

	private String lstupdateby;

	private Timestamp lstupdatedt;

	public Long getDisbursementkey() {
		return disbursementkey;
	}

	public void setDisbursementkey(Long disbursementkey) {
		this.disbursementkey = disbursementkey;
	}

	public Long getApplicationkey() {
		return applicationkey;
	}

	public void setApplicationkey(Long applicationkey) {
		this.applicationkey = applicationkey;
	}

	public String getProspectcode() {
		return prospectcode;
	}

	public void setProspectcode(String prospectcode) {
		this.prospectcode = prospectcode;
	}

	public BigDecimal getGrossdisbursementamount() {
		return grossdisbursementamount;
	}

	public void setGrossdisbursementamount(BigDecimal grossdisbursementamount) {
		this.grossdisbursementamount = grossdisbursementamount;
	}

	public BigDecimal getNetdisbursementamount() {
		return netdisbursementamount;
	}

	public void setNetdisbursementamount(BigDecimal netdisbursementamount) {
		this.netdisbursementamount = netdisbursementamount;
	}

	public BigDecimal getTotalfees() {
		return totalfees;
	}

	public void setTotalfees(BigDecimal totalfees) {
		this.totalfees = totalfees;
	}

	public BigDecimal getTotalfeesadjusted() {
		return totalfeesadjusted;
	}

	public void setTotalfeesadjusted(BigDecimal totalfeesadjusted) {
		this.totalfeesadjusted = totalfeesadjusted;
	}

	public BigDecimal getGrossdisbursedamount() {
		return grossdisbursedamount;
	}

	public void setGrossdisbursedamount(BigDecimal grossdisbursedamount) {
		this.grossdisbursedamount = grossdisbursedamount;
	}

	public String getEmitype() {
		return emitype;
	}

	public void setEmitype(String emitype) {
		this.emitype = emitype;
	}

	public String getEmion() {
		return emion;
	}

	public void setEmion(String emion) {
		this.emion = emion;
	}

	public String getInstallmentduedate() {
		return installmentduedate;
	}

	public void setInstallmentduedate(String installmentduedate) {
		this.installmentduedate = installmentduedate;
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

	public Date getLoanagreementdate() {
		return loanagreementdate;
	}
	
	public void setLoanagreementdate(Date loanagreementdate) {
		this.loanagreementdate = loanagreementdate;
	}
	
	@Override
	public String toString() {
		return "Disbursement [disbursementkey=" + disbursementkey + ", applicationkey=" + applicationkey
				+ ", prospectcode=" + prospectcode + ", grossdisbursementamount=" + grossdisbursementamount
				+ ", netdisbursementamount=" + netdisbursementamount + ", totalfees=" + totalfees
				+ ", totalfeesadjusted=" + totalfeesadjusted + ", grossdisbursedamount=" + grossdisbursedamount
				+ ", emitype=" + emitype + ", emion=" + emion + ", installmentduedate=" + installmentduedate
				+ ", loanagreementdate=" + loanagreementdate
				+ ", isactive=" + isactive + ", createdby=" + createdby + ", createddt=" + createddt + ", lstupdateby="
				+ lstupdateby + ", lstupdatedt=" + lstupdatedt + "]";
	}
	
	

}
