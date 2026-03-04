package com.skaleup.credit.vridhi.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "tranche_fee_details", schema = "dmvridhi")
public class TrancheFee {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "tranchefeedetkey")
	private Long trancheFeeDetKey;
	@Column(name = "tranchedetkey")
	private Long trancheDetKey;
	@Column(name = "feeid")
	private Long feeId;
	@Column(name = "feeadjusted")
	private Integer feeAdjusted;
	@Column(name = "feeamount")
	private BigDecimal feeAmount;
	@Column(name = "createdby")
	private String createdBy;
	@Column(name = "createddt")
	private Timestamp createdDt;
	@Column(name = "lstupdateby")
	private String lstUpdateBy;
	@Column(name = "lstupdatedt")
	private Timestamp lstUpdateDt;
	@Column(name = "isactive")
	private Integer isActive;
	@Column(name = "lmsreceiptid")
	private String lmsReceiptId;

	public Long getTrancheFeeDetKey() {
		return trancheFeeDetKey;
	}

	public void setTrancheFeeDetKey(Long trancheFeeDetKey) {
		this.trancheFeeDetKey = trancheFeeDetKey;
	}

	public Long getTrancheDetKey() {
		return trancheDetKey;
	}

	public void setTrancheDetKey(Long trancheDetKey) {
		this.trancheDetKey = trancheDetKey;
	}

	public Long getFeeId() {
		return feeId;
	}

	public void setFeeId(Long feeId) {
		this.feeId = feeId;
	}

	public Integer getFeeAdjusted() {
		return feeAdjusted;
	}

	public void setFeeAdjusted(Integer feeAdjusted) {
		this.feeAdjusted = feeAdjusted;
	}

	public BigDecimal getFeeAmount() {
		return feeAmount;
	}

	public void setFeeAmount(BigDecimal feeAmount) {
		this.feeAmount = feeAmount;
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

	public String getLstUpdateBy() {
		return lstUpdateBy;
	}

	public void setLstUpdateBy(String lstUpdateBy) {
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

	public String getLmsReceiptId() {
		return lmsReceiptId;
	}

	public void setLmsReceiptId(String lmsReceiptId) {
		this.lmsReceiptId = lmsReceiptId;
	}

}
