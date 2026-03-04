package com.skaleup.credit.vridhi.model;

import java.sql.Timestamp;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "repayment_mode", schema = "dmvridhi")
public class RepaymentMode {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long repyamentmodekey;

	private String repyamentmodecd;

	private String repyamentmodevalue;

	private Integer isactive;

	private String createdby;

	private Timestamp createddt;

	private String lstupdateby;

	private Timestamp lstupdatedt;
	
	public Long getRepyamentmodekey() {
		return repyamentmodekey;
	}

	public void setRepyamentmodekey(Long repyamentmodekey) {
		this.repyamentmodekey = repyamentmodekey;
	}

	public String getRepyamentmodecd() {
		return repyamentmodecd;
	}

	public void setRepyamentmodecd(String repyamentmodecd) {
		this.repyamentmodecd = repyamentmodecd;
	}

	public String getRepyamentmodevalue() {
		return repyamentmodevalue;
	}

	public void setRepyamentmodevalue(String repyamentmodevalue) {
		this.repyamentmodevalue = repyamentmodevalue;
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
