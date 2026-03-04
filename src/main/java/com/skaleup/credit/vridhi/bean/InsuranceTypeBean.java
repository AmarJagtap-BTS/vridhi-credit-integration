package com.skaleup.credit.vridhi.bean;

import java.util.Date;

public class InsuranceTypeBean {
	private long insurancetypekey;
	private String insurancetype;
	private String insurancetypecode;
	private int isactive;
	private String createdby;
	private Date createddt;
	private String lstupdatedby;
	private Date lstupdateddt;
	public long getInsurancetypekey() {
		return insurancetypekey;
	}
	public void setInsurancetypekey(long insurancetypekey) {
		this.insurancetypekey = insurancetypekey;
	}
	public String getInsurancetype() {
		return insurancetype;
	}
	public void setInsurancetype(String insurancetype) {
		this.insurancetype = insurancetype;
	}
	
	public String getInsurancetypecode() {
		return insurancetypecode;
	}
	public void setInsurancetypecode(String insurancetypecode) {
		this.insurancetypecode = insurancetypecode;
	}
	public int getIsactive() {
		return isactive;
	}
	
	
	public void setIsactive(int isactive) {
		this.isactive = isactive;
	}
	public String getCreatedby() {
		return createdby;
	}
	public void setCreatedby(String createdby) {
		this.createdby = createdby;
	}
	public String getLstupdatedby() {
		return lstupdatedby;
	}
	public void setLstupdatedby(String lstupdatedby) {
		this.lstupdatedby = lstupdatedby;
	}
	public Date getCreateddt() {
		return createddt;
	}
	public void setCreateddt(Date createddt) {
		this.createddt = createddt;
	}
	
	public Date getLstupdateddt() {
		return lstupdateddt;
	}
	public void setLstupdateddt(Date lstupdateddt) {
		this.lstupdateddt = lstupdateddt;
	}
	@Override
	public String toString() {
		return "InsuranceTypeBean [insurancetypekey=" + insurancetypekey + ", insurancetype=" + insurancetype
				+ ", insurancetypecode=" + insurancetypecode + ", isactive=" + isactive + ", createdby=" + createdby
				+ ", createddt=" + createddt + ", lstupdatedby=" + lstupdatedby + ", lstupdateddt=" + lstupdateddt
				+ "]";
	}

	
	
	
}
