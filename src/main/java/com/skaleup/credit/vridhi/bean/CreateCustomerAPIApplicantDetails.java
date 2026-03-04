package com.skaleup.credit.vridhi.bean;

import java.util.ArrayList;
import java.util.List;

public class CreateCustomerAPIApplicantDetails {

	private String APPLICANT_CODE;
	private String CONSTITUTION;
	private String CUSTCATEGORY;
	private String CUSTENTITYTYPE;
	private String SALUTATION;
	private String FNAME;
	private String MNAME;
	private String LNAME;
	private String MARITAL_STATUS;
	private String DOB;
	private String GENDER;
	private String NO_OF_DEPENDENTS;
	private String FATHER_FNAME;
	private String FATHER_MNAME;
	private String FATHER_LNAME;
	private String SPOUSE_FNAME;
	private String SPOUSE_MNAME;
	private String SPOUSE_LNAME;
	private String EDUCATIONAL_QUALIFICATION;
	private String RELIGION;
	private String PSL;
	private String SOCIAL_CATEGORY;
	private String DNS_REQUIRED;
	private String DNS_REASON;
	private String PREF_TIME_TO_CALL;
	private String PREF_COMMUNICATION_MODE;
	private String ALIAS;
	private String NAME_AS_PER_AADHAR;
	private String N0_OF_DEPENDENT_CHILDREN;
	private String VOTER_ID;
	private String DRIVING_LICENCE_NO;
	private String PAN_NO;
	private String PASSPORTNO;
	private String TAN_NO;
	private String AADHAR_AS_KYC;
	private String OTHER_NAME;
	private String OTHERS_ID_NUMBER;
	private String SEGMENT;
	private String TYPE_OF_BUSINESS;
	private String CLUSTER;
	private String CLUSTER_DESCRIPTION;
	private String CKYC_ID;
	private String CUSTOMER_CREDIT_INFO;
	private String DATE_OF_INCORPORATION;
	private String REG_NUMBER;
	private String KEY_CONTACT_PERSON;
	private String AUTHORIZED_CAPITAL;
	private String CIN;
	private String GROUP_NAME;
	private String TINNO;
	private String IS_PAN_AVAILABLE;
	private CreateCustomerAPIAuthorizedSign AUTHORISED_SIGN;
	private List<CreateCustomerAPIAddressDetail> ADDRESS_DETAILS;

	public CreateCustomerAPIApplicantDetails() {
		this.APPLICANT_CODE = "";
		this.CONSTITUTION = "";
		this.CUSTCATEGORY = "";
		this.CUSTENTITYTYPE = "";
		this.SALUTATION = "";
		this.FNAME = "";
		this.MNAME = "";
		this.LNAME = "";
		this.MARITAL_STATUS = "";
		this.DOB = "";
		this.GENDER = "";
		this.NO_OF_DEPENDENTS = "";
		this.FATHER_FNAME = "";
		this.FATHER_MNAME = "";
		this.FATHER_LNAME = "";
		this.SPOUSE_FNAME = "";
		this.SPOUSE_MNAME = "";
		this.SPOUSE_LNAME = "";
		this.EDUCATIONAL_QUALIFICATION = "";
		this.RELIGION = "";
		this.PSL = "";
		this.SOCIAL_CATEGORY = "";
		this.DNS_REQUIRED = "";
		this.DNS_REASON = "";
		this.PREF_TIME_TO_CALL = "";
		this.PREF_COMMUNICATION_MODE = "";
		this.ALIAS = "";
		this.NAME_AS_PER_AADHAR = "";
		this.N0_OF_DEPENDENT_CHILDREN = "";
		this.VOTER_ID = "";
		this.DRIVING_LICENCE_NO = "";
		this.PAN_NO = "";
		this.PASSPORTNO = "";
		this.TAN_NO = "";
		this.AADHAR_AS_KYC = "";
		this.OTHER_NAME = "";
		this.OTHERS_ID_NUMBER = "";
		this.SEGMENT = "";
		this.TYPE_OF_BUSINESS = "";
		this.CLUSTER = "";
		this.CLUSTER_DESCRIPTION = "";
		this.CKYC_ID = "";
		this.CUSTOMER_CREDIT_INFO = "";
		this.DATE_OF_INCORPORATION = "";
		this.REG_NUMBER = "";
		this.KEY_CONTACT_PERSON = "";
		this.AUTHORIZED_CAPITAL = "";
		this.CIN = "";
		this.GROUP_NAME = "";
		this.TINNO = "";
		this.IS_PAN_AVAILABLE = "";
		this.AUTHORISED_SIGN = new CreateCustomerAPIAuthorizedSign();
		this.ADDRESS_DETAILS = new ArrayList<>();
	}

