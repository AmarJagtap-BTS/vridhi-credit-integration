package com.skaleup.credit.vridhi.model;

import org.hibernate.annotations.LazyCollection;
import org.hibernate.annotations.LazyCollectionOption;

import java.sql.Timestamp;
import java.util.List;

import javax.persistence.*;

@Entity
@Table(name = "insurance_details", schema = "dmvridhi")
public class InsuranceDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long insurancedetkey;

	private Long applicationkey;

	private String insurancetype;

	private String policynumber;

	private String insurancecompanyname;

	private String paymentoption;

	private String premiumammount;

	private String sumassured;
	
	private String partnerrefnumber;
	
	private String coistatus;
	
	private Long tenor;

	private String lmsreceiptnumber;

	private Boolean sendtolms;

	private Boolean coidocavailable;

	private Integer isactive;

	private Long createdby;

	private Timestamp createddt;

	private Long lstupdateby;

	private Timestamp lstupdatedt;

	@LazyCollection(LazyCollectionOption.FALSE)
	@OneToMany(cascade = CascadeType.PERSIST)
	@JoinColumn(name = "insurancedetkey")
	private List<InsuranceApplicant> insuranceApplicants;

	@LazyCollection(LazyCollectionOption.FALSE)
	@OneToMany(cascade = CascadeType.ALL)
	@JoinColumn(name = "insurancedetkey")
	private List<InsuranceNomineeDetails> insuranceNomineeDetails;

	@LazyCollection(LazyCollectionOption.FALSE)
	@OneToMany(cascade = CascadeType.ALL)
	@JoinColumn(name = "insurancedetkey")
	private List<InsuranceCollateral> insuranceCollaterals;

	@LazyCollection(LazyCollectionOption.FALSE)
	@OneToMany(cascade = CascadeType.PERSIST)
	@JoinColumn(name = "insurancedetkey")
	private List<InsuranceQuestionnaire> insuranceQuestionnaires;

	public String getLmsreceiptnumber() {
		return lmsreceiptnumber;
	}

	public void setLmsreceiptnumber(String lmsreceiptnumber) {
		this.lmsreceiptnumber = lmsreceiptnumber;
	}

	public Boolean getSendtolms() {
		return sendtolms;
	}

	public void setSendtolms(Boolean sendtolms) {
		this.sendtolms = sendtolms;
	}

	public void setInsuranceApplicants(List<InsuranceApplicant> insuranceApplicants) {
		this.insuranceApplicants = insuranceApplicants;
	}

	public void setInsuranceNomineeDetails(List<InsuranceNomineeDetails> insuranceNomineeDetails) {
		this.insuranceNomineeDetails = insuranceNomineeDetails;
	}

	public void setApplicationkey(Long applicationkey) {
		this.applicationkey = applicationkey;
	}

	public void setInsurancetype(String insurancetype) {
		this.insurancetype = insurancetype;
	}

	public void setInsurancecompanyname(String insurancecompanyname) {
		this.insurancecompanyname = insurancecompanyname;
	}

	
	public String getPartnerrefnumber() {
		return partnerrefnumber;
	}

	public void setPartnerrefnumber(String partnerrefnumber) {
		this.partnerrefnumber = partnerrefnumber;
	}

	public String getCoistatus() {
		return coistatus;
	}

	public void setCoistatus(String coistatus) {
		this.coistatus = coistatus;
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

	public Long getInsurancedetkey() {
		return insurancedetkey;
	}

	public void setInsurancedetkey(Long insurancedetkey) {
		this.insurancedetkey = insurancedetkey;
	}

	public String getPolicynumber() {
		return policynumber;
	}

	public void setPolicynumber(String policynumber) {
		this.policynumber = policynumber;
	}

	public String getPaymentoption() {
		return paymentoption;
	}

	public void setPaymentoption(String paymentoption) {
		this.paymentoption = paymentoption;
	}

	public String getPremiumammount() {
		return premiumammount;
	}

	public void setPremiumammount(String premiumammount) {
		this.premiumammount = premiumammount;
	}

	public String getSumassured() {
		return sumassured;
	}

	public void setSumassured(String sumassured) {
		this.sumassured = sumassured;
	}

	public Long getTenor() {
		return tenor;
	}

	public void setTenor(Long tenor) {
		this.tenor = tenor;
	}

	public List<InsuranceCollateral> getInsuranceCollaterals() {
		return insuranceCollaterals;
	}

	public void setInsuranceCollaterals(List<InsuranceCollateral> insuranceCollaterals) {
		this.insuranceCollaterals = insuranceCollaterals;
	}

	public Long getApplicationkey() {
		return applicationkey;
	}

	public String getInsurancetype() {
		return insurancetype;
	}

	public String getInsurancecompanyname() {
		return insurancecompanyname;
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

	public List<InsuranceApplicant> getInsuranceApplicants() {
		return insuranceApplicants;
	}

	public List<InsuranceNomineeDetails> getInsuranceNomineeDetails() {
		return insuranceNomineeDetails;
	}

	public List<InsuranceQuestionnaire> getInsuranceQuestionnaires() {
		return insuranceQuestionnaires;
	}

	public void setInsuranceQuestionnaires(List<InsuranceQuestionnaire> insuranceQuestionnaires) {
		this.insuranceQuestionnaires = insuranceQuestionnaires;
	}

	public Boolean getCoidocavailable() {
		return coidocavailable;
	}

	public void setCoidocavailable(Boolean coidocavailable) {
		this.coidocavailable = coidocavailable;
	}
}
