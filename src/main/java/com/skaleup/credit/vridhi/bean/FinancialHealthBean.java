package com.skaleup.credit.vridhi.bean;

public class FinancialHealthBean {
	
	private ApplicationInformationBean applicationInformationBean;
	private AuthenticationBean AUTHENTICATION;
	
	private ProspectCode BASICINFO ;

	public AuthenticationBean getAUTHENTICATION() {
		return AUTHENTICATION;
	}

	public void setAUTHENTICATION(AuthenticationBean aUTHENTICATION) {
		AUTHENTICATION = aUTHENTICATION;
	}

	public ProspectCode getBASICINFO() {
		return BASICINFO;
	}

	public void setBASICINFO(ProspectCode bASICINFO) {
		BASICINFO = bASICINFO;
	}

	public ApplicationInformationBean getApplicationInformationBean() {
		return applicationInformationBean;
	}

	public void setApplicationInformationBean(ApplicationInformationBean applicationInformationBean) {
		this.applicationInformationBean = applicationInformationBean;
	}

	@Override
	public String toString() {
		return "FinicialHealthBean [AUTHENTICATION=" + AUTHENTICATION + ", BASICINFO=" + BASICINFO + "]";
	}
	
	

}
