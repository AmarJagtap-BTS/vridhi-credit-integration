package com.skaleup.credit.vridhi.service.impl;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.Assert.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.bajaj.bfsd.security.beans.CustomDefaultHeaders;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.BeneficiaryDetails;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;
import com.skaleup.credit.vridhi.model.Beneficiary;
import com.skaleup.credit.vridhi.model.Tranche;
import com.skaleup.credit.vridhi.repository.BeneficiaryDetailsRepository;
import com.skaleup.credit.vridhi.repository.TrancheRepository;

@ExtendWith(MockitoExtension.class)
class BeneficiaryServiceImplTest {

	@Mock
	BeneficiaryDetailsRepository repository;
	
	@Mock
	BFLLoggerUtilExt logger;
	
	@Mock
	CustomDefaultHeaders headers;
	
	@InjectMocks
	BeneficiaryServiceImpl beneficiaryServiceImpl;
	
	@Mock
	private TrancheRepository trancheRepository;
	
	@Mock
	ObjectMapper mapper;
	
	@Test
	void getBenficiariesTest() {
		List<Beneficiary> beneficiaries = List.of(getBeneficiaries());
		Mockito.when(repository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(beneficiaries);
		List<BeneficiaryDetails> beneficiaryDetails =  beneficiaryServiceImpl.getBeneficiaries(1L);
		assertNotNull(beneficiaryDetails);
		assertEquals(1L, beneficiaryDetails.get(0).getBeneficiaryDetKey());
	}
	
	@Test
	void getBenficiariesTest_NotFound() {
		Mockito.when(repository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(List.of());
		assertThatThrownBy(()->beneficiaryServiceImpl.getBeneficiaries(1L)).isInstanceOf(VridhiIntegrationServiceException.class) ;
	}
	
	@Test
	void deleteBeneficiaryTest() {
		Mockito.when(repository.findByTrancheDetKeyAndBeneficiaryDetKeyAndIsActive(any(), any(),any())).thenReturn(getBeneficiaries());
		beneficiaryServiceImpl.deleteBeneficiary(1L, 1L);
		verify(repository,times(1)).save(any());
	}
	
	@Test
	void deleteBeneficiaryTest_NotFound() {
		Mockito.when(repository.findByTrancheDetKeyAndBeneficiaryDetKeyAndIsActive(any(), any(),any())).thenReturn(null);
		assertThatThrownBy(()->beneficiaryServiceImpl.deleteBeneficiary(1L, 1L)).isInstanceOf(VridhiIntegrationServiceException.class) ;
	}

	@Test
	void saveBeneficaryTest() {
		Mockito.when(repository.saveAll(any())).thenReturn(List.of(getBeneficiaries()));
		Mockito.when(trancheRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(new Tranche());
		List<BeneficiaryDetails> beneficiaryDetails = beneficiaryServiceImpl.saveBeneficiaries(1L, List.of(getBeneficiaryDetails()));
		assertNotNull(beneficiaryDetails);
	}
	
	@Test
	void saveBeneficaryTest_If_RequestEmpty() {
		Mockito.when(repository.saveAll(any())).thenReturn(List.of(getBeneficiaries()));
		Mockito.when(trancheRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(new Tranche());
		List<BeneficiaryDetails> beneficiaryDetails = beneficiaryServiceImpl.saveBeneficiaries(1L, null);
		assertNotNull(beneficiaryDetails);
	}
	
	@Test
	void saveBeneficaryTest_If_TrancheEmpty() {
		Mockito.when(trancheRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(null);
		assertThrows(Exception.class, () -> {
			beneficiaryServiceImpl.saveBeneficiaries(1l, List.of(new BeneficiaryDetails()));
		});
	}
	
	@Test
	void saveBeneficaryTest_Exception() {
		Mockito.when(repository.saveAll(any())).thenThrow(new RuntimeException());
		Mockito.when(trancheRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(new Tranche());
		assertThatThrownBy(()->beneficiaryServiceImpl.saveBeneficiaries(1l, List.of(new BeneficiaryDetails()))).isInstanceOf(Exception.class) ;
	}
	
	@Test
	void updateBeneficaryTest() {
		Mockito.when(trancheRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(new Tranche());
		Mockito.when(repository.saveAll(any())).thenReturn(List.of(getBeneficiaries()));
		List<BeneficiaryDetails> beneficiaryDetails = beneficiaryServiceImpl.updateBeneficiaries(1L, List.of(getBeneficiaryDetails()));
		assertNotNull(beneficiaryDetails);
	}
	
	@Test
	void updateBeneficaryTest_Exception() {
		Mockito.when(trancheRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(new Tranche());
		Mockito.when(repository.saveAll(any())).thenThrow(new RuntimeException());
		assertThatThrownBy(()->beneficiaryServiceImpl.updateBeneficiaries(1L, List.of(getBeneficiaryDetails()))).isInstanceOf(Exception.class) ;
	}
	
	@Test
	void updateBeneficaryTest_If_TrancheEmpty() {
		Mockito.when(trancheRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(null);
		assertThatThrownBy(()->beneficiaryServiceImpl.updateBeneficiaries(1L, null)).isInstanceOf(VridhiIntegrationServiceException.class) ;
	}
	
	@Test
	void updateBeneficaryTest_If_RequestEmpty() {
		Mockito.when(trancheRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(new Tranche());
		List<BeneficiaryDetails> beneficiaryDetails = beneficiaryServiceImpl.updateBeneficiaries(1L, null);
		assertNotNull(beneficiaryDetails);
	}
	
	@Test
	void updateBeneficaryTest_AddBeneficiary() {
		Mockito.when(trancheRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(new Tranche());
		Mockito.when(repository.findByTrancheDetKeyAndBeneficiaryDetKeyAndIsActive(any(), any(), any())).thenReturn(getBeneficiaries());
		Mockito.when(repository.saveAll(any())).thenReturn(List.of(getBeneficiaries()));
		BeneficiaryDetails beneficiary = new BeneficiaryDetails();
		beneficiary.setBeneficiaryDetKey(12L);
		List<BeneficiaryDetails> beneficiaryDetails = beneficiaryServiceImpl.updateBeneficiaries(1L, List.of(beneficiary));
		assertNotNull(beneficiaryDetails);
	}
	
	
	private Beneficiary getBeneficiaries(){
		Beneficiary beneficiary = new Beneficiary();
		beneficiary.setBeneficiaryDetKey(1L);
		beneficiary.setAccNumber("1100");
		beneficiary.setAccHolderName("test");
		beneficiary.setBeneficiaryName("test name");
		beneficiary.setBeneficiaryType("test");
		beneficiary.setCreatedBy("user");
		beneficiary.setCreatedDt(new Timestamp(System.currentTimeMillis()));
		beneficiary.setDisbursementMode("test mode");
		beneficiary.setIfscCode("1209");
		beneficiary.setIsActive(1);
		beneficiary.setLenderName("lender");
		beneficiary.setLstUpdateBy("user");
		beneficiary.setLstUpdateDt(new Timestamp(System.currentTimeMillis()));
		beneficiary.setNetAmount(BigDecimal.valueOf(1100D));
		beneficiary.setTrancheDetKey(14L);
		return beneficiary;
	}
	
	private BeneficiaryDetails getBeneficiaryDetails() {
		BeneficiaryDetails beneficiaryDetails = new BeneficiaryDetails();
		beneficiaryDetails.setAccHolderName("test holder name");
		beneficiaryDetails.setAccNumber("1234");
		beneficiaryDetails.setBeneficiaryName("test name");
		beneficiaryDetails.setBeneficiaryType("test type");
		beneficiaryDetails.setDisbursementMode("disbursement mode");
		beneficiaryDetails.setIfscCode("123456");
		beneficiaryDetails.setLenderName("lender name");
		beneficiaryDetails.setNetAmount(BigDecimal.valueOf(1234D));
		return beneficiaryDetails;
	}
}
