package com.skaleup.credit.vridhi.bean;

public class PdeDemographicContactDetails {

	private Address residenceAddress;
	private Address permanentAddress;
	private Long residenceKey;
	private Email email;
	private String landLineNumber;
	private boolean isCurrAddressSameAsComm;
	private Boolean isUpdate;

	public Address getResidenceAddress() {
		return residenceAddress;
	}

	public void setResidenceAddress(Address residenceAddress) {
		this.residenceAddress = residenceAddress;
	}

	public Address getPermanentAddress() {
		return permanentAddress;
	}

	public void setPermanentAddress(Address permanentAddress) {
		this.permanentAddress = permanentAddress;
	}

	public Long getResidenceKey() {
		return residenceKey;
	}

	public void setResidenceKey(Long residenceKey) {
		this.residenceKey = residenceKey;
	}

	public Email getEmail() {
		return email;
	}

	public void setEmail(Email email) {
		this.email = email;
	}

	public String getLandLineNumber() {
		return landLineNumber;
	}

	public void setLandLineNumber(String landLineNumber) {
		this.landLineNumber = landLineNumber;
	}

	public boolean isCurrAddressSameAsComm() {
		return isCurrAddressSameAsComm;
	}

	public void setCurrAddressSameAsComm(boolean isCurrAddressSameAsComm) {
		this.isCurrAddressSameAsComm = isCurrAddressSameAsComm;
	}

	public Boolean getIsUpdate() {
		return isUpdate;
	}

	public void setIsUpdate(Boolean isUpdate) {
		this.isUpdate = isUpdate;
	}

	@Override
	public String toString() {
		return "PdeDemographicContactDetails [residenceAddress=" + residenceAddress + ", permanentAddress="
				+ permanentAddress + ", residenceKey=" + residenceKey + ", email=" + email + ", landLineNumber="
				+ landLineNumber + ", isCurrAddressSameAsComm=" + isCurrAddressSameAsComm + ", isUpdate=" + isUpdate
				+ "]";
	}

}
