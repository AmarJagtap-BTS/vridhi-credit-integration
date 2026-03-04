package com.skaleup.credit.vridhi.model;

import java.sql.Timestamp;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "scheme_type", schema = "dmvridhi")
public class SchemeType {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long schemetypekey;
	
	private String schemetypecd;
	
	private String schemetypevalue;

	private Integer isactive;

	private String createdby;

	private Timestamp createddt;

	private String lstupdateby;

	private Timestamp lstupdatedt;
	
	private String prodcode;

	public Long getSchemetypekey() {
		return schemetypekey;
	}

	public void setSchemetypekey(Long schemetypekey) {
		this.schemetypekey = schemetypekey;
	}

	public String getSchemetypecd() {
		return schemetypecd;
	}

	public void setSchemetypecd(String schemetypecd) {
		this.schemetypecd = schemetypecd;
	}

	public String getSchemetypevalue() {
		return schemetypevalue;
	}

	public void setSchemetypevalue(String schemetypevalue) {
		this.schemetypevalue = schemetypevalue;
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

	public String getProdcode() {
		return prodcode;
	}

	public void setProdcode(String prodcode) {
		this.prodcode = prodcode;
	}

}
