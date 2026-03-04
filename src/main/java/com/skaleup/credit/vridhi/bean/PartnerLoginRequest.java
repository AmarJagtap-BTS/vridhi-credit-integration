package com.skaleup.credit.vridhi.bean;

public class PartnerLoginRequest {

	private String partnerKey;
	private String secretKey;

	public String getPartnerKey() {
		return partnerKey;
	}

	public PartnerLoginRequest setPartnerKey(String partnerKey) {
		this.partnerKey = partnerKey;
		return this;
	}

	public String getSecretKey() {
		return secretKey;
	}

	public PartnerLoginRequest setSecretKey(String secretKey) {
		this.secretKey = secretKey;
		return this;
	}

}
