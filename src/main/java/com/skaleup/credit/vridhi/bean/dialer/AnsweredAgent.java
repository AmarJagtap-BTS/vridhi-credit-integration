package com.skaleup.credit.vridhi.bean.dialer;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AnsweredAgent {

	private String id;
	private String name;
	private String dialst;
	private String number;
	
	@JsonProperty("agent_number")
	private String agentNumber;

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

	public String getDialst() {
		return dialst;
	}

	public void setDialst(String dialst) {
		this.dialst = dialst;
	}

	public String getNumber() {
		return number;
	}

	public void setNumber(String number) {
		this.number = number;
	}

	public String getAgentNumber() {
		return agentNumber;
	}

	public void setAgentNumber(String agentNumber) {
		this.agentNumber = agentNumber;
	}

}
