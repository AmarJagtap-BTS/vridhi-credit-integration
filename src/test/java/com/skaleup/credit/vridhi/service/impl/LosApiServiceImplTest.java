package com.skaleup.credit.vridhi.service.impl;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.hibernate.HibernateException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.http.HttpHeaders;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.util.CollectionUtils;

import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.google.gson.Gson;
import com.mongodb.assertions.Assertions;
import com.skaleup.credit.vridhi.bean.BusinessDateBean;
import com.skaleup.credit.vridhi.bean.RepaymentScheduleResponseBean;
import com.skaleup.credit.vridhi.bean.TrancheCancellationReqBean;
import com.skaleup.credit.vridhi.bean.TrancheStatusRequestBean;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;
import com.skaleup.credit.vridhi.bean.ExternalApiMongodata;
import com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant;
import com.skaleup.credit.vridhi.model.Disbursement;
import com.skaleup.credit.vridhi.model.LmsBusinessDate;
import com.skaleup.credit.vridhi.model.Tranche;
import com.skaleup.credit.vridhi.model.TrancheFee;
import com.skaleup.credit.vridhi.publisher.EventPublisher;
import com.skaleup.credit.vridhi.repository.DisbursementRepository;
import com.skaleup.credit.vridhi.repository.DisbursementStageRepository;
import com.skaleup.credit.vridhi.repository.LmsBusinessDateLogsRepository;
import com.skaleup.credit.vridhi.repository.LmsBusinessDateRepository;
import com.skaleup.credit.vridhi.repository.MongoDBRepository;
import com.skaleup.credit.vridhi.repository.TrancheFeesRepository;
import com.skaleup.credit.vridhi.repository.TrancheLogRepository;
import com.skaleup.credit.vridhi.repository.TrancheRepository;
import com.skaleup.credit.vridhi.service.LmsApiIntegrationService;

@ExtendWith(MockitoExtension.class)
public class LosApiServiceImplTest {

	@InjectMocks
	private LosApiServiceImpl losApiServiceImpl;

	@Mock
	private BFLLoggerUtilExt logger;

	@Mock
	private LmsBusinessDateRepository lmsBusinessDateRepository;

	@Mock
	private LmsBusinessDateLogsRepository lmsBusinessDateLogsRepository;

	@Mock
	private DisbursementRepository disbursementRepository;
	
	@Mock
	private TrancheRepository trancheDetailsRepository;
	
	@Mock
	private TrancheFeesRepository trancheFeesDetailsRepository;
	
	@Mock
	private TrancheLogRepository trancheLogRepository;
	
	@Mock
	private HttpHeaders httpHeaders;
	
	@Mock
	private MongoOperations vridhiDisbursementMongoTemplate;
	
	@Mock
	private MongoDBRepository mongoDBRepository;
	
	@Mock
	private LmsApiIntegrationService lmsApiIntegrationService;
	
	@Mock
	private EventPublisher eventPublisher;
	
	@Mock
	private DisbursementStageRepository disbursementStageRepository;

	@BeforeEach
	public void setup() {
		MockitoAnnotations.initMocks(this);
		ReflectionTestUtils.setField(losApiServiceImpl, "vridhiDisbursementCollectionName", "vridhiDisbursementCollectionName");
	}

	@Test
	public void saveBusinessDateTest_null() {
		assertThrows(Exception.class, () -> {
			losApiServiceImpl.saveBusinessDate(null, httpHeaders);
		});
	}

	@Test
	public void saveBusinessDateTest_empty() {
		assertThrows(Exception.class, () -> {
			losApiServiceImpl.saveBusinessDate(new BusinessDateBean(), httpHeaders);
		});
	}

	@Test
	public void saveBusinessDateTest_Success_BatchAlreadyStarted() {
		BusinessDateBean businessDateBean = new BusinessDateBean();
		businessDateBean.setCurrentBusinessDate("2023-06-18");
		businessDateBean.setLmsBlockedFlag(true);
		LmsBusinessDate lmsBusinessDate = new LmsBusinessDate();
		lmsBusinessDate.setBusinessdate("2023-06-2023");
		lmsBusinessDate.setLmsblockedflag(true);
		when(lmsBusinessDateRepository.findByBusinessdateAndIsactive(anyString(), anyInt()))
				.thenReturn(lmsBusinessDate);
		losApiServiceImpl.saveBusinessDate(businessDateBean, httpHeaders);
	}
	
	@Test
	public void saveBusinessDateTest_Success_StartBatch() {
		BusinessDateBean businessDateBean = new BusinessDateBean();
		businessDateBean.setCurrentBusinessDate("2023-06-18");
		businessDateBean.setLmsBlockedFlag(true);
		LmsBusinessDate lmsBusinessDate = new LmsBusinessDate();
		lmsBusinessDate.setBusinessdate("2023-06-2023");
		lmsBusinessDate.setLmsblockedflag(false);
		when(lmsBusinessDateRepository.findByBusinessdateAndIsactive(anyString(), anyInt()))
				.thenReturn(lmsBusinessDate);
		losApiServiceImpl.saveBusinessDate(businessDateBean, httpHeaders);
	}

	@Test
	public void saveBusinessDateTest_Failure_BusinessDate_notFound() {
		BusinessDateBean businessDateBean = new BusinessDateBean();
		businessDateBean.setCurrentBusinessDate("2023-06-18");
		businessDateBean.setLmsBlockedFlag(true);
		LmsBusinessDate lmsBusinessDate = new LmsBusinessDate();
		lmsBusinessDate.setBusinessdate("2023-06-2023");
		when(lmsBusinessDateRepository.findByBusinessdateAndIsactive(anyString(), anyInt())).thenReturn(null);
		assertThrows(Exception.class, () -> {
			losApiServiceImpl.saveBusinessDate(businessDateBean, httpHeaders);
		});
	}

	@Test
	public void saveBusinessDateTest_Success2() {
		BusinessDateBean businessDateBean = new BusinessDateBean();
		businessDateBean.setNewBusinessDate("2023-06-19");
		businessDateBean.setLmsBlockedFlag(false);
		LmsBusinessDate lmsBusinessDate = new LmsBusinessDate();
		lmsBusinessDate.setBusinessdate("2023-06-2023");
		when(lmsBusinessDateRepository.findByLmsblockedflagAndIsactive(anyBoolean(), anyInt()))
				.thenReturn(lmsBusinessDate);
		losApiServiceImpl.saveBusinessDate(businessDateBean, httpHeaders);
	}

