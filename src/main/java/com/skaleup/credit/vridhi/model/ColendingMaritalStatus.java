package com.skaleup.credit.vridhi.model;

import java.sql.Timestamp;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "colending_marital_status", schema = "dmvridhi")
public class ColendingMaritalStatus {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long colendingmaritalstatuskey;

	private String loscode;

	private String partnercode;

	private String partnerid;

	private Integer isactive;

	private String createdby;

	private Timestamp createddt;

	private String lstupdateby;

	private Timestamp lstupdatedt;


	public Long getColendingmaritalstatuskey() {
		return colendingmaritalstatuskey;
	}

	public void setColendingmaritalstatuskey(Long colendingmaritalstatuskey) {
		this.colendingmaritalstatuskey = colendingmaritalstatuskey;
	}

	public String getLoscode() {
		return loscode;
	}

	public void setLoscode(String loscode) {
		this.loscode = loscode;
	}

	public String getPartnercode() {
		return partnercode;
	}

	public void setPartnercode(String partnercode) {
		this.partnercode = partnercode;
	}

	public String getPartnerid() {
		return partnerid;
	}

	public void setPartnerid(String partnerid) {
		this.partnerid = partnerid;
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
