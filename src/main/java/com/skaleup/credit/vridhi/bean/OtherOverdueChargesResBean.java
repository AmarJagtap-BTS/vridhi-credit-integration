package com.skaleup.credit.vridhi.bean;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;

@JsonAutoDetect(fieldVisibility = Visibility.ANY, getterVisibility = Visibility.ANY, setterVisibility = Visibility.ANY)
public class OtherOverdueChargesResBean {
	
	private Double CHARGE_AMOUNT;
	private String CHARGENAME;

	@JsonProperty("charge_AMOUNT")
	public Double getCHARGE_AMOUNT() {
		return CHARGE_AMOUNT;
	}

	public void setCHARGE_AMOUNT(Double CHARGE_AMOUNT) {
		this.CHARGE_AMOUNT = CHARGE_AMOUNT;
	}

	@JsonProperty("chargename")
	public String getCHARGENAME() {
		return CHARGENAME;
	}

	public void setCHARGENAME(String CHARGENAME) {
		this.CHARGENAME = CHARGENAME;
	}

	@Override
	public String toString() {
		return "OtherOverdueChargesResBean [CHARGE_AMOUNT=" + CHARGE_AMOUNT + ", CHARGENAME=" + CHARGENAME + "]";
	}

}
