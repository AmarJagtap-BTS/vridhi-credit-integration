package com.skaleup.credit.vridhi.service;

import org.springframework.http.HttpHeaders;

import com.skaleup.credit.vridhi.bean.DialerRequest;
import com.skaleup.credit.vridhi.bean.dialer.CallbackDetails;
import com.skaleup.credit.vridhi.bean.dialer.InitiateCallResponse;

public interface DialerIntegrationService {

	InitiateCallResponse initiateCall(DialerRequest dialerRequest);

	void callBack(String providerCode, CallbackDetails callbackDetails, HttpHeaders headers);

}
