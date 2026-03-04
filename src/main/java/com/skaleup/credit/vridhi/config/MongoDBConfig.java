package com.skaleup.credit.vridhi.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.MongoTemplate;

import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtil;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;

@RefreshScope
@Configuration
public class MongoDBConfig {

	private static final String CLASS_NAME = MongoDBConfig.class.getCanonicalName();

	@Autowired
	private BFLLoggerUtil logger;

	@Value("${aws.db.document.domainname}")
	private String domainName;

	@Value("${aws.db.document.port}")
	private String port;

	@Value("${aws.db.document.authsource}")
	private String authSource;

	@Value("${aws.db.document.vridhidisbursement.username}")
	private String vridhiDisbursementUserName;

	@Value("${aws.db.document.vridhidisbursement.password}")
	private String vridhiDisbursementPassword;

	@Value("${aws.db.document.vridhidisbursementdocumentdb}")
	private String vridhiDisbursementDatabaseName;

	@Value("${aws.db.document.readPreference}")
	private String readPreference;

	public MongoClient vridhiDisbursementMongoClient() {
		return getVridhiDisbursementMongoClient(vridhiDisbursementUserName, vridhiDisbursementPassword, authSource);
	}

	@Bean(name = { "vridhiDisbursementMongoTemplate" })
	public MongoTemplate vridhiDisbursementMongoTemplate() {
		return new MongoTemplate(vridhiDisbursementMongoClient(), vridhiDisbursementDatabaseName);
	}
	
	@Bean(name = { "verificationMongoTemplate" })
	public MongoTemplate verificationMongoTemplate() {
		return new MongoTemplate(vridhiDisbursementMongoClient(), vridhiDisbursementDatabaseName);
	}
	
	@Bean(name = { "dialerMongoTemplate" })
	public MongoTemplate dialerMongoTemplate() {
		return new MongoTemplate(vridhiDisbursementMongoClient(), vridhiDisbursementDatabaseName);
	}

	private MongoClient getVridhiDisbursementMongoClient(String username, String password, String authSource) {
		logger.info(CLASS_NAME, BFLLoggerComponent.PROCESSOR, "##########################");
		logger.info(CLASS_NAME, BFLLoggerComponent.PROCESSOR, "Domain name : " + domainName);
		logger.info(CLASS_NAME, BFLLoggerComponent.PROCESSOR, "userName name : " + username);
		String template = "mongodb://%s:%s@%s/%s?authSource=%s&readpreference=%s";
		String clusterEndpoint = domainName + ":" + port;
		String connectionString = String.format(template, username, password, clusterEndpoint,
				vridhiDisbursementDatabaseName, authSource, readPreference);
		logger.info(CLASS_NAME, BFLLoggerComponent.PROCESSOR, "Document DB Connection String : " + connectionString);

//		MongoClientURI clientURI = new MongoClientURI(connectionString);
		
		MongoClient mongoClient = MongoClients.create(connectionString);

//		return new MongoClient(clientURI);
		return mongoClient;
	}
}
