package com.skaleup.credit.vridhi.bean;

public class LoanParameterReqEligiblity {

	private String applicationId;

	private Integer tenorMonth;

	private double roiSystemGenerated;

	private Long requestedLoanAmount;

	private String remark;

	private Integer applicableFOIR;

	private Integer applicableLTV;

	private Integer applicableLCR;

	private Integer eMIPerLac;

	public String getApplicationId() {
		return applicationId;
	}

	public void setApplicationId(String applicationId) {
		this.applicationId = applicationId;
	}

	public Integer getTenorMonth() {
		return tenorMonth;
	}

	public void setTenorMonth(Integer tenorMonth) {
		this.tenorMonth = tenorMonth;
	}

	public double getRoiSystemGenerated() {
		return roiSystemGenerated;
	}

	public void setRoiSystemGenerated(double roiSystemGenerated) {
		this.roiSystemGenerated = roiSystemGenerated;
	}

	public Long getRequestedLoanAmount() {
		return requestedLoanAmount;
	}

	public void setRequestedLoanAmount(Long requestedLoanAmount) {
		this.requestedLoanAmount = requestedLoanAmount;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public Integer getApplicableFOIR() {
		return applicableFOIR;
	}

	public void setApplicableFOIR(Integer applicableFOIR) {
		this.applicableFOIR = applicableFOIR;
	}

	public Integer getApplicableLTV() {
		return applicableLTV;
	}

	public void setApplicableLTV(Integer applicableLTV) {
		this.applicableLTV = applicableLTV;
	}

	public Integer getApplicableLCR() {
		return applicableLCR;
	}

	public void setApplicableLCR(Integer applicableLCR) {
		this.applicableLCR = applicableLCR;
	}

	public Integer geteMIPerLac() {
		return eMIPerLac;
	}

	public void seteMIPerLac(Integer eMIPerLac) {
		this.eMIPerLac = eMIPerLac;
	}

	@Override
	public String toString() {
		return "LoanParameter{" +
				"applicationId='" + applicationId + '\'' +
				", tenorMonth=" + tenorMonth +
				", roiSystemGenerated=" + roiSystemGenerated +
				", requestedLoanAmount=" + requestedLoanAmount +
				", remark='" + remark + '\'' +
				", applicableFOIR=" + applicableFOIR +
				", applicableLTV=" + applicableLTV +
				", applicableLCR=" + applicableLCR +
				", eMIPerLac=" + eMIPerLac +
				'}';
	}
}
