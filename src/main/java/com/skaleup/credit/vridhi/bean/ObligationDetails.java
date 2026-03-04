package com.skaleup.credit.vridhi.bean;

public class ObligationDetails {

	private String name;
	private String userAttributeKey;
	private String userType;
	private Integer consideredObligation;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getUserAttributeKey() {
		return userAttributeKey;
	}

	public void setUserAttributeKey(String userAttributeKey) {
		this.userAttributeKey = userAttributeKey;
	}

	public String getUserType() {
		return userType;
	}

	public void setUserType(String userType) {
		this.userType = userType;
	}

	public Integer getConsideredObligation() {
		return consideredObligation;
	}

	public void setConsideredObligation(Integer consideredObligation) {
		this.consideredObligation = consideredObligation;
	}

	@Override
	public String toString() {
		return "ObligationDetails [name=" + name + ", userAttributeKey=" + userAttributeKey + ", userType=" + userType
				+ ", consideredObligation=" + consideredObligation + "]";
	}

}
