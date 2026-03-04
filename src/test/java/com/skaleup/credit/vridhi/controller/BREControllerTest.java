package com.skaleup.credit.vridhi.controller;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpHeaders;

import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.CalculateEligibility;
import com.skaleup.credit.vridhi.service.BREService;

@ExtendWith(MockitoExtension.class)
public class BREControllerTest {

	@InjectMocks
	private BREController breController ;
	
	@Mock
	private BREService breService;
	
	@Mock
	private BFLLoggerUtilExt logger;
	
	@BeforeEach
	public void setup() {
		MockitoAnnotations.openMocks(this);
	}
	
	
	@Test
	public void calculateEligibility() {
		
		breController.calculateEligibility(new CalculateEligibility(), "12345", new HttpHeaders());
		
	}
}
