package com.skaleup.credit.vridhi.model;

import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.TypeDef;

import com.vladmihalcea.hibernate.type.json.JsonBinaryType;

@TypeDef(name = "jsonb", typeClass = JsonBinaryType.class)
@Entity
@Table(name = "tranche_verification_details", schema = "dmvridhi")
public class TrancheVerificationDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "trancheverificationdetkey")
	private Long trancheverificationdetkey;
	@Column(name = "tranchedetkey")
	private Long tranchedetkey;
	@Column(name = "verificationid")
	private String verificationid;
	@Column(name = "ismanualverification")
	private Boolean ismanualverification;
	@Column(name = "createdt")
	private Timestamp createdDt;
	@Column(name = "createdby")
	private Long createdBy;
	@Column(name = "lstupdateby")
	private Long lstUpdateBy;
	@Column(name = "lstupdatedt")
	private Timestamp lstUpdateDt;
	@Column(name = "isactive")
	private Integer isActive;
	public Long getTrancheverificationdetkey() {
		return trancheverificationdetkey;
	}
	public void setTrancheverificationdetkey(Long trancheverificationdetkey) {
		this.trancheverificationdetkey = trancheverificationdetkey;
	}
	public Long getTranchedetkey() {
		return tranchedetkey;
	}
	public void setTranchedetkey(Long tranchedetkey) {
		this.tranchedetkey = tranchedetkey;
	}
	public String getVerificationid() {
		return verificationid;
	}
	public void setVerificationid(String verificationid) {
		this.verificationid = verificationid;
	}
	
	public Boolean getIsmanualverification() {
		return ismanualverification;
	}
	public void setIsmanualverification(Boolean ismanualverification) {
		this.ismanualverification = ismanualverification;
	}
	public Timestamp getCreatedDt() {
		return createdDt;
	}
	public void setCreatedDt(Timestamp createdDt) {
		this.createdDt = createdDt;
	}

	public Long getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(Long createdBy) {
		this.createdBy = createdBy;
	}
	public Long getLstUpdateBy() {
		return lstUpdateBy;
	}
	public void setLstUpdateBy(Long lstUpdateBy) {
		this.lstUpdateBy = lstUpdateBy;
	}
	public Timestamp getLstUpdateDt() {
		return lstUpdateDt;
	}
	public void setLstUpdateDt(Timestamp lstUpdateDt) {
		this.lstUpdateDt = lstUpdateDt;
	}
	public Integer getIsActive() {
		return isActive;
	}
	public void setIsActive(Integer isActive) {
		this.isActive = isActive;
	}
	@Override
	public String toString() {
		return "TrancheVerificationDetails [trancheverificationdetkey=" + trancheverificationdetkey + ", tranchedetkey="
				+ tranchedetkey + ", verificationid=" + verificationid + ", ismanualverification="
				+ ismanualverification + ", createdDt=" + createdDt + ", createdBy=" + createdBy + ", lstUpdateBy="
				+ lstUpdateBy + ", lstUpdateDt=" + lstUpdateDt + ", isActive=" + isActive + "]";
	}
	
	
	
}
