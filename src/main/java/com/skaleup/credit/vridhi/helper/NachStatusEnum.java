package com.skaleup.credit.vridhi.helper;

public enum NachStatusEnum {
	NOT_INITIATED(1000000001l, "Not Initiated"),
	INITIATED(1000000002l, "Initiated"),
	REGISTERED(1000000003l, "Registered"),
	REJECTED(1000000004l, "Rejected");
	
	private Long statusCode;
	private String status;
	
	NachStatusEnum(Long statusCode, String status) {
		this.statusCode = statusCode;
		this.status = status;
	}

	public Long getStatusCode() {
		return statusCode;
	}

	public String getStatus() {
		return status;
	}
	
	public Long getStatusCode(String status) {
		for (NachStatusEnum nachStatusEnum : NachStatusEnum.values()) {
			if(status.equalsIgnoreCase(nachStatusEnum.getStatus())) {
				return nachStatusEnum.getStatusCode();
			}
		}
		throw new IllegalArgumentException("Unknown status code");
	}
	
}
