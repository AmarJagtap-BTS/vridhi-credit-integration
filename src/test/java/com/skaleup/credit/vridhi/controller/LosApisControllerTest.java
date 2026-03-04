package com.skaleup.credit.vridhi.controller;

import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpHeaders;

import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.BusinessDateBean;
import com.skaleup.credit.vridhi.bean.BusinessDateResponse;
import com.skaleup.credit.vridhi.bean.TrancheCancellationReqBean;
import com.skaleup.credit.vridhi.bean.TrancheStatusRequestBean;
import com.skaleup.credit.vridhi.service.LosApiService;

@ExtendWith(MockitoExtension.class)
public class LosApisControllerTest {

	@InjectMocks
	LosApisController losApisController;
	
	@Mock
	private BFLLoggerUtilExt logger;
	
	@Mock
	private LosApiService losApiService;
	
	@Mock
	private HttpHeaders httpHeaders;
	
	@BeforeEach
	public void setup() {
		MockitoAnnotations.initMocks(this);
	}
	
	@Test
	public void saveBusinessDateTest() {
		BusinessDateBean businessDateBean = new BusinessDateBean();
		when(losApiService.saveBusinessDate(businessDateBean, httpHeaders)).thenReturn(new BusinessDateResponse());
		losApisController.saveBusinessDate(businessDateBean, httpHeaders);
	}
	
	@Test
	public void updateTrancheStatusTest() {
		TrancheStatusRequestBean trancheStatusRequestBean = new TrancheStatusRequestBean();
		when(losApiService.updateTrancheStatus(trancheStatusRequestBean, httpHeaders)).thenReturn(null);
		losApisController.updateTrancheStatus(trancheStatusRequestBean, httpHeaders);
	}
	
	@Test
	public void fetchBusinessDateTest() {
		when(losApiService.fetchBusinessDate(httpHeaders)).thenReturn(null);
		losApisController.fetchBusinessDate(httpHeaders);
	}
	
	@Test
	 void startTrancheOrLoanCancellationTest() {
		TrancheCancellationReqBean trancheCancellationReqBean = new TrancheCancellationReqBean();
		trancheCancellationReqBean.setCancellationType("LOAN_CANCELLATION");
		trancheCancellationReqBean.setProspectCode("test");
		when(losApiService.trancheOrLoanCancellation(trancheCancellationReqBean)).thenReturn("SUCCESS");
		losApisController.startTrancheOrLoanCancellation(trancheCancellationReqBean,null, httpHeaders);
	}
}
