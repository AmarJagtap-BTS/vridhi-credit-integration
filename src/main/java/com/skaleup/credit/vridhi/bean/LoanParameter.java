package com.skaleup.credit.vridhi.bean;

import java.math.BigDecimal;

public class LoanParameter {

	private String dueDay;

	private String applicationId;

	private Integer tenorMonth;

//		@NotNull(message = "roiSystemGenerated cannot be null")
//		@NotEmpty(message = "roiSystemGenerated cannot be Empty")
//		@Digits(integer = 2, fraction = 2, message = "Invalid input roiSystemGenerated")
	private double roiSystemGenerated;

	private Long requestedLoanAmount;

	private String remark;

	private Integer applicableFOIR;

	private Integer applicableLTV;

	private Integer applicableLCR;

	private Integer eMIPerLac;
	
	private String productCode;


//		@NotNull(message = "pSL cannot be null")
//		@NotEmpty(message = "pSL cannot be Empty")
	private String pSL;

//		@NotNull(message = "cLSS cannot be null")
//		@NotEmpty(message = "cLSS cannot be Empty")
	private String cLSS;

//		@NotNull(message = "insuranceRequirement cannot be null")
//		@NotEmpty(message = "insuranceRequirement cannot be Empty")
	private String insuranceRequirement;

//		@NotNull(message = "typeOfROI cannot be null")
//		@NotEmpty(message = "typeOfROI cannot be Empty")
	private String typeOfROI;

//		@Digits(integer = 2, fraction = 2, message = "Invalid input spread")
	private String spread;

//		@Size(min = 3, max = 15, message = "minimum 3 characters, maximum 15 characters allowed for productVariant")
	private String productVariant;
//		@NotNull(message = "schemeType cannot be null")
//		@NotEmpty(message = "schemeType cannot be Empty")
	private String schemeType;

//		@Size(min = 3, max = 15, message = "minimum 3 characters, maximum 15 characters allowed for schemeVariant")
	private String schemeVariant;

	private String endUse;

	private String incomeCriteria;

//		@Digits(integer = 2, fraction = 2, message = "Invalid input baseRate")
	private String baseRate;

//		@Size(min = 1, max = 2, message = "minimum 1 characters, maximum 2 characters allowed for moratoriumPeriod")
//		@Pattern(regexp = "^[0-9]*$", message = "Invalid Input moratoriumPeriod")
	private String moratoriumPeriod;

	private String repaymentMode;
	
	private BigDecimal topupamt;
	
	private Integer topuptenure;
	
	private String topupenduse;
	
	private BigDecimal topuproi;
	
	private Boolean isParent;

	public BigDecimal getTopupamt() {
		return topupamt;
	}

	public void setTopupamt(BigDecimal topupamt) {
		this.topupamt = topupamt;
	}

	public Integer getTopuptenure() {
		return topuptenure;
	}

	public void setTopuptenure(Integer topuptenure) {
		this.topuptenure = topuptenure;
	}

	public String getTopupenduse() {
		return topupenduse;
	}

	public void setTopupenduse(String topupenduse) {
		this.topupenduse = topupenduse;
	}

	public BigDecimal getTopuproi() {
		return topuproi;
	}

	public void setTopuproi(BigDecimal topuproi) {
		this.topuproi = topuproi;
	}

	public String getApplicationId() {
		return applicationId;
	}

	public void setApplicationId(String applicationId) {
		this.applicationId = applicationId;
	}

	public Integer getTenorMonth() {
		return tenorMonth;
	}

	public void setTenorMonth(Integer tenorMonth) {
		this.tenorMonth = tenorMonth;
	}

	public double getRoiSystemGenerated() {
		return roiSystemGenerated;
	}

	public void setRoiSystemGenerated(double roiSystemGenerated) {
		this.roiSystemGenerated = roiSystemGenerated;
	}

	public Long getRequestedLoanAmount() {
		return requestedLoanAmount;
	}

