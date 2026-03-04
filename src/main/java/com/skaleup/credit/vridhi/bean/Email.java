package com.skaleup.credit.vridhi.bean;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

public class Email {

	private Long emailKey;

	@NotNull(message="EmailTypeCd cannot be null")
	@NotEmpty(message="EmailTypeCd cannot be Empty")
	private String emailTypeCd;

	@NotNull(message="Email cannot be null")
	@NotEmpty(message="Email cannot be Empty")
	private String email;

	public Long getEmailKey() {
		return emailKey;
	}

	public void setEmailKey(Long emailKey) {
		this.emailKey = emailKey;
	}

	public String getEmailTypeCd() {
		return emailTypeCd;
	}

	public void setEmailTypeCd(String emailTypeCd) {
		this.emailTypeCd = emailTypeCd;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String toString() {
		return "Email [emailKey=" + emailKey + ", emailTypeCd=" + emailTypeCd + ", email=" + email + "]";
	}

}
