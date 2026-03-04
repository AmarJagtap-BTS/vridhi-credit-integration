package com.skaleup.credit.vridhi.bean;

public class RpsBasicInfoBean {

	private String LOAN_AMOUNT;
	private String ROI;
	private String TENOR_MONTHS;
	private String DUE_DAY;
	private String DISBURSAL_DATE;
	private String SCHEME;

	public RpsBasicInfoBean() {
		this.LOAN_AMOUNT = "";
		this.ROI = "";
		this.TENOR_MONTHS = "";
		this.DUE_DAY = "";
		this.DISBURSAL_DATE = "";
		this.SCHEME = "";
	}

	public String getLOAN_AMOUNT() {
		return LOAN_AMOUNT;
	}

	public void setLOAN_AMOUNT(String lOAN_AMOUNT) {
		LOAN_AMOUNT = lOAN_AMOUNT;
	}

	public String getROI() {
		return ROI;
	}

	public void setROI(String rOI) {
		ROI = rOI;
	}

	public String getTENOR_MONTHS() {
		return TENOR_MONTHS;
	}

	public void setTENOR_MONTHS(String tENOR_MONTHS) {
		TENOR_MONTHS = tENOR_MONTHS;
	}

	public String getDUE_DAY() {
		return DUE_DAY;
	}

	public void setDUE_DAY(String dUE_DAY) {
		DUE_DAY = dUE_DAY;
	}

	public String getDISBURSAL_DATE() {
		return DISBURSAL_DATE;
	}

	public void setDISBURSAL_DATE(String dISBURSAL_DATE) {
		DISBURSAL_DATE = dISBURSAL_DATE;
	}

	public String getSCHEME() {
		return SCHEME;
	}

	public void setSCHEME(String sCHEME) {
		SCHEME = sCHEME;
	}

	@Override
	public String toString() {
		return "RpsBasicInfoBean [LOAN_AMOUNT=" + LOAN_AMOUNT + ", ROI=" + ROI + ", TENOR_MONTHS=" + TENOR_MONTHS
				+ ", DUE_DAY=" + DUE_DAY + ", DISBURSAL_DATE=" + DISBURSAL_DATE + ", SCHEME=" + SCHEME + "]";
	}

}