	@Test
	public void saveBusinessDateTest_Failure_BusinessDate_active() {
		BusinessDateBean businessDateBean = new BusinessDateBean();
		businessDateBean.setNewBusinessDate("2023-06-19");
		businessDateBean.setLmsBlockedFlag(false);
		LmsBusinessDate lmsBusinessDate = new LmsBusinessDate();
		lmsBusinessDate.setBusinessdate("2023-06-2023");
		when(lmsBusinessDateRepository.findByLmsblockedflagAndIsactive(anyBoolean(), anyInt())).thenReturn(null);
		assertThrows(Exception.class, () -> {
			losApiServiceImpl.saveBusinessDate(businessDateBean, httpHeaders);
		});
	}
	
	@Test
	public void updateTrancheStatusTest_NullProspectCode() {
		TrancheStatusRequestBean trancheStatusRequestBean = new TrancheStatusRequestBean();
		assertThrows(VridhiIntegrationServiceException.class, () -> {
			losApiServiceImpl.updateTrancheStatus(trancheStatusRequestBean, httpHeaders);
		});
	}
	
	@Test
	public void updateTrancheStatusTest_InvalidPaymentStatus() {
		TrancheStatusRequestBean trancheStatusRequestBean = new TrancheStatusRequestBean();
		trancheStatusRequestBean.setProspectCode("1");
		assertThrows(VridhiIntegrationServiceException.class, () -> {
			losApiServiceImpl.updateTrancheStatus(trancheStatusRequestBean, httpHeaders);
		});
	}
	
	@Test
	public void updateTrancheStatusTest_NullDisbursementStatus() {
		TrancheStatusRequestBean trancheStatusRequestBean = new TrancheStatusRequestBean();
		trancheStatusRequestBean.setProspectCode("1");
		trancheStatusRequestBean.setPaymentStatus(VridhiIntegrationConstant.DISBURSED_PAYMENT_DONE);
		when(disbursementRepository.findByProspectcodeAndIsactive(Mockito.any(), Mockito.any())).thenReturn(null);
		assertThrows(VridhiIntegrationServiceException.class, () -> {
			losApiServiceImpl.updateTrancheStatus(trancheStatusRequestBean, httpHeaders);
		});
	}
	
	@Test
	public void updateTrancheStatusTest_NoTranche() {
		TrancheStatusRequestBean trancheStatusRequestBean = new TrancheStatusRequestBean();
		trancheStatusRequestBean.setProspectCode("1");
		trancheStatusRequestBean.setPaymentStatus(VridhiIntegrationConstant.DISBURSED_PAYMENT_DONE);
		Disbursement disbursement = new Disbursement();
		when(disbursementRepository.findByProspectcodeAndIsactive(Mockito.any(), Mockito.any())).thenReturn(disbursement);
		assertThrows(VridhiIntegrationServiceException.class, () -> {
			losApiServiceImpl.updateTrancheStatus(trancheStatusRequestBean, httpHeaders);
		});
	}
	
