package com.skaleup.credit.vridhi.service.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.Assert.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import com.bajaj.bfsd.security.beans.CustomDefaultHeaders;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.DisbursementDetails;
import com.skaleup.credit.vridhi.bean.Remarks;
import com.skaleup.credit.vridhi.bean.StatusDetails;
import com.skaleup.credit.vridhi.bean.TechnicalVerificationDetails;
import com.skaleup.credit.vridhi.bean.TrancheDetails;
import com.skaleup.credit.vridhi.bean.TrancheFeesDetails;
import com.skaleup.credit.vridhi.bean.TrancheRequest;
import com.skaleup.credit.vridhi.bean.TrancheVerificationDetailsRequest;
import com.skaleup.credit.vridhi.bean.TrancheVerificationDetailsResponse;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;
import com.skaleup.credit.vridhi.helper.VridhiCreditIntegrationUtility;
import com.skaleup.credit.vridhi.model.Beneficiary;
import com.skaleup.credit.vridhi.model.Disbursement;
import com.skaleup.credit.vridhi.model.Tranche;
import com.skaleup.credit.vridhi.model.TrancheFee;
import com.skaleup.credit.vridhi.model.TrancheLog;
import com.skaleup.credit.vridhi.model.TrancheVerificationDetails;
import com.skaleup.credit.vridhi.repository.BeneficiaryDetailsRepository;
import com.skaleup.credit.vridhi.repository.DisbursementRepository;
import com.skaleup.credit.vridhi.repository.DisbursementRespository;
import com.skaleup.credit.vridhi.repository.DisbursementStageRepository;
import com.skaleup.credit.vridhi.repository.LmsBusinessDateRepository;
import com.skaleup.credit.vridhi.repository.TrancheFeesRepository;
import com.skaleup.credit.vridhi.repository.TrancheLogRepository;
import com.skaleup.credit.vridhi.repository.TrancheRepository;
import com.skaleup.credit.vridhi.repository.TrancheVerificationRepository;

@ExtendWith(MockitoExtension.class)
class TrancheDetailsServiceImplTest {

	@InjectMocks
	private TrancheDetailsServiceImpl trancheDetailsServiceImpl;

	@Mock
	private BFLLoggerUtilExt logger;

	@Mock
	private TrancheRepository trancheRepository;

	@Mock
	private DisbursementRepository disbursementRepository;
	
	@Mock
	private TrancheVerificationRepository trancheVerificationRepository;

	@Mock
	private BeneficiaryDetailsRepository beneficiaryDetailsRepository;

	@Mock
	private TrancheFeesRepository trancheFeesRepository;

	@Mock
	private TrancheLogRepository trancheLogRepository;
	
	@Mock
	private DisbursementStageRepository disbursementStageRepository;
	
	@Mock
	private DisbursementRespository disbursementRespository;

	@Mock
	private CustomDefaultHeaders customDefaultHeaders;
	
	@Mock
	private VridhiCreditIntegrationUtility utility;
	
	@Mock
	private LmsBusinessDateRepository lmsBusinessDateRepository; 

	@BeforeEach
	public void setup() {
		MockitoAnnotations.openMocks(this);
	}
	
	@Test
    void testGetTrancheVerificationDetails_Success() {
        Long trancheKey = 100L;
        TrancheVerificationDetails trancheVerificationDetails = new TrancheVerificationDetails();
        
        trancheVerificationDetails.setCreatedDt(new Timestamp(System.currentTimeMillis()));
        trancheVerificationDetails.setIsActive(1);
        
        trancheVerificationDetails.setLstUpdateDt(new Timestamp(System.currentTimeMillis()));
        trancheVerificationDetails.setTranchedetkey(trancheKey);
        trancheVerificationDetails.setTrancheverificationdetkey(500L);
        trancheVerificationDetails.setVerificationid("VID12345");

        when(trancheVerificationRepository.findBytranchedetkeyAndIsActive(any(),any())).thenReturn(List.of(trancheVerificationDetails));

        List<TrancheVerificationDetailsResponse> result = trancheDetailsServiceImpl.getTrancheVerificationDetails(trancheKey,null);
        assertThat(result).isNotEmpty();
        verify(trancheVerificationRepository, times(1)).findBytranchedetkeyAndIsActive(trancheKey,1);
    }
	
	@Test
	void testGetTrancheVerificationDetails_Success_appId() {
		when(disbursementRespository.findByApplicationkeyAndIsactive(any(), any())).thenReturn(new Disbursement());
		when(trancheRepository.findByDisbursementKeyAndIsActive(any(), any())).thenReturn(Arrays.asList(new Tranche()));
		when(trancheVerificationRepository.findBytranchedetkeyInAndIsActive(any(), any()))
				.thenReturn(Arrays.asList(new TrancheVerificationDetails()));
		assertNotNull(trancheDetailsServiceImpl.getTrancheVerificationDetails(123L, 11000023L));
	}
	
