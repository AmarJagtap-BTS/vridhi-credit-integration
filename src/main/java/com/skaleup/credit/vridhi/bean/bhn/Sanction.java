package com.skaleup.credit.vridhi.bean.bhn;

import java.util.List;

public class Sanction {
	
	private String type;
	private List<Condition> conditions;
	
	public String getType() {
		return type;
	}
	public Sanction setType(String type) {
		this.type = type;
		return this;
	}
	public List<Condition> getConditions() {
		return conditions;
	}
	public Sanction setConditions(List<Condition> conditions) {
		this.conditions = conditions;
		return this;
	}

}