	@Test
	public void updateTrancheStatusTest_Success() {
		Gson gson = new Gson();
		TrancheStatusRequestBean trancheStatusRequestBean = new TrancheStatusRequestBean();
		trancheStatusRequestBean.setProspectCode("1");
		trancheStatusRequestBean.setPaymentStatus(VridhiIntegrationConstant.DISBURSED_PAYMENT_DONE);
		Disbursement disbursement = new Disbursement();
		when(disbursementRepository.findByProspectcodeAndIsactive(Mockito.any(), Mockito.any()))
				.thenReturn(disbursement);
		List<Tranche> trancheList = new ArrayList<>();
		Tranche tranche = new Tranche();
		tranche.setStatus("AUTHORIZED");
		trancheList.add(tranche);
		when(trancheDetailsRepository.findByDisbursementKeyAndStatusAndIsActive(Mockito.any(), Mockito.any(),
				Mockito.any())).thenReturn(trancheList);
		List<TrancheFee> tranchefeesList = new ArrayList<>();
		when(trancheFeesDetailsRepository.findByTrancheDetKeyAndIsActive(Mockito.any(), Mockito.any())).thenReturn(tranchefeesList);

		String mongoData = "[\n"
				+ "    {\n"
				+ "        \"applicationId\": \"67567567456\",\n"
				+ "        \"dateTime\": \"Apr 16, 2024, 3:48:31 PM\",\n"
				+ "        \"apiName\": \"DISBURSAL API\",\n"
				+ "        \"apiUrl\": \"https://atlasuat.vridhihomefinance.in/miFinServices/api/saveDisbursalMaker.do\",\n"
				+ "        \"request\": {\n"
				+ "            \"AUTHENTICATION\": {\n"
				+ "                \"APP_NAME\": \"MIFIN\",\n"
				+ "                \"APP_PASS\": \"PASS@123\",\n"
				+ "                \"IPADDRESS\": \"10.1.6.219\",\n"
				+ "                \"DEVICE_ID\": \"CRM360\",\n"
				+ "                \"LONGITUDE\": \"77.3877269\",\n"
				+ "                \"LATITUDE\": \"28.6127356\",\n"
				+ "                \"UNIQUE_REQUEST_ID\": \"pXI3RLL7SgDCcO51Oxhzx8TPB\",\n"
				+ "                \"APP_VERSION\": \"\",\n"
				+ "                \"USER_ID\": \"1000000023\"\n"
				+ "            },\n"
				+ "            \"BASICINFO\": {\n"
				+ "                \"PROSPECT_CODE\": \"VHF100000000531\"\n"
				+ "            },\n"
				+ "            \"DISBURSAL_SCHEDULE\": [\n"
				+ "                {\n"
				+ "                    \"DISBURSAL_DATE\": \"\",\n"
				+ "                    \"DISBURSAL_AMOUNT\": \"\",\n"
				+ "                    \"DISBURSAL_STAGE\": \"\"\n"
				+ "                }\n"
				+ "            ],\n"
				+ "            \"INTEREST_RATE_SCHEDULE\": [\n"
				+ "                {\n"
				+ "                    \"START_DATE\": \"\",\n"
				+ "                    \"END_DATE\": \"\",\n"
				+ "                    \"INTEREST_RATE\": \"\"\n"
				+ "                }\n"
				+ "            ],\n"
				+ "            \"CHARGES\": [\n"
				+ "                {\n"
				+ "                    \"STATUS\": \"\",\n"
				+ "                    \"CHARGE_NAME\": \"\",\n"
				+ "                    \"CHARGE_DATE\": \"\",\n"
				+ "                    \"CHARGE_AMT_CALCULATION\": \"\",\n"
				+ "                    \"CHARGE_PERCENTAGE\": \"\",\n"
				+ "                    \"CHARGE_AMOUNT\": \"\",\n"
				+ "                    \"LOANCHARGEID\": \"\"\n"
				+ "                }\n"
				+ "            ],\n"
				+ "            \"TRANCHE_DISBURSAL_SCHEDULE\": {\n"
				+ "                \"PRE_EMI_ASCHARGE\": \"Y\",\n"
				+ "                \"DISBURSAL_AMOUNT\": \"200000\",\n"
				+ "                \"DISBURSAL_STAGE\": \"\",\n"
				+ "                \"DISBURSAL_DATE\": \"11-Apr-2024\"\n"
				+ "            },\n"
				+ "            \"DISBURSAL_DTL\": {\n"
				+ "                \"SEND_TO_AUTHOR\": \"Y\",\n"
				+ "                \"FILE_ACKNOWLEDGEMENT_FLAG\": \"\",\n"
				+ "                \"FILE_ACKNOWLEDGEMENT_DATE\": \"\",\n"
				+ "                \"FILE_ACKNOWLEDGEMENT_HOURS\": \"\",\n"
				+ "                \"FILE_ACKNOWLEDGEMENT_MIN\": \"\",\n"
				+ "                \"FINAL_DISBURSAL\": \"Y\",\n"
				+ "                \"PRINC_RECOVERY_FLAG\": \"Y\"\n"
				+ "            },\n"
				+ "            \"DISBURSAL_DECISION_INFO\": [\n"
				+ "                {\n"
				+ "                    \"APPLICANT_ID\": \"8893271136\",\n"
				+ "                    \"ENTITY_TYPE\": \"1000000001\",\n"
				+ "                    \"ENTITY_NAME\": \"Test Applicant\",\n"
				+ "                    \"DISBURSAL_AMOUNT\": \"99410.000000\",\n"
				+ "                    \"INSTRUMENT_TYPE\": \"1000000001\",\n"
				+ "                    \"ACCOUNT_TYPE\": \"\",\n"
				+ "                    \"BANK_ID\": \"\",\n"
				+ "                    \"BENEFICIARY_NAME\": \"Test Applicant\",\n"
				+ "                    \"ACCOUNT_NO\": \"7465647384657\",\n"
				+ "                    \"IFSC_CODE\": \"HDFC0000088\"\n"
				+ "                },\n"
				+ "                {\n"
				+ "                    \"APPLICANT_ID\": \"562502\",\n"
				+ "                    \"ENTITY_TYPE\": \"1000000002\",\n"
				+ "                    \"ENTITY_NAME\": \"Test Co-Applicant\",\n"
				+ "                    \"DISBURSAL_AMOUNT\": \"99410.000000\",\n"
				+ "                    \"INSTRUMENT_TYPE\": \"1000000001\",\n"
				+ "                    \"ACCOUNT_TYPE\": \"\",\n"
				+ "                    \"BANK_ID\": \"\",\n"
				+ "                    \"BENEFICIARY_NAME\": \"Test Co-Applicant\",\n"
				+ "                    \"ACCOUNT_NO\": \"7465647384657\",\n"
				+ "                    \"IFSC_CODE\": \"HDFC0000088\"\n"
				+ "                }\n"
				+ "            ],\n"
				+ "            \"_class\": \"com.skaleup.credit.vridhi.bean.DisbursalAPIRequest\"\n"
				+ "        },\n"
				+ "        \"response\": {\n"
				+ "            \"STATUS\": \"F\",\n"
				+ "            \"MESSAGE\": \"SUM OF THE DISBURSE AMOUNT SHOULD BE EQUAL TO NET DISBURSAL AMOUNT: 198960 $\",\n"
				+ "            \"DISBURAL_DETAILS\": \"\",\n"
				+ "            \"_class\": \"com.skaleup.credit.vridhi.bean.DisbursalAPIResponse\"\n"
				+ "        }\n"
				+ "    }\n"
				+ "]";
		
		List<ExternalApiMongodata> disbursalMongoDetails = Arrays.asList(gson.fromJson(mongoData, ExternalApiMongodata[].class));
		when(mongoDBRepository.fetchObjectByApplicationIdAndLmsApiName(any(), anyString(), anyString(), anyString())).thenReturn(disbursalMongoDetails);
		
		String repayString = "{\n"
				+ "    \"status\": \"S\",\n"
				+ "    \"message\": \"DATA FETCHED SUCESSFULLY\",\n"
				+ "    \"repaymentSummary\": [\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"19,70,000.00\",\n"
				+ "            \"closingPrincipal\": \"19,48,220.26\",\n"
				+ "            \"dueDate\": \"05-SEP-2025\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"21,779.74\",\n"
				+ "            \"installmentNumber\": 1,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"25,097.26\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"19,48,220.26\",\n"
				+ "            \"closingPrincipal\": \"19,25,362.41\",\n"
				+ "            \"dueDate\": \"05-OCT-2025\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"22,857.85\",\n"
				+ "            \"installmentNumber\": 2,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"24,019.15\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"19,25,362.41\",\n"
				+ "            \"closingPrincipal\": \"19,03,014.00\",\n"
				+ "            \"dueDate\": \"05-NOV-2025\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"22,348.41\",\n"
				+ "            \"installmentNumber\": 3,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"24,528.59\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"19,03,014.00\",\n"
				+ "            \"closingPrincipal\": \"18,79,598.82\",\n"
				+ "            \"dueDate\": \"05-DEC-2025\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"23,415.18\",\n"
				+ "            \"installmentNumber\": 4,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"23,461.82\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"18,79,598.82\",\n"
				+ "            \"closingPrincipal\": \"18,56,667.39\",\n"
				+ "            \"dueDate\": \"05-JAN-2026\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"22,931.43\",\n"
				+ "            \"installmentNumber\": 5,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"23,945.57\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"18,56,667.39\",\n"
				+ "            \"closingPrincipal\": \"18,33,443.82\",\n"
				+ "            \"dueDate\": \"05-FEB-2026\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"23,223.57\",\n"
				+ "            \"installmentNumber\": 6,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"23,653.43\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"18,33,443.82\",\n"
				+ "            \"closingPrincipal\": \"18,07,663.98\",\n"
				+ "            \"dueDate\": \"05-MAR-2026\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"25,779.84\",\n"
				+ "            \"installmentNumber\": 7,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"21,097.16\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"18,07,663.98\",\n"
				+ "            \"closingPrincipal\": \"17,83,816.12\",\n"
				+ "            \"dueDate\": \"05-APR-2026\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"23,847.86\",\n"
				+ "            \"installmentNumber\": 8,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"23,029.14\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"17,83,816.12\",\n"
				+ "            \"closingPrincipal\": \"17,58,931.37\",\n"
				+ "            \"dueDate\": \"05-MAY-2026\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"24,884.75\",\n"
				+ "            \"installmentNumber\": 9,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"21,992.25\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"17,58,931.37\",\n"
				+ "            \"closingPrincipal\": \"17,34,462.67\",\n"
				+ "            \"dueDate\": \"05-JUN-2026\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"24,468.70\",\n"
				+ "            \"installmentNumber\": 10,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"22,408.30\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"17,34,462.67\",\n"
				+ "            \"closingPrincipal\": \"17,08,969.46\",\n"
				+ "            \"dueDate\": \"05-JUL-2026\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"25,493.21\",\n"
				+ "            \"installmentNumber\": 11,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"21,383.79\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"17,08,969.46\",\n"
				+ "            \"closingPrincipal\": \"16,83,864.26\",\n"
				+ "            \"dueDate\": \"05-AUG-2026\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"25,105.20\",\n"
				+ "            \"installmentNumber\": 12,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"21,771.80\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"16,83,864.26\",\n"
				+ "            \"closingPrincipal\": \"16,58,439.23\",\n"
				+ "            \"dueDate\": \"05-SEP-2026\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"25,425.03\",\n"
				+ "            \"installmentNumber\": 13,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"21,451.97\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"16,58,439.23\",\n"
				+ "            \"closingPrincipal\": \"16,32,008.74\",\n"
				+ "            \"dueDate\": \"05-OCT-2026\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"26,430.49\",\n"
				+ "            \"installmentNumber\": 14,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"20,446.51\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"16,32,008.74\",\n"
				+ "            \"closingPrincipal\": \"16,05,923.08\",\n"
				+ "            \"dueDate\": \"05-NOV-2026\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"26,085.66\",\n"
				+ "            \"installmentNumber\": 15,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"20,791.34\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"16,05,923.08\",\n"
				+ "            \"closingPrincipal\": \"15,78,845.13\",\n"
				+ "            \"dueDate\": \"05-DEC-2026\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"27,077.95\",\n"
				+ "            \"installmentNumber\": 16,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"19,799.05\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"15,78,845.13\",\n"
				+ "            \"closingPrincipal\": \"15,52,082.18\",\n"
				+ "            \"dueDate\": \"05-JAN-2027\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"26,762.95\",\n"
				+ "            \"installmentNumber\": 17,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"20,114.05\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"15,52,082.18\",\n"
				+ "            \"closingPrincipal\": \"15,24,978.28\",\n"
				+ "            \"dueDate\": \"05-FEB-2027\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"27,103.90\",\n"
				+ "            \"installmentNumber\": 18,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"19,773.10\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"15,24,978.28\",\n"
				+ "            \"closingPrincipal\": \"14,95,648.98\",\n"
				+ "            \"dueDate\": \"05-MAR-2027\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"29,329.30\",\n"
				+ "            \"installmentNumber\": 19,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"17,547.70\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"14,95,648.98\",\n"
				+ "            \"closingPrincipal\": \"14,67,826.14\",\n"
				+ "            \"dueDate\": \"05-APR-2027\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"27,822.84\",\n"
				+ "            \"installmentNumber\": 20,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"19,054.16\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"14,67,826.14\",\n"
				+ "            \"closingPrincipal\": \"14,39,045.63\",\n"
				+ "            \"dueDate\": \"05-MAY-2027\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"28,780.51\",\n"
				+ "            \"installmentNumber\": 21,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"18,096.49\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"14,39,045.63\",\n"
				+ "            \"closingPrincipal\": \"14,10,501.68\",\n"
				+ "            \"dueDate\": \"05-JUN-2027\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"28,543.95\",\n"
				+ "            \"installmentNumber\": 22,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"18,333.05\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"14,10,501.68\",\n"
				+ "            \"closingPrincipal\": \"13,81,014.43\",\n"
				+ "            \"dueDate\": \"05-JUL-2027\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"29,487.25\",\n"
				+ "            \"installmentNumber\": 23,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"17,389.75\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"13,81,014.43\",\n"
				+ "            \"closingPrincipal\": \"13,51,731.18\",\n"
				+ "            \"dueDate\": \"05-AUG-2027\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"29,283.25\",\n"
				+ "            \"installmentNumber\": 24,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"17,593.75\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"13,51,731.18\",\n"
				+ "            \"closingPrincipal\": \"13,22,074.86\",\n"
				+ "            \"dueDate\": \"05-SEP-2027\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"29,656.32\",\n"
				+ "            \"installmentNumber\": 25,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"17,220.68\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"13,22,074.86\",\n"
				+ "            \"closingPrincipal\": \"12,91,497.41\",\n"
				+ "            \"dueDate\": \"05-OCT-2027\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"30,577.45\",\n"
				+ "            \"installmentNumber\": 26,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"16,299.55\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"12,91,497.41\",\n"
				+ "            \"closingPrincipal\": \"12,61,073.73\",\n"
				+ "            \"dueDate\": \"05-NOV-2027\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"30,423.68\",\n"
				+ "            \"installmentNumber\": 27,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"16,453.32\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"12,61,073.73\",\n"
				+ "            \"closingPrincipal\": \"12,29,744.21\",\n"
				+ "            \"dueDate\": \"05-DEC-2027\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"31,329.52\",\n"
				+ "            \"installmentNumber\": 28,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"15,547.48\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"12,29,744.21\",\n"
				+ "            \"closingPrincipal\": \"11,98,533.81\",\n"
				+ "            \"dueDate\": \"05-JAN-2028\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"31,210.40\",\n"
				+ "            \"installmentNumber\": 29,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"15,666.60\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"11,98,533.81\",\n"
				+ "            \"closingPrincipal\": \"11,66,925.80\",\n"
				+ "            \"dueDate\": \"05-FEB-2028\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"31,608.01\",\n"
				+ "            \"installmentNumber\": 30,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"15,268.99\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"11,66,925.80\",\n"
				+ "            \"closingPrincipal\": \"11,33,956.00\",\n"
				+ "            \"dueDate\": \"05-MAR-2028\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"32,969.80\",\n"
				+ "            \"installmentNumber\": 31,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"13,907.20\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"11,33,956.00\",\n"
				+ "            \"closingPrincipal\": \"11,01,525.29\",\n"
				+ "            \"dueDate\": \"05-APR-2028\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"32,430.71\",\n"
				+ "            \"installmentNumber\": 32,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"14,446.29\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"11,01,525.29\",\n"
				+ "            \"closingPrincipal\": \"10,68,228.74\",\n"
				+ "            \"dueDate\": \"05-MAY-2028\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"33,296.55\",\n"
				+ "            \"installmentNumber\": 33,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"13,580.45\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"10,68,228.74\",\n"
				+ "            \"closingPrincipal\": \"10,34,960.68\",\n"
				+ "            \"dueDate\": \"05-JUN-2028\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"33,268.06\",\n"
				+ "            \"installmentNumber\": 34,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"13,608.94\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"10,34,960.68\",\n"
				+ "            \"closingPrincipal\": \"10,00,843.47\",\n"
				+ "            \"dueDate\": \"05-JUL-2028\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"34,117.21\",\n"
				+ "            \"installmentNumber\": 35,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"12,759.79\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"10,00,843.47\",\n"
				+ "            \"closingPrincipal\": \"9,66,716.94\",\n"
				+ "            \"dueDate\": \"05-AUG-2028\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"34,126.53\",\n"
				+ "            \"installmentNumber\": 36,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"12,750.47\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"9,66,716.94\",\n"
				+ "            \"closingPrincipal\": \"9,32,155.65\",\n"
				+ "            \"dueDate\": \"05-SEP-2028\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"34,561.29\",\n"
				+ "            \"installmentNumber\": 37,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"12,315.71\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"9,32,155.65\",\n"
				+ "            \"closingPrincipal\": \"8,96,770.98\",\n"
				+ "            \"dueDate\": \"05-OCT-2028\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"35,384.67\",\n"
				+ "            \"installmentNumber\": 38,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"11,492.33\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"8,96,770.98\",\n"
				+ "            \"closingPrincipal\": \"8,61,318.60\",\n"
				+ "            \"dueDate\": \"05-NOV-2028\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"35,452.38\",\n"
				+ "            \"installmentNumber\": 39,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"11,424.62\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"8,61,318.60\",\n"
				+ "            \"closingPrincipal\": \"8,25,060.60\",\n"
				+ "            \"dueDate\": \"05-DEC-2028\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"36,258.00\",\n"
				+ "            \"installmentNumber\": 40,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"10,619.00\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"8,25,060.60\",\n"
				+ "            \"closingPrincipal\": \"7,88,694.65\",\n"
				+ "            \"dueDate\": \"05-JAN-2029\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"36,365.95\",\n"
				+ "            \"installmentNumber\": 41,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"10,511.05\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"7,88,694.65\",\n"
				+ "            \"closingPrincipal\": \"7,51,865.40\",\n"
				+ "            \"dueDate\": \"05-FEB-2029\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"36,829.25\",\n"
				+ "            \"installmentNumber\": 42,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"10,047.75\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"7,51,865.40\",\n"
				+ "            \"closingPrincipal\": \"7,13,640.00\",\n"
				+ "            \"dueDate\": \"05-MAR-2029\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"38,225.40\",\n"
				+ "            \"installmentNumber\": 43,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"8,651.60\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"7,13,640.00\",\n"
				+ "            \"closingPrincipal\": \"6,75,854.58\",\n"
				+ "            \"dueDate\": \"05-APR-2029\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"37,785.42\",\n"
				+ "            \"installmentNumber\": 44,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"9,091.58\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"6,75,854.58\",\n"
				+ "            \"closingPrincipal\": \"6,37,310.03\",\n"
				+ "            \"dueDate\": \"05-MAY-2029\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"38,544.55\",\n"
				+ "            \"installmentNumber\": 45,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"8,332.45\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"6,37,310.03\",\n"
				+ "            \"closingPrincipal\": \"5,98,552.19\",\n"
				+ "            \"dueDate\": \"05-JUN-2029\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"38,757.84\",\n"
				+ "            \"installmentNumber\": 46,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"8,119.16\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"5,98,552.19\",\n"
				+ "            \"closingPrincipal\": \"5,59,054.60\",\n"
				+ "            \"dueDate\": \"05-JUL-2029\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"39,497.59\",\n"
				+ "            \"installmentNumber\": 47,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"7,379.41\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"5,59,054.60\",\n"
				+ "            \"closingPrincipal\": \"5,19,299.80\",\n"
				+ "            \"dueDate\": \"05-AUG-2029\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"39,754.80\",\n"
				+ "            \"installmentNumber\": 48,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"7,122.20\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"5,19,299.80\",\n"
				+ "            \"closingPrincipal\": \"4,79,038.54\",\n"
				+ "            \"dueDate\": \"05-SEP-2029\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"40,261.26\",\n"
				+ "            \"installmentNumber\": 49,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"6,615.74\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"4,79,038.54\",\n"
				+ "            \"closingPrincipal\": \"4,38,067.49\",\n"
				+ "            \"dueDate\": \"05-OCT-2029\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"40,971.05\",\n"
				+ "            \"installmentNumber\": 50,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"5,905.95\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"4,38,067.49\",\n"
				+ "            \"closingPrincipal\": \"3,96,771.35\",\n"
				+ "            \"dueDate\": \"05-NOV-2029\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"41,296.14\",\n"
				+ "            \"installmentNumber\": 51,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"5,580.86\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"3,96,771.35\",\n"
				+ "            \"closingPrincipal\": \"3,54,786.05\",\n"
				+ "            \"dueDate\": \"05-DEC-2029\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"41,985.30\",\n"
				+ "            \"installmentNumber\": 52,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"4,891.70\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"3,54,786.05\",\n"
				+ "            \"closingPrincipal\": \"3,12,428.93\",\n"
				+ "            \"dueDate\": \"05-JAN-2030\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"42,357.12\",\n"
				+ "            \"installmentNumber\": 53,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"4,519.88\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"3,12,428.93\",\n"
				+ "            \"closingPrincipal\": \"2,69,532.19\",\n"
				+ "            \"dueDate\": \"05-FEB-2030\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"42,896.74\",\n"
				+ "            \"installmentNumber\": 54,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"3,980.26\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"2,69,532.19\",\n"
				+ "            \"closingPrincipal\": \"2,25,756.66\",\n"
				+ "            \"dueDate\": \"05-MAR-2030\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"43,775.53\",\n"
				+ "            \"installmentNumber\": 55,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"3,101.47\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"2,25,756.66\",\n"
				+ "            \"closingPrincipal\": \"1,81,755.74\",\n"
				+ "            \"dueDate\": \"05-APR-2030\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"44,000.92\",\n"
				+ "            \"installmentNumber\": 56,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"2,876.08\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"1,81,755.74\",\n"
				+ "            \"closingPrincipal\": \"1,37,119.56\",\n"
				+ "            \"dueDate\": \"05-MAY-2030\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"44,636.18\",\n"
				+ "            \"installmentNumber\": 57,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"2,240.82\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"1,37,119.56\",\n"
				+ "            \"closingPrincipal\": \"91,989.43\",\n"
				+ "            \"dueDate\": \"05-JUN-2030\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"45,130.13\",\n"
				+ "            \"installmentNumber\": 58,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"1,746.87\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"91,989.43\",\n"
				+ "            \"closingPrincipal\": \"46,246.55\",\n"
				+ "            \"dueDate\": \"05-JUL-2030\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"45,742.88\",\n"
				+ "            \"installmentNumber\": 59,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"1,134.12\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"openingPrincipal\": \"46,246.55\",\n"
				+ "            \"closingPrincipal\": \"0.00\",\n"
				+ "            \"dueDate\": \"05-AUG-2030\",\n"
				+ "            \"prospectCode\": \"VHF100000000593\",\n"
				+ "            \"dueType\": \"EMI\",\n"
				+ "            \"principal\": \"46,246.55\",\n"
				+ "            \"installmentNumber\": 60,\n"
				+ "            \"installmentAmount\": \"46,877.00\",\n"
				+ "            \"ratePercent\": 15,\n"
				+ "            \"interest\": \"630.45\"\n"
				+ "        }\n"
				+ "    ],\n"
				+ "    \"repaymentSchedule\": [\n"
				+ "        {\n"
				+ "            \"branch\": \"KENGERI\",\n"
				+ "            \"currency\": \"INR\",\n"
				+ "            \"tenure\": 60,\n"
				+ "            \"assetValue\": 4000000,\n"
				+ "            \"state\": \"KARNATAKA\",\n"
				+ "            \"city\": \"BANGALORE\",\n"
				+ "            \"customerName\": \"KARISH  A\",\n"
				+ "            \"agreementNumber\": \"VHF100000000593\",\n"
				+ "            \"advanceEmi\": 0,\n"
				+ "            \"loanType\": \"LOAN\",\n"
				+ "            \"frequency\": \"MONTHLY\",\n"
				+ "            \"netDisbursedAmount\": 1976269,\n"
				+ "            \"agreementDate\": \"10-JUL-2025\",\n"
				+ "            \"interestRate\": 15,\n"
				+ "            \"totalInstallment\": \"60\",\n"
				+ "            \"amountFinanced\": 2000000\n"
				+ "        }\n"
				+ "    ]\n"
				+ "}";
		RepaymentScheduleResponseBean repaymentScheduleResponseBean = gson.fromJson(repayString, RepaymentScheduleResponseBean.class);
		when(lmsApiIntegrationService
							.fetchRepaymentSchedule(any(), any())).thenReturn(repaymentScheduleResponseBean);
		
		assertThrows(VridhiIntegrationServiceException.class, () -> {
			losApiServiceImpl.updateTrancheStatus(trancheStatusRequestBean, httpHeaders);
		});
	}
	
