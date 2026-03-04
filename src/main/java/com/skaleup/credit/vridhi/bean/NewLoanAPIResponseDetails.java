package com.skaleup.credit.vridhi.bean;

public class NewLoanAPIResponseDetails {

	private String STATUS;
	private String MESSAGE;
	private String PROSPECTID;
	private String PROSPECTCODE;
	private String APPLICANTID;
	private String APPLICANTCODE;
	private String RESIADDRESS_ID;
	private String PERMAADDRESS_ID;
	private String OFFADDRESS_ID;
	private String EMPLOYMENTDETAILS_ID;

	public String getSTATUS() {
		return STATUS;
	}

	public void setSTATUS(String sTATUS) {
		STATUS = sTATUS;
	}

	public String getMESSAGE() {
		return MESSAGE;
	}

	public void setMESSAGE(String mESSAGE) {
		MESSAGE = mESSAGE;
	}

	public String getPROSPECTID() {
		return PROSPECTID;
	}

	public void setPROSPECTID(String pROSPECTID) {
		PROSPECTID = pROSPECTID;
	}

	public String getPROSPECTCODE() {
		return PROSPECTCODE;
	}

	public void setPROSPECTCODE(String pROSPECTCODE) {
		PROSPECTCODE = pROSPECTCODE;
	}

	public String getAPPLICANTID() {
		return APPLICANTID;
	}

	public void setAPPLICANTID(String aPPLICANTID) {
		APPLICANTID = aPPLICANTID;
	}

	public String getAPPLICANTCODE() {
		return APPLICANTCODE;
	}

	public void setAPPLICANTCODE(String aPPLICANTCODE) {
		APPLICANTCODE = aPPLICANTCODE;
	}

	public String getRESIADDRESS_ID() {
		return RESIADDRESS_ID;
	}

	public void setRESIADDRESS_ID(String rESIADDRESS_ID) {
		RESIADDRESS_ID = rESIADDRESS_ID;
	}

	public String getPERMAADDRESS_ID() {
		return PERMAADDRESS_ID;
	}

	public void setPERMAADDRESS_ID(String pERMAADDRESS_ID) {
		PERMAADDRESS_ID = pERMAADDRESS_ID;
	}

	public String getOFFADDRESS_ID() {
		return OFFADDRESS_ID;
	}

	public void setOFFADDRESS_ID(String oFFADDRESS_ID) {
		OFFADDRESS_ID = oFFADDRESS_ID;
	}

	public String getEMPLOYMENTDETAILS_ID() {
		return EMPLOYMENTDETAILS_ID;
	}

	public void setEMPLOYMENTDETAILS_ID(String eMPLOYMENTDETAILS_ID) {
		EMPLOYMENTDETAILS_ID = eMPLOYMENTDETAILS_ID;
	}

	@Override
	public String toString() {
		return "ResponseDetails [STATUS=" + STATUS + ", MESSAGE=" + MESSAGE + ", PROSPECTID=" + PROSPECTID
				+ ", PROSPECTCODE=" + PROSPECTCODE + ", APPLICANTID=" + APPLICANTID + ", APPLICANTCODE=" + APPLICANTCODE
				+ ", RESIADDRESS_ID=" + RESIADDRESS_ID + ", PERMAADDRESS_ID=" + PERMAADDRESS_ID + ", OFFADDRESS_ID="
				+ OFFADDRESS_ID + ", EMPLOYMENTDETAILS_ID=" + EMPLOYMENTDETAILS_ID + "]";
	}

}
