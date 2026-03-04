package com.skaleup.credit.vridhi.bean;

import java.util.List;

public class CustomerDetailsApiResponse {

	private String STATUS;
	private String MESSAGE;
	private List<CustomerDetailsApiPersonalInfo> PERSONALINFO;
	private List<CustomerDetailsApiAddress> RES_ADDRESS;
	private List<CustomerDetailsApiAddress> PER_ADDRESS;
	private List<CustomerDetailsApiAddress> OFF_ADDRESS;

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

	public List<CustomerDetailsApiPersonalInfo> getPERSONALINFO() {
		return PERSONALINFO;
	}

	public void setPERSONALINFO(List<CustomerDetailsApiPersonalInfo> pERSONALINFO) {
		PERSONALINFO = pERSONALINFO;
	}

	public List<CustomerDetailsApiAddress> getRES_ADDRESS() {
		return RES_ADDRESS;
	}

	public void setRES_ADDRESS(List<CustomerDetailsApiAddress> rES_ADDRESS) {
		RES_ADDRESS = rES_ADDRESS;
	}

	public List<CustomerDetailsApiAddress> getPER_ADDRESS() {
		return PER_ADDRESS;
	}

	public void setPER_ADDRESS(List<CustomerDetailsApiAddress> pER_ADDRESS) {
		PER_ADDRESS = pER_ADDRESS;
	}

	public List<CustomerDetailsApiAddress> getOFF_ADDRESS() {
		return OFF_ADDRESS;
	}

	public void setOFF_ADDRESS(List<CustomerDetailsApiAddress> oFF_ADDRESS) {
		OFF_ADDRESS = oFF_ADDRESS;
	}

}