	@Test
	public void updateTrancheStatusTest_Exception() {
		TrancheStatusRequestBean trancheStatusRequestBean = new TrancheStatusRequestBean();
		trancheStatusRequestBean.setProspectCode("1");
		trancheStatusRequestBean.setPaymentStatus(VridhiIntegrationConstant.DISBURSED_PAYMENT_DONE);
		Disbursement disbursement = new Disbursement();
		when(disbursementRepository.findByProspectcodeAndIsactive(Mockito.any(), Mockito.any()))
				.thenReturn(disbursement);
		List<Tranche> trancheList = new ArrayList<>();
		trancheList.add(new Tranche());
		when(trancheDetailsRepository.findByDisbursementKeyAndStatusAndIsActive(Mockito.any(), Mockito.any(),
				Mockito.any())).thenThrow(RuntimeException.class);
		assertThrows(VridhiIntegrationServiceException.class, () -> {
			losApiServiceImpl.updateTrancheStatus(trancheStatusRequestBean, httpHeaders);
		});
	}
	
	@Test
	public void fetchBusinessDate_Success() {
		when(lmsBusinessDateRepository.findByIsactive(Mockito.any())).thenReturn(new LmsBusinessDate());
		losApiServiceImpl.fetchBusinessDate(httpHeaders);
	}
	
