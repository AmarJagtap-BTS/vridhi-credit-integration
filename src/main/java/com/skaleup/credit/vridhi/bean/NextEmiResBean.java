package com.skaleup.credit.vridhi.bean;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;

@JsonAutoDetect(fieldVisibility = Visibility.ANY, getterVisibility = Visibility.ANY, setterVisibility = Visibility.ANY)
public class NextEmiResBean {
	
	private Double INSURANCE_PRINCIPAL;
	
	private String DUE_DATE;
	
	private Double PRINCIPAL; 
	
	private Double PRE_EMI;
	
	private Double INSURANCE_PRE_EMI;
	
	private Double INSURANCE_INTEREST;
	
	private Double INTEREST;
	
	@JsonProperty("insurance_PRINCIPAL")
	public Double getINSURANCE_PRINCIPAL() {
		return INSURANCE_PRINCIPAL;
	}
	public void setINSURANCE_PRINCIPAL(Double iNSURANCE_PRINCIPAL) {
		INSURANCE_PRINCIPAL = iNSURANCE_PRINCIPAL;
	}
	
	@JsonProperty("due_DATE")
	public String getDUE_DATE() {
		return DUE_DATE;
	}
	public void setDUE_DATE(String dUE_DATE) {
		DUE_DATE = dUE_DATE;
	}
	
	@JsonProperty("principal")
	public Double getPRINCIPAL() {
		return PRINCIPAL;
	}
	public void setPRINCIPAL(Double pRINCIPAL) {
		PRINCIPAL = pRINCIPAL;
	}
	
	@JsonProperty("pre_EMI")
	public Double getPRE_EMI() {
		return PRE_EMI;
	}
	public void setPRE_EMI(Double pRE_EMI) {
		PRE_EMI = pRE_EMI;
	}
	
	@JsonProperty("insurance_PRE_EMI")
	public Double getINSURANCE_PRE_EMI() {
		return INSURANCE_PRE_EMI;
	}
	public void setINSURANCE_PRE_EMI(Double iNSURANCE_PRE_EMI) {
		INSURANCE_PRE_EMI = iNSURANCE_PRE_EMI;
	}
	
	@JsonProperty("insurance_INTEREST")
	public Double getINSURANCE_INTEREST() {
		return INSURANCE_INTEREST;
	}
	public void setINSURANCE_INTEREST(Double iNSURANCE_INTEREST) {
		INSURANCE_INTEREST = iNSURANCE_INTEREST;
	}
	
	@JsonProperty("interest")
	public Double getINTEREST() {
		return INTEREST;
	}
	public void setINTEREST(Double iNTEREST) {
		INTEREST = iNTEREST;
	}
	@Override
	public String toString() {
		return "NextEmiResBean [INSURANCE_PRINCIPAL=" + INSURANCE_PRINCIPAL + ", DUE_DATE=" + DUE_DATE + ", PRINCIPAL="
				+ PRINCIPAL + ", PRE_EMI=" + PRE_EMI + ", INSURANCE_PRE_EMI=" + INSURANCE_PRE_EMI
				+ ", INSURANCE_INTEREST=" + INSURANCE_INTEREST + ", INTEREST=" + INTEREST + "]";
	}
	
	
	
	
}
