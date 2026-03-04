package com.skaleup.credit.vridhi.service;

import org.springframework.http.HttpHeaders;

public interface ColendingApiService {
	
	String createApplication(String applicationId);
	
	void callColendingApis(String applicationId,HttpHeaders headers);

}