	@Test
	public void fetchBusinessDate_Failure() {
		when(lmsBusinessDateRepository.findByIsactive(Mockito.any())).thenThrow(RuntimeException.class);
		assertThrows(VridhiIntegrationServiceException.class, () -> {
			losApiServiceImpl.fetchBusinessDate(httpHeaders);
		});
	}

	@Test
	void testTrancheOrLoanCancellation_TrancheCancellation_AUTHORIZED() {
		TrancheCancellationReqBean request = new TrancheCancellationReqBean();
		request.setCancellationType(VridhiIntegrationConstant.CANCELLATION_TYPE_TRANCHE);
		request.setProspectCode("1234");
		Disbursement disbursement = new Disbursement();
		disbursement.setApplicationkey(123l);
		Tranche tranche = new Tranche();
		tranche.setStatus(VridhiIntegrationConstant.AUTHORIZED);
		when(disbursementRepository.findByProspectcodeAndIsactive(any(),any())).thenReturn(disbursement);
		when(trancheDetailsRepository.findByDisbursementKeyAndIsActiveOrderByTrancheDetKeyDesc(any(),any())).thenReturn(Arrays.asList(tranche));
		Assertions.assertNotNull(losApiServiceImpl.trancheOrLoanCancellation(request));
	}
	
	@Test
	void testTrancheOrLoanCancellation_TrancheCancellation_DISBURSED_PAYMENT_DONE() {
		TrancheCancellationReqBean request = new TrancheCancellationReqBean();
		request.setCancellationType(VridhiIntegrationConstant.CANCELLATION_TYPE_TRANCHE);
		request.setProspectCode("1234");
		Disbursement disbursement = new Disbursement();
		disbursement.setApplicationkey(123l);
		disbursement.setGrossdisbursedamount(BigDecimal.TEN);
		disbursement.setTotalfeesadjusted(BigDecimal.ONE);
		Tranche tranche = new Tranche();
		tranche.setStatus(VridhiIntegrationConstant.DISBURSED_PAYMENT_DONE);
		tranche.setFeeAdjustedAmt(BigDecimal.ONE);
		tranche.setDisbursalAmt(BigDecimal.ONE);
		when(disbursementRepository.findByProspectcodeAndIsactive(any(),any())).thenReturn(disbursement);
		when(trancheDetailsRepository.findByDisbursementKeyAndIsActiveOrderByTrancheDetKeyDesc(any(),any())).thenReturn(Arrays.asList(tranche));
		Assertions.assertNotNull(losApiServiceImpl.trancheOrLoanCancellation(request));
	}
	
