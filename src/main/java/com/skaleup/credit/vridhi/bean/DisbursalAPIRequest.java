package com.skaleup.credit.vridhi.bean;

import java.util.ArrayList;
import java.util.List;

public class DisbursalAPIRequest {

	private AuthenticationBean AUTHENTICATION;
	private PreDisbursalBasicInfo BASICINFO;
	private List<DisbursalSchedule> DISBURSAL_SCHEDULE;
	private List<DisbursalInterestRateSchedule> INTEREST_RATE_SCHEDULE;
	private List<DisbursalCharges> CHARGES;
	private TranchDisbursalSchedule TRANCHE_DISBURSAL_SCHEDULE;
	private DisbursalDetails DISBURSAL_DTL;
	private List<DisbursalDecisionInfo> DISBURSAL_DECISION_INFO;

	public DisbursalAPIRequest() {
		this.AUTHENTICATION = new AuthenticationBean();
		this.BASICINFO = new PreDisbursalBasicInfo();
		this.DISBURSAL_SCHEDULE = new ArrayList<>();
		this.INTEREST_RATE_SCHEDULE = new ArrayList<>();
		this.CHARGES = new ArrayList<>();
		this.TRANCHE_DISBURSAL_SCHEDULE = new TranchDisbursalSchedule();
		this.DISBURSAL_DTL = new DisbursalDetails();
		this.DISBURSAL_DECISION_INFO = new ArrayList<>();
	}

	public AuthenticationBean getAUTHENTICATION() {
		return AUTHENTICATION;
	}

	public void setAUTHENTICATION(AuthenticationBean aUTHENTICATION) {
		AUTHENTICATION = aUTHENTICATION;
	}

	public PreDisbursalBasicInfo getBASICINFO() {
		return BASICINFO;
	}

	public void setBASICINFO(PreDisbursalBasicInfo bASICINFO) {
		BASICINFO = bASICINFO;
	}

	public List<DisbursalSchedule> getDISBURSAL_SCHEDULE() {
		return DISBURSAL_SCHEDULE;
	}

	public void setDISBURSAL_SCHEDULE(List<DisbursalSchedule> dISBURSAL_SCHEDULE) {
		DISBURSAL_SCHEDULE = dISBURSAL_SCHEDULE;
	}

	public List<DisbursalInterestRateSchedule> getINTEREST_RATE_SCHEDULE() {
		return INTEREST_RATE_SCHEDULE;
	}

	public void setINTEREST_RATE_SCHEDULE(List<DisbursalInterestRateSchedule> iNTEREST_RATE_SCHEDULE) {
		INTEREST_RATE_SCHEDULE = iNTEREST_RATE_SCHEDULE;
	}

	public List<DisbursalCharges> getCHARGES() {
		return CHARGES;
	}

	public void setCHARGES(List<DisbursalCharges> cHARGES) {
		CHARGES = cHARGES;
	}

	public TranchDisbursalSchedule getTRANCHE_DISBURSAL_SCHEDULE() {
		return TRANCHE_DISBURSAL_SCHEDULE;
	}

	public void setTRANCHE_DISBURSAL_SCHEDULE(TranchDisbursalSchedule tRANCHE_DISBURSAL_SCHEDULE) {
		TRANCHE_DISBURSAL_SCHEDULE = tRANCHE_DISBURSAL_SCHEDULE;
	}

	public DisbursalDetails getDISBURSAL_DTL() {
		return DISBURSAL_DTL;
	}

	public void setDISBURSAL_DTL(DisbursalDetails dISBURSAL_DTL) {
		DISBURSAL_DTL = dISBURSAL_DTL;
	}

	public List<DisbursalDecisionInfo> getDISBURSAL_DECISION_INFO() {
		return DISBURSAL_DECISION_INFO;
	}

	public void setDISBURSAL_DECISION_INFO(List<DisbursalDecisionInfo> dISBURSAL_DECISION_INFO) {
		DISBURSAL_DECISION_INFO = dISBURSAL_DECISION_INFO;
	}

}
