package com.skaleup.credit.vridhi.bean;

import java.io.Serializable;

public class OccupationDetailsBRE implements Serializable {

	private static final long serialVersionUID = 1L;
	private String type;
	private boolean isConsidered;
	private Long cashflowIncome;
	private Long consideredIncome;

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public boolean isConsidered() {
		return isConsidered;
	}

	public void setConsidered(boolean isConsidered) {
		this.isConsidered = isConsidered;
	}

	public Long getConsideredIncome() {
		return consideredIncome;
	}

	public void setConsideredIncome(Long consideredIncome) {
		this.consideredIncome = consideredIncome;
	}

	public Long getCashflowIncome() {
		return cashflowIncome;
	}

	public void setCashflowIncome(Long cashflowIncome) {
		this.cashflowIncome = cashflowIncome;
	}

	@Override
	public String toString() {
		return "OccupationDetailsBRE [type=" + type + ", isConsidered=" + isConsidered + ", cashflowIncome="
				+ cashflowIncome + ", consideredIncome=" + consideredIncome + "]";
	}

}
