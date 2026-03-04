package com.skaleup.credit.vridhi.helper;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;
import com.skaleup.credit.vridhi.model.Disbursement;
import com.skaleup.credit.vridhi.model.Tranche;
import com.skaleup.credit.vridhi.repository.DisbursementRepository;
import com.skaleup.credit.vridhi.repository.TrancheRepository;

@ExtendWith(MockitoExtension.class)
class VridhiCreditIntegrationUtilityTest {

	@Mock
	private BFLLoggerUtilExt logger;
	
	@Mock
	private TrancheRepository trancheRepository;
	
	@Mock
	private DisbursementRepository disbursementRepository;
	
	@InjectMocks
	private VridhiCreditIntegrationUtility vridhiCreditIntegrationUtility;
	
	@Test
	void validateApplicationAndTrancheTest() {
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123L);
		Tranche tranche = new Tranche();
		tranche.setTrancheDetKey(12L);
		Mockito.when(disbursementRepository.findByApplicationkeyAndIsactive(any(), any())).thenReturn(disbursement);
		Mockito.when(trancheRepository.findByTrancheDetKeyAndDisbursementKeyAndIsActive(any(), any(), any())).thenReturn(tranche);
		vridhiCreditIntegrationUtility.validateApplicationAndTranche(123L, 12L);
	}
	
	@Test
	void validateApplicationAndTrancheTest_DisbursementNull() {
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123L);
		Mockito.when(disbursementRepository.findByApplicationkeyAndIsactive(any(), any())).thenReturn(null);
		assertThatThrownBy(()->vridhiCreditIntegrationUtility.validateApplicationAndTranche(123L, 12L)).isInstanceOf(VridhiIntegrationServiceException.class);
	}
	
	@Test
	void validateApplicationAndTranche_TrancheNull() {
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123L);
		Mockito.when(disbursementRepository.findByApplicationkeyAndIsactive(any(), any())).thenReturn(disbursement);
		Mockito.when(trancheRepository.findByTrancheDetKeyAndDisbursementKeyAndIsActive(any(), any(), any())).thenReturn(null);
		assertThatThrownBy(()->vridhiCreditIntegrationUtility.validateApplicationAndTranche(123L, 12L)).isInstanceOf(VridhiIntegrationServiceException.class);
	}
	
	@Test
	void validateApplicationAndTrancheTest_Exception() {
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123L);
		Mockito.when(disbursementRepository.findByApplicationkeyAndIsactive(any(), any())).thenThrow(RuntimeException.class);
		assertThatThrownBy(()->vridhiCreditIntegrationUtility.validateApplicationAndTranche(123L, 12L)).isInstanceOf(Exception.class);
	}
}
