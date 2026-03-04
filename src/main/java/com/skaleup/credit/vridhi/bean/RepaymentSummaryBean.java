package com.skaleup.credit.vridhi.bean;

import java.math.BigDecimal;

public class RepaymentSummaryBean {
	private String OP_PRINCIPAL;
	private String CL_PRINCIPAL;
	private String DUE_DATE;
	private String PROSPECTCODE;
	private String DUE_TYPE;
	private String PRINCIPAL;
	private Long INSTL_NUM;
	private String INSTL_AMT;
	private BigDecimal RATE_PER;
	private String INTEREST;

	public String getOP_PRINCIPAL() {
		return OP_PRINCIPAL;
	}

	public void setOP_PRINCIPAL(String oP_PRINCIPAL) {
		OP_PRINCIPAL = oP_PRINCIPAL;
	}

	public String getCL_PRINCIPAL() {
		return CL_PRINCIPAL;
	}

	public void setCL_PRINCIPAL(String cL_PRINCIPAL) {
		CL_PRINCIPAL = cL_PRINCIPAL;
	}

	public String getDUE_DATE() {
		return DUE_DATE;
	}

	public void setDUE_DATE(String dUE_DATE) {
		DUE_DATE = dUE_DATE;
	}

	public String getPROSPECTCODE() {
		return PROSPECTCODE;
	}

	public void setPROSPECTCODE(String pROSPECTCODE) {
		PROSPECTCODE = pROSPECTCODE;
	}

	public String getDUE_TYPE() {
		return DUE_TYPE;
	}

	public void setDUE_TYPE(String dUE_TYPE) {
		DUE_TYPE = dUE_TYPE;
	}

	public String getPRINCIPAL() {
		return PRINCIPAL;
	}

	public void setPRINCIPAL(String pRINCIPAL) {
		PRINCIPAL = pRINCIPAL;
	}

	public Long getINSTL_NUM() {
		return INSTL_NUM;
	}

	public void setINSTL_NUM(Long iNSTL_NUM) {
		INSTL_NUM = iNSTL_NUM;
	}

	public String getINSTL_AMT() {
		return INSTL_AMT;
	}

	public void setINSTL_AMT(String iNSTL_AMT) {
		INSTL_AMT = iNSTL_AMT;
	}

	public BigDecimal getRATE_PER() {
		return RATE_PER;
	}

	public void setRATE_PER(BigDecimal rATE_PER) {
		RATE_PER = rATE_PER;
	}

	public String getINTEREST() {
		return INTEREST;
	}

	public void setINTEREST(String iNTEREST) {
		INTEREST = iNTEREST;
	}

}
