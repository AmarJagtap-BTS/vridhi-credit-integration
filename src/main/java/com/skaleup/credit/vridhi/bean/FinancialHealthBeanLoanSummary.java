package com.skaleup.credit.vridhi.bean;

public class FinancialHealthBeanLoanSummary {
	
	private ApplicationInformationBean applicationInformationBean;
	private AuthenticationBean AUTHENTICATION;
	
	private ProspectCodeLoanSummary BASICINFO ;

	public ProspectCodeLoanSummary getBASICINFO() {
		return BASICINFO;
	}

	public void setBASICINFO(ProspectCodeLoanSummary bASICINFO) {
		BASICINFO = bASICINFO;
	}

	public AuthenticationBean getAUTHENTICATION() {
		return AUTHENTICATION;
	}

	public void setAUTHENTICATION(AuthenticationBean aUTHENTICATION) {
		AUTHENTICATION = aUTHENTICATION;
	}

	

	public ApplicationInformationBean getApplicationInformationBean() {
		return applicationInformationBean;
	}

	public void setApplicationInformationBean(ApplicationInformationBean applicationInformationBean) {
		this.applicationInformationBean = applicationInformationBean;
	}

	@Override
	public String toString() {
		return "FinancialHealthBeanLoanSummary [applicationInformationBean=" + applicationInformationBean
				+ ", AUTHENTICATION=" + AUTHENTICATION + ", BASICINFO=" + BASICINFO + "]";
	}

	

}
