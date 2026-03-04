package com.skaleup.credit.vridhi.bean;

import java.io.Serializable;
import java.util.ArrayList;

import com.fasterxml.jackson.annotation.JsonProperty;

public class FinicialHealthResponseBean implements Serializable{
	
	
    public String STATUS;

    public String MESSAGE;
	
    public ArrayList<ExposureSummary> EXPOSURE_SUMMARY;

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

	public ArrayList<ExposureSummary> getEXPOSURE_SUMMARY() {
		return EXPOSURE_SUMMARY;
	}

	public void setEXPOSURE_SUMMARY(ArrayList<ExposureSummary> eXPOSURE_SUMMARY) {
		EXPOSURE_SUMMARY = eXPOSURE_SUMMARY;
	}

	@Override
	public String toString() {
		return "FinicialHealthResponseBean [STATUS=" + STATUS + ", MESSAGE=" + MESSAGE + ", EXPOSURE_SUMMARY="
				+ EXPOSURE_SUMMARY + "]";
	}

	

	
	
	
}
