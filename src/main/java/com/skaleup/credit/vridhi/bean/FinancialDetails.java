package com.skaleup.credit.vridhi.bean;

public class FinancialDetails {

	private String APPLICANT_CODE;
	private String ACCOUNT_TYPE;
	private String BENEFICIARY_NAME;
	private String ACCOUNT_NUMBER;
	private String IFSC_CODE;;
	private String BANKING_SINCE_MONTHS;
	private String COMPUTATION_FLAG;
	private String NACH_STATUS;

	public String getAPPLICANT_CODE() {
		return APPLICANT_CODE;
	}

	public void setAPPLICANT_CODE(String aPPLICANT_CODE) {
		APPLICANT_CODE = aPPLICANT_CODE;
	}

	public String getACCOUNT_TYPE() {
		return ACCOUNT_TYPE;
	}

	public void setACCOUNT_TYPE(String aCCOUNT_TYPE) {
		ACCOUNT_TYPE = aCCOUNT_TYPE;
	}

	public String getBENEFICIARY_NAME() {
		return BENEFICIARY_NAME;
	}

	public void setBENEFICIARY_NAME(String bENEFICIARY_NAME) {
		BENEFICIARY_NAME = bENEFICIARY_NAME;
	}

	public String getACCOUNT_NUMBER() {
		return ACCOUNT_NUMBER;
	}

	public void setACCOUNT_NUMBER(String aCCOUNT_NUMBER) {
		ACCOUNT_NUMBER = aCCOUNT_NUMBER;
	}

	public String getIFSC_CODE() {
		return IFSC_CODE;
	}

	public void setIFSC_CODE(String iFSC_CODE) {
		IFSC_CODE = iFSC_CODE;
	}

	public String getBANKING_SINCE_MONTHS() {
		return BANKING_SINCE_MONTHS;
	}

	public void setBANKING_SINCE_MONTHS(String bANKING_SINCE_MONTHS) {
		BANKING_SINCE_MONTHS = bANKING_SINCE_MONTHS;
	}

	public String getCOMPUTATION_FLAG() {
		return COMPUTATION_FLAG;
	}

	public void setCOMPUTATION_FLAG(String cOMPUTATION_FLAG) {
		COMPUTATION_FLAG = cOMPUTATION_FLAG;
	}

	public String getNACH_STATUS() {
		return NACH_STATUS;
	}

	public void setNACH_STATUS(String nACH_STATUS) {
		NACH_STATUS = nACH_STATUS;
	}

	@Override
	public String toString() {
		return "FinancialDetails [APPLICANT_CODE=" + APPLICANT_CODE + ", ACCOUNT_TYPE=" + ACCOUNT_TYPE
				+ ", BENEFICIARY_NAME=" + BENEFICIARY_NAME + ", ACCOUNT_NUMBER=" + ACCOUNT_NUMBER + ", IFSC_CODE="
				+ IFSC_CODE + ", BANKING_SINCE_MONTHS=" + BANKING_SINCE_MONTHS + ", COMPUTATION_FLAG="
				+ COMPUTATION_FLAG + ", NACH_STATUS=" + NACH_STATUS + "]";
	}

}
