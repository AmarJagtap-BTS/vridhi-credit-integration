package com.skaleup.credit.vridhi.bean;

import java.util.List;

public class IncomeDetails {

	private static final long serialVersionUID = 1L;
	private String name;
	private String type;
	private List<OccupationDetailsBRE> occupationDetails;
	private String userAttributeKey;
	private Long totalConsideredIncome;
	private String remark;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public List<OccupationDetailsBRE> getOccupationDetails() {
		return occupationDetails;
	}

	public void setOccupationDetails(List<OccupationDetailsBRE> occupationDetails) {
		this.occupationDetails = occupationDetails;
	}

	public String getUserAttributeKey() {
		return userAttributeKey;
	}

	public void setUserAttributeKey(String userAttributeKey) {
		this.userAttributeKey = userAttributeKey;
	}

	public Long getTotalConsideredIncome() {
		return totalConsideredIncome;
	}

	public void setTotalConsideredIncome(Long totalConsideredIncome) {
		this.totalConsideredIncome = totalConsideredIncome;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	@Override
	public String toString() {
		return "IncomeDetails [name=" + name + ", type=" + type + ", occupationDetails=" + occupationDetails
				+ ", userAttributeKey=" + userAttributeKey + ", totalConsideredIncome=" + totalConsideredIncome
				+ ", remark=" + remark + "]";
	}

}