	@Test
	void testTrancheOrLoanCancellation_TrancheCancellation_AUTHORIZED_multipleTranche() {
		TrancheCancellationReqBean request = new TrancheCancellationReqBean();
		request.setCancellationType(VridhiIntegrationConstant.CANCELLATION_TYPE_TRANCHE);
		request.setProspectCode("1234");
		Disbursement disbursement = new Disbursement();
		disbursement.setApplicationkey(123l);
		disbursement.setGrossdisbursedamount(BigDecimal.TEN);
		disbursement.setTotalfeesadjusted(BigDecimal.ONE);
		Tranche tranche = new Tranche();
		tranche.setTrancheDetKey(3l);
		tranche.setFeeAdjustedAmt(BigDecimal.ONE);
		tranche.setDisbursalAmt(BigDecimal.ONE);
		tranche.setStatus(VridhiIntegrationConstant.REJECTED);
		Tranche tranche1 = new Tranche();
		tranche1.setTrancheDetKey(1l);
		tranche1.setStatus(VridhiIntegrationConstant.AUTHORIZED);
		tranche1.setFeeAdjustedAmt(BigDecimal.ONE);
		tranche1.setDisbursalAmt(BigDecimal.ONE);
		when(disbursementRepository.findByProspectcodeAndIsactive(any(),any())).thenReturn(disbursement);
		when(trancheDetailsRepository.findByDisbursementKeyAndIsActiveOrderByTrancheDetKeyDesc(any(),any())).thenReturn(Arrays.asList(tranche,tranche1));
		Assertions.assertNotNull(losApiServiceImpl.trancheOrLoanCancellation(request));
	}
	
