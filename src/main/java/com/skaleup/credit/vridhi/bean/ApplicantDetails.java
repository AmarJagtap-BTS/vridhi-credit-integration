package com.skaleup.credit.vridhi.bean;

import java.util.List;

public class ApplicantDetails {

	private PersonalInformation PERSONAL_INFORMATION;
	private IdentificationInformation IDENTIFICATION_INFORMATION;
	private AuthorisedSign AUTHORISED_SIGN;
	private List<AddressDetails> ADDRESS_DETAILS;
	private List<FinancialDetails> FINANCIAL_DETAILS;

	public PersonalInformation getPERSONAL_INFORMATION() {
		return PERSONAL_INFORMATION;
	}

	public void setPERSONAL_INFORMATION(PersonalInformation pERSONAL_INFORMATION) {
		PERSONAL_INFORMATION = pERSONAL_INFORMATION;
	}

	public IdentificationInformation getIDENTIFICATION_INFORMATION() {
		return IDENTIFICATION_INFORMATION;
	}

	public void setIDENTIFICATION_INFORMATION(IdentificationInformation iDENTIFICATION_INFORMATION) {
		IDENTIFICATION_INFORMATION = iDENTIFICATION_INFORMATION;
	}

	public AuthorisedSign getAUTHORISED_SIGN() {
		return AUTHORISED_SIGN;
	}

	public void setAUTHORISED_SIGN(AuthorisedSign aUTHORISED_SIGN) {
		AUTHORISED_SIGN = aUTHORISED_SIGN;
	}

	public List<AddressDetails> getADDRESS_DETAILS() {
		return ADDRESS_DETAILS;
	}

	public void setADDRESS_DETAILS(List<AddressDetails> aDDRESS_DETAILS) {
		ADDRESS_DETAILS = aDDRESS_DETAILS;
	}

	public List<FinancialDetails> getFINANCIAL_DETAILS() {
		return FINANCIAL_DETAILS;
	}

	public void setFINANCIAL_DETAILS(List<FinancialDetails> fINANCIAL_DETAILS) {
		FINANCIAL_DETAILS = fINANCIAL_DETAILS;
	}

	@Override
	public String toString() {
		return "ApplicantDetails [PERSONAL_INFORMATION=" + PERSONAL_INFORMATION + ", IDENTIFICATION_INFORMATION="
				+ IDENTIFICATION_INFORMATION + ", AUTHORISED_SIGN=" + AUTHORISED_SIGN + ", ADDRESS_DETAILS="
				+ ADDRESS_DETAILS + ", FINANCIAL_DETAILS=" + FINANCIAL_DETAILS + "]";
	}

}
