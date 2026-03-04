package com.skaleup.credit.vridhi.model;

import java.sql.Timestamp;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "lms_business_date_logs", schema = "dmvridhi")
public class LmsBusinessDateLogs {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long lmsbusinessdtlogkey;

	private Long lmsbusinessdtkey;

	private Boolean lmsblockedflag;

	private Timestamp eodstartdatetime;

	private Timestamp eodenddatetime;

	private String businessdate;

	private String oldbusinessdate;

	private Integer isactive;

	private String createdby;

	private Timestamp createddt;

	private String lstupdateby;

	private Timestamp lstupdatedt;

	public Long getLmsbusinessdtlogkey() {
		return lmsbusinessdtlogkey;
	}

	public void setLmsbusinessdtlogkey(Long lmsbusinessdtlogkey) {
		this.lmsbusinessdtlogkey = lmsbusinessdtlogkey;
	}

	public Long getLmsbusinessdtkey() {
		return lmsbusinessdtkey;
	}

	public void setLmsbusinessdtkey(Long lmsbusinessdtkey) {
		this.lmsbusinessdtkey = lmsbusinessdtkey;
	}

	public void setCreatedby(String createdby) {
		this.createdby = createdby;
	}

	public Boolean getLmsblockedflag() {
		return lmsblockedflag;
	}

	public void setLmsblockedflag(Boolean lmsblockedflag) {
		this.lmsblockedflag = lmsblockedflag;
	}

	public Timestamp getEodstartdatetime() {
		return eodstartdatetime;
	}

	public void setEodstartdatetime(Timestamp eodstartdatetime) {
		this.eodstartdatetime = eodstartdatetime;
	}

	public Timestamp getEodenddatetime() {
		return eodenddatetime;
	}

	public void setEodenddatetime(Timestamp eodenddatetime) {
		this.eodenddatetime = eodenddatetime;
	}

	public String getBusinessdate() {
		return businessdate;
	}

	public void setBusinessdate(String businessdate) {
		this.businessdate = businessdate;
	}

	public String getOldbusinessdate() {
		return oldbusinessdate;
	}

	public void setOldbusinessdate(String oldbusinessdate) {
		this.oldbusinessdate = oldbusinessdate;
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
