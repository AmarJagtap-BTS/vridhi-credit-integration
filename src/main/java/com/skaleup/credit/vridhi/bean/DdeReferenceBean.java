package com.skaleup.credit.vridhi.bean;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

public class DdeReferenceBean {
	@NotNull(message = "referenceName1AndReferenceName2 cannot be null")
	@NotEmpty(message = "referenceName1AndReferenceName2 cannot be Empty")
	@Size(min = 3, max = 30, message = "minimum 3 characters, maximum 30 characters allowed for referenceName1AndReferenceName2")
	private String referenceName1AndReferenceName2;
	@NotNull(message = "address cannot be null")
	@NotEmpty(message = "address cannot be Empty")
	private String address;
	@NotNull(message = "pincode cannot be null")
	@NotEmpty(message = "pincode cannot be Empty")
	@Size(min = 3, max = 30, message = "minimum 3 characters, maximum 30 characters allowed for pincode")
	private String pincode;
	@NotNull(message = "mobileNo cannot be null")
	@NotEmpty(message = "mobileNo cannot be Empty")
	@Size(min = 10, max = 10, message = "Only 10 characters allowed for mobileNo")
	@Pattern(regexp = "^[0-9]*$", message = "Invalid Input mobileNo")
	private String mobileNo;
	@NotNull(message = "referenceRelationshipWithApplicant cannot be null")
	@NotEmpty(message = "referenceRelationshipWithApplicant cannot be Empty")
	private String referenceRelationshipWithApplicant;

	public String getReferenceName1AndReferenceName2() {
		return referenceName1AndReferenceName2;
	}

	public void setReferenceName1AndReferenceName2(String referenceName1AndReferenceName2) {
		this.referenceName1AndReferenceName2 = referenceName1AndReferenceName2;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPincode() {
		return pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getReferenceRelationshipWithApplicant() {
		return referenceRelationshipWithApplicant;
	}

	public void setReferenceRelationshipWithApplicant(String referenceRelationshipWithApplicant) {
		this.referenceRelationshipWithApplicant = referenceRelationshipWithApplicant;
	}

}
