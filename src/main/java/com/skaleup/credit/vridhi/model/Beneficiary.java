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
@Table(name = "beneficiary_details", schema = "dmvridhi")
public class Beneficiary {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "beneficiarydetkey")
	private Long beneficiaryDetKey;
	@Column(name = "tranchedetkey")
	private Long trancheDetKey;
	@Column(name = "beneficiaryname")
	private String beneficiaryName;
	@Column(name = "beneficiarytype")
	private String beneficiaryType;
	@Column(name = "disbursementmode")
	private String disbursementMode;
	@Column(name = "netamount")
	private BigDecimal netAmount;
	@Column(name = "accholdername")
	private String accHolderName;
	@Column(name = "lendername")
	private String lenderName;
	@Column(name = "accnumber")
	private String accNumber;
	@Column(name = "ifsccode")
	private String ifscCode;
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
	@Column(name = "appattrbkey")
	private Long appAttrbKey;

	public Long getBeneficiaryDetKey() {
		return beneficiaryDetKey;
	}

	public void setBeneficiaryDetKey(Long beneficiaryDetKey) {
		this.beneficiaryDetKey = beneficiaryDetKey;
	}

	public Long getTrancheDetKey() {
		return trancheDetKey;
	}

	public void setTrancheDetKey(Long trancheDetKey) {
		this.trancheDetKey = trancheDetKey;
	}

	public String getBeneficiaryName() {
		return beneficiaryName;
	}

	public void setBeneficiaryName(String beneficiaryName) {
		this.beneficiaryName = beneficiaryName;
	}

	public String getBeneficiaryType() {
		return beneficiaryType;
	}

	public void setBeneficiaryType(String beneficiaryType) {
		this.beneficiaryType = beneficiaryType;
	}

	public String getDisbursementMode() {
		return disbursementMode;
	}

	public void setDisbursementMode(String disbursementMode) {
		this.disbursementMode = disbursementMode;
	}

	public BigDecimal getNetAmount() {
		return netAmount;
	}

	public void setNetAmount(BigDecimal netAmount) {
		this.netAmount = netAmount;
	}

	public String getAccHolderName() {
		return accHolderName;
	}

	public void setAccHolderName(String accHolderName) {
		this.accHolderName = accHolderName;
	}

	public String getLenderName() {
		return lenderName;
	}

	public void setLenderName(String lenderName) {
		this.lenderName = lenderName;
	}

	public String getAccNumber() {
		return accNumber;
	}

	public void setAccNumber(String accNumber) {
		this.accNumber = accNumber;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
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

	public Long getAppAttrbKey() {
		return appAttrbKey;
	}

	public void setAppAttrbKey(Long appAttrbKey) {
		this.appAttrbKey = appAttrbKey;
	}

}
