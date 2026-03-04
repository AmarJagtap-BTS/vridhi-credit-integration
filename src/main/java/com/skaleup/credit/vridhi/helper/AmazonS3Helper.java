package com.skaleup.credit.vridhi.helper;

import java.net.URL;
import java.util.Calendar;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

import com.amazonaws.services.s3.AmazonS3;
import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtil;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;

@Component
public class AmazonS3Helper {

	@Autowired
	BFLLoggerUtil logger;

	@Value("${aws.dms.bucket}")
	private String dmsBucketName;

	@Value("${aws.cache.time.days}")
	private String cacheTime;

	@Autowired
	private AmazonS3 amazonS3;

	private static final String CLASS_NAME = AmazonS3Helper.class.getSimpleName();

	public URL generateUrl(String awsPresignedUrl) {
		logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY,
				"Inside generateUrl() method with aws presigned URL : " + awsPresignedUrl);
		URL url = null;
		try {
			if (!ObjectUtils.isEmpty(awsPresignedUrl)) {
				logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY,
						"generateUrl() - Generating download URL from presigned URL : " + awsPresignedUrl);
				url = amazonS3.generatePresignedUrl(dmsBucketName, awsPresignedUrl, getExpirationDateForAwsS3());
			}
		} catch (Exception e) {
			logger.error(CLASS_NAME, BFLLoggerComponent.UTILITY,
					"generateUrl() - Exception occurred in fetching download URL. " + e.getMessage());
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					"generateUrl() - Exception occurred in fetching download URL. " + e.getMessage());
		}
		logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY, "generateUrl() - end convertToMultipartFile");
		return url;
	}

	private Date getExpirationDateForAwsS3() {
		java.util.Date expiration = new java.util.Date();
		Calendar cal = Calendar.getInstance();
		cal.setTime(expiration);
		int daysToAdd = Integer.parseInt(cacheTime);
		cal.add(Calendar.DAY_OF_YEAR, daysToAdd);
		return cal.getTime();
	}

}
