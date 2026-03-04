package com.skaleup.credit.vridhi.bean;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

public class Reference {

	private Long key;
	
	@NotNull(message="Code cannot be null")
	@NotEmpty(message="Code cannot be empty")
	private String code;
	
	private String value;

	public Long getKey() {
		return key;
	}

	public void setKey(Long key) {
		this.key = key;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	@Override
	public String toString() {
		return "Reference [key=" + key + ", code=" + code + ", value=" + value + "]";
	}

}
