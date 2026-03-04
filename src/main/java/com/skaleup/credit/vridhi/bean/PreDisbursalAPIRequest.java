package com.skaleup.credit.vridhi.bean;

import java.util.ArrayList;
import java.util.List;

public class PreDisbursalAPIRequest {

	private AuthenticationBean AUTHENTICATION;
	private PreDisbursalBasicInfo BASICINFO;
	private List<PreDisbursalApplicantDetailsBean> APPLICANT_DETAILS;
	private List<PreDisbursalAsset> ASSET;
	private PreDisbursalInsurance INSURANCE;
	private PreDisbursalLoanDetails LOAN_DETAILS;

	public PreDisbursalAPIRequest() {
		this.AUTHENTICATION = new AuthenticationBean();
		this.BASICINFO = new PreDisbursalBasicInfo();
		this.APPLICANT_DETAILS = new ArrayList<>();
		this.ASSET = new ArrayList<PreDisbursalAsset>();
		this.INSURANCE = new PreDisbursalInsurance();
		this.LOAN_DETAILS = new PreDisbursalLoanDetails();
	}

	public AuthenticationBean getAUTHENTICATION() {
		return AUTHENTICATION;
	}

	public void setAUTHENTICATION(AuthenticationBean aUTHENTICATION) {
		this.AUTHENTICATION = aUTHENTICATION;
	}

	public PreDisbursalBasicInfo getBASICINFO() {
		return BASICINFO;
	}

	public void setBASICINFO(PreDisbursalBasicInfo bASICINFO) {
		BASICINFO = bASICINFO;
	}

	public List<PreDisbursalApplicantDetailsBean> getAPPLICANT_DETAILS() {
		return APPLICANT_DETAILS;
	}

	public void setAPPLICANT_DETAILS(List<PreDisbursalApplicantDetailsBean> aPPLICANT_DETAILS) {
		APPLICANT_DETAILS = aPPLICANT_DETAILS;
	}

	public List<PreDisbursalAsset> getASSET() {
		return ASSET;
	}

	public void setASSET(List<PreDisbursalAsset> aSSET) {
		ASSET = aSSET;
	}

	public PreDisbursalInsurance getINSURANCE() {
		return INSURANCE;
	}

	public void setINSURANCE(PreDisbursalInsurance iNSURANCE) {
		INSURANCE = iNSURANCE;
	}

	public PreDisbursalLoanDetails getLOAN_DETAILS() {
		return LOAN_DETAILS;
	}

	public void setLOAN_DETAILS(PreDisbursalLoanDetails lOAN_DETAILS) {
		LOAN_DETAILS = lOAN_DETAILS;
	}

}
