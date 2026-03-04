package com.skaleup.credit.vridhi.bean;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

public class AssetInsuranceRequestBean {
	
	@NotNull(message="assetCode cannot be null")
	@NotEmpty(message="assetCode cannot be Empty")
	private String assetCode;

	private String assetInsuranceId;
	
	@NotNull(message="losInsuranceId cannot be null")
	@NotEmpty(message="losInsuranceId cannot be Empty")
	private String losInsuranceId;
	private String assetOwnername;

	@NotNull(message="Stage cannot be null")
	private String stage;
	
	@Valid
	private Reference insuranceType;
	
	@Valid
	private Reference companyName;

	private String policyName;
	
	private String policyNo;
	
	@NotNull(message="Insured amount cannot be null")
	@NotEmpty(message="Insured amount cannot be Empty")
	private String insuredAmount;
	
	@Valid
	private Reference paymentOption;
	
	@NotNull(message="Premium amount cannot be null")
	@NotEmpty(message="Premium amount cannot be Empty")
	private String premiumAmount;

	@NotNull(message="Balance Premium amount cannot be null")
	@NotEmpty(message="Balance Premium amount cannot be Empty")
	private String balPremiumAmount;
	
	private String premiumAmountServiceTax;
	
	private String policyStartDate;
	
	private String policyEndDate;
	
	@NotNull(message="Nominee name cannot be null")
	@NotEmpty(message="Nominee name cannot be Empty")
	private String nomineeName;
	
	@Valid
	private Reference nomineeRelationship;
	
	private String deleteFlag;
	
	@NotNull(message="Insurance tenure cannot be null")
	@NotEmpty(message="Insurance tenure cannot be Empty")
	private String insuranceTenor;
	
	@Valid
	private LocationInfo locationInfo;

	public Reference getInsuranceType() {
		return insuranceType;
	}

	public void setInsuranceType(Reference insuranceType) {
		this.insuranceType = insuranceType;
	}

	public Reference getCompanyName() {
		return companyName;
	}

	public void setCompanyName(Reference companyName) {
		this.companyName = companyName;
	}

	public String getPolicyName() {
		return policyName;
	}

	public void setPolicyName(String policyName) {
		this.policyName = policyName;
	}

	public String getPolicyNo() {
		return policyNo;
	}

	public void setPolicyNo(String policyNo) {
		this.policyNo = policyNo;
	}

	public String getInsuredAmount() {
		return insuredAmount;
	}

	public void setInsuredAmount(String insuredAmount) {
		this.insuredAmount = insuredAmount;
	}

	public Reference getPaymentOption() {
		return paymentOption;
	}

	public void setPaymentOption(Reference paymentOption) {
		this.paymentOption = paymentOption;
	}

	public String getPremiumAmount() {
		return premiumAmount;
	}

	public void setPremiumAmount(String premiumAmount) {
		this.premiumAmount = premiumAmount;
	}

	public String getPremiumAmountServiceTax() {
		return premiumAmountServiceTax;
	}

	public void setPremiumAmountServiceTax(String premiumAmountServiceTax) {
		this.premiumAmountServiceTax = premiumAmountServiceTax;
	}

	public String getPolicyStartDate() {
		return policyStartDate;
	}

	public void setPolicyStartDate(String policyStartDate) {
		this.policyStartDate = policyStartDate;
	}

	public String getPolicyEndDate() {
		return policyEndDate;
	}

	public void setPolicyEndDate(String policyEndDate) {
		this.policyEndDate = policyEndDate;
	}

	public String getNomineeName() {
		return nomineeName;
	}

	public void setNomineeName(String nomineeName) {
		this.nomineeName = nomineeName;
	}

	public Reference getNomineeRelationship() {
		return nomineeRelationship;
	}

	public void setNomineeRelationship(Reference nomineeRelationship) {
		this.nomineeRelationship = nomineeRelationship;
	}

	public String getDeleteFlag() {
		return deleteFlag;
	}

	public void setDeleteFlag(String deleteFlag) {
		this.deleteFlag = deleteFlag;
	}

	public String getInsuranceTenor() {
		return insuranceTenor;
	}

	public void setInsuranceTenor(String insuranceTenor) {
		this.insuranceTenor = insuranceTenor;
	}

	public String getAssetCode() {
		return assetCode;
	}

	public void setAssetCode(String assetCode) {
		this.assetCode = assetCode;
	}

	public String getAssetInsuranceId() {
		return assetInsuranceId;
	}

	public void setAssetInsuranceId(String assetInsuranceId) {
		this.assetInsuranceId = assetInsuranceId;
	}

	public String getAssetOwnername() {
		return assetOwnername;
	}

	public void setAssetOwnername(String assetOwnername) {
		this.assetOwnername = assetOwnername;
	}

	public LocationInfo getLocationInfo() {
		return locationInfo;
	}

	public void setLocationInfo(LocationInfo locationInfo) {
		this.locationInfo = locationInfo;
	}

	public String getStage() {
		return stage;
	}

	public void setStage(String stage) {
		this.stage = stage;
	}

	public String getLosInsuranceId() {
		return losInsuranceId;
	}

	public void setLosInsuranceId(String losInsuranceId) {
		this.losInsuranceId = losInsuranceId;
	}

	public String getBalPremiumAmount() {
		return balPremiumAmount;
	}

	public void setBalPremiumAmount(String balPremiumAmount) {
		this.balPremiumAmount = balPremiumAmount;
	}

	@Override
	public String toString() {
		return "AssetInsuranceRequestBean{" +
				"assetCode='" + assetCode + '\'' +
				", assetInsuranceId='" + assetInsuranceId + '\'' +
				", losInsuranceId='" + losInsuranceId + '\'' +
				", assetOwnername='" + assetOwnername + '\'' +
				", stage='" + stage + '\'' +
				", insuranceType=" + insuranceType +
				", companyName=" + companyName +
				", policyName='" + policyName + '\'' +
				", policyNo='" + policyNo + '\'' +
				", insuredAmount='" + insuredAmount + '\'' +
				", paymentOption=" + paymentOption +
				", premiumAmount='" + premiumAmount + '\'' +
				", balPremiumAmount='" + balPremiumAmount + '\'' +
				", premiumAmountServiceTax='" + premiumAmountServiceTax + '\'' +
				", policyStartDate='" + policyStartDate + '\'' +
				", policyEndDate='" + policyEndDate + '\'' +
				", nomineeName='" + nomineeName + '\'' +
				", nomineeRelationship=" + nomineeRelationship +
				", deleteFlag='" + deleteFlag + '\'' +
				", insuranceTenor='" + insuranceTenor + '\'' +
				", locationInfo=" + locationInfo +
				'}';
	}

}
