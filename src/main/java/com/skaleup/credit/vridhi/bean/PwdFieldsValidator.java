package com.skaleup.credit.vridhi.bean;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class PwdFieldsValidator implements ConstraintValidator<PwdFieldsConstraint, DdePwdDetails> {
	@Override
	public boolean isValid(DdePwdDetails profilePwdDetails, ConstraintValidatorContext context) {
		if (profilePwdDetails == null) return true;
		if (Boolean.TRUE.equals(profilePwdDetails.getIsPwd())) {
			return profilePwdDetails.getDisNature() != null && profilePwdDetails.getDisPercent() != null;
		} else {
			return profilePwdDetails.getDisNature() == null && profilePwdDetails.getDisPercent() == null;
		}
	}
}