package com.skaleup.credit.vridhi.bean.dialer;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CallFlow {
	
	private String type;
	private String value;
	private Object time;
	private String id;
	private String name;
	private String extension;
	private String num;
	private String subtype;
	private String dialst;
	
	@JsonProperty("originate_from")
	private String originateFrom;

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	public Object getTime() {
		return time;
	}

	public void setTime(Object time) {
		this.time = time;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getExtension() {
		return extension;
	}

	public void setExtension(String extension) {
		this.extension = extension;
	}

	public String getNum() {
		return num;
	}

	public void setNum(String num) {
		this.num = num;
	}

	public String getSubtype() {
		return subtype;
	}

	public void setSubtype(String subtype) {
		this.subtype = subtype;
	}

	public String getDialst() {
		return dialst;
	}

	public void setDialst(String dialst) {
		this.dialst = dialst;
	}

	public String getOriginateFrom() {
		return originateFrom;
	}

	public void setOriginateFrom(String originateFrom) {
		this.originateFrom = originateFrom;
	}

}
