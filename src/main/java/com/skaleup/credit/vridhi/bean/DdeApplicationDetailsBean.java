package com.skaleup.credit.vridhi.bean;

import javax.validation.constraints.NotNull;

public class DdeApplicationDetailsBean {

	@NotNull(message = "occupationCode cannot be null")
	private String occupationCode;

	@NotNull(message = "l3prodcode cannot be null")
	private String l3prodcode;

	public String getOccupationCode() {
		return occupationCode;
	}

	public void setOccupationCode(String occupationCode) {
		this.occupationCode = occupationCode;
	}

	public String getL3prodcode() {
		return l3prodcode;
	}

	public void setL3prodcode(String l3prodcode) {
		this.l3prodcode = l3prodcode;
	}

}
