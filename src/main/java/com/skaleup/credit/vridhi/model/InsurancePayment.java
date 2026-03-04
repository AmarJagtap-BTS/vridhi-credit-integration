package com.skaleup.credit.vridhi.model;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "insurance_payment", schema = "dmvridhi")
public class InsurancePayment {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long insurancepaymentkey;
	private String insurancepayment;
	private String insurancepaymentcode;
	private int isactive;
	private String createdby;
	private Date createddt;
	private String lstupdatedby;
	private Date lstupdateddt;
	
	public long getInsurancepaymentkey() {
		return insurancepaymentkey;
	}
	public void setInsurancepaymentkey(long insurancepaymentkey) {
		this.insurancepaymentkey = insurancepaymentkey;
	}
	public String getInsurancepayment() {
		return insurancepayment;
	}
	public void setInsurancepayment(String insurancepayment) {
		this.insurancepayment = insurancepayment;
	}

	public String getInsurancepaymentcode() {
		return insurancepaymentcode;
	}
	public void setInsurancepaymentcode(String insurancepaymentcode) {
		this.insurancepaymentcode = insurancepaymentcode;
	}
	public int getIsactive() {
		return isactive;
	}
	
	
	public void setIsactive(int isactive) {
		this.isactive = isactive;
	}
	public Date getCreateddt() {
		return createddt;
	}
	public void setCreateddt(Date createddt) {
		this.createddt = createddt;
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
	public Date getLstupdateddt() {
		return lstupdateddt;
	}
	public void setLstupdateddt(Date lstupdateddt) {
		this.lstupdateddt = lstupdateddt;
	}
	@Override
	public String toString() {
		return "InsurancePaymentOption [insurancepaymentkey=" + insurancepaymentkey + ", insurancepayment="
				+ insurancepayment + ", insurancepaymentcode=" + insurancepaymentcode + ", isactive=" + isactive
				+ ", createdby=" + createdby + ", createddt=" + createddt + ", lstupdatedby=" + lstupdatedby
				+ ", lstupdateddt=" + lstupdateddt + "]";
	}
	
	
	
}
