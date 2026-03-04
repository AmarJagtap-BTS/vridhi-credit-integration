package com.skaleup.credit.vridhi.bean;

public class AuthenticationBean {

	private String APP_NAME;
	private String APP_PASS;
	private String IPADDRESS;
	private String DEVICE_ID;
	private String LONGITUDE;
	private String LATITUDE;
	private String UNIQUE_REQUEST_ID;
	private String APP_VERSION;
	private String USER_ID;

	public AuthenticationBean() {
		this.APP_NAME = "";
		this.APP_PASS = "";
		this.APP_VERSION = "";
		this.DEVICE_ID = "";
		this.IPADDRESS = "";
		this.LATITUDE = "";
		this.LONGITUDE = "";
		this.UNIQUE_REQUEST_ID = "";
		this.USER_ID = "";
	}

	public String getAPP_NAME() {
		return APP_NAME;
	}

	public void setAPP_NAME(String aPP_NAME) {
		APP_NAME = aPP_NAME;
	}

	public String getAPP_PASS() {
		return APP_PASS;
	}

	public void setAPP_PASS(String aPP_PASS) {
		APP_PASS = aPP_PASS;
	}

	public String getIPADDRESS() {
		return IPADDRESS;
	}

	public void setIPADDRESS(String iPADDRESS) {
		IPADDRESS = iPADDRESS;
	}

	public String getDEVICE_ID() {
		return DEVICE_ID;
	}

	public void setDEVICE_ID(String dEVICE_ID) {
		DEVICE_ID = dEVICE_ID;
	}

	public String getLONGITUDE() {
		return LONGITUDE;
	}

	public void setLONGITUDE(String lONGITUDE) {
		LONGITUDE = lONGITUDE;
	}

	public String getLATITUDE() {
		return LATITUDE;
	}

	public void setLATITUDE(String lATITUDE) {
		LATITUDE = lATITUDE;
	}

	public String getUNIQUE_REQUEST_ID() {
		return UNIQUE_REQUEST_ID;
	}

	public void setUNIQUE_REQUEST_ID(String uNIQUE_REQUEST_ID) {
		UNIQUE_REQUEST_ID = uNIQUE_REQUEST_ID;
	}

	public String getAPP_VERSION() {
		return APP_VERSION;
	}

	public void setAPP_VERSION(String aPP_VERSION) {
		APP_VERSION = aPP_VERSION;
	}

	public String getUSER_ID() {
		return USER_ID;
	}

	public void setUSER_ID(String uSER_ID) {
		USER_ID = uSER_ID;
	}

	@Override
	public String toString() {
		return "AuthenticationBean [APP_NAME=" + APP_NAME + ", APP_PASS=" + APP_PASS + ", IPADDRESS=" + IPADDRESS
				+ ", DEVICE_ID=" + DEVICE_ID + ", LONGITUDE=" + LONGITUDE + ", LATITUDE=" + LATITUDE
				+ ", UNIQUE_REQUEST_ID=" + UNIQUE_REQUEST_ID + ", APP_VERSION=" + APP_VERSION + ", USER_ID=" + USER_ID
				+ "]";
	}

}
