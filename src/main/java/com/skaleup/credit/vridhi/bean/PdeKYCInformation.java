package com.skaleup.credit.vridhi.bean;

public class PdeKYCInformation {

	private String pan;
	private String drivingLicense;
	private String voterId;
	private String passportId;
	private Boolean isUpdate;

	public String getPan() {
		return pan;
	}

	public void setPan(String pan) {
		this.pan = pan;
	}

	public String getDrivingLicense() {
		return drivingLicense;
	}

	public void setDrivingLicense(String drivingLicense) {
		this.drivingLicense = drivingLicense;
	}

	public String getVoterId() {
		return voterId;
	}

	public void setVoterId(String voterId) {
		this.voterId = voterId;
	}

	public String getPassportId() {
		return passportId;
	}

	public void setPassportId(String passportId) {
		this.passportId = passportId;
	}

	public Boolean getIsUpdate() {
		return isUpdate;
	}

	public void setIsUpdate(Boolean isUpdate) {
		this.isUpdate = isUpdate;
	}

	@Override
	public String toString() {
		return "PdeKYCInformation [pan=" + pan + ", drivingLicense=" + drivingLicense + ", voterId=" + voterId
				+ ", passportId=" + passportId + ", isUpdate=" + isUpdate + "]";
	}

	

}
