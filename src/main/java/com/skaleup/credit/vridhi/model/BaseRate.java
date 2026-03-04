package com.skaleup.credit.vridhi.model;

import java.sql.Timestamp;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "base_rate", schema = "dmvridhi")
public class BaseRate {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long baseratekey;

	private String baseratecd;

	private String baseratevalue;

	private Integer isactive;

	private String createdby;

	private Timestamp createddt;

	private String lstupdateby;

	private Timestamp lstupdatedt;


	public Long getBaseratekey() {
		return baseratekey;
	}

	public void setBaseratekey(Long baseratekey) {
		this.baseratekey = baseratekey;
	}

	public String getBaseratecd() {
		return baseratecd;
	}

	public void setBaseratecd(String baseratecd) {
		this.baseratecd = baseratecd;
	}

	public String getBaseratevalue() {
		return baseratevalue;
	}

	public void setBaseratevalue(String baseratevalue) {
		this.baseratevalue = baseratevalue;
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
