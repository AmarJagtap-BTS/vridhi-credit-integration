package com.skaleup.credit.vridhi.model;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Type;
import org.hibernate.annotations.TypeDef;

import com.vladmihalcea.hibernate.type.json.JsonBinaryType;

@TypeDef(name = "jsonb", typeClass = JsonBinaryType.class)
@Entity
@Table(name = "tranche_log_details", schema = "dmvridhi")
public class TrancheLog {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "tranchelogdetkey")
	private Long trancheLogDetKey;
	@Column(name = "tranchedetkey")
	private Long trancheDetKey;
	@Column(name = "requestedamt")
	private BigDecimal requestedAmt;
	@Column(name = "disbursalamt")
	private BigDecimal disbursalAmt;
	@Column(name = "disbursaldate")
	private Date disbursalDate;
	@Column(name = "feeadjustedamt")
	private BigDecimal feeAdjustedAmt;
	@Column(name = "status")
	private String status;
	@Column(name = "logindocid")
	private String loginDocId;
	@Type(type = "jsonb")
	@Column(name = "remarks", columnDefinition = "jsonb")
	private Map<String, List<String>> remarks;
	@Column(name = "currentowner")
	private String currentOwner;
	@Column(name = "previousowner")
	private String previousOwner;
	@Column(name = "createdby")
	private String createdBy;
	@Column(name = "createddt")
	private Timestamp createdDt;
	@Column(name = "isactive")
	private Integer isActive;
	@Column(name = "disbursementdocid")
	private String disbursementDocId;
	@Column(name = "businessdate")
	private String businessDate;
	@Column(name = "emi")
	private BigDecimal emi;
	@Column(name="ispaymentrelease")
	private Boolean isPaymentRelease;
	@Column(name = "tranchesource")
	private String trancheSource;
	@Column(name = "istechnicalcompleted")
	private Boolean isTechnicalCompleted;


	public String getTrancheSource() {
		return trancheSource;
	}

	public void setTrancheSource(String trancheSource) {
		this.trancheSource = trancheSource;
	}

	public Boolean getIsTechnicalCompleted() {
		return isTechnicalCompleted;
	}

	public void setIsTechnicalCompleted(Boolean isTechnicalCompleted) {
		this.isTechnicalCompleted = isTechnicalCompleted;
	}

	public BigDecimal getEmi() {
		return emi;
	}

	public void setEmi(BigDecimal emi) {
		this.emi = emi;
	}

	public Long getTrancheLogDetKey() {
		return trancheLogDetKey;
	}

	public void setTrancheLogDetKey(Long trancheLogDetKey) {
		this.trancheLogDetKey = trancheLogDetKey;
	}

	public Long getTrancheDetKey() {
		return trancheDetKey;
	}

	public void setTrancheDetKey(Long trancheDetKey) {
		this.trancheDetKey = trancheDetKey;
	}

	public BigDecimal getRequestedAmt() {
		return requestedAmt;
	}

	public void setRequestedAmt(BigDecimal requestedAmt) {
		this.requestedAmt = requestedAmt;
	}

	public BigDecimal getDisbursalAmt() {
		return disbursalAmt;
	}

	public void setDisbursalAmt(BigDecimal disbursalAmt) {
		this.disbursalAmt = disbursalAmt;
	}

	public Date getDisbursalDate() {
		return disbursalDate;
	}

	public void setDisbursalDate(Date disbursalDate) {
		this.disbursalDate = disbursalDate;
	}

	public BigDecimal getFeeAdjustedAmt() {
		return feeAdjustedAmt;
	}

	public void setFeeAdjustedAmt(BigDecimal feeAdjustedAmt) {
		this.feeAdjustedAmt = feeAdjustedAmt;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Map<String, List<String>> getRemarks() {
		return remarks;
	}

	public void setRemarks(Map<String, List<String>> remarks) {
		this.remarks = remarks;
	}

	public String getCurrentOwner() {
		return currentOwner;
	}

	public void setCurrentOwner(String currentOwner) {
		this.currentOwner = currentOwner;
	}

	public String getPreviousOwner() {
		return previousOwner;
	}

	public void setPreviousOwner(String previousOwner) {
		this.previousOwner = previousOwner;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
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

	public String getLoginDocId() {
		return loginDocId;
	}

	public void setLoginDocId(String loginDocId) {
		this.loginDocId = loginDocId;
	}

	public String getDisbursementDocId() {
		return disbursementDocId;
	}

	public void setDisbursementDocId(String disbursementDocId) {
		this.disbursementDocId = disbursementDocId;
	}

	public String getBusinessDate() {
		return businessDate;
	}

	public void setBusinessDate(String businessDate) {
		this.businessDate = businessDate;
	}
	
	public Boolean getIsPaymentRelease() {
		return isPaymentRelease;
	}

	public void setIsPaymentRelease(Boolean isPaymentRelease) {
		this.isPaymentRelease = isPaymentRelease;
	}
}