	@Test
	void testGetTrancheVerificationDetails_ExceptionHandling() {

		Long trancheKey = 100L;

		Mockito.when(trancheVerificationRepository.findBytranchedetkeyAndIsActive(any(),any())).thenThrow(RuntimeException.class);
		Assertions.assertThrows(VridhiIntegrationServiceException.class,
				() -> trancheDetailsServiceImpl.getTrancheVerificationDetails(trancheKey,null));
	}
	

	 @Test
	   void testAddVerification_Success() {
		 List<TrancheVerificationDetailsRequest> trancheVerificationDetailsRequest = new ArrayList<>();
		 TrancheVerificationDetailsRequest detailsRequest = new TrancheVerificationDetailsRequest();
		 detailsRequest.setVerificationid("sdf");
		 detailsRequest.setIsmanualverification(Boolean.TRUE);
		 trancheVerificationDetailsRequest.add(detailsRequest);
			List<TrancheVerificationDetails> trancheVerificationDetails = new  ArrayList<>();
			TrancheVerificationDetails verificationDetails = new TrancheVerificationDetails();
			verificationDetails.setVerificationid("sdf");
			trancheVerificationDetails.add(verificationDetails);
			Mockito.when(trancheVerificationRepository.findBytranchedetkeyAndIsActive(Mockito.any(), Mockito.any())).thenReturn(trancheVerificationDetails);
		 trancheDetailsServiceImpl.addVerification(123l, trancheVerificationDetailsRequest);
	    }
	 
	 @Test
	   void testAddVerification_IdNotMatchedSuccess() {
		 List<TrancheVerificationDetailsRequest> trancheVerificationDetailsRequest = new ArrayList<>();
		 TrancheVerificationDetailsRequest detailsRequest = new TrancheVerificationDetailsRequest();
		 detailsRequest.setVerificationid("sdddf");
		 detailsRequest.setIsmanualverification(Boolean.TRUE);
		 trancheVerificationDetailsRequest.add(detailsRequest);
			List<TrancheVerificationDetails> trancheVerificationDetails = new  ArrayList<>();
			TrancheVerificationDetails verificationDetails = new TrancheVerificationDetails();
			verificationDetails.setVerificationid("sdf");
			trancheVerificationDetails.add(verificationDetails);
			Mockito.when(trancheVerificationRepository.findBytranchedetkeyAndIsActive(Mockito.any(), Mockito.any())).thenReturn(trancheVerificationDetails);
		 trancheDetailsServiceImpl.addVerification(123l, trancheVerificationDetailsRequest);
	    }

	@Test
	void testFetchTrancheDetails() {
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(1l);
		Tranche tranche = new Tranche();
		Beneficiary beneficiary = new Beneficiary();
		TrancheFee trancheFee = new TrancheFee();
		Mockito.when(disbursementRepository.findByProspectcodeAndIsactive(any(), any())).thenReturn(disbursement);
		when(trancheRepository.findByDisbursementKeyAndIsActive(any(), any())).thenReturn(Arrays.asList(tranche));
		when(beneficiaryDetailsRepository.findByTrancheDetKeyAndIsActive(any(), any()))
				.thenReturn(Arrays.asList(beneficiary));
		when(trancheFeesRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(Arrays.asList(trancheFee));
		assertNotNull(trancheDetailsServiceImpl.fetchTrancheDetails("","VHF449", null));
	}

	@Test
	void testFetchTrancheDetails_IF_StatusNotEmpty() {
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(1l);
		Tranche tranche = new Tranche();
		Beneficiary beneficiary = new Beneficiary();
		TrancheFee trancheFee = new TrancheFee();
		Mockito.when(disbursementRepository.findByApplicationkeyAndIsactive(any(), any())).thenReturn(disbursement);
		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(any(), any(), any()))
				.thenReturn(Arrays.asList(tranche));
		when(beneficiaryDetailsRepository.findByTrancheDetKeyAndIsActive(any(), any()))
				.thenReturn(Arrays.asList(beneficiary));
		when(trancheFeesRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(Arrays.asList(trancheFee));
		assertNotNull(trancheDetailsServiceImpl.fetchTrancheDetails("123", null,"test"));
	}

	@Test
	void testFetchTrancheDetails_IF_TrancheEmpty() {
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(1l);
		Mockito.when(disbursementRepository.findByApplicationkeyAndIsactive(any(), any())).thenReturn(disbursement);
		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(any(), any(), any())).thenReturn(null);
		assertNotNull(trancheDetailsServiceImpl.fetchTrancheDetails("123",null, "test"));
	}

