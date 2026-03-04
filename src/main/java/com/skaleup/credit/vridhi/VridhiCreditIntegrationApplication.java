package com.skaleup.credit.vridhi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;

import com.finservmarkets.b2b.platform.loging.BFLLoggerUtil;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;

import org.springframework.scheduling.annotation.EnableScheduling;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

@SpringBootApplication
@ComponentScan(basePackages = "com.*")
@EnableSwagger2
@EnableScheduling
public class VridhiCreditIntegrationApplication {

	public static void main(String[] args) {
		SpringApplication.run(VridhiCreditIntegrationApplication.class, args);
	}

	@Bean
	public BFLLoggerUtilExt getBflLoggerUtilExt() {
		return new BFLLoggerUtil();
	}
}