	@Test
	void testTrancheOrLoanCancellation_TrancheCancellation_DISBURSED_PAYMENT_DONE_multipleTranche() {
		TrancheCancellationReqBean request = new TrancheCancellationReqBean();
		request.setCancellationType(VridhiIntegrationConstant.CANCELLATION_TYPE_TRANCHE);
		request.setProspectCode("1234");
		Disbursement disbursement = new Disbursement();
		disbursement.setApplicationkey(123l);
		disbursement.setGrossdisbursedamount(BigDecimal.TEN);
		disbursement.setTotalfeesadjusted(BigDecimal.ONE);
		Tranche tranche = new Tranche();
		tranche.setStatus(VridhiIntegrationConstant.REJECTED);
		Tranche tranche1 = new Tranche();
		tranche1.setStatus(VridhiIntegrationConstant.CANCELED);
		Tranche tranche2 = new Tranche();
		tranche2.setStatus(VridhiIntegrationConstant.DISBURSED_PAYMENT_DONE);
		tranche2.setFeeAdjustedAmt(BigDecimal.ONE);
		tranche2.setDisbursalAmt(BigDecimal.ONE);

		TrancheFee fees = new TrancheFee();
		fees.setTrancheDetKey(1l);
		when(disbursementRepository.findByProspectcodeAndIsactive(any(),any())).thenReturn(disbursement);
		when(trancheDetailsRepository.findByDisbursementKeyAndIsActiveOrderByTrancheDetKeyDesc(any(),any())).thenReturn(Arrays.asList(tranche,tranche1,tranche2));
		when(trancheFeesDetailsRepository.findByTrancheDetKeyAndIsActive(any(),any())).thenReturn(Arrays.asList(fees));
		Assertions.assertNotNull(losApiServiceImpl.trancheOrLoanCancellation(request));
	}
	
	
	@Test
	void testTrancheOrLoanCancellation_TrancheCancellation_DISBURSED_PAYMENT_DONE_multipleTranches() {
		TrancheCancellationReqBean request = new TrancheCancellationReqBean();
		request.setCancellationType(VridhiIntegrationConstant.CANCELLATION_TYPE_TRANCHE);
		request.setProspectCode("1234");
		Disbursement disbursement = new Disbursement();
		disbursement.setApplicationkey(123l);
		disbursement.setGrossdisbursedamount(BigDecimal.TEN);
		disbursement.setTotalfeesadjusted(BigDecimal.ONE);
		Tranche tranche1 = new Tranche();
		tranche1.setStatus(VridhiIntegrationConstant.DISBURSED_PAYMENT_DONE);
		Tranche tranche2 = new Tranche();
		tranche2.setStatus(VridhiIntegrationConstant.DISBURSED_PAYMENT_DONE);
		tranche2.setFeeAdjustedAmt(BigDecimal.ONE);
		tranche2.setDisbursalAmt(BigDecimal.ONE);

		TrancheFee fees = new TrancheFee();
		fees.setTrancheDetKey(1l);
		when(disbursementRepository.findByProspectcodeAndIsactive(any(),any())).thenReturn(disbursement);
		when(trancheDetailsRepository.findByDisbursementKeyAndIsActiveOrderByTrancheDetKeyDesc(any(),any())).thenReturn(Arrays.asList(tranche2,tranche1,tranche1));
		when(trancheFeesDetailsRepository.findByTrancheDetKeyAndIsActive(any(),any())).thenReturn(Arrays.asList(fees));
		Assertions.assertNotNull(losApiServiceImpl.trancheOrLoanCancellation(request));
	}
	@Test
	void testTrancheOrLoanCancellation_TrancheCancellation_multipleTranche_Exception() {
		TrancheCancellationReqBean request = new TrancheCancellationReqBean();
		request.setCancellationType(VridhiIntegrationConstant.CANCELLATION_TYPE_TRANCHE);
		request.setProspectCode("1234");
		Disbursement disbursement = new Disbursement();
		disbursement.setApplicationkey(123l);
		disbursement.setGrossdisbursedamount(BigDecimal.TEN);
		disbursement.setTotalfeesadjusted(BigDecimal.ONE);
		Tranche tranche = new Tranche();
		tranche.setStatus(VridhiIntegrationConstant.REJECTED);
		Tranche tranche1 = new Tranche();
		tranche1.setStatus("SUBMITTED");
		when(disbursementRepository.findByProspectcodeAndIsactive(any(), any())).thenReturn(disbursement);
		when(trancheDetailsRepository.findByDisbursementKeyAndIsActiveOrderByTrancheDetKeyDesc(any(), any()))
				.thenReturn(Arrays.asList(tranche, tranche1));
	    assertThrows(VridhiIntegrationServiceException.class, 
	            () -> losApiServiceImpl.trancheOrLoanCancellation(request));
	}
	