	public String getAPPLICANT_CODE() {
		return APPLICANT_CODE;
	}

	public void setAPPLICANT_CODE(String aPPLICANT_CODE) {
		APPLICANT_CODE = aPPLICANT_CODE;
	}

	public String getCONSTITUTION() {
		return CONSTITUTION;
	}

	public void setCONSTITUTION(String cONSTITUTION) {
		CONSTITUTION = cONSTITUTION;
	}

	public String getCUSTCATEGORY() {
		return CUSTCATEGORY;
	}

	public void setCUSTCATEGORY(String cUSTCATEGORY) {
		CUSTCATEGORY = cUSTCATEGORY;
	}

	public String getCUSTENTITYTYPE() {
		return CUSTENTITYTYPE;
	}

	public void setCUSTENTITYTYPE(String cUSTENTITYTYPE) {
		CUSTENTITYTYPE = cUSTENTITYTYPE;
	}

	public String getSALUTATION() {
		return SALUTATION;
	}

	public void setSALUTATION(String sALUTATION) {
		SALUTATION = sALUTATION;
	}

	public String getFNAME() {
		return FNAME;
	}

	public void setFNAME(String fNAME) {
		FNAME = fNAME;
	}

	public String getMNAME() {
		return MNAME;
	}

	public void setMNAME(String mNAME) {
		MNAME = mNAME;
	}

	public String getLNAME() {
		return LNAME;
	}

	public void setLNAME(String lNAME) {
		LNAME = lNAME;
	}

	public String getMARITAL_STATUS() {
		return MARITAL_STATUS;
	}

	public void setMARITAL_STATUS(String mARITAL_STATUS) {
		MARITAL_STATUS = mARITAL_STATUS;
	}

	public String getDOB() {
		return DOB;
	}

	public void setDOB(String dOB) {
		DOB = dOB;
	}

	public String getGENDER() {
		return GENDER;
	}

	public void setGENDER(String gENDER) {
		GENDER = gENDER;
	}

	public String getNO_OF_DEPENDENTS() {
		return NO_OF_DEPENDENTS;
	}

	public void setNO_OF_DEPENDENTS(String nO_OF_DEPENDENTS) {
		NO_OF_DEPENDENTS = nO_OF_DEPENDENTS;
	}

	public String getFATHER_FNAME() {
		return FATHER_FNAME;
	}

	public void setFATHER_FNAME(String fATHER_FNAME) {
		FATHER_FNAME = fATHER_FNAME;
	}

	public String getFATHER_MNAME() {
		return FATHER_MNAME;
	}

	public void setFATHER_MNAME(String fATHER_MNAME) {
		FATHER_MNAME = fATHER_MNAME;
	}

	public String getFATHER_LNAME() {
		return FATHER_LNAME;
	}

