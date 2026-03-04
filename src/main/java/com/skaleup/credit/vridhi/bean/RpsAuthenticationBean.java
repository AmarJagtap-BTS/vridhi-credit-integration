package com.skaleup.credit.vridhi.bean;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RpsAuthenticationBean {

	@JsonProperty("APP_NAME")
	private String APP_NAME;

	@JsonProperty("APP_PASS")
	private String APP_PASS;

	@JsonProperty("IPADDRESS")
	private String IPADDRESS;

	@JsonProperty("DEVICE_ID")
	private String DEVICE_ID;

	@JsonProperty("LONGITUDE")
	private String LONGITUDE;

	@JsonProperty("LATITUDE")
	private String LATITUDE;

	@JsonProperty("UNIQUE_REQUEST_ID")
	private String UNIQUE_REQUEST_ID;

	@JsonProperty("USER_ID")
	private String USER_ID;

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

	public String getUSER_ID() {
		return USER_ID;
	}

	public void setUSER_ID(String uSER_ID) {
		USER_ID = uSER_ID;
	}

}
