package com.skaleup.credit.vridhi.bean;

import java.util.List;

public class CustomerDetailsResponseBean {

	private String status;
	private String message;
	private List<CustomerPersonalInfo> personalInfo;
	private List<CustomerAddress> resAddress;
	private List<CustomerAddress> perAddress;
	private List<CustomerAddress> offAddress;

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

	public List<CustomerPersonalInfo> getPersonalInfo() {
		return personalInfo;
	}

	public void setPersonalInfo(List<CustomerPersonalInfo> personalInfo) {
		this.personalInfo = personalInfo;
	}

	public List<CustomerAddress> getResAddress() {
		return resAddress;
	}

	public void setResAddress(List<CustomerAddress> resAddress) {
		this.resAddress = resAddress;
	}

	public List<CustomerAddress> getPerAddress() {
		return perAddress;
	}

	public void setPerAddress(List<CustomerAddress> perAddress) {
		this.perAddress = perAddress;
	}

	public List<CustomerAddress> getOffAddress() {
		return offAddress;
	}

	public void setOffAddress(List<CustomerAddress> offAddress) {
		this.offAddress = offAddress;
	}

	@Override
	public String toString() {
		return "CustomerDetailsResponseBean [status=" + status + ", message=" + message + ", personalInfo="
				+ personalInfo + ", resAddress=" + resAddress + ", perAddress=" + perAddress + ", offAddress="
				+ offAddress + "]";
	}

}
