package com.skaleup.credit.vridhi.bean;

import java.util.List;
import java.util.Map;

public class CopyOverDdeDetailsBean {

	private String destinationId;

	private String sourceId;

	private List<String> sourceList;

	private Map<String, String> parentChildAppAttrbKey;

	public String getDestinationId() {
		return destinationId;
	}

	public void setDestinationId(String destinationId) {
		this.destinationId = destinationId;
	}

	public String getSourceId() {
		return sourceId;
	}

	public void setSourceId(String sourceId) {
		this.sourceId = sourceId;
	}

	public List<String> getSourceList() {
		return sourceList;
	}

	public void setSourceList(List<String> sourceList) {
		this.sourceList = sourceList;
	}

	public Map<String, String> getParentChildAppAttrbKey() {
		return parentChildAppAttrbKey;
	}

	public void setParentChildAppAttrbKey(Map<String, String> parentChildAppAttrbKey) {
		this.parentChildAppAttrbKey = parentChildAppAttrbKey;
	}

	@Override
	public String toString() {
		return "CopyOverDdeDetailsBean [destinationId=" + destinationId + ", sourceId=" + sourceId + ", sourceList="
				+ sourceList + ", parentChildAppAttrbKey=" + parentChildAppAttrbKey + "]";
	}

}