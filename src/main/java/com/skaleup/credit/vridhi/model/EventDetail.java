package com.skaleup.credit.vridhi.model;

import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "business_event_detail", schema = "dmvridhi")
public class EventDetail {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "businesssevntdetkey")
	private Long businesssEvntDetKey;
	@Column(name = "referenceid")
	private String referenceId;
	@Column(name = "evnttype")
	private String evntType;
	@Column(name = "evntbusinessdate")
	private String evntBusinessDate;
	@Column(name = "createddt")
	private Timestamp createdDt;
	@Column(name = "isactive")
	private Integer isActive;
	@Column(name = "createdby")
	private String createdBy;
	@Column(name = "triggersource")
	private String triggerSource;
	@Column(name = "remark")
	private String remark;

	public Long getBusinesssEvntDetKey() {
		return businesssEvntDetKey;
	}

	public void setBusinesssEvntDetKey(Long businesssEvntDetKey) {
		this.businesssEvntDetKey = businesssEvntDetKey;
	}

	public String getReferenceId() {
		return referenceId;
	}

	public void setReferenceId(String referenceId) {
		this.referenceId = referenceId;
	}

	public String getEvntType() {
		return evntType;
	}

	public void setEvntType(String evntType) {
		this.evntType = evntType;
	}

	public String getEvntBusinessDate() {
		return evntBusinessDate;
	}

	public void setEvntBusinessDate(String evntBusinessDate) {
		this.evntBusinessDate = evntBusinessDate;
	}

	public Timestamp getCreatedDt() {
		return createdDt;
	}

	public void setCreatedDt(Timestamp createdDt) {
		this.createdDt = createdDt;
	}

	public Integer getIsActive() {
		return isActive;
	}

	public void setIsActive(Integer isActive) {
		this.isActive = isActive;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getTriggerSource() {
		return triggerSource;
	}

	public void setTriggerSource(String triggerSource) {
		this.triggerSource = triggerSource;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

}
