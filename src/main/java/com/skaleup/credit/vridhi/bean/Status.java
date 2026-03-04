package com.skaleup.credit.vridhi.bean;

public class Status {

	String preDisbursal;
	String disbursal;

	public String getPreDisbursal() {
		return preDisbursal;
	}

	public void setPreDisbursal(String preDisbursal) {
		this.preDisbursal = preDisbursal;
	}

	public String getDisbursal() {
		return disbursal;
	}

	public void setDisbursal(String disbursal) {
		this.disbursal = disbursal;
	}

	@Override
	public String toString() {
		return "Status [preDisbursal=" + preDisbursal + ", disbursal=" + disbursal + "]";
	}

}
