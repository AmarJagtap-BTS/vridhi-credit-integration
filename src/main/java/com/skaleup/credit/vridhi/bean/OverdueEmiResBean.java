package com.skaleup.credit.vridhi.bean;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;

@JsonAutoDetect(fieldVisibility = Visibility.ANY, getterVisibility = Visibility.ANY, setterVisibility = Visibility.ANY)
public class OverdueEmiResBean {
	
	private String DUE_DATE;
	
	private Double OVERDUE_PRINCIPAL;
	
	private Double OVERDUE_INSURANCE_PRINCIPAL;
	
	private Double OVERDUE_INTEREST;
	
	private Double OVERDUE_INSURANCE_PRE_EMI;
	
	private Double OVERDUE_INSURANCE_INTEREST;
	
	private Double OVERDUE_PRE_EMI;
	
	@JsonProperty("due_DATE")
	public String getDUE_DATE() {
		return DUE_DATE;
	}
	public void setDUE_DATE(String dUE_DATE) {
		DUE_DATE = dUE_DATE;
	}
	
	@JsonProperty("overdue_PRINCIPAL")
	public Double getOVERDUE_PRINCIPAL() {
		return OVERDUE_PRINCIPAL;
	}
	public void setOVERDUE_PRINCIPAL(Double oVERDUE_PRINCIPAL) {
		OVERDUE_PRINCIPAL = oVERDUE_PRINCIPAL;
	}
	
	@JsonProperty("overdue_INSURANCE_PRINCIPAL")
	public Double getOVERDUE_INSURANCE_PRINCIPAL() {
		return OVERDUE_INSURANCE_PRINCIPAL;
	}
	public void setOVERDUE_INSURANCE_PRINCIPAL(Double oVERDUE_INSURANCE_PRINCIPAL) {
		OVERDUE_INSURANCE_PRINCIPAL = oVERDUE_INSURANCE_PRINCIPAL;
	}
	
	@JsonProperty("overdue_INTEREST")
	public Double getOVERDUE_INTEREST() {
		return OVERDUE_INTEREST;
	}
	public void setOVERDUE_INTEREST(Double oVERDUE_INTEREST) {
		OVERDUE_INTEREST = oVERDUE_INTEREST;
	}
	
	@JsonProperty("overdue_INSURANCE_PRE_EMI")
	public Double getOVERDUE_INSURANCE_PRE_EMI() {
		return OVERDUE_INSURANCE_PRE_EMI;
	}
	public void setOVERDUE_INSURANCE_PRE_EMI(Double oVERDUE_INSURANCE_PRE_EMI) {
		OVERDUE_INSURANCE_PRE_EMI = oVERDUE_INSURANCE_PRE_EMI;
	}
	
	@JsonProperty("overdue_INSURANCE_INTEREST")
	public Double getOVERDUE_INSURANCE_INTEREST() {
		return OVERDUE_INSURANCE_INTEREST;
	}
	public void setOVERDUE_INSURANCE_INTEREST(Double oVERDUE_INSURANCE_INTEREST) {
		OVERDUE_INSURANCE_INTEREST = oVERDUE_INSURANCE_INTEREST;
	}
	
	@JsonProperty("overdue_PRE_EMI")
	public Double getOVERDUE_PRE_EMI() {
		return OVERDUE_PRE_EMI;
	}
	public void setOVERDUE_PRE_EMI(Double oVERDUE_PRE_EMI) {
		OVERDUE_PRE_EMI = oVERDUE_PRE_EMI;
	}
	@Override
	public String toString() {
		return "OverdueEmiResBean [DUE_DATE=" + DUE_DATE + ", OVERDUE_PRINCIPAL=" + OVERDUE_PRINCIPAL
				+ ", OVERDUE_INSURANCE_PRINCIPAL=" + OVERDUE_INSURANCE_PRINCIPAL + ", OVERDUE_INTEREST="
				+ OVERDUE_INTEREST + ", OVERDUE_INSURANCE_PRE_EMI=" + OVERDUE_INSURANCE_PRE_EMI
				+ ", OVERDUE_INSURANCE_INTEREST=" + OVERDUE_INSURANCE_INTEREST + ", OVERDUE_PRE_EMI=" + OVERDUE_PRE_EMI
				+ "]";
	}
	
	
	
	
	
	
	

}