	@Test
	void testFetchTrancheDetails_IF_benefeciaryAndTrancheFeestEmpty() {
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(1l);
		Tranche tranche = new Tranche();
		tranche.setTrancheDetKey(1l);
		Mockito.when(disbursementRepository.findByApplicationkeyAndIsactive(any(), any())).thenReturn(disbursement);
		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(any(), any(), any()))
				.thenReturn(Arrays.asList(tranche));
		when(beneficiaryDetailsRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(null);
		when(trancheFeesRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(null);
		assertNotNull(trancheDetailsServiceImpl.fetchTrancheDetails("123",null, "test"));
	}

	@Test
	void testFetchTrancheDetails_NotFound() {
		Mockito.when(disbursementRepository.findByApplicationkeyAndIsactive(any(), any())).thenReturn(null);
		Assertions.assertThrows(VridhiIntegrationServiceException.class,
				() -> trancheDetailsServiceImpl.fetchTrancheDetails("123",null, null));
	}

	@Test
	void testFetchTrancheDetails_Exception() {
		Mockito.when(disbursementRepository.findByApplicationkeyAndIsactive(any(), any()))
				.thenThrow(RuntimeException.class);
		Assertions.assertThrows(VridhiIntegrationServiceException.class,
				() -> trancheDetailsServiceImpl.fetchTrancheDetails("123",null, null));
	}

	@Test
	void testAddTranche_ActiveTrancheException() {
		TrancheRequest trancheRequest = new TrancheRequest();
		TrancheDetails trancheDetails = new TrancheDetails();
		DisbursementDetails disbursementDetails = new DisbursementDetails();
		trancheDetails.setStatus("SUBMITTED");
		trancheDetails.setTrancheDetKey(12L);
		trancheRequest.setTrancheDetails(trancheDetails);
		trancheRequest.setDisbursementDetails(disbursementDetails);
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(1l);
		Tranche tranche = new Tranche();
		tranche.setStatus("APPROVED");
		Mockito.when(trancheRepository.findByDisbursementKeyAndIsActiveAndStatusNotIn(any(), any(), any())).thenReturn(List.of(tranche));
		Mockito.when(disbursementRepository.findByApplicationkeyAndIsactive(any(), any())).thenReturn(disbursement);
		assertThatThrownBy(() -> trancheDetailsServiceImpl.addTranche(trancheRequest, 1234L))
				.isInstanceOf(VridhiIntegrationServiceException.class);
	}

	@Test
	void testAddTranche_DisburesementException() {
		TrancheRequest trancheRequest = new TrancheRequest();
		Mockito.when(disbursementRepository.findByApplicationkeyAndIsactive(any(), any())).thenReturn(null);
		assertThatThrownBy(() -> trancheDetailsServiceImpl.addTranche(trancheRequest, 1234L))
				.isInstanceOf(VridhiIntegrationServiceException.class);
	}

	@Test
	void testAddTranche_TechincalException() {
		TrancheRequest trancheRequest = new TrancheRequest();
		TrancheDetails trancheDetails = new TrancheDetails();
		trancheDetails.setStatus("DRAFT");
		DisbursementDetails disbursementDetails = new DisbursementDetails();
		trancheRequest.setDisbursementDetails(disbursementDetails);
		trancheRequest.setTrancheDetails(trancheDetails);
		Disbursement disbursement = new Disbursement();
		Mockito.when(disbursementRepository.findByApplicationkeyAndIsactive(any(), any())).thenReturn(disbursement);
		Mockito.when(disbursementRepository.save(any())).thenThrow(RuntimeException.class);
		assertThatThrownBy(() -> trancheDetailsServiceImpl.addTranche(trancheRequest, 123L))
				.isInstanceOf(Exception.class);
	}

	@Test
	void testAddTranche_Draft() {
		TrancheRequest trancheRequest = new TrancheRequest();
		TrancheVerificationDetailsRequest trancheVerificationDetailsRequest = new TrancheVerificationDetailsRequest();
		trancheVerificationDetailsRequest.setVerificationid("asdf");
		trancheVerificationDetailsRequest.setIsmanualverification(true);
		List<TrancheVerificationDetailsRequest> detailsRequestsList = new ArrayList<>();
		trancheVerificationDetailsRequest.setIsmanualverification(true);
		trancheVerificationDetailsRequest.setVerificationid("1234");
		detailsRequestsList.add(trancheVerificationDetailsRequest);
		TrancheDetails trancheDetails = new TrancheDetails();
		trancheDetails.setStatus("DRAFT");
		Remarks remark = new Remarks();
		remark.setRemark(null);
		trancheDetails.setRemarks(Arrays.asList(remark));
		trancheDetails.setVerificationId(detailsRequestsList);
		DisbursementDetails disbursementDetails = new DisbursementDetails();
		disbursementDetails.setTotalFees(BigDecimal.ONE);
		disbursementDetails.setNetDisbursementAmount(BigDecimal.TEN);
		disbursementDetails.setEmiOn("test");;
		disbursementDetails.setInstallmentDueDate("test");
		disbursementDetails.setGrossDisbursedAmount(BigDecimal.ONE);
		disbursementDetails.setEmiType("test");
		disbursementDetails.setGrossDisbursementAmount(BigDecimal.ONE);
		trancheRequest.setDisbursementDetails(disbursementDetails);
		trancheRequest.setTrancheDetails(trancheDetails);
		Disbursement disbursement = new Disbursement();
		Tranche tranche = new Tranche();
		Mockito.when(disbursementRepository.findByApplicationkeyAndIsactive(any(), any())).thenReturn(disbursement);
		Mockito.when(disbursementRepository.save(any())).thenReturn(disbursement);
		
		Mockito.when(trancheRepository.save(any())).thenReturn(tranche);
		Mockito.when(lmsBusinessDateRepository.findBusinessdateByIsactive()).thenReturn("1/1/1919");
		List<TrancheVerificationDetails> trancheVerificationDetails = new  ArrayList<>();
		TrancheVerificationDetails verificationDetails = new TrancheVerificationDetails();
		verificationDetails.setVerificationid("sdf");
		trancheVerificationDetails.add(verificationDetails);
		Mockito.when(trancheVerificationRepository.findBytranchedetkeyAndIsActive(Mockito.any(), Mockito.any())).thenReturn(trancheVerificationDetails);
		assertNotNull(trancheDetailsServiceImpl.addTranche(trancheRequest, 123L));
	}

	@Test
	void testAddTranche_Submitted() {
		TrancheRequest trancheRequest = new TrancheRequest();
		TrancheVerificationDetailsRequest trancheVerificationDetailsRequest = new TrancheVerificationDetailsRequest();
		trancheVerificationDetailsRequest.setVerificationid("asdf");
		trancheVerificationDetailsRequest.setIsmanualverification(true);
//		trancheRequest.setTrancheVerificationDetailsRequest(trancheVerificationDetailsRequest);
		TrancheDetails trancheDetails = new TrancheDetails();
		TrancheFeesDetails trancheFeesDetails = new TrancheFeesDetails();
		DisbursementDetails disbursementDetails = new DisbursementDetails();
		trancheDetails.setStatus("SUBMITTED");
		trancheDetails.setVerificationId(Arrays.asList(trancheVerificationDetailsRequest));
		trancheRequest.setDisbursementDetails(disbursementDetails);
		trancheRequest.setTrancheDetails(trancheDetails);
		trancheRequest.setTrancheFeesDetails(List.of(trancheFeesDetails));
		Disbursement disbursement = new Disbursement();
		Tranche tranche = new Tranche();
		TrancheFee trancheFee = new TrancheFee();
		trancheFee.setIsActive(1);
		Mockito.when(disbursementRepository.findByApplicationkeyAndIsactive(any(), any())).thenReturn(disbursement);
		Mockito.when(disbursementRepository.save(any())).thenReturn(disbursement);
		Mockito.when(trancheRepository.save(any())).thenReturn(tranche);
		Mockito.when(trancheFeesRepository.saveAll(any())).thenReturn(List.of(trancheFee));
		List<TrancheVerificationDetails> trancheVerificationDetails = new  ArrayList<>();
		TrancheVerificationDetails verificationDetails = new TrancheVerificationDetails();
		verificationDetails.setVerificationid("sdf");
		trancheVerificationDetails.add(verificationDetails);
		Mockito.when(trancheVerificationRepository.findBytranchedetkeyAndIsActive(Mockito.any(), Mockito.any())).thenReturn(trancheVerificationDetails);
		assertNotNull(trancheDetailsServiceImpl.addTranche(trancheRequest, 123L));
	}

	@Test
	void testUpdateTranche_DisburesementException() {
		TrancheRequest trancheRequest = new TrancheRequest();
		Mockito.when(disbursementRepository.findByApplicationkeyAndIsactive(any(), any())).thenReturn(null);
		assertThatThrownBy(() -> trancheDetailsServiceImpl.updateTranche(trancheRequest, 123L, 12L))
				.isInstanceOfAny(VridhiIntegrationServiceException.class);
	}

	@Test
	void testUpdateTranche_TechincalException() {
		TrancheRequest trancheRequest = new TrancheRequest();
		TrancheDetails details = new TrancheDetails();
		details.setStatus("APPROVED");
		trancheRequest.setTrancheDetails(details);
		DisbursementDetails disbursementDetails = new DisbursementDetails();
		Disbursement disbursement = new Disbursement();
		trancheRequest.setDisbursementDetails(disbursementDetails);
		Mockito.when(disbursementRepository.findByApplicationkeyAndIsactive(any(), any())).thenReturn(disbursement);
		assertThatThrownBy(() -> trancheDetailsServiceImpl.updateTranche(trancheRequest, 123L, 12L))
				.isInstanceOfAny(Exception.class);
	}
	
	@ParameterizedTest
	@CsvSource(value = { "DRAFT", "AUTHORIZED", "REJECTED" })
	void testUpdateTranche_IncorrectStatus(String status) {
		TrancheRequest trancheRequest = new TrancheRequest();
		TrancheDetails details = new TrancheDetails();
		details.setStatus(status);
		trancheRequest.setTrancheDetails(details);
		DisbursementDetails disbursementDetails = new DisbursementDetails();
		Disbursement disbursement = new Disbursement();
		trancheRequest.setDisbursementDetails(disbursementDetails);
		Mockito.when(disbursementRepository.findByApplicationkeyAndIsactive(any(), any())).thenReturn(disbursement);
		assertThatThrownBy(() -> trancheDetailsServiceImpl.updateTranche(trancheRequest, 123L, 12L))
				.isInstanceOfAny(Exception.class);
	}

	@Test
	void testUpdateTranche_TrancheException() {
		TrancheRequest trancheRequest = new TrancheRequest();
		TrancheDetails trancheDetails = new TrancheDetails();
		trancheDetails.setStatus("DRAFT");
		trancheRequest.setTrancheDetails(trancheDetails);
		Disbursement disbursement = new Disbursement();
		DisbursementDetails disbursementDetails = new DisbursementDetails();
		disbursementDetails.setDisbursementKey(1l);
		trancheRequest.setDisbursementDetails(disbursementDetails);
		Mockito.when(disbursementRepository.findByApplicationkeyAndIsactive(any(), any())).thenReturn(disbursement);
		Mockito.when(disbursementRepository.save(any())).thenReturn(disbursement);
		Mockito.when(trancheRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(null);
		assertThatThrownBy(() -> trancheDetailsServiceImpl.updateTranche(trancheRequest, 123L, 12L))
				.isInstanceOf(VridhiIntegrationServiceException.class);
	}

	@Test
	void testUpdateTranche_UpdateTrancheFeeInactive() {
		Disbursement disbursement = new Disbursement();
		DisbursementDetails disbursementDetails = new DisbursementDetails();
		Tranche tranche = new Tranche();
		TrancheFee fee = new TrancheFee();
		TrancheDetails trancheDetails = new TrancheDetails();
		trancheDetails.setStatus("DRAFT");
		TrancheRequest trancheRequest = new TrancheRequest();
		TrancheFeesDetails trancheFeesDetails = new TrancheFeesDetails();
		trancheFeesDetails.setTrancheFeeDetKey(12L);
		trancheFeesDetails.setFeeStatus(0);
		trancheRequest.setDisbursementDetails(disbursementDetails);
		trancheRequest.setTrancheDetails(trancheDetails);
		trancheRequest.setTrancheFeesDetails(List.of(trancheFeesDetails));
		Mockito.when(disbursementRepository.findByApplicationkeyAndIsactive(any(), any())).thenReturn(disbursement);
		Mockito.when(disbursementRepository.save(any())).thenReturn(disbursement);
		Mockito.when(trancheRepository.findByTrancheDetKeyAndIsActive(any(), any()))
				.thenReturn(tranche);
		Mockito.when(trancheRepository.save(any())).thenReturn(tranche);
		Mockito.when(trancheFeesRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(List.of(fee));
		assertNotNull(trancheDetailsServiceImpl.updateTranche(trancheRequest, 123L, 12L));
	}
	
	@Test
	void testUpdateTranche_UpdateTrancheFeeActive() {
		Disbursement disbursement = new Disbursement();
		DisbursementDetails disbursementDetails = new DisbursementDetails();
		Tranche tranche = new Tranche();
		TrancheFee fee = new TrancheFee();
		fee.setIsActive(1);
		TrancheDetails trancheDetails = new TrancheDetails();
		trancheDetails.setStatus("DRAFT");
		TrancheRequest trancheRequest = new TrancheRequest();
		TrancheFeesDetails trancheFeesDetails = new TrancheFeesDetails();
		trancheFeesDetails.setTrancheFeeDetKey(12L);
		trancheFeesDetails.setFeeStatus(1);
		trancheRequest.setDisbursementDetails(disbursementDetails);
		trancheRequest.setTrancheDetails(trancheDetails);
		trancheRequest.setTrancheFeesDetails(List.of(trancheFeesDetails));
		Mockito.when(disbursementRepository.findByApplicationkeyAndIsactive(any(), any())).thenReturn(disbursement);
		Mockito.when(disbursementRepository.save(any())).thenReturn(disbursement);
		Mockito.when(trancheRepository.findByTrancheDetKeyAndIsActive(any(), any()))
				.thenReturn(tranche);
		Mockito.when(trancheRepository.save(any())).thenReturn(tranche);
		Mockito.when(trancheFeesRepository.saveAll(any())).thenReturn(List.of(fee));
		assertNotNull(trancheDetailsServiceImpl.updateTranche(trancheRequest, 123L, 12L));
	}

	@Test
	void testUpdateTranche_UpdateTrancheWithoutFee() {
		Disbursement disbursement = new Disbursement();
		DisbursementDetails disbursementDetails = new DisbursementDetails();
		Tranche tranche = new Tranche();
		TrancheDetails trancheDetails = new TrancheDetails();
		trancheDetails.setStatus("DRAFT");
		TrancheRequest trancheRequest = new TrancheRequest();
		trancheRequest.setDisbursementDetails(disbursementDetails);
		trancheRequest.setTrancheDetails(trancheDetails);
		Mockito.when(disbursementRepository.findByApplicationkeyAndIsactive(any(), any())).thenReturn(disbursement);
		Mockito.when(disbursementRepository.save(any())).thenReturn(disbursement);
		Mockito.when(trancheRepository.findByTrancheDetKeyAndIsActive(any(), any()))
				.thenReturn(tranche);
		Mockito.when(trancheRepository.save(any())).thenReturn(tranche);
		assertNotNull(trancheDetailsServiceImpl.updateTranche(trancheRequest, 123L, 12L));
	}
	
	@Test
	void testUpdateTranche_UpdateTrancheRejectedWithoutFee() {
		Disbursement disbursement = new Disbursement();
		DisbursementDetails disbursementDetails = new DisbursementDetails();
		Tranche tranche = new Tranche();
		TrancheDetails trancheDetails = new TrancheDetails();
		trancheDetails.setStatus("REJECTED");
		TrancheRequest trancheRequest = new TrancheRequest();
		trancheRequest.setDisbursementDetails(disbursementDetails);
		trancheRequest.setTrancheDetails(trancheDetails);
		Mockito.when(disbursementRepository.findByApplicationkeyAndIsactive(any(), any())).thenReturn(disbursement);
		Mockito.when(disbursementRepository.save(any())).thenReturn(disbursement);
		Mockito.when(trancheRepository.findByTrancheDetKeyAndIsActive(any(), any()))
				.thenReturn(tranche);
		Mockito.when(trancheRepository.save(any())).thenReturn(tranche);
		assertNotNull(trancheDetailsServiceImpl.updateTranche(trancheRequest, 123L, 12L));
	}

	@Test
	void testFetchTranche_DisbursementException() {
		Mockito.when(disbursementRepository.findByApplicationkeyAndIsactive(any(), any())).thenReturn(null);
		assertThatThrownBy(() -> trancheDetailsServiceImpl.retrieveTrancheDetails(1234L, 12L))
				.isInstanceOf(VridhiIntegrationServiceException.class);
	}

	@Test
	void testFetchTranche_TrancheException() {
		Disbursement disbursement = new Disbursement();
		Mockito.when(disbursementRepository.findByApplicationkeyAndIsactive(any(), any())).thenReturn(disbursement);
		Mockito.when(trancheRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(null);
		assertThatThrownBy(() -> trancheDetailsServiceImpl.retrieveTrancheDetails(1234L, 12L))
				.isInstanceOf(VridhiIntegrationServiceException.class);
	}

	@Test
	void testFetchTranche_TechnicalException() {
		Disbursement disbursement = new Disbursement();
		Mockito.when(disbursementRepository.findByApplicationkeyAndIsactive(any(), any())).thenReturn(disbursement);
		Mockito.when(trancheRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenThrow(RuntimeException.class);
		assertThatThrownBy(() -> trancheDetailsServiceImpl.retrieveTrancheDetails(1234L, 12L)).isInstanceOf(Exception.class);
	}

	@Test
	void testFetchTranche() {
		Disbursement disbursement = new Disbursement();
		Tranche tranche = new Tranche();
		Beneficiary beneficiary = new Beneficiary();
		TrancheFee trancheFee = new TrancheFee();
		Map<String, List<String>> remarks = new HashMap<String, List<String>>();
		remarks.put("remarks", List.of("Tranche added"));
		tranche.setTrancheDetKey(12L);
		tranche.setRemarks(remarks);
		Mockito.when(disbursementRepository.findByApplicationkeyAndIsactive(any(), any())).thenReturn(disbursement);
		Mockito.when(trancheRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(tranche);
		Mockito.when(beneficiaryDetailsRepository.findByTrancheDetKeyAndIsActive(any(), any()))
				.thenReturn(List.of(beneficiary));
		Mockito.when(trancheFeesRepository.findByTrancheDetKeyAndIsActive(any(), any()))
				.thenReturn(Arrays.asList(trancheFee));
		assertNotNull(trancheDetailsServiceImpl.retrieveTrancheDetails(1234L, 12L));
	}

	@Test
	void testFetchTranche_NullBeneficiaryAndFees() {
		Disbursement disbursement = new Disbursement();
		Tranche tranche = new Tranche();
		tranche.setTrancheDetKey(12L);
		Mockito.when(disbursementRepository.findByApplicationkeyAndIsactive(any(), any())).thenReturn(disbursement);
		Mockito.when(trancheRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(tranche);
		Mockito.when(beneficiaryDetailsRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(List.of());
		Mockito.when(trancheFeesRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(null);
		assertNotNull(trancheDetailsServiceImpl.retrieveTrancheDetails(1234L, 12L));
	}
	
	@Test
	void testUpdateStatusAndRemarks() {
		StatusDetails details=new StatusDetails();
		Remarks remark = new Remarks();
		remark.setRemark(null);
		details.setRemarks(Arrays.asList(remark));
		details.setStatus("test");
		details.setIsPaymentRelease(false);	
		Mockito.when(trancheRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(new Tranche());
		assertNotNull(trancheDetailsServiceImpl.updateStatusAndRemarks(details, 1l));
	}
	
	@Test
	void testUpdateStatusAndRemarks_SetStatus() {
		StatusDetails details=new StatusDetails();
		details.setLoginDocId("1");
		details.setDisbursementDocId("1");
		Remarks remark = new Remarks();
		remark.setRemark(Arrays.asList("123"));
		details.setRemarks(Arrays.asList(remark));
		TrancheLog trancheLog = new TrancheLog();
		HashMap<String, List<String>> remarkLog = new HashMap<>();
		remarkLog.put("remarks", Arrays.asList("ABC"));
		trancheLog.setRemarks(remarkLog);
		trancheLog.setCreatedDt(new Timestamp(System.currentTimeMillis()));
		List<TrancheLog> trancheLogs = Arrays.asList(trancheLog);
		when(trancheLogRepository.findByTrancheDetKeyAndIsActiveOrderByCreatedDtAsc(
				any(), any())).thenReturn(trancheLogs);
		Mockito.when(trancheRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(new Tranche());
		assertNotNull(trancheDetailsServiceImpl.updateStatusAndRemarks(details, 1l));
	}

	@Test
	void testUpdateStatusAndRemarks_VridhiException() {
		StatusDetails details=new StatusDetails();
		Mockito.when(trancheRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(null);
		Assertions.assertThrows(VridhiIntegrationServiceException.class, ()->trancheDetailsServiceImpl.updateStatusAndRemarks(details, 1l));
	}
	
	@Test
	void testUpdateStatusAndRemarks_Exception() {
		StatusDetails details = new StatusDetails();
		Mockito.when(trancheRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenThrow(new RuntimeException());
		Assertions.assertThrows(VridhiIntegrationServiceException.class,
				() -> trancheDetailsServiceImpl.updateStatusAndRemarks(details, 1l));
	}

	@Test
	void testDeleteTrancheDetails() {
		Tranche tranche=new Tranche();
		tranche.setStatus("Draft"); 
		List<TrancheFee> trancheFees=new ArrayList<>();
		trancheFees.add(new TrancheFee());
		List<Beneficiary> beneficiaries=new ArrayList<>();
		beneficiaries.add(new Beneficiary());
		List<TrancheLog> trancheLogs=new ArrayList<>();
		trancheLogs.add(new TrancheLog());
		Mockito.when(trancheRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(tranche);
		Mockito.when(trancheFeesRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(trancheFees);
		Mockito.when(beneficiaryDetailsRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(beneficiaries);
		Mockito.when(trancheLogRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(trancheLogs);
		trancheDetailsServiceImpl.deleteTrancheDetails(111l);
		Mockito.verify(trancheRepository, times(1)).save(Mockito.any());
	}
	
	@Test
	void testDeleteTrancheDetails_EmptyList() {
		Tranche tranche=new Tranche();
		tranche.setStatus("Draft"); 
		Mockito.when(trancheRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(tranche);
		Mockito.when(trancheFeesRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(new ArrayList<TrancheFee>());
		Mockito.when(beneficiaryDetailsRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(new ArrayList<Beneficiary>());
		Mockito.when(trancheLogRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(new ArrayList<TrancheLog>());
		trancheDetailsServiceImpl.deleteTrancheDetails(111l);
		Mockito.verify(trancheRepository, times(1)).save(Mockito.any());
	}
	
	@Test
	void testDeleteTrancheDetails_TrancheNotFound() {
		Mockito.when(trancheRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(null);
		Assertions.assertThrows(VridhiIntegrationServiceException.class, ()-> trancheDetailsServiceImpl.deleteTrancheDetails(111l));
	}
	
	@Test
	void testDeleteTrancheDetails_TrancheStatusNotFound() {
		Tranche tranche=new Tranche();
		tranche.setStatus("Rejected"); 
		Mockito.when(trancheRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(tranche);
		Assertions.assertThrows(VridhiIntegrationServiceException.class, ()-> trancheDetailsServiceImpl.deleteTrancheDetails(111l));
	}
	
	@Test
	void testDeleteTrancheDetails_InternalServerError() {
		Mockito.when(trancheRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenThrow(new RuntimeException());
		Assertions.assertThrows(Exception.class, ()-> trancheDetailsServiceImpl.deleteTrancheDetails(111l));
	}
	
	@Test
	void testgetDisbursementStage() {
		Disbursement disbursement = new Disbursement();
		List<String> list = List.of("DISBURSAL API");
		Mockito.when(disbursementRespository.findByApplicationkeyAndIsactive(any(), any())).thenReturn(disbursement);
		trancheDetailsServiceImpl.getDisbursementStage(1234l, 1234l, list);
	}
	

	@Test
	void testgetDisbursementStageTrancheNull() {
		Disbursement disbursement = new Disbursement();
		List<String> list = List.of("DISBURSAL API");
		Mockito.when(disbursementRespository.findByApplicationkeyAndIsactive(any(), any())).thenReturn(disbursement);
		trancheDetailsServiceImpl.getDisbursementStage(1234l, null, list);
	}
	
	@Test
	void testgetDisbursementStageEx() {
		//Disbursement disbursement = new Disbursement();
		List<String> list = List.of("DISBURSAL API");
		Mockito.when(disbursementRespository.findByApplicationkeyAndIsactive(any(), any())).thenThrow(new VridhiIntegrationServiceException());
		Assertions.assertThrows(VridhiIntegrationServiceException.class,
				() -> trancheDetailsServiceImpl.getDisbursementStage(1234l, null, list));
	}
	
	@Test
	void testUpdateTechnicalVerification_Ex_NoTranche() {
		TechnicalVerificationDetails req = new TechnicalVerificationDetails();
		req.setTrancheDetails(new TrancheDetails());
		TrancheVerificationDetailsRequest veriDetail = new TrancheVerificationDetailsRequest();
		veriDetail.setVerificationid("V123");
		req.setVerificationList(Arrays.asList(veriDetail));
		when(trancheRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(null);
		Assertions.assertThrows(VridhiIntegrationServiceException.class,
				() -> trancheDetailsServiceImpl.updateTechnicalVerification(1234L, req, false));
	}
	
	@Test
	void testUpdateTechnicalVerification_EmptyVerifyList() {
		TechnicalVerificationDetails req = new TechnicalVerificationDetails();
		TrancheDetails trancheDetails = new TrancheDetails();
		trancheDetails.setIsTechnicalCompleted(true);
		req.setTrancheDetails(trancheDetails);
		when(trancheRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(new Tranche());
		when(trancheRepository.save(any())).thenReturn(new Tranche());
		assertNotNull(trancheDetailsServiceImpl.updateTechnicalVerification(1234L, req, false));
	}
	
	@Test
	void testUpdateTechnicalVerification_Success() {
		TechnicalVerificationDetails req = new TechnicalVerificationDetails();
		req.setTrancheDetails(new TrancheDetails());
		TrancheVerificationDetailsRequest veriDetail = new TrancheVerificationDetailsRequest();
		veriDetail.setVerificationid("V123");
		req.setVerificationList(Arrays.asList(veriDetail,new TrancheVerificationDetailsRequest()));
		TrancheVerificationDetails v = new TrancheVerificationDetails();
		v.setVerificationid("V123");
		when(trancheRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(new Tranche());
		when(trancheRepository.save(any())).thenReturn(new Tranche());
		when(trancheVerificationRepository
				.findBytranchedetkeyAndIsActive(any(),any())).thenReturn(Arrays.asList(v));
		assertNotNull(trancheDetailsServiceImpl.updateTechnicalVerification(1234L, req, false));
	}
	
	@Test
	void testUpdateTechnicalVerification_DeleteVerifications() {
		TechnicalVerificationDetails req = new TechnicalVerificationDetails();
		TrancheDetails trancheDetails = new TrancheDetails();
		trancheDetails.setIsTechnicalCompleted(true);
		req.setTrancheDetails(trancheDetails);
		when(trancheRepository.findByTrancheDetKeyAndIsActive(any(), any())).thenReturn(new Tranche());
		when(trancheRepository.save(any())).thenReturn(new Tranche());
		when(trancheVerificationRepository.findBytranchedetkeyAndIsActive(any(), any()))
				.thenReturn(Arrays.asList(new TrancheVerificationDetails()));
		assertNotNull(trancheDetailsServiceImpl.updateTechnicalVerification(1234L, req, true));
	}

	@Test
	void testSaveNewLoanDetails_Success() {
		DisbursementDetails disbursement = new DisbursementDetails();
		disbursement.setProspectCode("VHF1000");
		Disbursement disbursementEntity = new Disbursement();
		disbursementEntity.setDisbursementkey(123L);
		Mockito.when(disbursementRepository.save(any())).thenReturn(disbursementEntity);
		DisbursementDetails disbursementDetails = trancheDetailsServiceImpl.saveNewLoanDetails(disbursement, 123L);
		assertNotNull(disbursementDetails);
		assertEquals("VHF1000", disbursementDetails.getProspectCode());
		assertEquals(123L, disbursementDetails.getDisbursementKey());
	}

	@Test
	void testSaveNewLoanDetails_Exception() {
		Disbursement disbursement = new Disbursement();
		Mockito.when(disbursementRepository.findByApplicationkeyAndIsactive(any(), any())).thenReturn(disbursement);
		assertThatThrownBy(() -> trancheDetailsServiceImpl.saveNewLoanDetails(new DisbursementDetails(), 123L))
				.isInstanceOf(VridhiIntegrationServiceException.class);
	}
}
