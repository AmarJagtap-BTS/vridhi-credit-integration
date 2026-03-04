package com.skaleup.credit.vridhi.bean.colending;

import com.fasterxml.jackson.annotation.JsonProperty;

public class FeeDetail {

//	@JsonProperty("insurancedetails")
	private InsuranceDetail insurancedetail;

//	@JsonProperty("mortgagefeedetails")
	private Mortgagefeedetail mortgagefeedetail;
	
	private IMDfeedetail imdfeedetails;

	public InsuranceDetail getInsurancedetail() {
		return insurancedetail;
	}

	public FeeDetail setInsurancedetail(InsuranceDetail insurancedetail) {
		this.insurancedetail = insurancedetail;
		return this;
	}

	public Mortgagefeedetail getMortgagefeedetail() {
		return mortgagefeedetail;
	}

	public FeeDetail setMortgagefeedetail(Mortgagefeedetail mortgagefeedetail) {
		this.mortgagefeedetail = mortgagefeedetail;
		return this;
	}

	public IMDfeedetail getImdfeedetails() {
		return imdfeedetails;
	}

	public void setImdfeedetails(IMDfeedetail imdfeedetails) {
		this.imdfeedetails = imdfeedetails;
	}
	
}
