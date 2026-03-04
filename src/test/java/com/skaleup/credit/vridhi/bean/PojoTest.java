package com.skaleup.credit.vridhi.bean;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import com.openpojo.validation.Validator;
import com.openpojo.validation.ValidatorBuilder;
import com.openpojo.validation.test.impl.GetterTester;
import com.openpojo.validation.test.impl.SetterTester;

@ExtendWith(MockitoExtension.class)
public class PojoTest {

	private String beanPackageName = "com.skaleup.credit.vridhi.bean";

	@Test
	public void validateBean() {
		Validator validator = ValidatorBuilder.create().with(new SetterTester(), new GetterTester()).build();
		validator.validate(beanPackageName);
	}
	
	private String modelPackageName = "com.skaleup.credit.vridhi.model";

	@Test
	public void validateModelBean() {
		Validator validator = ValidatorBuilder.create().with(new SetterTester(), new GetterTester()).build();
		validator.validate(modelPackageName);
	}
	

	private String dialerBeanName = "com.skaleup.credit.vridhi.bean.dialer";

	@Test
	public void validateDialerBean() {
		Validator validator = ValidatorBuilder.create().with(new SetterTester(), new GetterTester()).build();
		validator.validate(dialerBeanName);
	}
}
