package com.skaleup.credit.vridhi.bean.dialer;

import com.fasterxml.jackson.annotation.JsonProperty;

public class InitiateCallRequest {

	@JsonProperty("agent_number")
	private String agentNumber;

	@JsonProperty("destination_number")
	private String destinationNumber;

	@JsonProperty("caller_id")
	private String callerId;

	@JsonProperty("custom_identifier")
	private String customIdentifier;

	@JsonProperty("async")
	private Integer async;

	@JsonProperty("call_timeout")
	private Integer callTimeout;

	@JsonProperty("get_call_id")
	private Integer getCallId;

	public String getAgentNumber() {
		return agentNumber;
	}

	public InitiateCallRequest setAgentNumber(String agentNumber) {
		this.agentNumber = agentNumber;
		return this;
	}

	public String getDestinationNumber() {
		return destinationNumber;
	}

	public InitiateCallRequest setDestinationNumber(String destinationNumber) {
		this.destinationNumber = destinationNumber;
		return this;
	}

	public String getCallerId() {
		return callerId;
	}

	public InitiateCallRequest setCallerId(String callerId) {
		this.callerId = callerId;
		return this;
	}

	public String getCustomIdentifier() {
		return customIdentifier;
	}

	public InitiateCallRequest setCustomIdentifier(String customIdentifier) {
		this.customIdentifier = customIdentifier;
		return this;
	}

	public Integer getAsync() {
		return async;
	}

	public InitiateCallRequest setAsync(Integer async) {
		this.async = async;
		return this;
	}

	public Integer getCallTimeout() {
		return callTimeout;
	}

	public InitiateCallRequest setCallTimeout(Integer callTimeout) {
		this.callTimeout = callTimeout;
		return this;
	}

	public Integer getGetCallId() {
		return getCallId;
	}

	public InitiateCallRequest setGetCallId(Integer getCallId) {
		this.getCallId = getCallId;
		return this;
	}

	@Override
	public String toString() {
		return "InitiateCallRequest [agentNumber=" + agentNumber + ", destinationNumber=" + destinationNumber
				+ ", callerId=" + callerId + ", customIdentifier=" + customIdentifier + ", async=" + async
				+ ", callTimeout=" + callTimeout + ", getCallId=" + getCallId + "]";
	}

}