	public void setFATHER_LNAME(String fATHER_LNAME) {
		FATHER_LNAME = fATHER_LNAME;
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

	public String getPREF_TIME_TO_CALL() {
		return PREF_TIME_TO_CALL;
	}

	public void setPREF_TIME_TO_CALL(String pREF_TIME_TO_CALL) {
		PREF_TIME_TO_CALL = pREF_TIME_TO_CALL;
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

	public String getVOTER_ID() {
		return VOTER_ID;
	}

	public void setVOTER_ID(String vOTER_ID) {
		VOTER_ID = vOTER_ID;
	}

	public String getDRIVING_LICENCE_NO() {
		return DRIVING_LICENCE_NO;
	}

	public void setDRIVING_LICENCE_NO(String dRIVING_LICENCE_NO) {
		DRIVING_LICENCE_NO = dRIVING_LICENCE_NO;
	}

	public String getPAN_NO() {
		return PAN_NO;
	}

	public void setPAN_NO(String pAN_NO) {
		PAN_NO = pAN_NO;
	}

	public String getPASSPORTNO() {
		return PASSPORTNO;
	}

	public void setPASSPORTNO(String pASSPORTNO) {
		PASSPORTNO = pASSPORTNO;
	}

	public String getTAN_NO() {
		return TAN_NO;
	}

	public void setTAN_NO(String tAN_NO) {
		TAN_NO = tAN_NO;
	}

	public String getAADHAR_AS_KYC() {
		return AADHAR_AS_KYC;
	}

	public void setAADHAR_AS_KYC(String aADHAR_AS_KYC) {
		AADHAR_AS_KYC = aADHAR_AS_KYC;
	}

	public String getOTHER_NAME() {
		return OTHER_NAME;
	}

	public void setOTHER_NAME(String oTHER_NAME) {
		OTHER_NAME = oTHER_NAME;
	}

	public String getOTHERS_ID_NUMBER() {
		return OTHERS_ID_NUMBER;
	}

	public void setOTHERS_ID_NUMBER(String oTHERS_ID_NUMBER) {
		OTHERS_ID_NUMBER = oTHERS_ID_NUMBER;
	}

	public String getSEGMENT() {
		return SEGMENT;
	}

	public void setSEGMENT(String sEGMENT) {
		SEGMENT = sEGMENT;
	}

	public String getTYPE_OF_BUSINESS() {
		return TYPE_OF_BUSINESS;
	}

	public void setTYPE_OF_BUSINESS(String tYPE_OF_BUSINESS) {
		TYPE_OF_BUSINESS = tYPE_OF_BUSINESS;
	}

	public String getCLUSTER() {
		return CLUSTER;
	}

	public void setCLUSTER(String cLUSTER) {
		CLUSTER = cLUSTER;
	}

	public String getCLUSTER_DESCRIPTION() {
		return CLUSTER_DESCRIPTION;
	}

	public void setCLUSTER_DESCRIPTION(String cLUSTER_DESCRIPTION) {
		CLUSTER_DESCRIPTION = cLUSTER_DESCRIPTION;
	}

	public String getCKYC_ID() {
		return CKYC_ID;
	}

	public void setCKYC_ID(String cKYC_ID) {
		CKYC_ID = cKYC_ID;
	}

	public String getCUSTOMER_CREDIT_INFO() {
		return CUSTOMER_CREDIT_INFO;
	}

	public void setCUSTOMER_CREDIT_INFO(String cUSTOMER_CREDIT_INFO) {
		CUSTOMER_CREDIT_INFO = cUSTOMER_CREDIT_INFO;
	}

	public String getDATE_OF_INCORPORATION() {
		return DATE_OF_INCORPORATION;
	}

	public void setDATE_OF_INCORPORATION(String dATE_OF_INCORPORATION) {
		DATE_OF_INCORPORATION = dATE_OF_INCORPORATION;
	}

	public String getREG_NUMBER() {
		return REG_NUMBER;
	}

	public void setREG_NUMBER(String rEG_NUMBER) {
		REG_NUMBER = rEG_NUMBER;
	}

	public String getKEY_CONTACT_PERSON() {
		return KEY_CONTACT_PERSON;
	}

	public void setKEY_CONTACT_PERSON(String kEY_CONTACT_PERSON) {
		KEY_CONTACT_PERSON = kEY_CONTACT_PERSON;
	}

	public String getAUTHORIZED_CAPITAL() {
		return AUTHORIZED_CAPITAL;
	}

	public void setAUTHORIZED_CAPITAL(String aUTHORIZED_CAPITAL) {
		AUTHORIZED_CAPITAL = aUTHORIZED_CAPITAL;
	}

	public String getCIN() {
		return CIN;
	}

	public void setCIN(String cIN) {
		CIN = cIN;
	}

	public String getGROUP_NAME() {
		return GROUP_NAME;
	}

	public void setGROUP_NAME(String gROUP_NAME) {
		GROUP_NAME = gROUP_NAME;
	}

	public String getTINNO() {
		return TINNO;
	}

	public void setTINNO(String tINNO) {
		TINNO = tINNO;
	}

	public String getIS_PAN_AVAILABLE() {
		return IS_PAN_AVAILABLE;
	}

	public void setIS_PAN_AVAILABLE(String iS_PAN_AVAILABLE) {
		IS_PAN_AVAILABLE = iS_PAN_AVAILABLE;
	}

	public CreateCustomerAPIAuthorizedSign getAUTHORISED_SIGN() {
		return AUTHORISED_SIGN;
	}

	public void setAUTHORISED_SIGN(CreateCustomerAPIAuthorizedSign aUTHORISED_SIGN) {
		AUTHORISED_SIGN = aUTHORISED_SIGN;
	}

	public List<CreateCustomerAPIAddressDetail> getADDRESS_DETAILS() {
		return ADDRESS_DETAILS;
	}

	public void setADDRESS_DETAILS(List<CreateCustomerAPIAddressDetail> aDDRESS_DETAILS) {
		ADDRESS_DETAILS = aDDRESS_DETAILS;
	}

}
