package com.skaleup.credit.vridhi.bean;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import javax.validation.Constraint;
import javax.validation.Payload;

@Documented
@Constraint(validatedBy = PwdFieldsValidator.class)
@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface PwdFieldsConstraint {
    String message() default "Invalid disability fields based on isPwd";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
