package com.skaleup.credit.vridhi.model;

import java.sql.Timestamp;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "insurance_collateral", schema = "dmvridhi")
public class InsuranceCollateral {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long collateralinskey;

	private Long insurancedetkey;

	private Long propertyrefkey;

	private Integer isactive;

	private Long createdby;

	private Timestamp createddt;

	private Long lstupdateby;

	private Timestamp lstupdatedt;

	public Long getInsurancedetkey() {
		return insurancedetkey;
	}

	public void setInsurancedetkey(Long insurancedetkey) {
		this.insurancedetkey = insurancedetkey;
	}

	public Long getCollateralinskey() {
		return collateralinskey;
	}

	public void setCollateralinskey(Long collateralinskey) {
		this.collateralinskey = collateralinskey;
	}

	public Long getPropertyrefkey() {
		return propertyrefkey;
	}

	public void setPropertyrefkey(Long propertyrefkey) {
		this.propertyrefkey = propertyrefkey;
	}

	public Integer getIsactive() {
		return isactive;
	}

	public void setIsactive(Integer isactive) {
		this.isactive = isactive;
	}

	public Long getCreatedby() {
		return createdby;
	}

	public void setCreatedby(Long createdby) {
		this.createdby = createdby;
	}

	public Timestamp getCreateddt() {
		return createddt;
	}

	public void setCreateddt(Timestamp createddt) {
		this.createddt = createddt;
	}

	public Long getLstupdateby() {
		return lstupdateby;
	}

	public void setLstupdateby(Long lstupdateby) {
		this.lstupdateby = lstupdateby;
	}

	public Timestamp getLstupdatedt() {
		return lstupdatedt;
	}

	public void setLstupdatedt(Timestamp lstupdatedt) {
		this.lstupdatedt = lstupdatedt;
	}

}
