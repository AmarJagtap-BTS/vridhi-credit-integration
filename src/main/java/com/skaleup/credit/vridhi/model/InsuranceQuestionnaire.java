package com.skaleup.credit.vridhi.model;

import java.sql.Timestamp;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;


@Entity
@Table(name = "insurance_questionnaire", schema = "dmvridhi")
public class InsuranceQuestionnaire {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long insurancequeskey;
	private Long insurancedetkey;
	private Long quesmastkey;
	private String answer;
	private Integer isactive;
	private String createdby;
	private Timestamp createddt;
	private String lstupdateby;
	private Timestamp lstupdatedt;
	private String remark;
	
	
	
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public Long getInsurancequeskey() {
		return insurancequeskey;
	}
	public void setInsurancequeskey(Long insurancequeskey) {
		this.insurancequeskey = insurancequeskey;
	}
	public Long getInsurancedetkey() {
		return insurancedetkey;
	}
	public void setInsurancedetkey(Long insurancedetkey) {
		this.insurancedetkey = insurancedetkey;
	}
	public Long getQuesmastkey() {
		return quesmastkey;
	}
	public void setQuesmastkey(Long quesmastkey) {
		this.quesmastkey = quesmastkey;
	}
	public String getAnswer() {
		return answer;
	}
	public void setAnswer(String answer) {
		this.answer = answer;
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
