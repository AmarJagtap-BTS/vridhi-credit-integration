package com.skaleup.credit.vridhi.model;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "insurance_company", schema = "dmvridhi")
public class InsuranceCompany {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long inscomkey;

	private String insurancecompanydetails;
	private String insurancetype;
	private String accountnumber;
	private String beneficiaryname;
	private String ifsccode;
	private String insurancecompanycd;

	private int isactive;
	private String createdby;
	private Date createddt;
	private String lstupdateby;
	private Date lstupdatedt;

	public String getInsurancecompanycd() {
		return insurancecompanycd;
	}

	public void setInsurancecompanycd(String insurancecompanycd) {
		this.insurancecompanycd = insurancecompanycd;
	}

	public String getCreatedby() {
		return createdby;
	}

	public void setCreatedby(String createdby) {
		this.createdby = createdby;
	}

	public Date getCreateddt() {
		return createddt;
	}

	public void setCreateddt(Date createddt) {
		this.createddt = createddt;
	}

	public String getLstupdateby() {
		return lstupdateby;
	}

	public void setLstupdateby(String lstupdateby) {
		this.lstupdateby = lstupdateby;
	}

	public Date getLstupdatedt() {
		return lstupdatedt;
	}

	public void setLstupdatedt(Date lstupdatedt) {
		this.lstupdatedt = lstupdatedt;
	}

	public Long getInscomkey() {
		return inscomkey;
	}

	public void setInscomkey(Long inscomkey) {
		this.inscomkey = inscomkey;
	}

	public String getInsurancecompanydetails() {
		return insurancecompanydetails;
	}

	public void setInsurancecompanydetails(String insurancecompanydetails) {
		this.insurancecompanydetails = insurancecompanydetails;
	}

	public String getInsurancetype() {
		return insurancetype;
	}

	public void setInsurancetype(String insurancetype) {
		this.insurancetype = insurancetype;
	}

	public int getIsactive() {
		return isactive;
	}

	public void setIsactive(int isactive) {
		this.isactive = isactive;
	}

	public String getAccountnumber() {
		return accountnumber;
	}

	public void setAccountnumber(String accountnumber) {
		this.accountnumber = accountnumber;
	}

	public String getBeneficiaryname() {
		return beneficiaryname;
	}

	public void setBeneficiaryname(String beneficiaryname) {
		this.beneficiaryname = beneficiaryname;
	}

	public String getIfsccode() {
		return ifsccode;
	}

	public void setIfsccode(String ifsccode) {
		this.ifsccode = ifsccode;
	}

}
