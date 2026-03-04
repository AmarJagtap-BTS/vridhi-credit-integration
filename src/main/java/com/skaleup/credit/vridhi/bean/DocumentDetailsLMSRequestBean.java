package com.skaleup.credit.vridhi.bean;

public class DocumentDetailsLMSRequestBean {
	
    private AuthenticationBean AUTHENTICATION;
    
    private ProspeCodeDetailsForDocument BASICINFO ;
    
    

	public AuthenticationBean getAUTHENTICATION() {
		return AUTHENTICATION;
	}

	public void setAUTHENTICATION(AuthenticationBean aUTHENTICATION) {
		AUTHENTICATION = aUTHENTICATION;
	}

	public ProspeCodeDetailsForDocument getBASICINFO() {
		return BASICINFO;
	}

	public void setBASICINFO(ProspeCodeDetailsForDocument bASICINFO) {
		BASICINFO = bASICINFO;
	}

	@Override
	public String toString() {
		return "DocumentDetailsLMSRequestBean [AUTHENTICATION=" + AUTHENTICATION + ", BASICINFO=" + BASICINFO + "]";
	}


}