	@Test
	void testTrancheOrLoanCancellation_LoanCancellation_DISBURSED_PAYMENT_DONE() {
		TrancheCancellationReqBean request = new TrancheCancellationReqBean();
		request.setCancellationType(VridhiIntegrationConstant.CANCELLATION_TYPE_LOAN);
		request.setProspectCode("1234");
		Disbursement disbursement = new Disbursement();
		disbursement.setApplicationkey(123l);
		disbursement.setGrossdisbursedamount(BigDecimal.TEN);
		disbursement.setTotalfeesadjusted(BigDecimal.ONE);
		Tranche tranche = new Tranche();
		tranche.setStatus(VridhiIntegrationConstant.DISBURSED_PAYMENT_DONE);
		tranche.setFeeAdjustedAmt(BigDecimal.ONE);
		tranche.setDisbursalAmt(BigDecimal.ONE);
		when(disbursementRepository.findByProspectcodeAndIsactive(any(),any())).thenReturn(disbursement);
		when(trancheDetailsRepository.findByDisbursementKeyAndIsActiveOrderByTrancheDetKeyDesc(any(),any())).thenReturn(Arrays.asList(tranche));
		Assertions.assertNotNull(losApiServiceImpl.trancheOrLoanCancellation(request));
	}
	
	@Test
	void testTrancheOrLoanCancellation_LoanCancellation_AUTHORIZED() {
		TrancheCancellationReqBean request = new TrancheCancellationReqBean();
		request.setCancellationType(VridhiIntegrationConstant.CANCELLATION_TYPE_LOAN);
		request.setProspectCode("1234");
		Disbursement disbursement = new Disbursement();
		disbursement.setApplicationkey(123l);
		disbursement.setGrossdisbursedamount(BigDecimal.TEN);
		disbursement.setTotalfeesadjusted(BigDecimal.ONE);
		Tranche tranche = new Tranche();
		tranche.setStatus(VridhiIntegrationConstant.AUTHORIZED);
		when(disbursementRepository.findByProspectcodeAndIsactive(any(),any())).thenReturn(disbursement);
		when(trancheDetailsRepository.findByDisbursementKeyAndIsActiveOrderByTrancheDetKeyDesc(any(),any())).thenReturn(Arrays.asList(tranche));
		Assertions.assertNotNull(losApiServiceImpl.trancheOrLoanCancellation(request));
	}
	@Test
	void testTrancheOrLoanCancellation_LoanCancellation_EXCEPTION() {
		TrancheCancellationReqBean request = new TrancheCancellationReqBean();
		request.setCancellationType(VridhiIntegrationConstant.CANCELLATION_TYPE_LOAN);
		request.setProspectCode("1234");
		Disbursement disbursement = new Disbursement();
		disbursement.setApplicationkey(123l);
		disbursement.setGrossdisbursedamount(BigDecimal.TEN);
		disbursement.setTotalfeesadjusted(BigDecimal.ONE);
		Tranche tranche = new Tranche();
		tranche.setStatus(VridhiIntegrationConstant.SUBMITTED);
		when(disbursementRepository.findByProspectcodeAndIsactive(any(),any())).thenReturn(disbursement);
		when(trancheDetailsRepository.findByDisbursementKeyAndIsActiveOrderByTrancheDetKeyDesc(any(),any())).thenReturn(Arrays.asList(tranche));
	    assertThrows(VridhiIntegrationServiceException.class, 
	            () -> losApiServiceImpl.trancheOrLoanCancellation(request));
	}
	
	@Test
	void testTrancheOrLoanCancellation_LoanCancellation_trancheNotFound() {
		TrancheCancellationReqBean request = new TrancheCancellationReqBean();
		request.setCancellationType(VridhiIntegrationConstant.CANCELLATION_TYPE_LOAN);
		request.setProspectCode("1234");
		Disbursement disbursement = new Disbursement();
		disbursement.setApplicationkey(123l);
		when(disbursementRepository.findByProspectcodeAndIsactive(any(),any())).thenReturn(disbursement);
		when(trancheDetailsRepository.findByDisbursementKeyAndIsActiveOrderByTrancheDetKeyDesc(any(),any())).thenReturn(Collections.emptyList());
	    assertThrows(VridhiIntegrationServiceException.class, 
	            () -> losApiServiceImpl.trancheOrLoanCancellation(request));
	}
	
	@Test
	void testTrancheOrLoanCancellation_LoanCancellation_Exception() {
		TrancheCancellationReqBean request = new TrancheCancellationReqBean();
		request.setCancellationType(VridhiIntegrationConstant.CANCELLATION_TYPE_LOAN);
		request.setProspectCode("1234");
		when(disbursementRepository.findByProspectcodeAndIsactive(any(),any())).thenThrow(new HibernateException("error"));
	    assertThrows(Exception.class, 
	            () -> losApiServiceImpl.trancheOrLoanCancellation(request));
	}
}
