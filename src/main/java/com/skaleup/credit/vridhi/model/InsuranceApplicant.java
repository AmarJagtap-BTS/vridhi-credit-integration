package com.skaleup.credit.vridhi.model;

import java.sql.Timestamp;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "insurance_applicant", schema = "dmvridhi")
public class InsuranceApplicant {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long applicantinskey;

	private Long insurancedetkey;

	private Long applicantkey;

	private Integer isactive;

	private Long createdby;

	private Timestamp createddt;
	
	private Double height; 
	
	private Double weight;

	private Long lstupdateby;

	private Timestamp lstupdatedt;

	public void setApplicantkey(Long applicantkey) {
		this.applicantkey = applicantkey;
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

	public Long getApplicantinskey() {
		return applicantinskey;
	}

	public void setApplicantinskey(Long applicantinskey) {
		this.applicantinskey = applicantinskey;
	}

	public Long getInsurancedetkey() {
		return insurancedetkey;
	}

	public void setInsurancedetkey(Long insurancedetkey) {
		this.insurancedetkey = insurancedetkey;
	}

	public Long getApplicantkey() {
		return applicantkey;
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

	public Double getHeight() {
		return height;
	}

	public void setHeight(Double height) {
		this.height = height;
	}

	public Double getWeight() {
		return weight;
	}

	public void setWeight(Double weight) {
		this.weight = weight;
	}
	

}
