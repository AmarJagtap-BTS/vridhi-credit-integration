package com.skaleup.credit.vridhi.bean;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

public class DocumentDetailsResBean {

	
	@NotNull(message = "prospectCode cannot be null")
	@NotEmpty(message = "prospectCode cannot be Empty")
	private String prospectCode;
	
	@NotNull(message = "Action ID cannot be null")
	@NotEmpty(message = "Action ID cannot be Empty")
	private String actionId;
	
	private String financialYear;
	private String startDate;
	private String endDate;
	public String getProspectCode() {
		return prospectCode;
	}
	public void setProspectCode(String prospectCode) {
		this.prospectCode = prospectCode;
	}
	
	public String getFinancialYear() {
		return financialYear;
	}
	public void setFinancialYear(String financialYear) {
		this.financialYear = financialYear;
	}
	public String getStartDate() {
		return startDate;
	}
	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}
	public String getEndDate() {
		return endDate;
	}
	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}
	public String getActionId() {
		return actionId;
	}
	public void setActionId(String actionId) {
		this.actionId = actionId;
	}
	@Override
	public String toString() {
		return "DocumentDetailsResBean [prospectCode=" + prospectCode + ", actionId=" + actionId + ", financialYear="
				+ financialYear + ", startDate=" + startDate + ", endDate=" + endDate + "]";
	}
	
	
	

}
 