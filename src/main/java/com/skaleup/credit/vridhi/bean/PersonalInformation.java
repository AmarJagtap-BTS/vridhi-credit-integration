package com.skaleup.credit.vridhi.bean;

public class PersonalInformation {

	private String APPLICANT_CODE;
	private String SALUTATION;
	private String MARITAL_STATUS;
	private String NO_OF_DEPENDENTS;
	private String SPOUSE_FNAME;
	private String SPOUSE_MNAME;
	private String SPOUSE_LNAME;
	private String EDUCATIONAL_QUALIFICATION;
	private String RELIGION;
	private String PSL;
	private String SOCIAL_CATEGORY;
	private String DNS_REQUIRED;
	private String DNS_REASON;
	private String PREF_COMMUNICATION_MODE;
	private String ALIAS;
	private String NAME_AS_PER_AADHAR;
	private String N0_OF_DEPENDENT_CHILDREN;

	public String getAPPLICANT_CODE() {
		return APPLICANT_CODE;
	}

	public void setAPPLICANT_CODE(String aPPLICANT_CODE) {
		APPLICANT_CODE = aPPLICANT_CODE;
	}

	public String getSALUTATION() {
		return SALUTATION;
	}

	public void setSALUTATION(String sALUTATION) {
		SALUTATION = sALUTATION;
	}

	public String getMARITAL_STATUS() {
		return MARITAL_STATUS;
	}

	public void setMARITAL_STATUS(String mARITAL_STATUS) {
		MARITAL_STATUS = mARITAL_STATUS;
	}

	public String getNO_OF_DEPENDENTS() {
		return NO_OF_DEPENDENTS;
	}

	public void setNO_OF_DEPENDENTS(String nO_OF_DEPENDENTS) {
		NO_OF_DEPENDENTS = nO_OF_DEPENDENTS;
	}

	public String getSPOUSE_FNAME() {
		return SPOUSE_FNAME;
	}

	public void setSPOUSE_FNAME(String sPOUSE_FNAME) {
		SPOUSE_FNAME = sPOUSE_FNAME;
	}

	public String getSPOUSE_MNAME() {
		return SPOUSE_MNAME;
	}

	public void setSPOUSE_MNAME(String sPOUSE_MNAME) {
		SPOUSE_MNAME = sPOUSE_MNAME;
	}

	public String getSPOUSE_LNAME() {
		return SPOUSE_LNAME;
	}

	public void setSPOUSE_LNAME(String sPOUSE_LNAME) {
		SPOUSE_LNAME = sPOUSE_LNAME;
	}

	public String getEDUCATIONAL_QUALIFICATION() {
		return EDUCATIONAL_QUALIFICATION;
	}

	public void setEDUCATIONAL_QUALIFICATION(String eDUCATIONAL_QUALIFICATION) {
		EDUCATIONAL_QUALIFICATION = eDUCATIONAL_QUALIFICATION;
	}

	public String getRELIGION() {
		return RELIGION;
	}

	public void setRELIGION(String rELIGION) {
		RELIGION = rELIGION;
	}

	public String getPSL() {
		return PSL;
	}

	public void setPSL(String pSL) {
		PSL = pSL;
	}

	public String getSOCIAL_CATEGORY() {
		return SOCIAL_CATEGORY;
	}

	public void setSOCIAL_CATEGORY(String sOCIAL_CATEGORY) {
		SOCIAL_CATEGORY = sOCIAL_CATEGORY;
	}

	public String getDNS_REQUIRED() {
		return DNS_REQUIRED;
	}

	public void setDNS_REQUIRED(String dNS_REQUIRED) {
		DNS_REQUIRED = dNS_REQUIRED;
	}

	public String getDNS_REASON() {
		return DNS_REASON;
	}

	public void setDNS_REASON(String dNS_REASON) {
		DNS_REASON = dNS_REASON;
	}

	public String getPREF_COMMUNICATION_MODE() {
		return PREF_COMMUNICATION_MODE;
	}

	public void setPREF_COMMUNICATION_MODE(String pREF_COMMUNICATION_MODE) {
		PREF_COMMUNICATION_MODE = pREF_COMMUNICATION_MODE;
	}

	public String getALIAS() {
		return ALIAS;
	}

	public void setALIAS(String aLIAS) {
		ALIAS = aLIAS;
	}

	public String getNAME_AS_PER_AADHAR() {
		return NAME_AS_PER_AADHAR;
	}

	public void setNAME_AS_PER_AADHAR(String nAME_AS_PER_AADHAR) {
		NAME_AS_PER_AADHAR = nAME_AS_PER_AADHAR;
	}

	public String getN0_OF_DEPENDENT_CHILDREN() {
		return N0_OF_DEPENDENT_CHILDREN;
	}

	public void setN0_OF_DEPENDENT_CHILDREN(String n0_OF_DEPENDENT_CHILDREN) {
		N0_OF_DEPENDENT_CHILDREN = n0_OF_DEPENDENT_CHILDREN;
	}

	@Override
	public String toString() {
		return "PersonalInformation [APPLICANT_CODE=" + APPLICANT_CODE + ", SALUTATION=" + SALUTATION
				+ ", MARITAL_STATUS=" + MARITAL_STATUS + ", NO_OF_DEPENDENTS=" + NO_OF_DEPENDENTS + ", SPOUSE_FNAME="
				+ SPOUSE_FNAME + ", SPOUSE_MNAME=" + SPOUSE_MNAME + ", SPOUSE_LNAME=" + SPOUSE_LNAME
				+ ", EDUCATIONAL_QUALIFICATION=" + EDUCATIONAL_QUALIFICATION + ", RELIGION=" + RELIGION + ", PSL=" + PSL
				+ ", SOCIAL_CATEGORY=" + SOCIAL_CATEGORY + ", DNS_REQUIRED=" + DNS_REQUIRED + ", DNS_REASON="
				+ DNS_REASON + ", PREF_COMMUNICATION_MODE=" + PREF_COMMUNICATION_MODE + ", ALIAS=" + ALIAS
				+ ", NAME_AS_PER_AADHAR=" + NAME_AS_PER_AADHAR + ", N0_OF_DEPENDENT_CHILDREN="
				+ N0_OF_DEPENDENT_CHILDREN + "]";
	}

}
