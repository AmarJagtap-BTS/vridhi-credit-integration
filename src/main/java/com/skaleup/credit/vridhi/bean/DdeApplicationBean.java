package com.skaleup.credit.vridhi.bean;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Digits;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

public class DdeApplicationBean {

	@NotNull(message = "securityCreationType cannot be null")
	@NotEmpty(message = "securityCreationType cannot be Empty")
	private String securityCreationType;
	@Size(min = 5, max = 8, message = "minimum 5 characters, maximum 8 characters allowed for registeredValueOfProperty")
	@Pattern(regexp = "^[0-9]*$", message = "Invalid Input registeredValueOfProperty")
	private String registeredValueOfProperty;
	@Size(min = 5, max = 8, message = "minimum 5 characters, maximum 8 characters allowed for customerEstimateForConstruction")
	@Pattern(regexp = "^[0-9]*$", message = "Invalid Input customerEstimateForConstruction")
	private String customerEstimateForConstruction;
	@NotNull(message = "propertyTypeOrAssetCategory cannot be null")
	@NotEmpty(message = "propertyTypeOrAssetCategory cannot be Empty")
	private String propertyTypeOrAssetCategory;
//	@NotNull(message = "pSL cannot be null")
//	@NotEmpty(message = "pSL cannot be Empty")
//	private String pSL;//
//	@NotNull(message = "cLSS cannot be null")
//	@NotEmpty(message = "cLSS cannot be Empty")
//	private String cLSS;//
//	@NotNull(message = "insuranceRequirement cannot be null")
//	@NotEmpty(message = "insuranceRequirement cannot be Empty")
//	private String insuranceRequirement;//
//	@NotNull(message = "typeOfROI cannot be null")
//	@NotEmpty(message = "typeOfROI cannot be Empty")
	private String typeOfROI;
//	@NotNull(message = "rOI cannot be null")
//	@NotEmpty(message = "rOI cannot be Empty")
//	@Digits(integer = 2, fraction = 2, message = "Invalid input rOI")
//	private String rOI;
//	@Digits(integer = 2, fraction = 2, message = "Invalid input spread")
//	private String spread;//
//	@Size(min = 3, max = 15, message = "minimum 3 characters, maximum 15 characters allowed for productVariant")
//	private String productVariant;//
//	@NotNull(message = "schemeType cannot be null")
//	@NotEmpty(message = "schemeType cannot be Empty")

//	@Size(min = 3, max = 15, message = "minimum 3 characters, maximum 15 characters allowed for schemeVariant")
//	private String schemeVariant;//
//	private String endUse;//
//	private String incomeCriteria;//
//	@Digits(integer = 2, fraction = 2, message = "Invalid input baseRate")
	private String baseRate;
//	@Size(min = 1, max = 2, message = "minimum 1 characters, maximum 2 characters allowed for moratoriumPeriod")
//	@Pattern(regexp = "^[0-9]*$", message = "Invalid Input moratoriumPeriod")
//	private String moratoriumPeriod;//
	@Size(min = 5, max = 8, message = "minimum 5 characters, maximum 8 characters allowed for marginMoneyPaid")
	@Pattern(regexp = "^[0-9]*$", message = "Invalid Input marginMoneyPaid")
	private String marginMoneyPaid;
	private String repaymentMode;
	@Valid
	private List<DdeReferenceBean> ddeReferenceBean;

	private String schemeType;
	
	public String getSecurityCreationType() {
		return securityCreationType;
	}

	public void setSecurityCreationType(String securityCreationType) {
		this.securityCreationType = securityCreationType;
	}

	public String getRegisteredValueOfProperty() {
		return registeredValueOfProperty;
	}

	public void setRegisteredValueOfProperty(String registeredValueOfProperty) {
		this.registeredValueOfProperty = registeredValueOfProperty;
	}

	public String getCustomerEstimateForConstruction() {
		return customerEstimateForConstruction;
	}

	public void setCustomerEstimateForConstruction(String customerEstimateForConstruction) {
		this.customerEstimateForConstruction = customerEstimateForConstruction;
	}

	public String getPropertyTypeOrAssetCategory() {
		return propertyTypeOrAssetCategory;
	}

	public void setPropertyTypeOrAssetCategory(String propertyTypeOrAssetCategory) {
		this.propertyTypeOrAssetCategory = propertyTypeOrAssetCategory;
	}

	public String getMarginMoneyPaid() {
		return marginMoneyPaid;
	}

	public void setMarginMoneyPaid(String marginMoneyPaid) {
		this.marginMoneyPaid = marginMoneyPaid;
	}

	public List<DdeReferenceBean> getDdeReferenceBean() {
		return ddeReferenceBean;
	}

	public void setDdeReferenceBean(List<DdeReferenceBean> ddeReferenceBean) {
		this.ddeReferenceBean = ddeReferenceBean;
	}

	public String getSchemeType() {
		return schemeType;
	}

	public void setSchemeType(String schemeType) {
		this.schemeType = schemeType;
	}

	public String getTypeOfROI() {
		return typeOfROI;
	}

	public void setTypeOfROI(String typeOfROI) {
		this.typeOfROI = typeOfROI;
	}

	public String getBaseRate() {
		return baseRate;
	}

	public void setBaseRate(String baseRate) {
		this.baseRate = baseRate;
	}

	public String getRepaymentMode() {
		return repaymentMode;
	}

	public void setRepaymentMode(String repaymentMode) {
		this.repaymentMode = repaymentMode;
	}
	
	

}
