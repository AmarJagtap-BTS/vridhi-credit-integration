package com.skaleup.credit.vridhi.bean.dialer;

public class GenerateTokenRequest {

	private String email;
	private String password;

	public String getEmail() {
		return email;
	}

	public GenerateTokenRequest setEmail(String email) {
		this.email = email;
		return this;
	}

	public String getPassword() {
		return password;
	}

	public GenerateTokenRequest setPassword(String password) {
		this.password = password;
		return this;
	}

}
