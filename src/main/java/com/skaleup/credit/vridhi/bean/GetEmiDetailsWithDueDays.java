package com.skaleup.credit.vridhi.bean;

public class GetEmiDetailsWithDueDays {
	
	private GetEmiDetailsResponseBean getEmiDetailsResponseBean;
	private String dueDays;
	public GetEmiDetailsResponseBean getGetEmiDetailsResponseBean() {
		return getEmiDetailsResponseBean;
	}
	public void setGetEmiDetailsResponseBean(GetEmiDetailsResponseBean getEmiDetailsResponseBean) {
		this.getEmiDetailsResponseBean = getEmiDetailsResponseBean;
	}
	public String getDueDays() {
		return dueDays;
	}
	public void setDueDays(String dueDays) {
		this.dueDays = dueDays;
	}
	@Override
	public String toString() {
		return "GetEmiDetailsWithDueDays [getEmiDetailsResponseBean=" + getEmiDetailsResponseBean + ", dueDays="
				+ dueDays + "]";
	}
	
	

}
