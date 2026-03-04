package com.skaleup.credit.vridhi.service;


import com.skaleup.credit.vridhi.bean.EventDetailsResponse;

public interface EventDetailsService {
	EventDetailsResponse getApplicationStatus(Long applicationid);
}
