package com.skaleup.credit.vridhi.bean;

import java.util.List;

public class PersonalInsuranceResponseBean {
	
	private String status;
	
	private String message;
	
	private List<PersonalInsuranceResponseDetails> personalInsuranceDetails;

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public List<PersonalInsuranceResponseDetails> getPersonalInsuranceDetails() {
		return personalInsuranceDetails;
	}

	public void setPersonalInsuranceDetails(List<PersonalInsuranceResponseDetails> personalInsuranceDetails) {
		this.personalInsuranceDetails = personalInsuranceDetails;
	}

	@Override
	public String toString() {
		return "PersonalInsuranceResponseBean [status=" + status + ", message=" + message
				+ ", personalInsuranceDetails=" + personalInsuranceDetails + "]";
	}
	
}
