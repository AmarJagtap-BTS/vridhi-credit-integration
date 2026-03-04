package com.skaleup.credit.vridhi.model;

import java.sql.Timestamp;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "qm_insurancetype", schema = "dmvridhi")
public class QmInsuranceType {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long qminsurancetypekey;

	private String loscode;

	private String lmskey;

	private String lmscode;

	private String lmsvalue;

	private String createdby;

	private Timestamp createddt;

	private Integer isactive;
	
	private String lstupdateby;

	private Timestamp lstupdatedt;

	public Long getQminsurancetypekey() {
		return qminsurancetypekey;
	}

	public void setQminsurancetypekey(Long qminsurancetypekey) {
		this.qminsurancetypekey = qminsurancetypekey;
	}

	public String getLoscode() {
		return loscode;
	}

	public void setLoscode(String loscode) {
		this.loscode = loscode;
	}

	public String getLmskey() {
		return lmskey;
	}

	public void setLmskey(String lmskey) {
		this.lmskey = lmskey;
	}

	public String getLmscode() {
		return lmscode;
	}

	public void setLmscode(String lmscode) {
		this.lmscode = lmscode;
	}

	public String getLmsvalue() {
		return lmsvalue;
	}

	public void setLmsvalue(String lmsvalue) {
		this.lmsvalue = lmsvalue;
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

	public Integer getIsactive() {
		return isactive;
	}

	public void setIsactive(Integer isactive) {
		this.isactive = isactive;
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

