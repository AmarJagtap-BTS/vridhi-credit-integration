package com.skaleup.credit.vridhi.bean;

public class IdentificationInformation {

	private String APPLICANT_CODE;
	private String PASSPORTNO;
	private String VOTER_ID;
	private String DRIVING_LICENCE_NO;
	private String PAN_NO;
	private String OTHER_NAME;
	private String OTHERS_ID_NUMBER;
	private String SEGMENT;
	private String TYPE_OF_BUSINESS;
	private String CLUSTER;
	private String COMPANY_NAME;
	private String UDYAM_REG_NO;

	public String getAPPLICANT_CODE() {
		return APPLICANT_CODE;
	}

	public void setAPPLICANT_CODE(String aPPLICANT_CODE) {
		APPLICANT_CODE = aPPLICANT_CODE;
	}

	public String getPASSPORTNO() {
		return PASSPORTNO;
	}

	public void setPASSPORTNO(String pASSPORTNO) {
		PASSPORTNO = pASSPORTNO;
	}

	public String getVOTER_ID() {
		return VOTER_ID;
	}

	public void setVOTER_ID(String vOTER_ID) {
		VOTER_ID = vOTER_ID;
	}

	public String getDRIVING_LICENCE_NO() {
		return DRIVING_LICENCE_NO;
	}

	public void setDRIVING_LICENCE_NO(String dRIVING_LICENCE_NO) {
		DRIVING_LICENCE_NO = dRIVING_LICENCE_NO;
	}

	public String getPAN_NO() {
		return PAN_NO;
	}

	public void setPAN_NO(String pAN_NO) {
		PAN_NO = pAN_NO;
	}

	public String getOTHER_NAME() {
		return OTHER_NAME;
	}

	public void setOTHER_NAME(String oTHER_NAME) {
		OTHER_NAME = oTHER_NAME;
	}

	public String getOTHERS_ID_NUMBER() {
		return OTHERS_ID_NUMBER;
	}

	public void setOTHERS_ID_NUMBER(String oTHERS_ID_NUMBER) {
		OTHERS_ID_NUMBER = oTHERS_ID_NUMBER;
	}

	public String getSEGMENT() {
		return SEGMENT;
	}

	public void setSEGMENT(String sEGMENT) {
		SEGMENT = sEGMENT;
	}

	public String getTYPE_OF_BUSINESS() {
		return TYPE_OF_BUSINESS;
	}

	public void setTYPE_OF_BUSINESS(String tYPE_OF_BUSINESS) {
		TYPE_OF_BUSINESS = tYPE_OF_BUSINESS;
	}

	public String getCLUSTER() {
		return CLUSTER;
	}

	public void setCLUSTER(String cLUSTER) {
		CLUSTER = cLUSTER;
	}

	public String getCOMPANY_NAME() {
		return COMPANY_NAME;
	}

	public void setCOMPANY_NAME(String cOMPANY_NAME) {
		COMPANY_NAME = cOMPANY_NAME;
	}

	public String getUDYAM_REG_NO() {
		return UDYAM_REG_NO;
	}

	public void setUDYAM_REG_NO(String uDYAM_REG_NO) {
		UDYAM_REG_NO = uDYAM_REG_NO;
	}

	@Override
	public String toString() {
		return "IdentificationInformation [APPLICANT_CODE=" + APPLICANT_CODE + ", PASSPORTNO=" + PASSPORTNO
				+ ", VOTER_ID=" + VOTER_ID + ", DRIVING_LICENCE_NO=" + DRIVING_LICENCE_NO + ", PAN_NO=" + PAN_NO
				+ ", OTHER_NAME=" + OTHER_NAME + ", OTHERS_ID_NUMBER=" + OTHERS_ID_NUMBER + ", SEGMENT=" + SEGMENT
				+ ", TYPE_OF_BUSINESS=" + TYPE_OF_BUSINESS + ", CLUSTER=" + CLUSTER + ", COMPANY_NAME=" + COMPANY_NAME
				+ ", UDYAM_REG_NO=" + UDYAM_REG_NO + "]";
	}

}
