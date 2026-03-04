package com.skaleup.credit.vridhi.bean;

public class DialerRequest {

	private String referenceType;
	private String referneceId;
	private String agentNumber;
	private String destinationNumber;

	public String getReferenceType() {
		return referenceType;
	}

	public DialerRequest setReferenceType(String referenceType) {
		this.referenceType = referenceType;
		return this;
	}

	public String getReferneceId() {
		return referneceId;
	}

	public DialerRequest setReferneceId(String referneceId) {
		this.referneceId = referneceId;
		return this;
	}

	public String getAgentNumber() {
		return agentNumber;
	}

	public DialerRequest setAgentNumber(String agentNumber) {
		this.agentNumber = agentNumber;
		return this;
	}

	public String getDestinationNumber() {
		return destinationNumber;
	}

	public DialerRequest setDestinationNumber(String destinationNumber) {
		this.destinationNumber = destinationNumber;
		return this;
	}

	@Override
	public String toString() {
		return "DialerRequest [referenceType=" + referenceType + ", referneceId=" + referneceId + ", agentNumber="
				+ agentNumber + ", destinationNumber=" + destinationNumber + "]";
	}

}
