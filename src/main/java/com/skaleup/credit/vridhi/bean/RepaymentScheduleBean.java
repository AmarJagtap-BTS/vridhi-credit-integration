package com.skaleup.credit.vridhi.bean;

import java.math.BigDecimal;

public class RepaymentScheduleBean {

	private String BRANCH;
	private String CURRENCY;
	private Long TENURE;
	private Long ASSET_VALUE;
	private String STATE;
	private String CITY;
	private String CUSTOMER_NAME;
	private String AGREEMENT_NO;
	private Long ADVANCE_EMI;
	private String LOAN_TYPE;
	private String FREQUENCY;
	private BigDecimal NET_DISBURSED_AMOUNT;
	private String AGREEMENT_DATE;
	private BigDecimal INTEREST_RATE;
	private String TOTAL_INSTALLMENT;
	private BigDecimal AMOUNT_FINANCED;

	public String getBRANCH() {
		return BRANCH;
	}

	public void setBRANCH(String bRANCH) {
		BRANCH = bRANCH;
	}

	public String getCURRENCY() {
		return CURRENCY;
	}

	public void setCURRENCY(String cURRENCY) {
		CURRENCY = cURRENCY;
	}

	public Long getTENURE() {
		return TENURE;
	}

	public void setTENURE(Long tENURE) {
		TENURE = tENURE;
	}

	public Long getASSET_VALUE() {
		return ASSET_VALUE;
	}

	public void setASSET_VALUE(Long aSSET_VALUE) {
		ASSET_VALUE = aSSET_VALUE;
	}

	public String getSTATE() {
		return STATE;
	}

	public void setSTATE(String sTATE) {
		STATE = sTATE;
	}

	public String getCITY() {
		return CITY;
	}

	public void setCITY(String cITY) {
		CITY = cITY;
	}

	public String getCUSTOMER_NAME() {
		return CUSTOMER_NAME;
	}

	public void setCUSTOMER_NAME(String cUSTOMER_NAME) {
		CUSTOMER_NAME = cUSTOMER_NAME;
	}

	public String getAGREEMENT_NO() {
		return AGREEMENT_NO;
	}

	public void setAGREEMENT_NO(String aGREEMENT_NO) {
		AGREEMENT_NO = aGREEMENT_NO;
	}

	public Long getADVANCE_EMI() {
		return ADVANCE_EMI;
	}

	public void setADVANCE_EMI(Long aDVANCE_EMI) {
		ADVANCE_EMI = aDVANCE_EMI;
	}

	public String getLOAN_TYPE() {
		return LOAN_TYPE;
	}

	public void setLOAN_TYPE(String lOAN_TYPE) {
		LOAN_TYPE = lOAN_TYPE;
	}

	public String getFREQUENCY() {
		return FREQUENCY;
	}

	public void setFREQUENCY(String fREQUENCY) {
		FREQUENCY = fREQUENCY;
	}

	public BigDecimal getNET_DISBURSED_AMOUNT() {
		return NET_DISBURSED_AMOUNT;
	}

	public void setNET_DISBURSED_AMOUNT(BigDecimal nET_DISBURSED_AMOUNT) {
		NET_DISBURSED_AMOUNT = nET_DISBURSED_AMOUNT;
	}

	public String getAGREEMENT_DATE() {
		return AGREEMENT_DATE;
	}

	public void setAGREEMENT_DATE(String aGREEMENT_DATE) {
		AGREEMENT_DATE = aGREEMENT_DATE;
	}

	public BigDecimal getINTEREST_RATE() {
		return INTEREST_RATE;
	}

	public void setINTEREST_RATE(BigDecimal iNTEREST_RATE) {
		INTEREST_RATE = iNTEREST_RATE;
	}

	public String getTOTAL_INSTALLMENT() {
		return TOTAL_INSTALLMENT;
	}

	public void setTOTAL_INSTALLMENT(String tOTAL_INSTALLMENT) {
		TOTAL_INSTALLMENT = tOTAL_INSTALLMENT;
	}

	public BigDecimal getAMOUNT_FINANCED() {
		return AMOUNT_FINANCED;
	}

	public void setAMOUNT_FINANCED(BigDecimal aMOUNT_FINANCED) {
		AMOUNT_FINANCED = aMOUNT_FINANCED;
	}

}
