package com.skaleup.credit.vridhi.model;

import java.sql.Timestamp;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "disbursement_eligibility", schema = "dmvridhi")
public class DisbursementCompletionPercentage {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long disbeligibilitykey;
	
	private long disbeligibilitycd;
	
	private double propertycomppercentage;
	
	private double maxdisbursalpercentage;
	
	private Integer isactive;

	private String createdby;

	private Timestamp createddt;

	private String lstupdateby;

	private Timestamp lstupdatedt;

	public long getDisbeligibilitykey() {
		return disbeligibilitykey;
	}

	public void setDisbeligibilitykey(long disbeligibilitykey) {
		this.disbeligibilitykey = disbeligibilitykey;
	}

	public long getDisbeligibilitycd() {
		return disbeligibilitycd;
	}

	public void setDisbeligibilitycd(long disbeligibilitycd) {
		this.disbeligibilitycd = disbeligibilitycd;
	}

	public double getPropertycomppercentage() {
		return propertycomppercentage;
	}

	public void setPropertycomppercentage(double propertycomppercentage) {
		this.propertycomppercentage = propertycomppercentage;
	}



	public double getMaxdisbursalpercentage() {
		return maxdisbursalpercentage;
	}

	public void setMaxdisbursalpercentage(double maxdisbursalpercentage) {
		this.maxdisbursalpercentage = maxdisbursalpercentage;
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
