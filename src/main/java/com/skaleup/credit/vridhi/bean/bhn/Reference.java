package com.skaleup.credit.vridhi.bean.bhn;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Reference {

	@JsonProperty("reference_name")
	private String referenceName;

	@JsonProperty("mobile_no")
	private String mobileNo;

	@JsonProperty("pincode")
	private String pincode;

	@JsonProperty("occupation")
	private String occupation;

	@JsonProperty("years_known")
	private String yearsKnown;

	@JsonProperty("address")
	private String address;

	@JsonProperty("relation")
	private String relation;

	// Response Field
	@JsonProperty("reference_detail_id")
	private List<String> referenceDetailIds;

	public String getReferenceName() {
		return referenceName;
	}

	public Reference setReferenceName(String referenceName) {
		this.referenceName = referenceName;
		return this;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public Reference setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
		return this;
	}

	public String getPincode() {
		return pincode;
	}

	public Reference setPincode(String pincode) {
		this.pincode = pincode;
		return this;
	}

	public String getOccupation() {
		return occupation;
	}

	public Reference setOccupation(String occupation) {
		this.occupation = occupation;
		return this;
	}

	public String getYearsKnown() {
		return yearsKnown;
	}

	public Reference setYearsKnown(String yearsKnown) {
		this.yearsKnown = yearsKnown;
		return this;
	}

	public String getAddress() {
		return address;
	}

	public Reference setAddress(String address) {
		this.address = address;
		return this;
	}

	public String getRelation() {
		return relation;
	}

	public Reference setRelation(String relation) {
		this.relation = relation;
		return this;
	}

	public List<String> getReferenceDetailIds() {
		return referenceDetailIds;
	}

	public Reference setReferenceDetailIds(List<String> referenceDetailIds) {
		this.referenceDetailIds = referenceDetailIds;
		return this;
	}

}
