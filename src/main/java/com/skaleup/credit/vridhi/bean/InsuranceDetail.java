package com.skaleup.credit.vridhi.bean;

import java.util.List;
import java.util.Set;

import com.skaleup.credit.vridhi.model.InsuranceApplicant;

public class InsuranceDetail {

	private Long insuranceDetKey;

	private Long applicationKey;

	private String insuranceType;

	private String policyNumber;

	private String insuranceCompanyName;

	private String paymentOption;

	private String premiumAmmount;

	private String sumAssured;
	
    private String partnerrefnumber;
	
	private String coistatus;

	private Long tenor;
	
	private String prospectcode;
	
	private Boolean sendtolms;

	private Boolean coidocavailable;
	
	private String lmsreceiptnumber;
	
	private Integer isactive;

	public String getLmsreceiptnumber() {
		return lmsreceiptnumber;
	}

	public void setLmsreceiptnumber(String lmsreceiptnumber) {
		this.lmsreceiptnumber = lmsreceiptnumber;
	}

	public Integer getIsactive() {
		return isactive;
	}

	public void setIsactive(Integer isactive) {
		this.isactive = isactive;
	}

	private Set<Long> propertyRefKeyList;

	private List<NomineeDetails> nomineeDetailsList;
	
	private String businessdate;
	
	private List<InsuranceApplicantBean> insuranceApplicants;

	private List<InsuranceQuestionnaireBean> insuranceQuestionaires;

	public Long getInsuranceDetKey() {
		return insuranceDetKey;
	}

	public Boolean getSendtolms() {
		return sendtolms;
	}

	public void setSendtolms(Boolean sendtolms) {
		this.sendtolms = sendtolms;
	}

	public void setInsuranceDetKey(Long insuranceDetKey) {
		this.insuranceDetKey = insuranceDetKey;
	}

	public Long getApplicationKey() {
		return applicationKey;
	}

	public void setApplicationKey(Long applicationKey) {
		this.applicationKey = applicationKey;
	}

	public String getInsuranceType() {
		return insuranceType;
	}

	public void setInsuranceType(String insuranceType) {
		this.insuranceType = insuranceType;
	}

	public String getPolicyNumber() {
		return policyNumber;
	}

	public void setPolicyNumber(String policyNumber) {
		this.policyNumber = policyNumber;
	}

	public String getInsuranceCompanyName() {
		return insuranceCompanyName;
	}

	public void setInsuranceCompanyName(String insuranceCompanyName) {
		this.insuranceCompanyName = insuranceCompanyName;
	}

	public String getPaymentOption() {
		return paymentOption;
	}

	public void setPaymentOption(String paymentOption) {
		this.paymentOption = paymentOption;
	}

	public String getPremiumAmmount() {
		return premiumAmmount;
	}

	public void setPremiumAmmount(String premiumAmmount) {
		this.premiumAmmount = premiumAmmount;
	}

	public String getSumAssured() {
		return sumAssured;
	}

	public void setSumAssured(String sumAssured) {
		this.sumAssured = sumAssured;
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

	public Long getTenor() {
		return tenor;
	}

	public void setTenor(Long tenor) {
		this.tenor = tenor;
	}

	public String getProspectcode() {
		return prospectcode;
	}

	public void setProspectcode(String prospectcode) {
		this.prospectcode = prospectcode;
	}

	public Set<Long> getPropertyRefKeyList() {
		return propertyRefKeyList;
	}

	public void setPropertyRefKeyList(Set<Long> propertyRefKeyList) {
		this.propertyRefKeyList = propertyRefKeyList;
	}

	public List<NomineeDetails> getNomineeDetailsList() {
		return nomineeDetailsList;
	}

	public void setNomineeDetailsList(List<NomineeDetails> nomineeDetailsList) {
		this.nomineeDetailsList = nomineeDetailsList;
	}

	public String getBusinessdate() {
		return businessdate;
	}

	public void setBusinessdate(String businessdate) {
		this.businessdate = businessdate;
	}



	public List<InsuranceApplicantBean> getInsuranceApplicants() {
		return insuranceApplicants;
	}

	public void setInsuranceApplicants(List<InsuranceApplicantBean> insuranceApplicants) {
		this.insuranceApplicants = insuranceApplicants;
	}

	public List<InsuranceQuestionnaireBean> getInsuranceQuestionaires() {
		return insuranceQuestionaires;
	}

	public void setInsuranceQuestionaires(List<InsuranceQuestionnaireBean> insuranceQuestionaires) {
		this.insuranceQuestionaires = insuranceQuestionaires;
	}

	public Boolean getCoidocavailable() {
		return coidocavailable;
	}

	public void setCoidocavailable(Boolean coidocavailable) {
		this.coidocavailable = coidocavailable;
	}

	@Override
	public String toString() {
		return "InsuranceDetail{" +
				"insuranceDetKey=" + insuranceDetKey +
				", applicationKey=" + applicationKey +
				", insuranceType='" + insuranceType + '\'' +
				", policyNumber='" + policyNumber + '\'' +
				", insuranceCompanyName='" + insuranceCompanyName + '\'' +
				", paymentOption='" + paymentOption + '\'' +
				", premiumAmmount='" + premiumAmmount + '\'' +
				", sumAssured='" + sumAssured + '\'' +
				", partnerrefnumber='" + partnerrefnumber + '\'' +
				", coistatus='" + coistatus + '\'' +
				", tenor=" + tenor +
				", prospectcode='" + prospectcode + '\'' +
				", sendtolms=" + sendtolms +
				", coidocavailable=" + coidocavailable +
				", lmsreceiptnumber='" + lmsreceiptnumber + '\'' +
				", isactive=" + isactive +
				", propertyRefKeyList=" + propertyRefKeyList +
				", nomineeDetailsList=" + nomineeDetailsList +
				", businessdate='" + businessdate + '\'' +
				", insuranceApplicants=" + insuranceApplicants +
				", insuranceQuestionaires=" + insuranceQuestionaires +
				'}';
	}

}