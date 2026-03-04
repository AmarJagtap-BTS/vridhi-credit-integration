package com.skaleup.credit.vridhi.bean;

public class EventSchema {

	private String name;
	private String version;
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getVersion() {
		return version;
	}
	public void setVersion(String version) {
		this.version = version;
	}
	@Override
	public String toString() {
		return "EventSchema [name:" + this.name + ", version:" + this.version + "]";
	}
}
