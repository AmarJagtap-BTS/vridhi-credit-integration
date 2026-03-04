package com.skaleup.credit.vridhi.bean;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

public class LocationInfo {

	@NotNull(message = "IpAddress cannot be null")
	@NotBlank(message = "IpAddress cannot be empty")
	private String ipAddress;
	
	
	@NotNull(message="Latitude cannot be null")
	@NotEmpty(message="Latitude cannot be Empty")
	private String latitude;
	
	@NotNull(message="Longitude cannot be null")
	@NotEmpty(message="Longitude cannot be Empty")
	private String longitude;

	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	public String getLatitude() {
		return latitude;
	}

	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}

	public String getLongitude() {
		return longitude;
	}

	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}

	@Override
	public String toString() {
		return "LocationInfo [ipAddress=" + ipAddress + ", latitude=" + latitude + ", longitude=" + longitude + "]";
	}

}
