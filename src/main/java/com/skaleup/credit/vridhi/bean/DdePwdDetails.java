package com.skaleup.credit.vridhi.bean;

import java.io.Serializable;

import javax.validation.constraints.Digits;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.Size;

@PwdFieldsConstraint
public class DdePwdDetails implements Serializable {
	
	private static final long serialVersionUID = 2703536940790674848L;
	
	private Boolean isPwd;

	@Size(min = 3, max = 100, message = "Minimun 3 and Maximum 100 characters allowed")
	private String disNature;

	@Digits(integer = 3, fraction = 2, message = "Value must have up to 3 integer digits and 2 decimal places")
	@Min(value = 1, message = "Disablity percentage has to be postive")
	@Max(value = 100, message = "Disablity percentage must not be greater than 100")
	private Double disPercent;

	public Boolean getIsPwd() {
		return isPwd;
	}

	public void setIsPwd(Boolean isPwd) {
		this.isPwd = isPwd;
	}

	public String getDisNature() {
		return disNature;
	}

	public void setDisNature(String disNature) {
		this.disNature = disNature;
	}

	public Double getDisPercent() {
		return disPercent;
	}

	public void setDisPercent(Double disPercent) {
		this.disPercent = disPercent;
	}

	@Override
	public String toString() {
		return "UserProfilePwdDetails [isPwd=" + isPwd + ", disNature=" + disNature + ", disPercent=" + disPercent
				+ "]";
	}

}
