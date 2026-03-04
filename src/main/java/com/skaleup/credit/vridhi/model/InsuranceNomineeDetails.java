package com.skaleup.credit.vridhi.model;

import java.sql.Date;
import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "insurance_nominee_details", schema = "dmvridhi")
public class InsuranceNomineeDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long nomineedetkey;

	private Long insurancedetkey;

	private String nomineename;

	private Date nomineedob;

	private String nomineerelationship;

	private Date guardiandob;

	private String guardianrelationship;

	private String guardianname;
	
	@Column(name = "gender")
	private String nomineegender;

	private Integer isactive;

	private Long createdby;

	private Timestamp createddt;

	private Long lstupdateby;

	private Timestamp lstupdatedt;

	public void setNomineename(String nomineename) {
		this.nomineename = nomineename;
	}

	public void setIsactive(Integer isactive) {
		this.isactive = isactive;
	}

	public void setCreatedby(Long createdby) {
		this.createdby = createdby;
	}

	public void setCreateddt(Timestamp createddt) {
		this.createddt = createddt;
	}

	public void setLstupdateby(Long lstupdateby) {
		this.lstupdateby = lstupdateby;
	}

	public void setLstupdatedt(Timestamp lstupdatedt) {
		this.lstupdatedt = lstupdatedt;
	}

	public Long getNomineedetkey() {
		return nomineedetkey;
	}

	public void setNomineedetkey(Long nomineedetkey) {
		this.nomineedetkey = nomineedetkey;
	}

	public Long getInsurancedetkey() {
		return insurancedetkey;
	}

	public void setInsurancedetkey(Long insurancedetkey) {
		this.insurancedetkey = insurancedetkey;
	}

	public Date getNomineedob() {
		return nomineedob;
	}

	public void setNomineedob(Date nomineedob) {
		this.nomineedob = nomineedob;
	}

	public String getNomineerelationship() {
		return nomineerelationship;
	}




	public String getNomineegender() {
		return nomineegender;
	}

	public void setNomineegender(String nomineegender) {
		this.nomineegender = nomineegender;
	}

	public void setNomineerelationship(String nomineerelationship) {
		this.nomineerelationship = nomineerelationship;
	}

	public Date getGuardiandob() {
		return guardiandob;
	}

	public void setGuardiandob(Date guardiandob) {
		this.guardiandob = guardiandob;
	}

	public String getGuardianrelationship() {
		return guardianrelationship;
	}

	public void setGuardianrelationship(String guardianrelationship) {
		this.guardianrelationship = guardianrelationship;
	}

	public String getGuardianname() {
		return guardianname;
	}

	public void setGuardianname(String guardianname) {
		this.guardianname = guardianname;
	}

	public String getNomineename() {
		return nomineename;
	}

	public Integer getIsactive() {
		return isactive;
	}

	public Long getCreatedby() {
		return createdby;
	}

	public Timestamp getCreateddt() {
		return createddt;
	}

	public Long getLstupdateby() {
		return lstupdateby;
	}

	public Timestamp getLstupdatedt() {
		return lstupdatedt;
	}

}