	public void setRequestedLoanAmount(Long requestedLoanAmount) {
		this.requestedLoanAmount = requestedLoanAmount;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public Integer getApplicableFOIR() {
		return applicableFOIR;
	}

	public void setApplicableFOIR(Integer applicableFOIR) {
		this.applicableFOIR = applicableFOIR;
	}

	public Integer getApplicableLTV() {
		return applicableLTV;
	}

	public void setApplicableLTV(Integer applicableLTV) {
		this.applicableLTV = applicableLTV;
	}

	public Integer getApplicableLCR() {
		return applicableLCR;
	}

	public void setApplicableLCR(Integer applicableLCR) {
		this.applicableLCR = applicableLCR;
	}

	public Integer geteMIPerLac() {
		return eMIPerLac;
	}

	public void seteMIPerLac(Integer eMIPerLac) {
		this.eMIPerLac = eMIPerLac;
	}

	public String getpSL() {
		return pSL;
	}

	public void setpSL(String pSL) {
		this.pSL = pSL;
	}

	public String getcLSS() {
		return cLSS;
	}

	public void setcLSS(String cLSS) {
		this.cLSS = cLSS;
	}

	public String getInsuranceRequirement() {
		return insuranceRequirement;
	}

	public void setInsuranceRequirement(String insuranceRequirement) {
		this.insuranceRequirement = insuranceRequirement;
	}

	public String getTypeOfROI() {
		return typeOfROI;
	}

	public void setTypeOfROI(String typeOfROI) {
		this.typeOfROI = typeOfROI;
	}

	public String getSpread() {
		return spread;
	}

	public void setSpread(String spread) {
		this.spread = spread;
	}

	public String getProductVariant() {
		return productVariant;
	}

	public void setProductVariant(String productVariant) {
		this.productVariant = productVariant;
	}

	public String getSchemeType() {
		return schemeType;
	}

	public void setSchemeType(String schemeType) {
		this.schemeType = schemeType;
	}

	public String getSchemeVariant() {
		return schemeVariant;
	}

	public void setSchemeVariant(String schemeVariant) {
		this.schemeVariant = schemeVariant;
	}

	public String getEndUse() {
		return endUse;
	}

	public void setEndUse(String endUse) {
		this.endUse = endUse;
	}

	public String getIncomeCriteria() {
		return incomeCriteria;
	}

	public void setIncomeCriteria(String incomeCriteria) {
		this.incomeCriteria = incomeCriteria;
	}

	public String getBaseRate() {
		return baseRate;
	}

	public void setBaseRate(String baseRate) {
		this.baseRate = baseRate;
	}

	public String getMoratoriumPeriod() {
		return moratoriumPeriod;
	}

	public void setMoratoriumPeriod(String moratoriumPeriod) {
		this.moratoriumPeriod = moratoriumPeriod;
	}

	public String getRepaymentMode() {
		return repaymentMode;
	}

	public void setRepaymentMode(String repaymentMode) {
		this.repaymentMode = repaymentMode;
	}

	@Override
	public String toString() {
		return "LoanParameter [dueDay=" + dueDay + ", applicationId=" + applicationId + ", tenorMonth=" + tenorMonth
				+ ", roiSystemGenerated=" + roiSystemGenerated + ", requestedLoanAmount=" + requestedLoanAmount
				+ ", remark=" + remark + ", applicableFOIR=" + applicableFOIR + ", applicableLTV=" + applicableLTV
				+ ", applicableLCR=" + applicableLCR + ", eMIPerLac=" + eMIPerLac + ", productCode=" + productCode
				+ ", pSL=" + pSL + ", cLSS=" + cLSS + ", insuranceRequirement=" + insuranceRequirement + ", typeOfROI="
				+ typeOfROI + ", spread=" + spread + ", productVariant=" + productVariant + ", schemeType=" + schemeType
				+ ", schemeVariant=" + schemeVariant + ", endUse=" + endUse + ", incomeCriteria=" + incomeCriteria
				+ ", baseRate=" + baseRate + ", moratoriumPeriod=" + moratoriumPeriod + ", repaymentMode="
				+ repaymentMode + ", topupamt=" + topupamt + ", topuptenure=" + topuptenure + ", topupenduse="
				+ topupenduse + ", topuproi=" + topuproi + ", isParent=" + isParent + "]";
	}

	public String getDueDay() {
		return dueDay;
	}

	public void setDueDay(String dueDay) {
		this.dueDay = dueDay;
	}

	public String getProductCode() {
		return productCode;
	}

	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	public Boolean getIsParent() {
		return isParent;
	}

	public void setIsParent(Boolean isParent) {
		this.isParent = isParent;
	}

}
