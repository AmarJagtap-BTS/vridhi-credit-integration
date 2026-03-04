package com.skaleup.credit.vridhi.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.amazonaws.ClientConfiguration;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3ClientBuilder;

@Configuration
@RefreshScope
public class AWSConfiguration {

	@Value("${aws.sqs.region}")
	private String region;

	@Bean
	public AmazonS3 amazonS3Client() {
		ClientConfiguration clientConfiguration = new ClientConfiguration();
		return AmazonS3ClientBuilder.standard().withClientConfiguration(clientConfiguration).withRegion(region).build();
	}
}
