package com.skaleup.credit.vridhi.bean;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonAutoDetect(fieldVisibility = Visibility.ANY, getterVisibility = Visibility.ANY, setterVisibility = Visibility.ANY)
public class GetEmiDetailsResponseBean {
	
	
	private String STATUS;
	
	private String MESSAGE;
	
	private String PRPSPECT_CODE;
	
	private String DUE_CHARGES;
	
	private List<OverdueEmiResBean> OVERDUE_EMI;
	
	private List<NextEmiResBean> NEXT_EMI;
	
	private List<OtherOverdueChargesResBean> OTHER_OVERDUE_CHARGES;
	
	@JsonProperty("status")
	public String getSTATUS() {
		return STATUS;
	}
	public void setSTATUS(String sTATUS) {
		STATUS = sTATUS;
	}
	
	@JsonProperty("message")
	public String getMESSAGE() {
		return MESSAGE;
	}
	public void setMESSAGE(String mESSAGE) {
		MESSAGE = mESSAGE;
	}
	
	@JsonProperty("due_CHARGES")
	public String getDUE_CHARGES() {
		return DUE_CHARGES;
	}
	public void setDUE_CHARGES(String dUE_CHARGES) {
		DUE_CHARGES = dUE_CHARGES;
	}
	
	@JsonProperty("overdue_EMI")
	public List<OverdueEmiResBean> getOVERDUE_EMI() {
		return OVERDUE_EMI;
	}
	public void setOVERDUE_EMI(List<OverdueEmiResBean> oVERDUE_EMI) {
		OVERDUE_EMI = oVERDUE_EMI;
	}
	
	@JsonProperty("next_EMI")
	public List<NextEmiResBean> getNEXT_EMI() {
		return NEXT_EMI;
	}
	public void setNEXT_EMI(List<NextEmiResBean> nEXT_EMI) {
		NEXT_EMI = nEXT_EMI;
	}
	
	@JsonProperty("other_OVERDUE_CHARGES")
	public List<OtherOverdueChargesResBean> getOTHER_OVERDUE_CHARGES() {
		return OTHER_OVERDUE_CHARGES;
	}
	public void setOTHER_OVERDUE_CHARGES(List<OtherOverdueChargesResBean> oTHER_OVERDUE_CHARGES) {
		OTHER_OVERDUE_CHARGES = oTHER_OVERDUE_CHARGES;
	}
	
	@JsonProperty("prpspect_CODE")
	public String getPRPSPECT_CODE() {
		return PRPSPECT_CODE;
	}
	public void setPRPSPECT_CODE(String pRPSPECT_CODE) {
		PRPSPECT_CODE = pRPSPECT_CODE;
	}
	@Override
	public String toString() {
		return "GetEmiDetailsResponseBean [STATUS=" + STATUS + ", MESSAGE=" + MESSAGE + ", PRPSPECT_CODE="
				+ PRPSPECT_CODE + ", DUE_CHARGES=" + DUE_CHARGES + ", OVERDUE_EMI=" + OVERDUE_EMI + ", NEXT_EMI="
				+ NEXT_EMI + ", OTHER_OVERDUE_CHARGES=" + OTHER_OVERDUE_CHARGES + "]";
	}
	
	

	
	
	

}