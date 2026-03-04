package com.skaleup.credit.vridhi.service.impl;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import com.skaleup.credit.vridhi.model.*;
import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.http.HttpHeaders;
import org.springframework.test.util.ReflectionTestUtils;

import com.bajaj.bfsd.security.beans.CustomDefaultHeaders;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.google.gson.Gson;
import com.skaleup.credit.vridhi.bean.ApplicationInformationBean;
import com.skaleup.credit.vridhi.bean.AssetInsuranceRequestBean;
import com.skaleup.credit.vridhi.bean.AuthenticationBean;
import com.skaleup.credit.vridhi.bean.BankDetails;
import com.skaleup.credit.vridhi.bean.BusinessDate;
import com.skaleup.credit.vridhi.bean.ChargeCreationRequestBean;
import com.skaleup.credit.vridhi.bean.ChargeCreationRequestDetails;
import com.skaleup.credit.vridhi.bean.CustomerDetailsApiResponse;
import com.skaleup.credit.vridhi.bean.CustomerDetailsBasicInfo;
import com.skaleup.credit.vridhi.bean.CustomerDetailsRequestBean;
import com.skaleup.credit.vridhi.bean.CustomerDetailsResponseBean;
import com.skaleup.credit.vridhi.bean.CustomerSwapRequestBean;
import com.skaleup.credit.vridhi.bean.CustomerSwapResponseBean;
import com.skaleup.credit.vridhi.bean.DdeFieldsBean;
import com.skaleup.credit.vridhi.bean.DdeFieldsResponseBean;
import com.skaleup.credit.vridhi.bean.DocumentDetailsResBean;
import com.skaleup.credit.vridhi.bean.DocumentDetailsResponseBean;
import com.skaleup.credit.vridhi.bean.DocumentRequestBean;
import com.skaleup.credit.vridhi.bean.ExternalApiMongodata;
import com.skaleup.credit.vridhi.bean.FinancialHealthRequest;
import com.skaleup.credit.vridhi.bean.FinancialHealthRequestBean;
import com.skaleup.credit.vridhi.bean.GetEmiRequestBean;
import com.skaleup.credit.vridhi.bean.ImdMakerRequestbean;
import com.skaleup.credit.vridhi.bean.InsuranceDetail;
import com.skaleup.credit.vridhi.bean.InsuranceDetailsResponse;
import com.skaleup.credit.vridhi.bean.LoanParameter;
import com.skaleup.credit.vridhi.bean.LocationInfo;
import com.skaleup.credit.vridhi.bean.LosDisbursementDataBean;
import com.skaleup.credit.vridhi.bean.NachGenerationRequestBean;
import com.skaleup.credit.vridhi.bean.PaymentDetailsResponseBean;
import com.skaleup.credit.vridhi.bean.PaymentHistoryRequestBean;
import com.skaleup.credit.vridhi.bean.PdeRequest;
import com.skaleup.credit.vridhi.bean.PersonalInsuranceRequestBean;
import com.skaleup.credit.vridhi.bean.PersonalInsuranceResponseBean;
import com.skaleup.credit.vridhi.bean.ReceiptCancellationRequestBean;
import com.skaleup.credit.vridhi.bean.Reference;
import com.skaleup.credit.vridhi.bean.RepaymentScheduleRequestBean;
import com.skaleup.credit.vridhi.bean.RpsRequestBean;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;
import com.skaleup.credit.vridhi.helper.LmsApiHelper;
import com.skaleup.credit.vridhi.publisher.EventPublisher;
import com.skaleup.credit.vridhi.repository.BeneficiaryDetailsRepository;
import com.skaleup.credit.vridhi.repository.DisbursementLogRepository;
import com.skaleup.credit.vridhi.repository.DisbursementRepository;
import com.skaleup.credit.vridhi.repository.DisbursementStageRepository;
import com.skaleup.credit.vridhi.repository.InsuranceDetailsRepository;
import com.skaleup.credit.vridhi.repository.LmsBusinessDateRepository;
import com.skaleup.credit.vridhi.repository.MongoDBRepository;
import com.skaleup.credit.vridhi.repository.QmAccountTypeRepository;
import com.skaleup.credit.vridhi.repository.QmAddressTypeRepository;
import com.skaleup.credit.vridhi.repository.QmApplicantTypeRepository;
import com.skaleup.credit.vridhi.repository.QmAssetCategoryRepository;
import com.skaleup.credit.vridhi.repository.QmBankBranchRepository;
import com.skaleup.credit.vridhi.repository.QmBankRepository;
import com.skaleup.credit.vridhi.repository.QmBaseRateTypeRepository;
import com.skaleup.credit.vridhi.repository.QmCityMasterRepository;
import com.skaleup.credit.vridhi.repository.QmConstitutionRepository;
import com.skaleup.credit.vridhi.repository.QmConstructionStatusRepository;
import com.skaleup.credit.vridhi.repository.QmCustEntityTypeRepository;
import com.skaleup.credit.vridhi.repository.QmDepositBankRepository;
import com.skaleup.credit.vridhi.repository.QmGenderRepository;
import com.skaleup.credit.vridhi.repository.QmGeoRepository;
import com.skaleup.credit.vridhi.repository.QmInstrumentTypeRepository;
import com.skaleup.credit.vridhi.repository.QmInsuranceCompanyRepository;
import com.skaleup.credit.vridhi.repository.QmInsurancePaymentOptionRepository;
import com.skaleup.credit.vridhi.repository.QmInsuranceTypeRepository;
import com.skaleup.credit.vridhi.repository.QmLoanChargeRepository;
import com.skaleup.credit.vridhi.repository.QmMaritalStatusRepository;
import com.skaleup.credit.vridhi.repository.QmParameterDtlRepository;
import com.skaleup.credit.vridhi.repository.QmProductRepository;
import com.skaleup.credit.vridhi.repository.QmPropertyTypeRepository;
import com.skaleup.credit.vridhi.repository.QmPurposeOfLoanRepository;
import com.skaleup.credit.vridhi.repository.QmQualificationRepository;
import com.skaleup.credit.vridhi.repository.QmRelationRepository;
import com.skaleup.credit.vridhi.repository.QmRelationshipRepository;
import com.skaleup.credit.vridhi.repository.QmReligionRepository;
import com.skaleup.credit.vridhi.repository.QmRepaymentModeRepository;
import com.skaleup.credit.vridhi.repository.QmResiTypeRepository;
import com.skaleup.credit.vridhi.repository.QmStateMasterRepository;
import com.skaleup.credit.vridhi.repository.QmThirdPartyTypeRepository;
import com.skaleup.credit.vridhi.repository.RepaymentSummaryRepository;
import com.skaleup.credit.vridhi.repository.SchemeTypeRepository;
import com.skaleup.credit.vridhi.repository.TrancheLogRepository;
import com.skaleup.credit.vridhi.repository.TrancheRepository;
import com.skaleup.credit.vridhi.service.DdeDetailsService;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
public class LmsApiIntegrationServiceImplTest {

	@InjectMocks
	LmsApiIntegrationServiceImpl lmsApiIntegrationServiceImpl;
	
	@Mock
	private BFLLoggerUtilExt logger;

	@Mock
	private LmsApiHelper lmsApiHelper;
	
	@Mock
	private LosApiServiceImpl losApiServiceImpl;
	
	@Mock
	private InsuranceDetailsServiceImpl insuranceDetailsServiceImpl;
	

	@Mock
	@Qualifier("vridhiDisbursementMongoTemplate")
	private MongoOperations vridhiDisbursementMongoTemplate;

	@Mock
	private DisbursementRepository disbursementRespository;

	@Mock
	private MongoDBRepository mongoDBRepository;

	@Mock
	private DisbursementLogRepository disbursementLogRepository;

	@Mock
	private DisbursementStageRepository disbursementStageRepository;
	
	@Mock
	private RepaymentSummaryRepository repaymentSummaryRepository;
	
	@Mock
	private LmsBusinessDateRepository lmsBusinessDateRepository;
	
	@Mock
	private QmCustEntityTypeRepository qmCustEntityTypeRepository;
	
	@Mock
	private	QmConstitutionRepository qmConstitutionRepository;
	
	@Mock
	private	QmProductRepository qmProductRepository;
	
	@Mock
	private	QmPurposeOfLoanRepository qmPurposeOfLoanRepository;
	
	@Mock
	private	QmGeoRepository qmGeoRepository;
	
	@Mock
	private	QmCityMasterRepository qmCityMasterRepository;
	
	@Mock
	private QmStateMasterRepository qmStateMasterRepository;
	
	@Mock
	private QmResiTypeRepository qmResiTypeRepository;
	
	@Mock
	private QmGenderRepository qmGenderRepository;
	
	@Mock
	private QmMaritalStatusRepository qmMaritalStatusRepository;
	
	@Mock
	private QmDepositBankRepository qmDepositBankRepository;
	
	@Mock
	private QmBankBranchRepository qmBankBranchRepository;
	
	@Mock
	private QmAddressTypeRepository qmAddressTypeRepository;
	
	@Mock
	private QmInstrumentTypeRepository qmInstrumentTypeRepository;

	@Mock
	private QmRelationshipRepository qmRelationshipRepository;

	@Mock
	private QmInsurancePaymentOptionRepository qmInsurancePaymentOptionRepository;
	
	@Mock
	private QmInsuranceCompanyRepository qmInsuranceCompanyRepository;
	
	@Mock
	private QmInsuranceTypeRepository qmInsuranceTypeRepository;
	
	@Mock
	private QmLoanChargeRepository qmLoanChargeRepository;
	
	@Mock
	private QmBankRepository qmBankRepository;

	@Mock
	private QmAccountTypeRepository qmAccountTypeRepository;
	
	@Mock
	private QmApplicantTypeRepository qmApplicantTypeRepository;
	
	@Mock
	private QmAssetCategoryRepository qmAssetCategoryRepository;
	
	@Mock
	private QmPropertyTypeRepository qmPropertyTypeRepository;
	
	@Mock
	private QmConstructionStatusRepository qmConstructionStatusRepository;
	
	@Mock
	private QmBaseRateTypeRepository qmBaseRateTypeRepository;
	
	@Mock
	private QmRepaymentModeRepository qmRepaymentModeRepository;
	
	@Mock
	private TrancheRepository trancheRepository;
	
	@Mock
	private BeneficiaryDetailsRepository beneficiaryDetailsRepository;
	
	@Mock
	private QmThirdPartyTypeRepository qmThirdPartyTypeRepository;
	
	@Mock
	private QmRelationRepository qmRelationRepository;
	
	@Mock
	private QmParameterDtlRepository qmParameterDtlRepository;
	
	@Mock
	private TrancheLogRepository trancheLogRepository;
	
	@Mock
	private QmQualificationRepository qmQualificationRepository;
	
	@Mock
	private QmReligionRepository qmReligionRepository;
	
	@Mock
	private DdeDetailsService ddeDetailsService;
	
	@Mock
	private SchemeTypeRepository schemeTypeRepository;

	@Mock
	private InsuranceDetailsRepository insuranceDetailsRepository;

	@Mock
	private CustomDefaultHeaders customDefaultHeaders;
	
	@Mock
	private EventPublisher eventPublisher;
	
	@Mock
	HttpHeaders headers;

	@BeforeEach
	public void setup() {
		MockitoAnnotations.initMocks(this);
		
		
		ReflectionTestUtils.setField(lmsApiIntegrationServiceImpl, "financialHealthURL", "financialHealthURL");
		ReflectionTestUtils.setField(lmsApiIntegrationServiceImpl, "newLoanAPIUrl", "newLoanAPIUrl");
		ReflectionTestUtils.setField(lmsApiIntegrationServiceImpl, "imdMakerUrl", "imdMakerUrl");
		ReflectionTestUtils.setField(lmsApiIntegrationServiceImpl, "rpsCalculatorDetailsUrl", "rpsCalculatorDetailsUrl");
		ReflectionTestUtils.setField(lmsApiIntegrationServiceImpl, "chargeCreationUrl", "chargeCreationUrl");
		ReflectionTestUtils.setField(lmsApiIntegrationServiceImpl, "appName", "appName");
		ReflectionTestUtils.setField(lmsApiIntegrationServiceImpl, "appPass", "appPass");
		ReflectionTestUtils.setField(lmsApiIntegrationServiceImpl, "deviceId", "deviceId");
		ReflectionTestUtils.setField(lmsApiIntegrationServiceImpl, "userId", "userId");
		ReflectionTestUtils.setField(lmsApiIntegrationServiceImpl, "keyMr", "keyMr");
		ReflectionTestUtils.setField(lmsApiIntegrationServiceImpl, "keyMrs", "keyMrs");
		ReflectionTestUtils.setField(lmsApiIntegrationServiceImpl, "keyMs", "keyMs");
		ReflectionTestUtils.setField(lmsApiIntegrationServiceImpl, "vridhiDisbursementCollectionName", "vridhiDisbursementCollectionName");
		ReflectionTestUtils.setField(lmsApiIntegrationServiceImpl, "customerSwapUrl", "customerSwapUrl");
		ReflectionTestUtils.setField(lmsApiIntegrationServiceImpl, "customerDetailsUrl", "customerDetailsUrl");
		ReflectionTestUtils.setField(lmsApiIntegrationServiceImpl, "hlSchemeLmsKey", "schemeLmsKey");
		ReflectionTestUtils.setField(lmsApiIntegrationServiceImpl, "lapSchemeLmsKey", "schemeLmsKey");
		ReflectionTestUtils.setField(lmsApiIntegrationServiceImpl, "imdDepositBank", "imdDepositBank");
		ReflectionTestUtils.setField(lmsApiIntegrationServiceImpl, "imdDepositBranch", "imdDepositBranch");
		ReflectionTestUtils.setField(lmsApiIntegrationServiceImpl, "imdDepositIfscCode", "imdDepositIfscCode");
		ReflectionTestUtils.setField(lmsApiIntegrationServiceImpl, "imdDepositAccount", "imdDepositAccount");
		ReflectionTestUtils.setField(lmsApiIntegrationServiceImpl, "disbursalUrl", "disbursalUrl");
		ReflectionTestUtils.setField(lmsApiIntegrationServiceImpl, "preDisbursalUrl", "preDisbursalUrl");
		ReflectionTestUtils.setField(lmsApiIntegrationServiceImpl, "getEmiAndOtheDuesLmsUrl", "getEmiAndOtheDuesLmsUrl");
		ReflectionTestUtils.setField(lmsApiIntegrationServiceImpl, "paymentHistoryLmsUrl", "paymentHistoryLmsUrl");
		ReflectionTestUtils.setField(lmsApiIntegrationServiceImpl, "documentDetailsUrl", "documentDetailsUrl");
		ReflectionTestUtils.setField(lmsApiIntegrationServiceImpl, "oldLoanEmiApplicationId", "1234");
		
		
		
	}
	
	@Test
	public void saveNewLoanDetailsTest_ExceptionBlock() {
		Gson gson = new Gson();
		String request = "{\n"
				+ "    \"applicationId\": \"3\",\n"
				+ "    \"stage\":\"\",\n"
				+ "    \"locationInfo\": {\n"
				+ "        \"ipAddress\": \"10.1.6.219\",\n"
				+ "        \"latitude\": \"28.6127356\",\n"
				+ "        \"longitude\": \"77.3877269\"\n"
				+ "    },\n"
				+ "    \"demographicInformation\": {\n"
				+ "        \"name\": {\n"
				+ "            \"firstName\": \"firstname\",\n"
				+ "            \"middleName\": \"middleName\",\n"
				+ "            \"lastName\": \"lastName\"\n"
				+ "        },\n"
				+ "        \"phoneNumber\": \"9876567283\",\n"
				+ "        \"dateOfBirth\": \"1998-02-23\",\n"
				+ "        \"gender\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"M\",\n"
				+ "            \"value\": \"Male\"\n"
				+ "        },\n"
				+ "        \"email\": [\n"
				+ "            {\n"
				+ "                \"emailKey\": 1,\n"
				+ "                \"emailTypeCd\": \"Personal\",\n"
				+ "                \"email\": \"email@gmail.com\"\n"
				+ "            }\n"
				+ "        ],\n"
				+ "        \"maritalStatus\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"M\",\n"
				+ "            \"value\": \"Married\"\n"
				+ "        },\n"
				+ "        \"personalPanNumber\": \"AJMIOT8767C\",\n"
				+ "        \"nameAsPerPan\": \"nameAsPerPan\"\n"
				+ "    },\n"
				+ "    \"addressInfo\": [\n"
				+ "        {\n"
				+ "            \"addressKey\": 1,\n"
				+ "            \"addressType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"CURRENT\",\n"
				+ "                \"value\": \"Current\"\n"
				+ "            },\n"
				+ "            \"addressLine1\": \"addressLine1\",\n"
				+ "            \"addressLine2\": \"addressLine2\",\n"
				+ "            \"landmark\": \"landmark\",\n"
				+ "            \"pincode\": \"110001\",\n"
				+ "            \"city\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"MH\",\n"
				+ "                \"value\": \"Maharashtra\"\n"
				+ "            },\n"
				+ "            \"state\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"Pune\",\n"
				+ "                \"value\": \"value\"\n"
				+ "            },\n"
				+ "            \"country\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"IND\",\n"
				+ "                \"value\": \"India\"\n"
				+ "            },\n"
				+ "            \"addressSource\": \"JOURNEY\",\n"
				+ "            \"residenceType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"OWN\",\n"
				+ "                \"value\": \"Own\"\n"
				+ "            },\n"
				+ "            \"yearsAtAdd\": \"10\",\n"
				+ "            \"monthsAtAdd\": \"2\"\n"
				+ "        }\n"
				+ "    ],\n"
				+ "    \"productInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wwe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"businessInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqeq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productSubTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"branchInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"loanInformation\": {\n"
				+ "        \"requestedLoanAmount\": \"2000000.0\"\n"
				+ "    }\n"
				+ "}";
		ApplicationInformationBean applicationInformationBean = gson.fromJson(request, ApplicationInformationBean.class);
		String response = "{\n"
				+ "    \"RECEIVE\": {\n"
				+ "        \"STATUS\": \"S\",\n"
				+ "        \"MESSAGE\": \"SUCCESS\",\n"
				+ "        \"PROSPECTID\": \"1000000178\",\n"
				+ "        \"PROSPECTCODE\": \"VHF100000000177\",\n"
				+ "        \"APPLICANTID\": \"1000000205\",\n"
				+ "        \"APPLICANTCODE\": \"23456475673\",\n"
				+ "        \"RESIADDRESS_ID\": \"1000000495\",\n"
				+ "        \"PERMAADDRESS_ID\": \"null\",\n"
				+ "        \"OFFADDRESS_ID\": \"null\",\n"
				+ "        \"EMPLOYMENTDETAILS_ID\": \"null\"\n"
				+ "    }\n"
				+ "}";
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt())).thenReturn(null);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.saveNewLoanDetails(applicationInformationBean, headers);
		});
	}
	
	@Test
	public void saveNewLoanDetailsTest() {
		Gson gson = new Gson();
		String request = "{\n"
				+ "    \"applicationId\": \"67567567459\",\n"
				+ "    \"custId\":\"8893271136\",\n"
				+ "    \"stage\":\"\",\n"
				+ "    \"locationInfo\": {\n"
				+ "        \"ipAddress\": \"10.1.6.219\",\n"
				+ "        \"latitude\": \"28.6127356\",\n"
				+ "        \"longitude\": \"77.3877269\"\n"
				+ "    },\n"
				+ "    \"demographicInformation\": {\n"
				+ "        \"name\": {\n"
				+ "            \"firstName\": \"firstname\",\n"
				+ "            \"middleName\": null,\n"
				+ "            \"lastName\": \"lastName\"\n"
				+ "        },\n"
				+ "        \"phoneNumber\": \"9876567283\",\n"
				+ "        \"dateOfBirth\": \"1998-03-31\",\n"
				+ "        \"gender\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"M\",\n"
				+ "            \"value\": \"Male\"\n"
				+ "        },\n"
				+ "        \"email\": [\n"
				+ "            {\n"
				+ "                \"emailKey\": 1,\n"
				+ "                \"emailTypeCd\": \"Personal\",\n"
				+ "                \"email\": \"email@gmail.com\"\n"
				+ "            }\n"
				+ "        ],\n"
				+ "        \"maritalStatus\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"S\",\n"
				+ "            \"value\": \"Single\"\n"
				+ "        },\n"
				+ "        \"personalPanNumber\": \"AJMOT8767N\",\n"
				+ "        \"nameAsPerPan\": \"\"\n"
				+ "    },\n"
				+ "    \"addressInfo\": [\n"
				+ "        {\n"
				+ "            \"addressKey\": 2,\n"
				+ "            \"addressType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"CURRENT\",\n"
				+ "                \"value\": \"Office\"\n"
				+ "            },\n"
				+ "            \"addressLine1\": \"addressLine1\",\n"
				+ "            \"addressLine2\": \"addressLine2\",\n"
				+ "            \"landmark\": \"landmark\",\n"
				+ "            \"pincode\": \"143001\",\n"
				+ "            \"city\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"2127\",\n"
				+ "                \"value\": \"\"\n"
				+ "            },\n"
				+ "            \"state\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"PB\",\n"
				+ "                \"value\": \"\"\n"
				+ "            },\n"
				+ "            \"country\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"IND\",\n"
				+ "                \"value\": \"India\"\n"
				+ "            },\n"
				+ "            \"addressSource\": \"JOURNEY\",\n"
				+ "            \"residenceType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"RENTED\",\n"
				+ "                \"value\": \"Own\"\n"
				+ "            },\n"
				+ "            \"yearsAtAdd\": \"10\",\n"
				+ "            \"monthsAtAdd\": \"2\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"addressKey\": 2,\n"
				+ "            \"addressType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"OFFICE\",\n"
				+ "                \"value\": \"Office\"\n"
				+ "            },\n"
				+ "            \"addressLine1\": \"addressLine1\",\n"
				+ "            \"addressLine2\": \"addressLine2\",\n"
				+ "            \"landmark\": \"landmark\",\n"
				+ "            \"pincode\": \"143001\",\n"
				+ "            \"city\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"2127\",\n"
				+ "                \"value\": \"\"\n"
				+ "            },\n"
				+ "            \"state\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"PB\",\n"
				+ "                \"value\": \"\"\n"
				+ "            },\n"
				+ "            \"country\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"IND\",\n"
				+ "                \"value\": \"India\"\n"
				+ "            },\n"
				+ "            \"addressSource\": \"JOURNEY\",\n"
				+ "            \"yearsAtAdd\": \"10\",\n"
				+ "            \"monthsAtAdd\": \"2\"\n"
				+ "        },\n"
				+ "        {\n"
				+ "\n"
				+ "            \"addressKey\": 2,\n"
				+ "            \"addressType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"PERM\",\n"
				+ "                \"value\": \"Office\"\n"
				+ "            },\n"
				+ "            \"addressLine1\": \"addressLine1\",\n"
				+ "            \"addressLine2\": \"addressLine2\",\n"
				+ "            \"landmark\": \"landmark\",\n"
				+ "            \"pincode\": \"143001\",\n"
				+ "            \"city\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"2127\",\n"
				+ "                \"value\": \"\"\n"
				+ "            },\n"
				+ "            \"state\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"PB\",\n"
				+ "                \"value\": \"\"\n"
				+ "            },\n"
				+ "            \"country\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"IND\",\n"
				+ "                \"value\": \"India\"\n"
				+ "            },\n"
				+ "            \"addressSource\": \"JOURNEY\",\n"
				+ "            \"yearsAtAdd\": \"10\",\n"
				+ "            \"monthsAtAdd\": \"2\"\n"
				+ "        \n"
				+ "        }\n"
				+ "    ],\n"
				+ "    \"productInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"HL\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"businessInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"SAL\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"HL\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productSubTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"PLOTPURCHASEPLUSCONST\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"branchInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"3094\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"loanInformation\": {\n"
				+ "        \"requestedLoanAmount\": \"200000.0\"\n"
				+ "    }\n"
				+ "}";
		ApplicationInformationBean applicationInformationBean = gson.fromJson(request, ApplicationInformationBean.class);
		String response = "{\n"
				+ "    \"RECEIVE\": {\n"
				+ "        \"STATUS\": \"S\",\n"
				+ "        \"MESSAGE\": \"SUCCESS\",\n"
				+ "        \"PROSPECTID\": \"1000000178\",\n"
				+ "        \"PROSPECTCODE\": \"VHF100000000177\",\n"
				+ "        \"APPLICANTID\": \"1000000205\",\n"
				+ "        \"APPLICANTCODE\": \"23456475673\",\n"
				+ "        \"RESIADDRESS_ID\": \"1000000495\",\n"
				+ "        \"PERMAADDRESS_ID\": \"null\",\n"
				+ "        \"OFFADDRESS_ID\": \"null\",\n"
				+ "        \"EMPLOYMENTDETAILS_ID\": \"null\"\n"
				+ "    }\n"
				+ "}";
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123L);
		disbursement.setProspectcode("null");
		List<DisbursementStage> disbursementStageList = new ArrayList<>();
		DisbursementStage disbursementStage = new DisbursementStage();
		disbursementStage.setDisbursementkey(123L);
		disbursementStageList.add(disbursementStage);
		when(disbursementRespository.save(Mockito.any())).thenReturn(disbursement);
		LmsBusinessDate lmsBusinessDate = new LmsBusinessDate();
		lmsBusinessDate.setLmsblockedflag(false);
		when(lmsBusinessDateRepository.findByIsactive(Mockito.any())).thenReturn(lmsBusinessDate);
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt())).thenReturn(disbursement);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(Mockito.anyLong(), Mockito.anyString(), Mockito.anyInt())).thenReturn(disbursementStageList);
		QmProduct qmProduct = new QmProduct();
		qmProduct.setLoscode("abc");
		when(qmProductRepository.findByLoscodeAndIsactive(Mockito.anyString(), Mockito.anyInt())).thenReturn(qmProduct);
		QmGender qmGender = new QmGender();
		qmGender.setLoscode("abc");
		when(qmGenderRepository.findByLoscodeAndIsactive(Mockito.anyString(), Mockito.anyInt())).thenReturn(qmGender);
		QmMaritalStatus maritalStatus = new QmMaritalStatus();
		maritalStatus.setLoscode("abc");
		when(qmMaritalStatusRepository.findByLoscodeAndIsactive(Mockito.anyString(), Mockito.anyInt())).thenReturn(maritalStatus);
		QmCityMaster cityMaster = new QmCityMaster();
		cityMaster.setLoscode("ac");
		when(qmCityMasterRepository.findByLoscodeAndIsactive(Mockito.anyString(), Mockito.anyInt())).thenReturn(cityMaster);
		
		QmStateMaster stateMaster = new QmStateMaster();
		stateMaster.setLoscode("asa");
		when(qmStateMasterRepository.findByLoscodeAndIsactive(Mockito.anyString(), Mockito.anyInt())).thenReturn(stateMaster);

		
		QmResiType residenceType = new QmResiType();
		residenceType.setLoscode("asa");
		when(qmResiTypeRepository.findByLoscodeAndIsactive(Mockito.anyString(), Mockito.anyInt())).thenReturn(residenceType);
		
		QmCustEntityType custEntityType = new QmCustEntityType();
		custEntityType.setLoscode("abc");
		when(qmCustEntityTypeRepository.findByLoscodeAndIsactive(Mockito.anyString(), Mockito.anyInt())).thenReturn(custEntityType);
		
		QmConstitution constitution = new QmConstitution();
		constitution.setLoscode("abc");
		when(qmConstitutionRepository.findByLoscodeAndIsactive(Mockito.anyString(), Mockito.anyInt())).thenReturn(constitution);
		
		QmPurposeOfLoan purposeOfLoan = new QmPurposeOfLoan();
		when(qmPurposeOfLoanRepository.findByLoscodeAndQmproductlmskeyAndIsactive(Mockito.anyString(),Mockito.anyString(), Mockito.anyInt())).thenReturn(purposeOfLoan);
		
		QmGeo geo = new QmGeo();
		geo.setLoscode("abc");
		when(qmGeoRepository.findByLoscodeAndIsactive(Mockito.anyString(), Mockito.anyInt())).thenReturn(geo);
		
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		lmsApiIntegrationServiceImpl.saveNewLoanDetails(applicationInformationBean, headers);
	}
	
	@Test
	public void saveNewLoanDetailsTest_NewLoanExists() {
		Gson gson = new Gson();
		String request = "{\n"
				+ "    \"applicationId\": \"3\",\n"
				+ "    \"stage\":\"\",\n"
				+ "    \"locationInfo\": {\n"
				+ "        \"ipAddress\": \"10.1.6.219\",\n"
				+ "        \"latitude\": \"28.6127356\",\n"
				+ "        \"longitude\": \"77.3877269\"\n"
				+ "    },\n"
				+ "    \"demographicInformation\": {\n"
				+ "        \"name\": {\n"
				+ "            \"firstName\": \"firstname\",\n"
				+ "            \"middleName\": \"middleName\",\n"
				+ "            \"lastName\": \"lastName\"\n"
				+ "        },\n"
				+ "        \"phoneNumber\": \"9876567283\",\n"
				+ "        \"dateOfBirth\": \"1998-02-23\",\n"
				+ "        \"gender\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"M\",\n"
				+ "            \"value\": \"Male\"\n"
				+ "        },\n"
				+ "        \"email\": [\n"
				+ "            {\n"
				+ "                \"emailKey\": 1,\n"
				+ "                \"emailTypeCd\": \"Personal\",\n"
				+ "                \"email\": \"email@gmail.com\"\n"
				+ "            }\n"
				+ "        ],\n"
				+ "        \"maritalStatus\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"M\",\n"
				+ "            \"value\": \"Married\"\n"
				+ "        },\n"
				+ "        \"personalPanNumber\": \"AJMIOT8767C\",\n"
				+ "        \"nameAsPerPan\": \"nameAsPerPan\"\n"
				+ "    },\n"
				+ "    \"addressInfo\": [\n"
				+ "        {\n"
				+ "            \"addressKey\": 1,\n"
				+ "            \"addressType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"CURRENT\",\n"
				+ "                \"value\": \"Current\"\n"
				+ "            },\n"
				+ "            \"addressLine1\": \"addressLine1\",\n"
				+ "            \"addressLine2\": \"addressLine2\",\n"
				+ "            \"landmark\": \"landmark\",\n"
				+ "            \"pincode\": \"110001\",\n"
				+ "            \"city\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"MH\",\n"
				+ "                \"value\": \"Maharashtra\"\n"
				+ "            },\n"
				+ "            \"state\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"Pune\",\n"
				+ "                \"value\": \"value\"\n"
				+ "            },\n"
				+ "            \"country\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"IND\",\n"
				+ "                \"value\": \"India\"\n"
				+ "            },\n"
				+ "            \"addressSource\": \"JOURNEY\",\n"
				+ "            \"residenceType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"OWN\",\n"
				+ "                \"value\": \"Own\"\n"
				+ "            },\n"
				+ "            \"yearsAtAdd\": \"10\",\n"
				+ "            \"monthsAtAdd\": \"2\"\n"
				+ "        }\n"
				+ "    ],\n"
				+ "    \"productInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wwe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"businessInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqeq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productSubTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"branchInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"loanInformation\": {\n"
				+ "        \"requestedLoanAmount\": \"2000000.0\"\n"
				+ "    }\n"
				+ "}";
		ApplicationInformationBean applicationInformationBean = gson.fromJson(request, ApplicationInformationBean.class);
		String response = "{\n"
				+ "    \"RECEIVE\": {\n"
				+ "        \"STATUS\": \"S\",\n"
				+ "        \"MESSAGE\": \"SUCCESS\",\n"
				+ "        \"PROSPECTID\": \"1000000178\",\n"
				+ "        \"PROSPECTCODE\": \"VHF100000000177\",\n"
				+ "        \"APPLICANTID\": \"1000000205\",\n"
				+ "        \"APPLICANTCODE\": \"23456475673\",\n"
				+ "        \"RESIADDRESS_ID\": \"1000000495\",\n"
				+ "        \"PERMAADDRESS_ID\": \"null\",\n"
				+ "        \"OFFADDRESS_ID\": \"null\",\n"
				+ "        \"EMPLOYMENTDETAILS_ID\": \"null\"\n"
				+ "    }\n"
				+ "}";
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123L);
		disbursement.setProspectcode("wowenowsa");
		List<DisbursementStage> disbursementStageList = new ArrayList<>();
		DisbursementStage disbursementStage = new DisbursementStage();
		disbursementStage.setDisbursementkey(123L);
		disbursementStageList.add(disbursementStage);
		when(disbursementRespository.save(Mockito.any())).thenReturn(disbursement);
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt())).thenReturn(disbursement);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(Mockito.anyLong(), Mockito.anyString(), Mockito.anyInt())).thenReturn(disbursementStageList);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.saveNewLoanDetails(applicationInformationBean, headers);
		});
	}
	
	@Test
	public void saveNewLoanDetailsTest_ProductInfoNull() {
		Gson gson = new Gson();
		String request = "{\n"
				+ "    \"applicationId\": \"3\",\n"
				+ "    \"stage\":\"\",\n"
				+ "    \"locationInfo\": {\n"
				+ "        \"ipAddress\": \"10.1.6.219\",\n"
				+ "        \"latitude\": \"28.6127356\",\n"
				+ "        \"longitude\": \"77.3877269\"\n"
				+ "    },\n"
				+ "    \"demographicInformation\": {\n"
				+ "        \"name\": {\n"
				+ "            \"firstName\": \"firstname\",\n"
				+ "            \"middleName\": \"middleName\",\n"
				+ "            \"lastName\": \"lastName\"\n"
				+ "        },\n"
				+ "        \"phoneNumber\": \"9876567283\",\n"
				+ "        \"dateOfBirth\": \"1998-02-23\",\n"
				+ "        \"gender\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"M\",\n"
				+ "            \"value\": \"Male\"\n"
				+ "        },\n"
				+ "        \"email\": [\n"
				+ "            {\n"
				+ "                \"emailKey\": 1,\n"
				+ "                \"emailTypeCd\": \"Personal\",\n"
				+ "                \"email\": \"email@gmail.com\"\n"
				+ "            }\n"
				+ "        ],\n"
				+ "        \"maritalStatus\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"M\",\n"
				+ "            \"value\": \"Married\"\n"
				+ "        },\n"
				+ "        \"personalPanNumber\": \"AJMIOT8767C\",\n"
				+ "        \"nameAsPerPan\": \"nameAsPerPan\"\n"
				+ "    },\n"
				+ "    \"addressInfo\": [\n"
				+ "        {\n"
				+ "            \"addressKey\": 1,\n"
				+ "            \"addressType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"CURRENT\",\n"
				+ "                \"value\": \"Current\"\n"
				+ "            },\n"
				+ "            \"addressLine1\": \"addressLine1\",\n"
				+ "            \"addressLine2\": \"addressLine2\",\n"
				+ "            \"landmark\": \"landmark\",\n"
				+ "            \"pincode\": \"110001\",\n"
				+ "            \"city\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"MH\",\n"
				+ "                \"value\": \"Maharashtra\"\n"
				+ "            },\n"
				+ "            \"state\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"Pune\",\n"
				+ "                \"value\": \"value\"\n"
				+ "            },\n"
				+ "            \"country\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"IND\",\n"
				+ "                \"value\": \"India\"\n"
				+ "            },\n"
				+ "            \"addressSource\": \"JOURNEY\",\n"
				+ "            \"residenceType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"OWN\",\n"
				+ "                \"value\": \"Own\"\n"
				+ "            },\n"
				+ "            \"yearsAtAdd\": \"10\",\n"
				+ "            \"monthsAtAdd\": \"2\"\n"
				+ "        }\n"
				+ "    ],\n"
				+ "    \"businessInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqeq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productSubTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"branchInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"loanInformation\": {\n"
				+ "        \"requestedLoanAmount\": \"2000000.0\"\n"
				+ "    }\n"
				+ "}";
		ApplicationInformationBean applicationInformationBean = gson.fromJson(request, ApplicationInformationBean.class);
		String response = "{\n"
				+ "    \"RECEIVE\": {\n"
				+ "        \"STATUS\": \"S\",\n"
				+ "        \"MESSAGE\": \"SUCCESS\",\n"
				+ "        \"PROSPECTID\": \"1000000178\",\n"
				+ "        \"PROSPECTCODE\": \"VHF100000000177\",\n"
				+ "        \"APPLICANTID\": \"1000000205\",\n"
				+ "        \"APPLICANTCODE\": \"23456475673\",\n"
				+ "        \"RESIADDRESS_ID\": \"1000000495\",\n"
				+ "        \"PERMAADDRESS_ID\": \"null\",\n"
				+ "        \"OFFADDRESS_ID\": \"null\",\n"
				+ "        \"EMPLOYMENTDETAILS_ID\": \"null\"\n"
				+ "    }\n"
				+ "}";
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123L);
		disbursement.setProspectcode("null");
		List<DisbursementStage> disbursementStageList = new ArrayList<>();
		DisbursementStage disbursementStage = new DisbursementStage();
		disbursementStage.setDisbursementkey(123L);
		disbursementStageList.add(disbursementStage);
		when(disbursementRespository.save(Mockito.any())).thenReturn(disbursement);
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt())).thenReturn(disbursement);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(Mockito.anyLong(), Mockito.anyString(), Mockito.anyInt())).thenReturn(disbursementStageList);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.saveNewLoanDetails(applicationInformationBean, headers);
		});
	}
	
	@Test
	public void saveNewLoanDetailsTest_BusinessInfoNull() {
		Gson gson = new Gson();
		String request = "{\n"
				+ "    \"applicationId\": \"3\",\n"
				+ "    \"stage\":\"\",\n"
				+ "    \"locationInfo\": {\n"
				+ "        \"ipAddress\": \"10.1.6.219\",\n"
				+ "        \"latitude\": \"28.6127356\",\n"
				+ "        \"longitude\": \"77.3877269\"\n"
				+ "    },\n"
				+ "    \"demographicInformation\": {\n"
				+ "        \"name\": {\n"
				+ "            \"firstName\": \"firstname\",\n"
				+ "            \"middleName\": \"middleName\",\n"
				+ "            \"lastName\": \"lastName\"\n"
				+ "        },\n"
				+ "        \"phoneNumber\": \"9876567283\",\n"
				+ "        \"dateOfBirth\": \"1998-02-23\",\n"
				+ "        \"gender\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"M\",\n"
				+ "            \"value\": \"Male\"\n"
				+ "        },\n"
				+ "        \"email\": [\n"
				+ "            {\n"
				+ "                \"emailKey\": 1,\n"
				+ "                \"emailTypeCd\": \"Personal\",\n"
				+ "                \"email\": \"email@gmail.com\"\n"
				+ "            }\n"
				+ "        ],\n"
				+ "        \"maritalStatus\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"M\",\n"
				+ "            \"value\": \"Married\"\n"
				+ "        },\n"
				+ "        \"personalPanNumber\": \"AJMIOT8767C\",\n"
				+ "        \"nameAsPerPan\": \"nameAsPerPan\"\n"
				+ "    },\n"
				+ "    \"addressInfo\": [\n"
				+ "        {\n"
				+ "            \"addressKey\": 1,\n"
				+ "            \"addressType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"CURRENT\",\n"
				+ "                \"value\": \"Current\"\n"
				+ "            },\n"
				+ "            \"addressLine1\": \"addressLine1\",\n"
				+ "            \"addressLine2\": \"addressLine2\",\n"
				+ "            \"landmark\": \"landmark\",\n"
				+ "            \"pincode\": \"110001\",\n"
				+ "            \"city\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"MH\",\n"
				+ "                \"value\": \"Maharashtra\"\n"
				+ "            },\n"
				+ "            \"state\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"Pune\",\n"
				+ "                \"value\": \"value\"\n"
				+ "            },\n"
				+ "            \"country\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"IND\",\n"
				+ "                \"value\": \"India\"\n"
				+ "            },\n"
				+ "            \"addressSource\": \"JOURNEY\",\n"
				+ "            \"residenceType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"OWN\",\n"
				+ "                \"value\": \"Own\"\n"
				+ "            },\n"
				+ "            \"yearsAtAdd\": \"10\",\n"
				+ "            \"monthsAtAdd\": \"2\"\n"
				+ "        }\n"
				+ "    ],\n"
				+ "    \"productInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wwe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"businessInfo\": null,\n"
				+ "    \"productTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productSubTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"branchInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"loanInformation\": {\n"
				+ "        \"requestedLoanAmount\": \"2000000.0\"\n"
				+ "    }\n"
				+ "}";
		ApplicationInformationBean applicationInformationBean = gson.fromJson(request, ApplicationInformationBean.class);
		String response = "{\n"
				+ "    \"RECEIVE\": {\n"
				+ "        \"STATUS\": \"S\",\n"
				+ "        \"MESSAGE\": \"SUCCESS\",\n"
				+ "        \"PROSPECTID\": \"1000000178\",\n"
				+ "        \"PROSPECTCODE\": \"VHF100000000177\",\n"
				+ "        \"APPLICANTID\": \"1000000205\",\n"
				+ "        \"APPLICANTCODE\": \"23456475673\",\n"
				+ "        \"RESIADDRESS_ID\": \"1000000495\",\n"
				+ "        \"PERMAADDRESS_ID\": \"null\",\n"
				+ "        \"OFFADDRESS_ID\": \"null\",\n"
				+ "        \"EMPLOYMENTDETAILS_ID\": \"null\"\n"
				+ "    }\n"
				+ "}";
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123L);
		disbursement.setProspectcode("null");
		List<DisbursementStage> disbursementStageList = new ArrayList<>();
		DisbursementStage disbursementStage = new DisbursementStage();
		disbursementStage.setDisbursementkey(123L);
		disbursementStageList.add(disbursementStage);
		when(disbursementRespository.save(Mockito.any())).thenReturn(disbursement);
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt())).thenReturn(disbursement);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(Mockito.anyLong(), Mockito.anyString(), Mockito.anyInt())).thenReturn(disbursementStageList);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.saveNewLoanDetails(applicationInformationBean, headers);
		});
	}
	
	@Test
	public void saveNewLoanDetailsTest_ProductTypeInfoNull() {
		Gson gson = new Gson();
		String request = "{\n"
				+ "    \"applicationId\": \"3\",\n"
				+ "    \"stage\":\"\",\n"
				+ "    \"locationInfo\": {\n"
				+ "        \"ipAddress\": \"10.1.6.219\",\n"
				+ "        \"latitude\": \"28.6127356\",\n"
				+ "        \"longitude\": \"77.3877269\"\n"
				+ "    },\n"
				+ "    \"demographicInformation\": {\n"
				+ "        \"name\": {\n"
				+ "            \"firstName\": \"firstname\",\n"
				+ "            \"middleName\": \"middleName\",\n"
				+ "            \"lastName\": \"lastName\"\n"
				+ "        },\n"
				+ "        \"phoneNumber\": \"9876567283\",\n"
				+ "        \"dateOfBirth\": \"1998-02-23\",\n"
				+ "        \"gender\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"M\",\n"
				+ "            \"value\": \"Male\"\n"
				+ "        },\n"
				+ "        \"email\": [\n"
				+ "            {\n"
				+ "                \"emailKey\": 1,\n"
				+ "                \"emailTypeCd\": \"Personal\",\n"
				+ "                \"email\": \"email@gmail.com\"\n"
				+ "            }\n"
				+ "        ],\n"
				+ "        \"maritalStatus\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"M\",\n"
				+ "            \"value\": \"Married\"\n"
				+ "        },\n"
				+ "        \"personalPanNumber\": \"AJMIOT8767C\",\n"
				+ "        \"nameAsPerPan\": \"nameAsPerPan\"\n"
				+ "    },\n"
				+ "    \"addressInfo\": [\n"
				+ "        {\n"
				+ "            \"addressKey\": 1,\n"
				+ "            \"addressType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"CURRENT\",\n"
				+ "                \"value\": \"Current\"\n"
				+ "            },\n"
				+ "            \"addressLine1\": \"addressLine1\",\n"
				+ "            \"addressLine2\": \"addressLine2\",\n"
				+ "            \"landmark\": \"landmark\",\n"
				+ "            \"pincode\": \"110001\",\n"
				+ "            \"city\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"MH\",\n"
				+ "                \"value\": \"Maharashtra\"\n"
				+ "            },\n"
				+ "            \"state\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"Pune\",\n"
				+ "                \"value\": \"value\"\n"
				+ "            },\n"
				+ "            \"country\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"IND\",\n"
				+ "                \"value\": \"India\"\n"
				+ "            },\n"
				+ "            \"addressSource\": \"JOURNEY\",\n"
				+ "            \"residenceType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"OWN\",\n"
				+ "                \"value\": \"Own\"\n"
				+ "            },\n"
				+ "            \"yearsAtAdd\": \"10\",\n"
				+ "            \"monthsAtAdd\": \"2\"\n"
				+ "        }\n"
				+ "    ],\n"
				+ "    \"productInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wwe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"businessInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqeq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productTypeInfo\": null,\n"
				+ "    \"productSubTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"branchInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"loanInformation\": {\n"
				+ "        \"requestedLoanAmount\": \"2000000.0\"\n"
				+ "    }\n"
				+ "}";
		ApplicationInformationBean applicationInformationBean = gson.fromJson(request, ApplicationInformationBean.class);
		String response = "{\n"
				+ "    \"RECEIVE\": {\n"
				+ "        \"STATUS\": \"S\",\n"
				+ "        \"MESSAGE\": \"SUCCESS\",\n"
				+ "        \"PROSPECTID\": \"1000000178\",\n"
				+ "        \"PROSPECTCODE\": \"VHF100000000177\",\n"
				+ "        \"APPLICANTID\": \"1000000205\",\n"
				+ "        \"APPLICANTCODE\": \"23456475673\",\n"
				+ "        \"RESIADDRESS_ID\": \"1000000495\",\n"
				+ "        \"PERMAADDRESS_ID\": \"null\",\n"
				+ "        \"OFFADDRESS_ID\": \"null\",\n"
				+ "        \"EMPLOYMENTDETAILS_ID\": \"null\"\n"
				+ "    }\n"
				+ "}";
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123L);
		disbursement.setProspectcode("null");
		List<DisbursementStage> disbursementStageList = new ArrayList<>();
		DisbursementStage disbursementStage = new DisbursementStage();
		disbursementStage.setDisbursementkey(123L);
		disbursementStageList.add(disbursementStage);
		when(disbursementRespository.save(Mockito.any())).thenReturn(null);
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt())).thenReturn(disbursement);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(Mockito.anyLong(), Mockito.anyString(), Mockito.anyInt())).thenReturn(disbursementStageList);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.saveNewLoanDetails(applicationInformationBean, headers);
		});
	}

	@Test
	public void saveNewLoanDetailsTest_LoanInfoNull() {
		Gson gson = new Gson();
		String request = "{\n"
				+ "    \"applicationId\": \"3\",\n"
				+ "    \"stage\":\"\",\n"
				+ "    \"locationInfo\": {\n"
				+ "        \"ipAddress\": \"10.1.6.219\",\n"
				+ "        \"latitude\": \"28.6127356\",\n"
				+ "        \"longitude\": \"77.3877269\"\n"
				+ "    },\n"
				+ "    \"demographicInformation\": {\n"
				+ "        \"name\": {\n"
				+ "            \"firstName\": \"firstname\",\n"
				+ "            \"middleName\": \"middleName\",\n"
				+ "            \"lastName\": \"lastName\"\n"
				+ "        },\n"
				+ "        \"phoneNumber\": \"9876567283\",\n"
				+ "        \"dateOfBirth\": \"1998-02-23\",\n"
				+ "        \"gender\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"M\",\n"
				+ "            \"value\": \"Male\"\n"
				+ "        },\n"
				+ "        \"email\": [\n"
				+ "            {\n"
				+ "                \"emailKey\": 1,\n"
				+ "                \"emailTypeCd\": \"Personal\",\n"
				+ "                \"email\": \"email@gmail.com\"\n"
				+ "            }\n"
				+ "        ],\n"
				+ "        \"maritalStatus\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"M\",\n"
				+ "            \"value\": \"Married\"\n"
				+ "        },\n"
				+ "        \"personalPanNumber\": \"AJMIOT8767C\",\n"
				+ "        \"nameAsPerPan\": \"nameAsPerPan\"\n"
				+ "    },\n"
				+ "    \"addressInfo\": [\n"
				+ "        {\n"
				+ "            \"addressKey\": 1,\n"
				+ "            \"addressType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"CURRENT\",\n"
				+ "                \"value\": \"Current\"\n"
				+ "            },\n"
				+ "            \"addressLine1\": \"addressLine1\",\n"
				+ "            \"addressLine2\": \"addressLine2\",\n"
				+ "            \"landmark\": \"landmark\",\n"
				+ "            \"pincode\": \"110001\",\n"
				+ "            \"city\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"MH\",\n"
				+ "                \"value\": \"Maharashtra\"\n"
				+ "            },\n"
				+ "            \"state\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"Pune\",\n"
				+ "                \"value\": \"value\"\n"
				+ "            },\n"
				+ "            \"country\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"IND\",\n"
				+ "                \"value\": \"India\"\n"
				+ "            },\n"
				+ "            \"addressSource\": \"JOURNEY\",\n"
				+ "            \"residenceType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"OWN\",\n"
				+ "                \"value\": \"Own\"\n"
				+ "            },\n"
				+ "            \"yearsAtAdd\": \"10\",\n"
				+ "            \"monthsAtAdd\": \"2\"\n"
				+ "        }\n"
				+ "    ],\n"
				+ "    \"productInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wwe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"businessInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqeq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productSubTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"branchInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"loanInformation\": null\n"
				+ "}";
		ApplicationInformationBean applicationInformationBean = gson.fromJson(request, ApplicationInformationBean.class);
		String response = "{\n"
				+ "    \"RECEIVE\": {\n"
				+ "        \"STATUS\": \"S\",\n"
				+ "        \"MESSAGE\": \"SUCCESS\",\n"
				+ "        \"PROSPECTID\": \"1000000178\",\n"
				+ "        \"PROSPECTCODE\": \"VHF100000000177\",\n"
				+ "        \"APPLICANTID\": \"1000000205\",\n"
				+ "        \"APPLICANTCODE\": \"23456475673\",\n"
				+ "        \"RESIADDRESS_ID\": \"1000000495\",\n"
				+ "        \"PERMAADDRESS_ID\": \"null\",\n"
				+ "        \"OFFADDRESS_ID\": \"null\",\n"
				+ "        \"EMPLOYMENTDETAILS_ID\": \"null\"\n"
				+ "    }\n"
				+ "}";
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123L);
		disbursement.setProspectcode("null");
		List<DisbursementStage> disbursementStageList = new ArrayList<>();
		DisbursementStage disbursementStage = new DisbursementStage();
		disbursementStage.setDisbursementkey(123L);
		disbursementStageList.add(disbursementStage);
		when(disbursementRespository.save(Mockito.any())).thenReturn(null);
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt())).thenReturn(disbursement);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(Mockito.anyLong(), Mockito.anyString(), Mockito.anyInt())).thenReturn(disbursementStageList);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.saveNewLoanDetails(applicationInformationBean, headers);
		});
	}
	
	@Test
	public void saveNewLoanDetailsTest_ProductSubTypeInfoNull() {
		Gson gson = new Gson();
		String request = "{\n"
				+ "    \"applicationId\": \"3\",\n"
				+ "    \"stage\":\"\",\n"
				+ "    \"locationInfo\": {\n"
				+ "        \"ipAddress\": \"10.1.6.219\",\n"
				+ "        \"latitude\": \"28.6127356\",\n"
				+ "        \"longitude\": \"77.3877269\"\n"
				+ "    },\n"
				+ "    \"demographicInformation\": {\n"
				+ "        \"name\": {\n"
				+ "            \"firstName\": \"firstname\",\n"
				+ "            \"middleName\": \"middleName\",\n"
				+ "            \"lastName\": \"lastName\"\n"
				+ "        },\n"
				+ "        \"phoneNumber\": \"9876567283\",\n"
				+ "        \"dateOfBirth\": \"1998-02-23\",\n"
				+ "        \"gender\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"M\",\n"
				+ "            \"value\": \"Male\"\n"
				+ "        },\n"
				+ "        \"email\": [\n"
				+ "            {\n"
				+ "                \"emailKey\": 1,\n"
				+ "                \"emailTypeCd\": \"Personal\",\n"
				+ "                \"email\": \"email@gmail.com\"\n"
				+ "            }\n"
				+ "        ],\n"
				+ "        \"maritalStatus\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"M\",\n"
				+ "            \"value\": \"Married\"\n"
				+ "        },\n"
				+ "        \"personalPanNumber\": \"AJMIOT8767C\",\n"
				+ "        \"nameAsPerPan\": \"nameAsPerPan\"\n"
				+ "    },\n"
				+ "    \"addressInfo\": [\n"
				+ "        {\n"
				+ "            \"addressKey\": 1,\n"
				+ "            \"addressType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"CURRENT\",\n"
				+ "                \"value\": \"Current\"\n"
				+ "            },\n"
				+ "            \"addressLine1\": \"addressLine1\",\n"
				+ "            \"addressLine2\": \"addressLine2\",\n"
				+ "            \"landmark\": \"landmark\",\n"
				+ "            \"pincode\": \"110001\",\n"
				+ "            \"city\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"MH\",\n"
				+ "                \"value\": \"Maharashtra\"\n"
				+ "            },\n"
				+ "            \"state\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"Pune\",\n"
				+ "                \"value\": \"value\"\n"
				+ "            },\n"
				+ "            \"country\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"IND\",\n"
				+ "                \"value\": \"India\"\n"
				+ "            },\n"
				+ "            \"addressSource\": \"JOURNEY\",\n"
				+ "            \"residenceType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"OWN\",\n"
				+ "                \"value\": \"Own\"\n"
				+ "            },\n"
				+ "            \"yearsAtAdd\": \"10\",\n"
				+ "            \"monthsAtAdd\": \"2\"\n"
				+ "        }\n"
				+ "    ],\n"
				+ "    \"productInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wwe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"businessInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqeq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productSubTypeInfo\": null,\n"
				+ "    \"branchInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"loanInformation\": {\n"
				+ "        \"requestedLoanAmount\": \"2000000.0\"\n"
				+ "    }\n"
				+ "}";
		ApplicationInformationBean applicationInformationBean = gson.fromJson(request, ApplicationInformationBean.class);
		String response = "{\n"
				+ "    \"RECEIVE\": {\n"
				+ "        \"STATUS\": \"S\",\n"
				+ "        \"MESSAGE\": \"SUCCESS\",\n"
				+ "        \"PROSPECTID\": \"1000000178\",\n"
				+ "        \"PROSPECTCODE\": \"VHF100000000177\",\n"
				+ "        \"APPLICANTID\": \"1000000205\",\n"
				+ "        \"APPLICANTCODE\": \"23456475673\",\n"
				+ "        \"RESIADDRESS_ID\": \"1000000495\",\n"
				+ "        \"PERMAADDRESS_ID\": \"null\",\n"
				+ "        \"OFFADDRESS_ID\": \"null\",\n"
				+ "        \"EMPLOYMENTDETAILS_ID\": \"null\"\n"
				+ "    }\n"
				+ "}";
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123L);
		disbursement.setProspectcode("null");
		List<DisbursementStage> disbursementStageList = new ArrayList<>();
		DisbursementStage disbursementStage = new DisbursementStage();
		disbursementStage.setDisbursementkey(123L);
		disbursementStageList.add(disbursementStage);
		when(disbursementRespository.save(Mockito.any())).thenReturn(null);
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt())).thenReturn(disbursement);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(Mockito.anyLong(), Mockito.anyString(), Mockito.anyInt())).thenReturn(disbursementStageList);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.saveNewLoanDetails(applicationInformationBean, headers);
		});
	}
	
	@Test
	public void saveNewLoanDetailsTest_BranchInfoNull() {
		Gson gson = new Gson();
		String request = "{\n"
				+ "    \"applicationId\": \"3\",\n"
				+ "    \"stage\":\"\",\n"
				+ "    \"locationInfo\": {\n"
				+ "        \"ipAddress\": \"10.1.6.219\",\n"
				+ "        \"latitude\": \"28.6127356\",\n"
				+ "        \"longitude\": \"77.3877269\"\n"
				+ "    },\n"
				+ "    \"demographicInformation\": {\n"
				+ "        \"name\": {\n"
				+ "            \"firstName\": \"firstname\",\n"
				+ "            \"middleName\": \"middleName\",\n"
				+ "            \"lastName\": \"lastName\"\n"
				+ "        },\n"
				+ "        \"phoneNumber\": \"9876567283\",\n"
				+ "        \"dateOfBirth\": \"1998-02-23\",\n"
				+ "        \"gender\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"M\",\n"
				+ "            \"value\": \"Male\"\n"
				+ "        },\n"
				+ "        \"email\": [\n"
				+ "            {\n"
				+ "                \"emailKey\": 1,\n"
				+ "                \"emailTypeCd\": \"Personal\",\n"
				+ "                \"email\": \"email@gmail.com\"\n"
				+ "            }\n"
				+ "        ],\n"
				+ "        \"maritalStatus\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"M\",\n"
				+ "            \"value\": \"Married\"\n"
				+ "        },\n"
				+ "        \"personalPanNumber\": \"AJMIOT8767C\",\n"
				+ "        \"nameAsPerPan\": \"nameAsPerPan\"\n"
				+ "    },\n"
				+ "    \"addressInfo\": [\n"
				+ "        {\n"
				+ "            \"addressKey\": 1,\n"
				+ "            \"addressType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"CURRENT\",\n"
				+ "                \"value\": \"Current\"\n"
				+ "            },\n"
				+ "            \"addressLine1\": \"addressLine1\",\n"
				+ "            \"addressLine2\": \"addressLine2\",\n"
				+ "            \"landmark\": \"landmark\",\n"
				+ "            \"pincode\": \"110001\",\n"
				+ "            \"city\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"MH\",\n"
				+ "                \"value\": \"Maharashtra\"\n"
				+ "            },\n"
				+ "            \"state\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"Pune\",\n"
				+ "                \"value\": \"value\"\n"
				+ "            },\n"
				+ "            \"country\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"IND\",\n"
				+ "                \"value\": \"India\"\n"
				+ "            },\n"
				+ "            \"addressSource\": \"JOURNEY\",\n"
				+ "            \"residenceType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"OWN\",\n"
				+ "                \"value\": \"Own\"\n"
				+ "            },\n"
				+ "            \"yearsAtAdd\": \"10\",\n"
				+ "            \"monthsAtAdd\": \"2\"\n"
				+ "        }\n"
				+ "    ],\n"
				+ "    \"productInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wwe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"businessInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqeq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productSubTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"branchInfo\": null,\n"
				+ "    \"loanInformation\": {\n"
				+ "        \"requestedLoanAmount\": \"2000000.0\"\n"
				+ "    }\n"
				+ "}";
		ApplicationInformationBean applicationInformationBean = gson.fromJson(request, ApplicationInformationBean.class);
		String response = "{\n"
				+ "    \"RECEIVE\": {\n"
				+ "        \"STATUS\": \"S\",\n"
				+ "        \"MESSAGE\": \"SUCCESS\",\n"
				+ "        \"PROSPECTID\": \"1000000178\",\n"
				+ "        \"PROSPECTCODE\": \"VHF100000000177\",\n"
				+ "        \"APPLICANTID\": \"1000000205\",\n"
				+ "        \"APPLICANTCODE\": \"23456475673\",\n"
				+ "        \"RESIADDRESS_ID\": \"1000000495\",\n"
				+ "        \"PERMAADDRESS_ID\": \"null\",\n"
				+ "        \"OFFADDRESS_ID\": \"null\",\n"
				+ "        \"EMPLOYMENTDETAILS_ID\": \"null\"\n"
				+ "    }\n"
				+ "}";
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123L);
		disbursement.setProspectcode("null");
		List<DisbursementStage> disbursementStageList = new ArrayList<>();
		DisbursementStage disbursementStage = new DisbursementStage();
		disbursementStage.setDisbursementkey(123L);
		disbursementStageList.add(disbursementStage);
		when(disbursementRespository.save(Mockito.any())).thenReturn(null);
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt())).thenReturn(disbursement);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(Mockito.anyLong(), Mockito.anyString(), Mockito.anyInt())).thenReturn(disbursementStageList);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.saveNewLoanDetails(applicationInformationBean, headers);
		});
	}
	
	@Test
	public void saveNewLoanDetailsTest_CurrentAddressNull() {
		Gson gson = new Gson();
		String request = "{\n"
				+ "    \"applicationId\": \"3\",\n"
				+ "    \"stage\":\"\",\n"
				+ "    \"locationInfo\": {\n"
				+ "        \"ipAddress\": \"10.1.6.219\",\n"
				+ "        \"latitude\": \"28.6127356\",\n"
				+ "        \"longitude\": \"77.3877269\"\n"
				+ "    },\n"
				+ "    \"demographicInformation\": {\n"
				+ "        \"name\": {\n"
				+ "            \"firstName\": \"firstname\",\n"
				+ "            \"middleName\": \"middleName\",\n"
				+ "            \"lastName\": \"lastName\"\n"
				+ "        },\n"
				+ "        \"phoneNumber\": \"9876567283\",\n"
				+ "        \"dateOfBirth\": \"1998-02-23\",\n"
				+ "        \"gender\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"M\",\n"
				+ "            \"value\": \"Male\"\n"
				+ "        },\n"
				+ "        \"email\": [\n"
				+ "            {\n"
				+ "                \"emailKey\": 1,\n"
				+ "                \"emailTypeCd\": \"Personal\",\n"
				+ "                \"email\": \"email@gmail.com\"\n"
				+ "            }\n"
				+ "        ],\n"
				+ "        \"maritalStatus\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"M\",\n"
				+ "            \"value\": \"Married\"\n"
				+ "        },\n"
				+ "        \"personalPanNumber\": \"AJMIOT8767C\",\n"
				+ "        \"nameAsPerPan\": \"nameAsPerPan\"\n"
				+ "    },\n"
				+ "    \"addressInfo\": [\n"
				+ "        {\n"
				+ "            \"addressKey\": 1,\n"
				+ "            \"addressType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"CURRENTeer\",\n"
				+ "                \"value\": \"Current\"\n"
				+ "            },\n"
				+ "            \"addressLine1\": \"addressLine1\",\n"
				+ "            \"addressLine2\": \"addressLine2\",\n"
				+ "            \"landmark\": \"landmark\",\n"
				+ "            \"pincode\": \"110001\",\n"
				+ "            \"city\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"MH\",\n"
				+ "                \"value\": \"Maharashtra\"\n"
				+ "            },\n"
				+ "            \"state\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"Pune\",\n"
				+ "                \"value\": \"value\"\n"
				+ "            },\n"
				+ "            \"country\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"IND\",\n"
				+ "                \"value\": \"India\"\n"
				+ "            },\n"
				+ "            \"addressSource\": \"JOURNEY\",\n"
				+ "            \"residenceType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"OWN\",\n"
				+ "                \"value\": \"Own\"\n"
				+ "            },\n"
				+ "            \"yearsAtAdd\": \"10\",\n"
				+ "            \"monthsAtAdd\": \"2\"\n"
				+ "        }\n"
				+ "    ],\n"
				+ "    \"productInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wwe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"businessInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqeq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productSubTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"branchInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"loanInformation\": {\n"
				+ "        \"requestedLoanAmount\": \"2000000.0\"\n"
				+ "    }\n"
				+ "}";
		ApplicationInformationBean applicationInformationBean = gson.fromJson(request, ApplicationInformationBean.class);
		String response = "{\n"
				+ "    \"RECEIVE\": {\n"
				+ "        \"STATUS\": \"S\",\n"
				+ "        \"MESSAGE\": \"SUCCESS\",\n"
				+ "        \"PROSPECTID\": \"1000000178\",\n"
				+ "        \"PROSPECTCODE\": \"VHF100000000177\",\n"
				+ "        \"APPLICANTID\": \"1000000205\",\n"
				+ "        \"APPLICANTCODE\": \"23456475673\",\n"
				+ "        \"RESIADDRESS_ID\": \"1000000495\",\n"
				+ "        \"PERMAADDRESS_ID\": \"null\",\n"
				+ "        \"OFFADDRESS_ID\": \"null\",\n"
				+ "        \"EMPLOYMENTDETAILS_ID\": \"null\"\n"
				+ "    }\n"
				+ "}";
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123L);
		disbursement.setProspectcode("null");
		List<DisbursementStage> disbursementStageList = new ArrayList<>();
		DisbursementStage disbursementStage = new DisbursementStage();
		disbursementStage.setDisbursementkey(123L);
		disbursementStageList.add(disbursementStage);
		when(disbursementRespository.save(Mockito.any())).thenReturn(null);
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt())).thenReturn(disbursement);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(Mockito.anyLong(), Mockito.anyString(), Mockito.anyInt())).thenReturn(disbursementStageList);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.saveNewLoanDetails(applicationInformationBean, headers);
		});
	}
	
	@Test
	public void saveNewLoanDetailsTest_cityNull() {
		Gson gson = new Gson();
		String request = "{\n"
				+ "    \"applicationId\": \"3\",\n"
				+ "    \"stage\":\"\",\n"
				+ "    \"locationInfo\": {\n"
				+ "        \"ipAddress\": \"10.1.6.219\",\n"
				+ "        \"latitude\": \"28.6127356\",\n"
				+ "        \"longitude\": \"77.3877269\"\n"
				+ "    },\n"
				+ "    \"demographicInformation\": {\n"
				+ "        \"name\": {\n"
				+ "            \"firstName\": \"firstname\",\n"
				+ "            \"middleName\": \"middleName\",\n"
				+ "            \"lastName\": \"lastName\"\n"
				+ "        },\n"
				+ "        \"phoneNumber\": \"9876567283\",\n"
				+ "        \"dateOfBirth\": \"1998-02-23\",\n"
				+ "        \"gender\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"M\",\n"
				+ "            \"value\": \"Male\"\n"
				+ "        },\n"
				+ "        \"email\": [\n"
				+ "            {\n"
				+ "                \"emailKey\": 1,\n"
				+ "                \"emailTypeCd\": \"Personal\",\n"
				+ "                \"email\": \"email@gmail.com\"\n"
				+ "            }\n"
				+ "        ],\n"
				+ "        \"maritalStatus\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"M\",\n"
				+ "            \"value\": \"Married\"\n"
				+ "        },\n"
				+ "        \"personalPanNumber\": \"AJMIOT8767C\",\n"
				+ "        \"nameAsPerPan\": \"nameAsPerPan\"\n"
				+ "    },\n"
				+ "    \"addressInfo\": [\n"
				+ "        {\n"
				+ "            \"addressKey\": 1,\n"
				+ "            \"addressType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"CURRENT\",\n"
				+ "                \"value\": \"Current\"\n"
				+ "            },\n"
				+ "            \"addressLine1\": \"addressLine1\",\n"
				+ "            \"addressLine2\": \"addressLine2\",\n"
				+ "            \"landmark\": \"landmark\",\n"
				+ "            \"pincode\": \"110001\",\n"
				+ "            \"city\": null,\n"
				+ "            \"state\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"Pune\",\n"
				+ "                \"value\": \"value\"\n"
				+ "            },\n"
				+ "            \"country\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"IND\",\n"
				+ "                \"value\": \"India\"\n"
				+ "            },\n"
				+ "            \"addressSource\": \"JOURNEY\",\n"
				+ "            \"residenceType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"OWN\",\n"
				+ "                \"value\": \"Own\"\n"
				+ "            },\n"
				+ "            \"yearsAtAdd\": \"10\",\n"
				+ "            \"monthsAtAdd\": \"2\"\n"
				+ "        }\n"
				+ "    ],\n"
				+ "    \"productInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wwe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"businessInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqeq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productSubTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"branchInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"loanInformation\": {\n"
				+ "        \"requestedLoanAmount\": \"2000000.0\"\n"
				+ "    }\n"
				+ "}";
		ApplicationInformationBean applicationInformationBean = gson.fromJson(request, ApplicationInformationBean.class);
		String response = "{\n"
				+ "    \"RECEIVE\": {\n"
				+ "        \"STATUS\": \"S\",\n"
				+ "        \"MESSAGE\": \"SUCCESS\",\n"
				+ "        \"PROSPECTID\": \"1000000178\",\n"
				+ "        \"PROSPECTCODE\": \"VHF100000000177\",\n"
				+ "        \"APPLICANTID\": \"1000000205\",\n"
				+ "        \"APPLICANTCODE\": \"23456475673\",\n"
				+ "        \"RESIADDRESS_ID\": \"1000000495\",\n"
				+ "        \"PERMAADDRESS_ID\": \"null\",\n"
				+ "        \"OFFADDRESS_ID\": \"null\",\n"
				+ "        \"EMPLOYMENTDETAILS_ID\": \"null\"\n"
				+ "    }\n"
				+ "}";
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123L);
		disbursement.setProspectcode("null");
		List<DisbursementStage> disbursementStageList = new ArrayList<>();
		DisbursementStage disbursementStage = new DisbursementStage();
		disbursementStage.setDisbursementkey(123L);
		disbursementStageList.add(disbursementStage);
		when(disbursementRespository.save(Mockito.any())).thenReturn(null);
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt())).thenReturn(disbursement);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(Mockito.anyLong(), Mockito.anyString(), Mockito.anyInt())).thenReturn(disbursementStageList);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.saveNewLoanDetails(applicationInformationBean, headers);
		});
	}
	
	@Test
	public void saveNewLoanDetailsTest_StateNull() {
		Gson gson = new Gson();
		String request = "{\n"
				+ "    \"applicationId\": \"3\",\n"
				+ "    \"stage\":\"\",\n"
				+ "    \"locationInfo\": {\n"
				+ "        \"ipAddress\": \"10.1.6.219\",\n"
				+ "        \"latitude\": \"28.6127356\",\n"
				+ "        \"longitude\": \"77.3877269\"\n"
				+ "    },\n"
				+ "    \"demographicInformation\": {\n"
				+ "        \"name\": {\n"
				+ "            \"firstName\": \"firstname\",\n"
				+ "            \"middleName\": \"middleName\",\n"
				+ "            \"lastName\": \"lastName\"\n"
				+ "        },\n"
				+ "        \"phoneNumber\": \"9876567283\",\n"
				+ "        \"dateOfBirth\": \"1998-02-23\",\n"
				+ "        \"gender\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"M\",\n"
				+ "            \"value\": \"Male\"\n"
				+ "        },\n"
				+ "        \"email\": [\n"
				+ "            {\n"
				+ "                \"emailKey\": 1,\n"
				+ "                \"emailTypeCd\": \"Personal\",\n"
				+ "                \"email\": \"email@gmail.com\"\n"
				+ "            }\n"
				+ "        ],\n"
				+ "        \"maritalStatus\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"M\",\n"
				+ "            \"value\": \"Married\"\n"
				+ "        },\n"
				+ "        \"personalPanNumber\": \"AJMIOT8767C\",\n"
				+ "        \"nameAsPerPan\": \"nameAsPerPan\"\n"
				+ "    },\n"
				+ "    \"addressInfo\": [\n"
				+ "        {\n"
				+ "            \"addressKey\": 1,\n"
				+ "            \"addressType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"CURRENT\",\n"
				+ "                \"value\": \"Current\"\n"
				+ "            },\n"
				+ "            \"addressLine1\": \"addressLine1\",\n"
				+ "            \"addressLine2\": \"addressLine2\",\n"
				+ "            \"landmark\": \"landmark\",\n"
				+ "            \"pincode\": \"110001\",\n"
				+ "            \"city\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"MH\",\n"
				+ "                \"value\": \"Maharashtra\"\n"
				+ "            },\n"
				+ "            \"state\": null,\n"
				+ "            \"country\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"IND\",\n"
				+ "                \"value\": \"India\"\n"
				+ "            },\n"
				+ "            \"addressSource\": \"JOURNEY\",\n"
				+ "            \"residenceType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"OWN\",\n"
				+ "                \"value\": \"Own\"\n"
				+ "            },\n"
				+ "            \"yearsAtAdd\": \"10\",\n"
				+ "            \"monthsAtAdd\": \"2\"\n"
				+ "        }\n"
				+ "    ],\n"
				+ "    \"productInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wwe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"businessInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqeq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productSubTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"branchInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"loanInformation\": {\n"
				+ "        \"requestedLoanAmount\": \"2000000.0\"\n"
				+ "    }\n"
				+ "}";
		ApplicationInformationBean applicationInformationBean = gson.fromJson(request, ApplicationInformationBean.class);
		String response = "{\n"
				+ "    \"RECEIVE\": {\n"
				+ "        \"STATUS\": \"S\",\n"
				+ "        \"MESSAGE\": \"SUCCESS\",\n"
				+ "        \"PROSPECTID\": \"1000000178\",\n"
				+ "        \"PROSPECTCODE\": \"VHF100000000177\",\n"
				+ "        \"APPLICANTID\": \"1000000205\",\n"
				+ "        \"APPLICANTCODE\": \"23456475673\",\n"
				+ "        \"RESIADDRESS_ID\": \"1000000495\",\n"
				+ "        \"PERMAADDRESS_ID\": \"null\",\n"
				+ "        \"OFFADDRESS_ID\": \"null\",\n"
				+ "        \"EMPLOYMENTDETAILS_ID\": \"null\"\n"
				+ "    }\n"
				+ "}";
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123L);
		disbursement.setProspectcode("null");
		List<DisbursementStage> disbursementStageList = new ArrayList<>();
		DisbursementStage disbursementStage = new DisbursementStage();
		disbursementStage.setDisbursementkey(123L);
		disbursementStageList.add(disbursementStage);
		when(disbursementRespository.save(Mockito.any())).thenReturn(null);
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt())).thenReturn(disbursement);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(Mockito.anyLong(), Mockito.anyString(), Mockito.anyInt())).thenReturn(disbursementStageList);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.saveNewLoanDetails(applicationInformationBean, headers);
		});
	}
	
	@Test
	public void saveNewLoanDetailsTest_ResidenceTypeNull() {
		Gson gson = new Gson();
		String request = "{\n"
				+ "    \"applicationId\": \"3\",\n"
				+ "    \"stage\":\"\",\n"
				+ "    \"locationInfo\": {\n"
				+ "        \"ipAddress\": \"10.1.6.219\",\n"
				+ "        \"latitude\": \"28.6127356\",\n"
				+ "        \"longitude\": \"77.3877269\"\n"
				+ "    },\n"
				+ "    \"demographicInformation\": {\n"
				+ "        \"name\": {\n"
				+ "            \"firstName\": \"firstname\",\n"
				+ "            \"middleName\": \"middleName\",\n"
				+ "            \"lastName\": \"lastName\"\n"
				+ "        },\n"
				+ "        \"phoneNumber\": \"9876567283\",\n"
				+ "        \"dateOfBirth\": \"1998-02-23\",\n"
				+ "        \"gender\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"M\",\n"
				+ "            \"value\": \"Male\"\n"
				+ "        },\n"
				+ "        \"email\": [\n"
				+ "            {\n"
				+ "                \"emailKey\": 1,\n"
				+ "                \"emailTypeCd\": \"Personal\",\n"
				+ "                \"email\": \"email@gmail.com\"\n"
				+ "            }\n"
				+ "        ],\n"
				+ "        \"maritalStatus\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"M\",\n"
				+ "            \"value\": \"Married\"\n"
				+ "        },\n"
				+ "        \"personalPanNumber\": \"AJMIOT8767C\",\n"
				+ "        \"nameAsPerPan\": \"nameAsPerPan\"\n"
				+ "    },\n"
				+ "    \"addressInfo\": [\n"
				+ "        {\n"
				+ "            \"addressKey\": 1,\n"
				+ "            \"addressType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"CURRENT\",\n"
				+ "                \"value\": \"Current\"\n"
				+ "            },\n"
				+ "            \"addressLine1\": \"addressLine1\",\n"
				+ "            \"addressLine2\": \"addressLine2\",\n"
				+ "            \"landmark\": \"landmark\",\n"
				+ "            \"pincode\": \"110001\",\n"
				+ "            \"city\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"MH\",\n"
				+ "                \"value\": \"Maharashtra\"\n"
				+ "            },\n"
				+ "            \"state\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"Pune\",\n"
				+ "                \"value\": \"value\"\n"
				+ "            },\n"
				+ "            \"country\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"IND\",\n"
				+ "                \"value\": \"India\"\n"
				+ "            },\n"
				+ "            \"addressSource\": \"JOURNEY\",\n"
				+ "            \"residenceType\": null,\n"
				+ "            \"yearsAtAdd\": \"10\",\n"
				+ "            \"monthsAtAdd\": \"2\"\n"
				+ "        }\n"
				+ "    ],\n"
				+ "    \"productInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wwe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"businessInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqeq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productSubTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"branchInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"loanInformation\": {\n"
				+ "        \"requestedLoanAmount\": \"2000000.0\"\n"
				+ "    }\n"
				+ "}";
		ApplicationInformationBean applicationInformationBean = gson.fromJson(request, ApplicationInformationBean.class);
		String response = "{\n"
				+ "    \"RECEIVE\": {\n"
				+ "        \"STATUS\": \"S\",\n"
				+ "        \"MESSAGE\": \"SUCCESS\",\n"
				+ "        \"PROSPECTID\": \"1000000178\",\n"
				+ "        \"PROSPECTCODE\": \"VHF100000000177\",\n"
				+ "        \"APPLICANTID\": \"1000000205\",\n"
				+ "        \"APPLICANTCODE\": \"23456475673\",\n"
				+ "        \"RESIADDRESS_ID\": \"1000000495\",\n"
				+ "        \"PERMAADDRESS_ID\": \"null\",\n"
				+ "        \"OFFADDRESS_ID\": \"null\",\n"
				+ "        \"EMPLOYMENTDETAILS_ID\": \"null\"\n"
				+ "    }\n"
				+ "}";
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123L);
		disbursement.setProspectcode("null");
		List<DisbursementStage> disbursementStageList = new ArrayList<>();
		DisbursementStage disbursementStage = new DisbursementStage();
		disbursementStage.setDisbursementkey(123L);
		disbursementStageList.add(disbursementStage);
		when(disbursementRespository.save(Mockito.any())).thenReturn(null);
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt())).thenReturn(disbursement);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(Mockito.anyLong(), Mockito.anyString(), Mockito.anyInt())).thenReturn(disbursementStageList);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.saveNewLoanDetails(applicationInformationBean, headers);
		});
	}
	
	@Test
	public void saveNewLoanDetailsTest_NameNull() {
		Gson gson = new Gson();
		String request = "{\n"
				+ "    \"applicationId\": \"3\",\n"
				+ "    \"stage\":\"\",\n"
				+ "    \"locationInfo\": {\n"
				+ "        \"ipAddress\": \"10.1.6.219\",\n"
				+ "        \"latitude\": \"28.6127356\",\n"
				+ "        \"longitude\": \"77.3877269\"\n"
				+ "    },\n"
				+ "    \"demographicInformation\": {\n"
				+ "        \"name\": null,\n"
				+ "        \"phoneNumber\": \"9876567283\",\n"
				+ "        \"dateOfBirth\": \"1998-02-23\",\n"
				+ "        \"gender\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"M\",\n"
				+ "            \"value\": \"Male\"\n"
				+ "        },\n"
				+ "        \"email\": [\n"
				+ "            {\n"
				+ "                \"emailKey\": 1,\n"
				+ "                \"emailTypeCd\": \"Personal\",\n"
				+ "                \"email\": \"email@gmail.com\"\n"
				+ "            }\n"
				+ "        ],\n"
				+ "        \"maritalStatus\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"M\",\n"
				+ "            \"value\": \"Married\"\n"
				+ "        },\n"
				+ "        \"personalPanNumber\": \"AJMIOT8767C\",\n"
				+ "        \"nameAsPerPan\": \"nameAsPerPan\"\n"
				+ "    },\n"
				+ "    \"addressInfo\": [\n"
				+ "        {\n"
				+ "            \"addressKey\": 1,\n"
				+ "            \"addressType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"CURRENT\",\n"
				+ "                \"value\": \"Current\"\n"
				+ "            },\n"
				+ "            \"addressLine1\": \"addressLine1\",\n"
				+ "            \"addressLine2\": \"addressLine2\",\n"
				+ "            \"landmark\": \"landmark\",\n"
				+ "            \"pincode\": \"110001\",\n"
				+ "            \"city\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"MH\",\n"
				+ "                \"value\": \"Maharashtra\"\n"
				+ "            },\n"
				+ "            \"state\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"Pune\",\n"
				+ "                \"value\": \"value\"\n"
				+ "            },\n"
				+ "            \"country\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"IND\",\n"
				+ "                \"value\": \"India\"\n"
				+ "            },\n"
				+ "            \"addressSource\": \"JOURNEY\",\n"
				+ "            \"residenceType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"OWN\",\n"
				+ "                \"value\": \"Own\"\n"
				+ "            },\n"
				+ "            \"yearsAtAdd\": \"10\",\n"
				+ "            \"monthsAtAdd\": \"2\"\n"
				+ "        }\n"
				+ "    ],\n"
				+ "    \"productInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wwe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"businessInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqeq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productSubTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"branchInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"loanInformation\": {\n"
				+ "        \"requestedLoanAmount\": \"2000000.0\"\n"
				+ "    }\n"
				+ "}";
		ApplicationInformationBean applicationInformationBean = gson.fromJson(request, ApplicationInformationBean.class);
		String response = "{\n"
				+ "    \"RECEIVE\": {\n"
				+ "        \"STATUS\": \"S\",\n"
				+ "        \"MESSAGE\": \"SUCCESS\",\n"
				+ "        \"PROSPECTID\": \"1000000178\",\n"
				+ "        \"PROSPECTCODE\": \"VHF100000000177\",\n"
				+ "        \"APPLICANTID\": \"1000000205\",\n"
				+ "        \"APPLICANTCODE\": \"23456475673\",\n"
				+ "        \"RESIADDRESS_ID\": \"1000000495\",\n"
				+ "        \"PERMAADDRESS_ID\": \"null\",\n"
				+ "        \"OFFADDRESS_ID\": \"null\",\n"
				+ "        \"EMPLOYMENTDETAILS_ID\": \"null\"\n"
				+ "    }\n"
				+ "}";
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123L);
		disbursement.setProspectcode("null");
		List<DisbursementStage> disbursementStageList = new ArrayList<>();
		DisbursementStage disbursementStage = new DisbursementStage();
		disbursementStage.setDisbursementkey(123L);
		disbursementStageList.add(disbursementStage);
		when(disbursementRespository.save(Mockito.any())).thenReturn(null);
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt())).thenReturn(disbursement);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(Mockito.anyLong(), Mockito.anyString(), Mockito.anyInt())).thenReturn(disbursementStageList);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.saveNewLoanDetails(applicationInformationBean, headers);
		});
	}
	
	@Test
	public void saveNewLoanDetailsTest_FirstNameNull() {
		Gson gson = new Gson();
		String request = "{\n"
				+ "    \"applicationId\": \"3\",\n"
				+ "    \"stage\":\"\",\n"
				+ "    \"locationInfo\": {\n"
				+ "        \"ipAddress\": \"10.1.6.219\",\n"
				+ "        \"latitude\": \"28.6127356\",\n"
				+ "        \"longitude\": \"77.3877269\"\n"
				+ "    },\n"
				+ "    \"demographicInformation\": {\n"
				+ "        \"name\": {\n"
				+ "            \"firstName\": null,\n"
				+ "            \"middleName\": \"middleName\",\n"
				+ "            \"lastName\": \"lastName\"\n"
				+ "        },\n"
				+ "        \"phoneNumber\": \"9876567283\",\n"
				+ "        \"dateOfBirth\": \"1998-02-23\",\n"
				+ "        \"gender\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"M\",\n"
				+ "            \"value\": \"Male\"\n"
				+ "        },\n"
				+ "        \"email\": [\n"
				+ "            {\n"
				+ "                \"emailKey\": 1,\n"
				+ "                \"emailTypeCd\": \"Personal\",\n"
				+ "                \"email\": \"email@gmail.com\"\n"
				+ "            }\n"
				+ "        ],\n"
				+ "        \"maritalStatus\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"M\",\n"
				+ "            \"value\": \"Married\"\n"
				+ "        },\n"
				+ "        \"personalPanNumber\": \"AJMIOT8767C\",\n"
				+ "        \"nameAsPerPan\": \"nameAsPerPan\"\n"
				+ "    },\n"
				+ "    \"addressInfo\": [\n"
				+ "        {\n"
				+ "            \"addressKey\": 1,\n"
				+ "            \"addressType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"CURRENT\",\n"
				+ "                \"value\": \"Current\"\n"
				+ "            },\n"
				+ "            \"addressLine1\": \"addressLine1\",\n"
				+ "            \"addressLine2\": \"addressLine2\",\n"
				+ "            \"landmark\": \"landmark\",\n"
				+ "            \"pincode\": \"110001\",\n"
				+ "            \"city\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"MH\",\n"
				+ "                \"value\": \"Maharashtra\"\n"
				+ "            },\n"
				+ "            \"state\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"Pune\",\n"
				+ "                \"value\": \"value\"\n"
				+ "            },\n"
				+ "            \"country\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"IND\",\n"
				+ "                \"value\": \"India\"\n"
				+ "            },\n"
				+ "            \"addressSource\": \"JOURNEY\",\n"
				+ "            \"residenceType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"OWN\",\n"
				+ "                \"value\": \"Own\"\n"
				+ "            },\n"
				+ "            \"yearsAtAdd\": \"10\",\n"
				+ "            \"monthsAtAdd\": \"2\"\n"
				+ "        }\n"
				+ "    ],\n"
				+ "    \"productInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wwe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"businessInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqeq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productSubTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"branchInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"loanInformation\": {\n"
				+ "        \"requestedLoanAmount\": \"2000000.0\"\n"
				+ "    }\n"
				+ "}";
		ApplicationInformationBean applicationInformationBean = gson.fromJson(request, ApplicationInformationBean.class);
		String response = "{\n"
				+ "    \"RECEIVE\": {\n"
				+ "        \"STATUS\": \"S\",\n"
				+ "        \"MESSAGE\": \"SUCCESS\",\n"
				+ "        \"PROSPECTID\": \"1000000178\",\n"
				+ "        \"PROSPECTCODE\": \"VHF100000000177\",\n"
				+ "        \"APPLICANTID\": \"1000000205\",\n"
				+ "        \"APPLICANTCODE\": \"23456475673\",\n"
				+ "        \"RESIADDRESS_ID\": \"1000000495\",\n"
				+ "        \"PERMAADDRESS_ID\": \"null\",\n"
				+ "        \"OFFADDRESS_ID\": \"null\",\n"
				+ "        \"EMPLOYMENTDETAILS_ID\": \"null\"\n"
				+ "    }\n"
				+ "}";
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123L);
		disbursement.setProspectcode("null");
		List<DisbursementStage> disbursementStageList = new ArrayList<>();
		DisbursementStage disbursementStage = new DisbursementStage();
		disbursementStage.setDisbursementkey(123L);
		disbursementStageList.add(disbursementStage);
		when(disbursementRespository.save(Mockito.any())).thenReturn(null);
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt())).thenReturn(disbursement);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(Mockito.anyLong(), Mockito.anyString(), Mockito.anyInt())).thenReturn(disbursementStageList);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.saveNewLoanDetails(applicationInformationBean, headers);
		});
	}
	
	@Test
	public void saveNewLoanDetailsTest_genderNull() {
		Gson gson = new Gson();
		String request = "{\n"
				+ "    \"applicationId\": \"3\",\n"
				+ "    \"stage\":\"\",\n"
				+ "    \"locationInfo\": {\n"
				+ "        \"ipAddress\": \"10.1.6.219\",\n"
				+ "        \"latitude\": \"28.6127356\",\n"
				+ "        \"longitude\": \"77.3877269\"\n"
				+ "    },\n"
				+ "    \"demographicInformation\": {\n"
				+ "        \"name\": {\n"
				+ "            \"firstName\": \"firstname\",\n"
				+ "            \"middleName\": \"middleName\",\n"
				+ "            \"lastName\": \"lastName\"\n"
				+ "        },\n"
				+ "        \"phoneNumber\": \"9876567283\",\n"
				+ "        \"dateOfBirth\": \"1998-02-23\",\n"
				+ "        \"gender\": null,\n"
				+ "        \"email\": [\n"
				+ "            {\n"
				+ "                \"emailKey\": 1,\n"
				+ "                \"emailTypeCd\": \"Personal\",\n"
				+ "                \"email\": \"email@gmail.com\"\n"
				+ "            }\n"
				+ "        ],\n"
				+ "        \"maritalStatus\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"M\",\n"
				+ "            \"value\": \"Married\"\n"
				+ "        },\n"
				+ "        \"personalPanNumber\": \"AJMIOT8767C\",\n"
				+ "        \"nameAsPerPan\": \"nameAsPerPan\"\n"
				+ "    },\n"
				+ "    \"addressInfo\": [\n"
				+ "        {\n"
				+ "            \"addressKey\": 1,\n"
				+ "            \"addressType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"CURRENT\",\n"
				+ "                \"value\": \"Current\"\n"
				+ "            },\n"
				+ "            \"addressLine1\": \"addressLine1\",\n"
				+ "            \"addressLine2\": \"addressLine2\",\n"
				+ "            \"landmark\": \"landmark\",\n"
				+ "            \"pincode\": \"110001\",\n"
				+ "            \"city\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"MH\",\n"
				+ "                \"value\": \"Maharashtra\"\n"
				+ "            },\n"
				+ "            \"state\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"Pune\",\n"
				+ "                \"value\": \"value\"\n"
				+ "            },\n"
				+ "            \"country\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"IND\",\n"
				+ "                \"value\": \"India\"\n"
				+ "            },\n"
				+ "            \"addressSource\": \"JOURNEY\",\n"
				+ "            \"residenceType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"OWN\",\n"
				+ "                \"value\": \"Own\"\n"
				+ "            },\n"
				+ "            \"yearsAtAdd\": \"10\",\n"
				+ "            \"monthsAtAdd\": \"2\"\n"
				+ "        }\n"
				+ "    ],\n"
				+ "    \"productInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wwe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"businessInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqeq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productSubTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"branchInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"loanInformation\": {\n"
				+ "        \"requestedLoanAmount\": \"2000000.0\"\n"
				+ "    }\n"
				+ "}";
		ApplicationInformationBean applicationInformationBean = gson.fromJson(request, ApplicationInformationBean.class);
		String response = "{\n"
				+ "    \"RECEIVE\": {\n"
				+ "        \"STATUS\": \"S\",\n"
				+ "        \"MESSAGE\": \"SUCCESS\",\n"
				+ "        \"PROSPECTID\": \"1000000178\",\n"
				+ "        \"PROSPECTCODE\": \"VHF100000000177\",\n"
				+ "        \"APPLICANTID\": \"1000000205\",\n"
				+ "        \"APPLICANTCODE\": \"23456475673\",\n"
				+ "        \"RESIADDRESS_ID\": \"1000000495\",\n"
				+ "        \"PERMAADDRESS_ID\": \"null\",\n"
				+ "        \"OFFADDRESS_ID\": \"null\",\n"
				+ "        \"EMPLOYMENTDETAILS_ID\": \"null\"\n"
				+ "    }\n"
				+ "}";
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123L);
		disbursement.setProspectcode("null");
		List<DisbursementStage> disbursementStageList = new ArrayList<>();
		DisbursementStage disbursementStage = new DisbursementStage();
		disbursementStage.setDisbursementkey(123L);
		disbursementStageList.add(disbursementStage);
		when(disbursementRespository.save(Mockito.any())).thenReturn(null);
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt())).thenReturn(disbursement);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(Mockito.anyLong(), Mockito.anyString(), Mockito.anyInt())).thenReturn(disbursementStageList);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.saveNewLoanDetails(applicationInformationBean, headers);
		});
	}
	
	@Test
	public void saveNewLoanDetailsTest_MaritalNull() {
		Gson gson = new Gson();
		String request = "{\n"
				+ "    \"applicationId\": \"3\",\n"
				+ "    \"stage\":\"\",\n"
				+ "    \"locationInfo\": {\n"
				+ "        \"ipAddress\": \"10.1.6.219\",\n"
				+ "        \"latitude\": \"28.6127356\",\n"
				+ "        \"longitude\": \"77.3877269\"\n"
				+ "    },\n"
				+ "    \"demographicInformation\": {\n"
				+ "        \"name\": {\n"
				+ "            \"firstName\": \"firstname\",\n"
				+ "            \"middleName\": \"middleName\",\n"
				+ "            \"lastName\": \"lastName\"\n"
				+ "        },\n"
				+ "        \"phoneNumber\": \"9876567283\",\n"
				+ "        \"dateOfBirth\": \"1998-02-23\",\n"
				+ "        \"gender\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"M\",\n"
				+ "            \"value\": \"Male\"\n"
				+ "        },\n"
				+ "        \"email\": [\n"
				+ "            {\n"
				+ "                \"emailKey\": 1,\n"
				+ "                \"emailTypeCd\": \"Personal\",\n"
				+ "                \"email\": \"email@gmail.com\"\n"
				+ "            }\n"
				+ "        ],\n"
				+ "        \"maritalStatus\": null,\n"
				+ "        \"personalPanNumber\": \"AJMIOT8767C\",\n"
				+ "        \"nameAsPerPan\": \"nameAsPerPan\"\n"
				+ "    },\n"
				+ "    \"addressInfo\": [\n"
				+ "        {\n"
				+ "            \"addressKey\": 1,\n"
				+ "            \"addressType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"CURRENT\",\n"
				+ "                \"value\": \"Current\"\n"
				+ "            },\n"
				+ "            \"addressLine1\": \"addressLine1\",\n"
				+ "            \"addressLine2\": \"addressLine2\",\n"
				+ "            \"landmark\": \"landmark\",\n"
				+ "            \"pincode\": \"110001\",\n"
				+ "            \"city\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"MH\",\n"
				+ "                \"value\": \"Maharashtra\"\n"
				+ "            },\n"
				+ "            \"state\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"Pune\",\n"
				+ "                \"value\": \"value\"\n"
				+ "            },\n"
				+ "            \"country\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"IND\",\n"
				+ "                \"value\": \"India\"\n"
				+ "            },\n"
				+ "            \"addressSource\": \"JOURNEY\",\n"
				+ "            \"residenceType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"OWN\",\n"
				+ "                \"value\": \"Own\"\n"
				+ "            },\n"
				+ "            \"yearsAtAdd\": \"10\",\n"
				+ "            \"monthsAtAdd\": \"2\"\n"
				+ "        }\n"
				+ "    ],\n"
				+ "    \"productInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wwe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"businessInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqeq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productSubTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"branchInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"loanInformation\": {\n"
				+ "        \"requestedLoanAmount\": \"2000000.0\"\n"
				+ "    }\n"
				+ "}";
		ApplicationInformationBean applicationInformationBean = gson.fromJson(request, ApplicationInformationBean.class);
		String response = "{\n"
				+ "    \"RECEIVE\": {\n"
				+ "        \"STATUS\": \"S\",\n"
				+ "        \"MESSAGE\": \"SUCCESS\",\n"
				+ "        \"PROSPECTID\": \"1000000178\",\n"
				+ "        \"PROSPECTCODE\": \"VHF100000000177\",\n"
				+ "        \"APPLICANTID\": \"1000000205\",\n"
				+ "        \"APPLICANTCODE\": \"23456475673\",\n"
				+ "        \"RESIADDRESS_ID\": \"1000000495\",\n"
				+ "        \"PERMAADDRESS_ID\": \"null\",\n"
				+ "        \"OFFADDRESS_ID\": \"null\",\n"
				+ "        \"EMPLOYMENTDETAILS_ID\": \"null\"\n"
				+ "    }\n"
				+ "}";
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123L);
		disbursement.setProspectcode("null");
		List<DisbursementStage> disbursementStageList = new ArrayList<>();
		DisbursementStage disbursementStage = new DisbursementStage();
		disbursementStage.setDisbursementkey(123L);
		disbursementStageList.add(disbursementStage);
		when(disbursementRespository.save(Mockito.any())).thenReturn(null);
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt())).thenReturn(disbursement);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(Mockito.anyLong(), Mockito.anyString(), Mockito.anyInt())).thenReturn(disbursementStageList);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.saveNewLoanDetails(applicationInformationBean, headers);
		});
	}
	
	@Test
	public void saveNewLoanDetailsTest_FemaleMaritalNull() {
		Gson gson = new Gson();
		String request = "{\n"
				+ "    \"applicationId\": \"3\",\n"
				+ "    \"stage\":\"\",\n"
				+ "    \"locationInfo\": {\n"
				+ "        \"ipAddress\": \"10.1.6.219\",\n"
				+ "        \"latitude\": \"28.6127356\",\n"
				+ "        \"longitude\": \"77.3877269\"\n"
				+ "    },\n"
				+ "    \"demographicInformation\": {\n"
				+ "        \"name\": {\n"
				+ "            \"firstName\": \"firstname\",\n"
				+ "            \"middleName\": \"middleName\",\n"
				+ "            \"lastName\": \"lastName\"\n"
				+ "        },\n"
				+ "        \"phoneNumber\": \"9876567283\",\n"
				+ "        \"dateOfBirth\": \"1998-02-23\",\n"
				+ "        \"gender\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"F\",\n"
				+ "            \"value\": \"Male\"\n"
				+ "        },\n"
				+ "        \"email\": [\n"
				+ "            {\n"
				+ "                \"emailKey\": 1,\n"
				+ "                \"emailTypeCd\": \"Personal\",\n"
				+ "                \"email\": \"email@gmail.com\"\n"
				+ "            }\n"
				+ "        ],\n"
				+ "        \"maritalStatus\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"M\",\n"
				+ "            \"value\": \"Married\"\n"
				+ "        },\n"
				+ "        \"personalPanNumber\": \"AJMIOT8767C\",\n"
				+ "        \"nameAsPerPan\": \"nameAsPerPan\"\n"
				+ "    },\n"
				+ "    \"addressInfo\": [\n"
				+ "        {\n"
				+ "            \"addressKey\": 1,\n"
				+ "            \"addressType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"CURRENT\",\n"
				+ "                \"value\": \"Current\"\n"
				+ "            },\n"
				+ "            \"addressLine1\": \"addressLine1\",\n"
				+ "            \"addressLine2\": \"addressLine2\",\n"
				+ "            \"landmark\": \"landmark\",\n"
				+ "            \"pincode\": \"110001\",\n"
				+ "            \"city\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"MH\",\n"
				+ "                \"value\": \"Maharashtra\"\n"
				+ "            },\n"
				+ "            \"state\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"Pune\",\n"
				+ "                \"value\": \"value\"\n"
				+ "            },\n"
				+ "            \"country\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"IND\",\n"
				+ "                \"value\": \"India\"\n"
				+ "            },\n"
				+ "            \"addressSource\": \"JOURNEY\",\n"
				+ "            \"residenceType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"OWN\",\n"
				+ "                \"value\": \"Own\"\n"
				+ "            },\n"
				+ "            \"yearsAtAdd\": \"10\",\n"
				+ "            \"monthsAtAdd\": \"2\"\n"
				+ "        }\n"
				+ "    ],\n"
				+ "    \"productInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wwe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"businessInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqeq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productSubTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"branchInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"loanInformation\": {\n"
				+ "        \"requestedLoanAmount\": \"2000000.0\"\n"
				+ "    }\n"
				+ "}";
		ApplicationInformationBean applicationInformationBean = gson.fromJson(request, ApplicationInformationBean.class);
		String response = "{\n"
				+ "    \"RECEIVE\": {\n"
				+ "        \"STATUS\": \"S\",\n"
				+ "        \"MESSAGE\": \"SUCCESS\",\n"
				+ "        \"PROSPECTID\": \"1000000178\",\n"
				+ "        \"PROSPECTCODE\": \"VHF100000000177\",\n"
				+ "        \"APPLICANTID\": \"1000000205\",\n"
				+ "        \"APPLICANTCODE\": \"23456475673\",\n"
				+ "        \"RESIADDRESS_ID\": \"1000000495\",\n"
				+ "        \"PERMAADDRESS_ID\": \"null\",\n"
				+ "        \"OFFADDRESS_ID\": \"null\",\n"
				+ "        \"EMPLOYMENTDETAILS_ID\": \"null\"\n"
				+ "    }\n"
				+ "}";
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123L);
		disbursement.setProspectcode("null");
		List<DisbursementStage> disbursementStageList = new ArrayList<>();
		DisbursementStage disbursementStage = new DisbursementStage();
		disbursementStage.setDisbursementkey(123L);
		disbursementStageList.add(disbursementStage);
		when(disbursementRespository.save(Mockito.any())).thenReturn(null);
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt())).thenReturn(disbursement);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(Mockito.anyLong(), Mockito.anyString(), Mockito.anyInt())).thenReturn(disbursementStageList);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.saveNewLoanDetails(applicationInformationBean, headers);
		});
	}
	
	@Test
	public void saveNewLoanDetailsTest_FemaleSingleNull() {
		Gson gson = new Gson();
		String request = "{\n"
				+ "    \"applicationId\": \"3\",\n"
				+ "    \"stage\":\"\",\n"
				+ "    \"locationInfo\": {\n"
				+ "        \"ipAddress\": \"10.1.6.219\",\n"
				+ "        \"latitude\": \"28.6127356\",\n"
				+ "        \"longitude\": \"77.3877269\"\n"
				+ "    },\n"
				+ "    \"demographicInformation\": {\n"
				+ "        \"name\": {\n"
				+ "            \"firstName\": \"firstname\",\n"
				+ "            \"middleName\": \"middleName\",\n"
				+ "            \"lastName\": \"lastName\"\n"
				+ "        },\n"
				+ "        \"phoneNumber\": \"9876567283\",\n"
				+ "        \"dateOfBirth\": \"1998-02-23\",\n"
				+ "        \"gender\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"F\",\n"
				+ "            \"value\": \"Male\"\n"
				+ "        },\n"
				+ "        \"email\": [\n"
				+ "            {\n"
				+ "                \"emailKey\": 1,\n"
				+ "                \"emailTypeCd\": \"Personal\",\n"
				+ "                \"email\": \"email@gmail.com\"\n"
				+ "            }\n"
				+ "        ],\n"
				+ "        \"maritalStatus\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"S\",\n"
				+ "            \"value\": \"Married\"\n"
				+ "        },\n"
				+ "        \"personalPanNumber\": \"AJMIOT8767C\",\n"
				+ "        \"nameAsPerPan\": \"nameAsPerPan\"\n"
				+ "    },\n"
				+ "    \"addressInfo\": [\n"
				+ "        {\n"
				+ "            \"addressKey\": 1,\n"
				+ "            \"addressType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"CURRENT\",\n"
				+ "                \"value\": \"Current\"\n"
				+ "            },\n"
				+ "            \"addressLine1\": \"addressLine1\",\n"
				+ "            \"addressLine2\": \"addressLine2\",\n"
				+ "            \"landmark\": \"landmark\",\n"
				+ "            \"pincode\": \"110001\",\n"
				+ "            \"city\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"MH\",\n"
				+ "                \"value\": \"Maharashtra\"\n"
				+ "            },\n"
				+ "            \"state\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"Pune\",\n"
				+ "                \"value\": \"value\"\n"
				+ "            },\n"
				+ "            \"country\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"IND\",\n"
				+ "                \"value\": \"India\"\n"
				+ "            },\n"
				+ "            \"addressSource\": \"JOURNEY\",\n"
				+ "            \"residenceType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"OWN\",\n"
				+ "                \"value\": \"Own\"\n"
				+ "            },\n"
				+ "            \"yearsAtAdd\": \"10\",\n"
				+ "            \"monthsAtAdd\": \"2\"\n"
				+ "        }\n"
				+ "    ],\n"
				+ "    \"productInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wwe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"businessInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqeq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productSubTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"branchInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"loanInformation\": {\n"
				+ "        \"requestedLoanAmount\": \"2000000.0\"\n"
				+ "    }\n"
				+ "}";
		ApplicationInformationBean applicationInformationBean = gson.fromJson(request, ApplicationInformationBean.class);
		String response = "{\n"
				+ "    \"RECEIVE\": {\n"
				+ "        \"STATUS\": \"S\",\n"
				+ "        \"MESSAGE\": \"SUCCESS\",\n"
				+ "        \"PROSPECTID\": \"1000000178\",\n"
				+ "        \"PROSPECTCODE\": \"VHF100000000177\",\n"
				+ "        \"APPLICANTID\": \"1000000205\",\n"
				+ "        \"APPLICANTCODE\": \"23456475673\",\n"
				+ "        \"RESIADDRESS_ID\": \"1000000495\",\n"
				+ "        \"PERMAADDRESS_ID\": \"null\",\n"
				+ "        \"OFFADDRESS_ID\": \"null\",\n"
				+ "        \"EMPLOYMENTDETAILS_ID\": \"null\"\n"
				+ "    }\n"
				+ "}";
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123L);
		disbursement.setProspectcode("null");
		List<DisbursementStage> disbursementStageList = new ArrayList<>();
		DisbursementStage disbursementStage = new DisbursementStage();
		disbursementStage.setDisbursementkey(123L);
		disbursementStageList.add(disbursementStage);
		when(disbursementRespository.save(Mockito.any())).thenReturn(null);
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt())).thenReturn(disbursement);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(Mockito.anyLong(), Mockito.anyString(), Mockito.anyInt())).thenReturn(disbursementStageList);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.saveNewLoanDetails(applicationInformationBean, headers);
		});
	}
	
	@Test
	public void saveNewLoanDetailsTest_LocationNull() {
		Gson gson = new Gson();
		String request = "{\n"
				+ "    \"applicationId\": \"3\",\n"
				+ "    \"stage\":\"\",\n"
				+ "    \"locationInfo\": null,\n"
				+ "    \"demographicInformation\": {\n"
				+ "        \"name\": {\n"
				+ "            \"firstName\": \"firstname\",\n"
				+ "            \"middleName\": \"middleName\",\n"
				+ "            \"lastName\": \"lastName\"\n"
				+ "        },\n"
				+ "        \"phoneNumber\": \"9876567283\",\n"
				+ "        \"dateOfBirth\": \"1998-02-23\",\n"
				+ "        \"gender\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"F\",\n"
				+ "            \"value\": \"Male\"\n"
				+ "        },\n"
				+ "        \"email\": [\n"
				+ "            {\n"
				+ "                \"emailKey\": 1,\n"
				+ "                \"emailTypeCd\": \"Personal\",\n"
				+ "                \"email\": \"email@gmail.com\"\n"
				+ "            }\n"
				+ "        ],\n"
				+ "        \"maritalStatus\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"S\",\n"
				+ "            \"value\": \"Married\"\n"
				+ "        },\n"
				+ "        \"personalPanNumber\": \"AJMIOT8767C\",\n"
				+ "        \"nameAsPerPan\": \"nameAsPerPan\"\n"
				+ "    },\n"
				+ "    \"addressInfo\": [\n"
				+ "        {\n"
				+ "            \"addressKey\": 1,\n"
				+ "            \"addressType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"CURRENT\",\n"
				+ "                \"value\": \"Current\"\n"
				+ "            },\n"
				+ "            \"addressLine1\": \"addressLine1\",\n"
				+ "            \"addressLine2\": \"addressLine2\",\n"
				+ "            \"landmark\": \"landmark\",\n"
				+ "            \"pincode\": \"110001\",\n"
				+ "            \"city\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"MH\",\n"
				+ "                \"value\": \"Maharashtra\"\n"
				+ "            },\n"
				+ "            \"state\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"Pune\",\n"
				+ "                \"value\": \"value\"\n"
				+ "            },\n"
				+ "            \"country\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"IND\",\n"
				+ "                \"value\": \"India\"\n"
				+ "            },\n"
				+ "            \"addressSource\": \"JOURNEY\",\n"
				+ "            \"residenceType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"OWN\",\n"
				+ "                \"value\": \"Own\"\n"
				+ "            },\n"
				+ "            \"yearsAtAdd\": \"10\",\n"
				+ "            \"monthsAtAdd\": \"2\"\n"
				+ "        }\n"
				+ "    ],\n"
				+ "    \"productInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wwe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"businessInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqeq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productSubTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"branchInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"loanInformation\": {\n"
				+ "        \"requestedLoanAmount\": \"2000000.0\"\n"
				+ "    }\n"
				+ "}";
		ApplicationInformationBean applicationInformationBean = gson.fromJson(request, ApplicationInformationBean.class);
		String response = "{\n"
				+ "    \"RECEIVE\": {\n"
				+ "        \"STATUS\": \"S\",\n"
				+ "        \"MESSAGE\": \"SUCCESS\",\n"
				+ "        \"PROSPECTID\": \"1000000178\",\n"
				+ "        \"PROSPECTCODE\": \"VHF100000000177\",\n"
				+ "        \"APPLICANTID\": \"1000000205\",\n"
				+ "        \"APPLICANTCODE\": \"23456475673\",\n"
				+ "        \"RESIADDRESS_ID\": \"1000000495\",\n"
				+ "        \"PERMAADDRESS_ID\": \"null\",\n"
				+ "        \"OFFADDRESS_ID\": \"null\",\n"
				+ "        \"EMPLOYMENTDETAILS_ID\": \"null\"\n"
				+ "    }\n"
				+ "}";
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123L);
		disbursement.setProspectcode("null");
		List<DisbursementStage> disbursementStageList = new ArrayList<>();
		DisbursementStage disbursementStage = new DisbursementStage();
		disbursementStage.setDisbursementkey(123L);
		disbursementStageList.add(disbursementStage);
		when(disbursementRespository.save(Mockito.any())).thenReturn(null);
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt())).thenReturn(disbursement);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(Mockito.anyLong(), Mockito.anyString(), Mockito.anyInt())).thenReturn(disbursementStageList);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.saveNewLoanDetails(applicationInformationBean, headers);
		});
	}
	
	@Test
	public void saveNewLoanDetailsTest_DateFormat() {
		Gson gson = new Gson();
		String request = "{\n"
				+ "    \"applicationId\": \"3\",\n"
				+ "    \"stage\":\"\",\n"
				+ "    \"locationInfo\": {\n"
				+ "        \"ipAddress\": \"10.1.6.219\",\n"
				+ "        \"latitude\": \"28.6127356\",\n"
				+ "        \"longitude\": \"77.3877269\"\n"
				+ "    },\n"
				+ "    \"demographicInformation\": {\n"
				+ "        \"name\": {\n"
				+ "            \"firstName\": \"firstname\",\n"
				+ "            \"middleName\": \"middleName\",\n"
				+ "            \"lastName\": \"lastName\"\n"
				+ "        },\n"
				+ "        \"phoneNumber\": \"9876567283\",\n"
				+ "        \"dateOfBirth\": \"23-FEB-1998\",\n"
				+ "        \"gender\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"F\",\n"
				+ "            \"value\": \"Male\"\n"
				+ "        },\n"
				+ "        \"email\": [\n"
				+ "            {\n"
				+ "                \"emailKey\": 1,\n"
				+ "                \"emailTypeCd\": \"Personal\",\n"
				+ "                \"email\": \"email@gmail.com\"\n"
				+ "            }\n"
				+ "        ],\n"
				+ "        \"maritalStatus\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"S\",\n"
				+ "            \"value\": \"Married\"\n"
				+ "        },\n"
				+ "        \"personalPanNumber\": \"AJMIOT8767C\",\n"
				+ "        \"nameAsPerPan\": \"nameAsPerPan\"\n"
				+ "    },\n"
				+ "    \"addressInfo\": [\n"
				+ "        {\n"
				+ "            \"addressKey\": 1,\n"
				+ "            \"addressType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"CURRENT\",\n"
				+ "                \"value\": \"Current\"\n"
				+ "            },\n"
				+ "            \"addressLine1\": \"addressLine1\",\n"
				+ "            \"addressLine2\": \"addressLine2\",\n"
				+ "            \"landmark\": \"landmark\",\n"
				+ "            \"pincode\": \"110001\",\n"
				+ "            \"city\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"MH\",\n"
				+ "                \"value\": \"Maharashtra\"\n"
				+ "            },\n"
				+ "            \"state\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"Pune\",\n"
				+ "                \"value\": \"value\"\n"
				+ "            },\n"
				+ "            \"country\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"IND\",\n"
				+ "                \"value\": \"India\"\n"
				+ "            },\n"
				+ "            \"addressSource\": \"JOURNEY\",\n"
				+ "            \"residenceType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"OWN\",\n"
				+ "                \"value\": \"Own\"\n"
				+ "            },\n"
				+ "            \"yearsAtAdd\": \"10\",\n"
				+ "            \"monthsAtAdd\": \"2\"\n"
				+ "        }\n"
				+ "    ],\n"
				+ "    \"productInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wwe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"businessInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqeq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wq\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"productSubTypeInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"branchInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"wqe\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"loanInformation\": {\n"
				+ "        \"requestedLoanAmount\": \"2000000.0\"\n"
				+ "    }\n"
				+ "}";
		ApplicationInformationBean applicationInformationBean = gson.fromJson(request, ApplicationInformationBean.class);
		String response = "{\n"
				+ "    \"RECEIVE\": {\n"
				+ "        \"STATUS\": \"S\",\n"
				+ "        \"MESSAGE\": \"SUCCESS\",\n"
				+ "        \"PROSPECTID\": \"1000000178\",\n"
				+ "        \"PROSPECTCODE\": \"VHF100000000177\",\n"
				+ "        \"APPLICANTID\": \"1000000205\",\n"
				+ "        \"APPLICANTCODE\": \"23456475673\",\n"
				+ "        \"RESIADDRESS_ID\": \"1000000495\",\n"
				+ "        \"PERMAADDRESS_ID\": \"null\",\n"
				+ "        \"OFFADDRESS_ID\": \"null\",\n"
				+ "        \"EMPLOYMENTDETAILS_ID\": \"null\"\n"
				+ "    }\n"
				+ "}";
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123L);
		disbursement.setProspectcode("null");
		List<DisbursementStage> disbursementStageList = new ArrayList<>();
		DisbursementStage disbursementStage = new DisbursementStage();
		disbursementStage.setDisbursementkey(123L);
		disbursementStageList.add(disbursementStage);
		when(disbursementRespository.save(Mockito.any())).thenReturn(null);
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt())).thenReturn(disbursement);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(Mockito.anyLong(), Mockito.anyString(), Mockito.anyInt())).thenReturn(disbursementStageList);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.saveNewLoanDetails(applicationInformationBean, headers);
		});
	}

//	@Test
//	public void saveImdMakerDetailsTest() {
//
//		Disbursement disbursement = new Disbursement();
//		disbursement.setProspectcode("3123");
//		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.any(), Mockito.any()))
//				.thenReturn(disbursement);
//
//		ImdMakerRequestbean imdMakerRequestbean = new ImdMakerRequestbean();
//		BankDetails bankDetails = new BankDetails();
//		bankDetails.setAccountNumber("adsada");
//		Reference reference = new Reference();
//		reference.setCode("ascs");
//		bankDetails.setBankName(reference);
//		bankDetails.setBranchName(reference);
//		bankDetails.setIfscCode("qwdqwd");
//		imdMakerRequestbean.setInstrDate("27-01-2023");
//		imdMakerRequestbean.setReceiptDate("27-01-2023");
//		imdMakerRequestbean.setInstrType(reference);
//		imdMakerRequestbean.setBankDetails(bankDetails);
//		LocationInfo locationInfo = new LocationInfo();
//		locationInfo.setIpAddress("ip");
//		locationInfo.setLatitude("lat");
//		locationInfo.setLongitude("long");
//		Reference chargeInfo = new Reference();
//		chargeInfo.setCode("IMD");
//		imdMakerRequestbean.setChargeInfo(chargeInfo);
//		String response="{\n"
//				+ "    \"STATUS\": \"S\",\n"
//				+ "    \"MESSAGE\": \"RECEIPT SUCCESSFULLY SAVED.\",\n"
//				+ "    \"IMD_DETAILS\": [\n"
//				+ "        {\n"
//				+ "            \"PROSPECTCODE\": \"HL0000000000045\",\n"
//				+ "            \"PROSPECTID\": 1000000045,\n"
//				+ "            \"RECIEPTID\": 1000000045\n"
//				+ "        }\n"
//				+ "    ]\n"
//				+ "}";
//		imdMakerRequestbean.setLocationInfo(locationInfo);
//		LmsBusinessDate lmsBusinessDate = new LmsBusinessDate();
//		lmsBusinessDate.setLmsblockedflag(false);
//		when(lmsBusinessDateRepository.findByIsactive(Mockito.any())).thenReturn(lmsBusinessDate);
//		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
//		QmParameterDtl qmParameterDtl = new QmParameterDtl();
//		qmParameterDtl.setLmskey(response);
//		when(qmParameterDtlRepository.findByLoscodeAndIsactive(Mockito.any(),Mockito.any())).thenReturn(qmParameterDtl);
//		QmBank qmBank = new QmBank();
//		qmBank.setLmskey(response);
//		when(qmBankRepository.findByLoscodeAndIsactive(Mockito.any(),Mockito.any())).thenReturn(qmBank);
//		QmBankBranch bankBranch = new QmBankBranch();
//		bankBranch.setLmskey(response);
//		when(qmBankBranchRepository.findByLoscodeAndIsactive(Mockito.any(),Mockito.any())).thenReturn(bankBranch);
//		QmLoanCharge qmLoanCharge = new QmLoanCharge();
//		when(qmLoanChargeRepository.findByLoscodeAndIsactive(Mockito.any(),Mockito.any())).thenReturn(qmLoanCharge);
//		lmsApiIntegrationServiceImpl.saveImdMakerDetails(imdMakerRequestbean, 1L, headers);
//	}
	
	
	@Test
	public void saveImdMakerDetailsTestFailure() {
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.any(),Mockito.any())).thenReturn(null);
		ImdMakerRequestbean imdMakerRequestbean =new ImdMakerRequestbean();
		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.saveImdMakerDetails(imdMakerRequestbean,1L ,headers);
		});
	}
	
	@Test
	public void saveImdMakerDetailsTestFailureNull() {
		Disbursement disbursement = new Disbursement();
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.any(), Mockito.any()))
				.thenReturn(disbursement);
		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.saveImdMakerDetails(null,null ,headers);
		});
	}

	@Test
	public void fetchRpsCalculatorDetailsTest_schemeNA() {

		Disbursement disbursement = new Disbursement();
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.any(),Mockito.any())).thenReturn(disbursement);
		RpsRequestBean rpsRequestBean = new RpsRequestBean();
		rpsRequestBean.setRoi("4");
		rpsRequestBean.setTenure("4");
		LocationInfo locationInfo = new LocationInfo();
		locationInfo.setIpAddress("ip");
		locationInfo.setLatitude("lat");
		locationInfo.setLongitude("long");
		rpsRequestBean.setLocationInfo(locationInfo);
		String response = "{\n"
				+ "    \"STATUS\": \"S\",\n"
				+ "    \"MESSAGE\": \"API AUTHENTICATION SUCCESS\",\n"
				+ "    \"RPS_DETAILS\": [\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2023-02-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 1,\n"
				+ "            \"CLOSING_PRINCIPAL\": 500000,\n"
				+ "            \"PRINCIPAL\": 0,\n"
				+ "            \"OPENING_PRINCIPAL\": 500000,\n"
				+ "            \"EMI_AMT\": 1028,\n"
				+ "            \"INTEREST\": 1028\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2023-03-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 2,\n"
				+ "            \"CLOSING_PRINCIPAL\": 481519.36,\n"
				+ "            \"PRINCIPAL\": 18480.64,\n"
				+ "            \"OPENING_PRINCIPAL\": 500000,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 5754.36\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2023-04-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 3,\n"
				+ "            \"CLOSING_PRINCIPAL\": 463419.72,\n"
				+ "            \"PRINCIPAL\": 18099.64,\n"
				+ "            \"OPENING_PRINCIPAL\": 481519.36,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 6135.36\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2023-05-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 4,\n"
				+ "            \"CLOSING_PRINCIPAL\": 444899.05,\n"
				+ "            \"PRINCIPAL\": 18520.67,\n"
				+ "            \"OPENING_PRINCIPAL\": 463419.72,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 5714.33\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2023-06-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 5,\n"
				+ "            \"CLOSING_PRINCIPAL\": 426332.88,\n"
				+ "            \"PRINCIPAL\": 18566.17,\n"
				+ "            \"OPENING_PRINCIPAL\": 444899.05,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 5668.83\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2023-07-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 6,\n"
				+ "            \"CLOSING_PRINCIPAL\": 407354.98,\n"
				+ "            \"PRINCIPAL\": 18977.9,\n"
				+ "            \"OPENING_PRINCIPAL\": 426332.88,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 5257.1\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2023-08-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 7,\n"
				+ "            \"CLOSING_PRINCIPAL\": 388310.51,\n"
				+ "            \"PRINCIPAL\": 19044.47,\n"
				+ "            \"OPENING_PRINCIPAL\": 407354.98,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 5190.53\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2023-09-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 8,\n"
				+ "            \"CLOSING_PRINCIPAL\": 369023.42,\n"
				+ "            \"PRINCIPAL\": 19287.09,\n"
				+ "            \"OPENING_PRINCIPAL\": 388310.51,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 4947.91\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2023-10-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 9,\n"
				+ "            \"CLOSING_PRINCIPAL\": 349338.96,\n"
				+ "            \"PRINCIPAL\": 19684.46,\n"
				+ "            \"OPENING_PRINCIPAL\": 369023.42,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 4550.54\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2023-11-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 10,\n"
				+ "            \"CLOSING_PRINCIPAL\": 329555.38,\n"
				+ "            \"PRINCIPAL\": 19783.58,\n"
				+ "            \"OPENING_PRINCIPAL\": 349338.96,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 4451.42\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2023-12-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 11,\n"
				+ "            \"CLOSING_PRINCIPAL\": 309384.33,\n"
				+ "            \"PRINCIPAL\": 20171.05,\n"
				+ "            \"OPENING_PRINCIPAL\": 329555.38,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 4063.95\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2024-01-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 12,\n"
				+ "            \"CLOSING_PRINCIPAL\": 289091.74,\n"
				+ "            \"PRINCIPAL\": 20292.59,\n"
				+ "            \"OPENING_PRINCIPAL\": 309384.33,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 3942.41\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2024-02-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 13,\n"
				+ "            \"CLOSING_PRINCIPAL\": 268540.63,\n"
				+ "            \"PRINCIPAL\": 20551.11,\n"
				+ "            \"OPENING_PRINCIPAL\": 289091.74,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 3683.89\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2024-03-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 14,\n"
				+ "            \"CLOSING_PRINCIPAL\": 247506.98,\n"
				+ "            \"PRINCIPAL\": 21033.65,\n"
				+ "            \"OPENING_PRINCIPAL\": 268540.63,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 3201.35\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2024-04-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 15,\n"
				+ "            \"CLOSING_PRINCIPAL\": 226426.09,\n"
				+ "            \"PRINCIPAL\": 21080.89,\n"
				+ "            \"OPENING_PRINCIPAL\": 247506.98,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 3154.11\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2024-05-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 16,\n"
				+ "            \"CLOSING_PRINCIPAL\": 204983.58,\n"
				+ "            \"PRINCIPAL\": 21442.51,\n"
				+ "            \"OPENING_PRINCIPAL\": 226426.09,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 2792.49\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2024-06-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 17,\n"
				+ "            \"CLOSING_PRINCIPAL\": 183360.95,\n"
				+ "            \"PRINCIPAL\": 21622.63,\n"
				+ "            \"OPENING_PRINCIPAL\": 204983.58,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 2612.37\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2024-07-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 18,\n"
				+ "            \"CLOSING_PRINCIPAL\": 161387.5,\n"
				+ "            \"PRINCIPAL\": 21973.45,\n"
				+ "            \"OPENING_PRINCIPAL\": 183360.95,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 2261.55\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2024-08-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 19,\n"
				+ "            \"CLOSING_PRINCIPAL\": 139209.47,\n"
				+ "            \"PRINCIPAL\": 22178.03,\n"
				+ "            \"OPENING_PRINCIPAL\": 161387.5,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 2056.97\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2024-09-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 20,\n"
				+ "            \"CLOSING_PRINCIPAL\": 116748.9,\n"
				+ "            \"PRINCIPAL\": 22460.57,\n"
				+ "            \"OPENING_PRINCIPAL\": 139209.47,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 1774.43\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2024-10-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 21,\n"
				+ "            \"CLOSING_PRINCIPAL\": 93954.21,\n"
				+ "            \"PRINCIPAL\": 22794.69,\n"
				+ "            \"OPENING_PRINCIPAL\": 116748.9,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 1440.31\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2024-11-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 22,\n"
				+ "            \"CLOSING_PRINCIPAL\": 70917.1,\n"
				+ "            \"PRINCIPAL\": 23037.11,\n"
				+ "            \"OPENING_PRINCIPAL\": 93954.21,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 1197.89\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2024-12-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 23,\n"
				+ "            \"CLOSING_PRINCIPAL\": 47557.36,\n"
				+ "            \"PRINCIPAL\": 23359.74,\n"
				+ "            \"OPENING_PRINCIPAL\": 70917.1,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 875.26\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2025-01-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 24,\n"
				+ "            \"CLOSING_PRINCIPAL\": 23929.17,\n"
				+ "            \"PRINCIPAL\": 23628.19,\n"
				+ "            \"OPENING_PRINCIPAL\": 47557.36,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 606.81\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2025-02-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 25,\n"
				+ "            \"CLOSING_PRINCIPAL\": 0,\n"
				+ "            \"PRINCIPAL\": 23929.17,\n"
				+ "            \"OPENING_PRINCIPAL\": 23929.17,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 305.83\n"
				+ "        }\n"
				+ "    ]\n"
				+ "}";
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.fetchRpsCalculatorDetails(rpsRequestBean,1L ,"ELIGIBILITY",headers);
		});
	}
	
	@Test
	public void fetchRpsCalculatorDetailsTest() {

		Disbursement disbursement = new Disbursement();
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.any(),Mockito.any())).thenReturn(disbursement);
		RpsRequestBean rpsRequestBean = new RpsRequestBean();
		rpsRequestBean.setRoi("4");
		rpsRequestBean.setTenure("4");
		rpsRequestBean.setApplicantUserAttrbKey(1234L);
		LocationInfo locationInfo = new LocationInfo();
		locationInfo.setIpAddress("ip");
		locationInfo.setLatitude("lat");
		locationInfo.setLongitude("long");
		rpsRequestBean.setLocationInfo(locationInfo);
		String response = "{\n"
				+ "    \"STATUS\": \"S\",\n"
				+ "    \"MESSAGE\": \"API AUTHENTICATION SUCCESS\",\n"
				+ "    \"RPS_DETAILS\": [\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2023-02-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 1,\n"
				+ "            \"CLOSING_PRINCIPAL\": 500000,\n"
				+ "            \"PRINCIPAL\": 0,\n"
				+ "            \"OPENING_PRINCIPAL\": 500000,\n"
				+ "            \"EMI_AMT\": 1028,\n"
				+ "            \"INTEREST\": 1028\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2023-03-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 2,\n"
				+ "            \"CLOSING_PRINCIPAL\": 481519.36,\n"
				+ "            \"PRINCIPAL\": 18480.64,\n"
				+ "            \"OPENING_PRINCIPAL\": 500000,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 5754.36\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2023-04-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 3,\n"
				+ "            \"CLOSING_PRINCIPAL\": 463419.72,\n"
				+ "            \"PRINCIPAL\": 18099.64,\n"
				+ "            \"OPENING_PRINCIPAL\": 481519.36,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 6135.36\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2023-05-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 4,\n"
				+ "            \"CLOSING_PRINCIPAL\": 444899.05,\n"
				+ "            \"PRINCIPAL\": 18520.67,\n"
				+ "            \"OPENING_PRINCIPAL\": 463419.72,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 5714.33\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2023-06-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 5,\n"
				+ "            \"CLOSING_PRINCIPAL\": 426332.88,\n"
				+ "            \"PRINCIPAL\": 18566.17,\n"
				+ "            \"OPENING_PRINCIPAL\": 444899.05,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 5668.83\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2023-07-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 6,\n"
				+ "            \"CLOSING_PRINCIPAL\": 407354.98,\n"
				+ "            \"PRINCIPAL\": 18977.9,\n"
				+ "            \"OPENING_PRINCIPAL\": 426332.88,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 5257.1\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2023-08-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 7,\n"
				+ "            \"CLOSING_PRINCIPAL\": 388310.51,\n"
				+ "            \"PRINCIPAL\": 19044.47,\n"
				+ "            \"OPENING_PRINCIPAL\": 407354.98,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 5190.53\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2023-09-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 8,\n"
				+ "            \"CLOSING_PRINCIPAL\": 369023.42,\n"
				+ "            \"PRINCIPAL\": 19287.09,\n"
				+ "            \"OPENING_PRINCIPAL\": 388310.51,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 4947.91\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2023-10-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 9,\n"
				+ "            \"CLOSING_PRINCIPAL\": 349338.96,\n"
				+ "            \"PRINCIPAL\": 19684.46,\n"
				+ "            \"OPENING_PRINCIPAL\": 369023.42,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 4550.54\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2023-11-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 10,\n"
				+ "            \"CLOSING_PRINCIPAL\": 329555.38,\n"
				+ "            \"PRINCIPAL\": 19783.58,\n"
				+ "            \"OPENING_PRINCIPAL\": 349338.96,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 4451.42\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2023-12-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 11,\n"
				+ "            \"CLOSING_PRINCIPAL\": 309384.33,\n"
				+ "            \"PRINCIPAL\": 20171.05,\n"
				+ "            \"OPENING_PRINCIPAL\": 329555.38,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 4063.95\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2024-01-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 12,\n"
				+ "            \"CLOSING_PRINCIPAL\": 289091.74,\n"
				+ "            \"PRINCIPAL\": 20292.59,\n"
				+ "            \"OPENING_PRINCIPAL\": 309384.33,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 3942.41\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2024-02-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 13,\n"
				+ "            \"CLOSING_PRINCIPAL\": 268540.63,\n"
				+ "            \"PRINCIPAL\": 20551.11,\n"
				+ "            \"OPENING_PRINCIPAL\": 289091.74,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 3683.89\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2024-03-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 14,\n"
				+ "            \"CLOSING_PRINCIPAL\": 247506.98,\n"
				+ "            \"PRINCIPAL\": 21033.65,\n"
				+ "            \"OPENING_PRINCIPAL\": 268540.63,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 3201.35\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2024-04-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 15,\n"
				+ "            \"CLOSING_PRINCIPAL\": 226426.09,\n"
				+ "            \"PRINCIPAL\": 21080.89,\n"
				+ "            \"OPENING_PRINCIPAL\": 247506.98,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 3154.11\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2024-05-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 16,\n"
				+ "            \"CLOSING_PRINCIPAL\": 204983.58,\n"
				+ "            \"PRINCIPAL\": 21442.51,\n"
				+ "            \"OPENING_PRINCIPAL\": 226426.09,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 2792.49\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2024-06-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 17,\n"
				+ "            \"CLOSING_PRINCIPAL\": 183360.95,\n"
				+ "            \"PRINCIPAL\": 21622.63,\n"
				+ "            \"OPENING_PRINCIPAL\": 204983.58,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 2612.37\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2024-07-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 18,\n"
				+ "            \"CLOSING_PRINCIPAL\": 161387.5,\n"
				+ "            \"PRINCIPAL\": 21973.45,\n"
				+ "            \"OPENING_PRINCIPAL\": 183360.95,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 2261.55\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2024-08-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 19,\n"
				+ "            \"CLOSING_PRINCIPAL\": 139209.47,\n"
				+ "            \"PRINCIPAL\": 22178.03,\n"
				+ "            \"OPENING_PRINCIPAL\": 161387.5,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 2056.97\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2024-09-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 20,\n"
				+ "            \"CLOSING_PRINCIPAL\": 116748.9,\n"
				+ "            \"PRINCIPAL\": 22460.57,\n"
				+ "            \"OPENING_PRINCIPAL\": 139209.47,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 1774.43\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2024-10-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 21,\n"
				+ "            \"CLOSING_PRINCIPAL\": 93954.21,\n"
				+ "            \"PRINCIPAL\": 22794.69,\n"
				+ "            \"OPENING_PRINCIPAL\": 116748.9,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 1440.31\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2024-11-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 22,\n"
				+ "            \"CLOSING_PRINCIPAL\": 70917.1,\n"
				+ "            \"PRINCIPAL\": 23037.11,\n"
				+ "            \"OPENING_PRINCIPAL\": 93954.21,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 1197.89\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2024-12-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 23,\n"
				+ "            \"CLOSING_PRINCIPAL\": 47557.36,\n"
				+ "            \"PRINCIPAL\": 23359.74,\n"
				+ "            \"OPENING_PRINCIPAL\": 70917.1,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 875.26\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2025-01-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 24,\n"
				+ "            \"CLOSING_PRINCIPAL\": 23929.17,\n"
				+ "            \"PRINCIPAL\": 23628.19,\n"
				+ "            \"OPENING_PRINCIPAL\": 47557.36,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 606.81\n"
				+ "        },\n"
				+ "        {\n"
				+ "            \"DUE_DATE\": \"2025-02-05 00:00:00.0\",\n"
				+ "            \"INSTALMENT_NO\": 25,\n"
				+ "            \"CLOSING_PRINCIPAL\": 0,\n"
				+ "            \"PRINCIPAL\": 23929.17,\n"
				+ "            \"OPENING_PRINCIPAL\": 23929.17,\n"
				+ "            \"EMI_AMT\": 24235,\n"
				+ "            \"INTEREST\": 305.83\n"
				+ "        }\n"
				+ "    ]\n"
				+ "}";
		String ddeResponseString = "{\n"
				+ "    \"applicantType\": \"1\",\n"
				+ "    \"appattrbkey\": \"47921\",\n"
				+ "    \"lstUpdatedDt\": \"2023-10-31 04:07:32.025095\",\n"
				+ "    \"lstUpdatedBy\": \"286947\",\n"
				+ "    \"action\": \"submit\",\n"
				+ "    \"ddeFields\": {\n"
				+ "        \"ddeApplicationBean\": {\n"
				+ "            \"securityCreationType\": \"Equitable Mortgage\",\n"
				+ "            \"propertyTypeOrAssetCategory\": \"asset category\",\n"
				+ "            \"pSL\": \"Yes\",\n"
				+ "            \"cLSS\": \"Yes\",\n"
				+ "            \"insuranceRequirement\": \"Yes\",\n"
				+ "            \"typeOfROI\": \"Fixed\",\n"
				+ "            \"rOI\": \"15.00\",\n"
				+ "            \"schemeType\": \"HOME LOAN - HL - 360\",\n"
				+ "            \"moratoriumPeriod\": \"0\",\n"
				+ "            \"repaymentMode\": \"CASH\",\n"
				+ "            \"ddeReferenceBean\": [\n"
				+ "                {\n"
				+ "                    \"referenceName1AndReferenceName2\": \"reference name\",\n"
				+ "                    \"address\": \"address\",\n"
				+ "                    \"pincode\": \"560019\",\n"
				+ "                    \"mobileNo\": \"8988989234\",\n"
				+ "                    \"referenceRelationshipWithApplicant\": \"Brother\"\n"
				+ "                }\n"
				+ "            ]\n"
				+ "        },\n"
				+ "        \"ddeBorrowersBean\": {\n"
				+ "            \"fatherName\": \"Fath name\",\n"
				+ "            \"religion\": \"Hindu\",\n"
				+ "            \"caste\": \"General\",\n"
				+ "            \"noOfDependents\": \"1\",\n"
				+ "            \"countryOfBirth\": \"India\",\n"
				+ "            \"nationality\": \"Indian\",\n"
				+ "            \"citizenship\": \"Indian\",\n"
				+ "            \"qualification\": \"No Education\",\n"
				+ "            \"motherName\": \"Moth name\",\n"
				+ "            \"profile\": \"no profile\",\n"
				+ "            \"authorizedSignatory\": \"signature\",\n"
				+ "            \"modeOfPD\": \"Physical\",\n"
				+ "            \"salutation\": \"Mr\",\n"
				+ "            \"natureOfBusiness\": \"AGRICULTURE AND ALLIED ACTIVITIES\",\n"
				+ "            \"assetCategory\": \"asset category\"\n"
				+ "        }\n"
				+ "    }\n"
				+ "}";
		Gson gson = new Gson();
		List<DdeFieldsBean> ddeFieldsBeans = new ArrayList<>();
		DdeFieldsBean ddeFieldsBean = gson.fromJson(ddeResponseString, DdeFieldsBean.class);
		ddeFieldsBeans.add(ddeFieldsBean);
		DdeFieldsResponseBean ddeFieldsResponseBean = new DdeFieldsResponseBean();
		ddeFieldsResponseBean.setDdeFieldsBeans(ddeFieldsBeans);
		SchemeType schemeType = new SchemeType();
		schemeType.setSchemetypevalue("HOME LOAN - HL - FIXED");
		schemeType.setSchemetypecd("HL360");
		QmProduct qmProduct = new QmProduct();
		qmProduct.setLmskey("231");
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		when(ddeDetailsService.fetchDdeDetails(anyString(), any())).thenReturn(ddeFieldsResponseBean);
		when(schemeTypeRepository.findBySchemetypevalue(anyString())).thenReturn(schemeType);
		when(qmProductRepository.findByLoscodeAndIsactive(anyString(),
				anyInt())).thenReturn(qmProduct);
		LoanParameter loanParameter = new LoanParameter();
		loanParameter.setSchemeType("HOME LOAN - HL - FIXED");
		loanParameter.setTypeOfROI("15");
		loanParameter.setRequestedLoanAmount(8765l);	
		loanParameter.setRepaymentMode("asd");
		List<LoanParameter> responseList = new ArrayList<>();
		responseList.add(loanParameter);
		when(mongoDBRepository.fetchObjectFromPdeByApplicationId(any(), any(), any())).thenReturn(responseList);
		lmsApiIntegrationServiceImpl.fetchRpsCalculatorDetails(rpsRequestBean,1L ,"ELIGIBILITY",headers);
	}

	@Test
	public void fetchRpsCalculatorDetailsTestFailure() {
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.any(),Mockito.any())).thenReturn(null);
		RpsRequestBean rpsRequestBean = new RpsRequestBean();
		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.fetchRpsCalculatorDetails(rpsRequestBean,1L,"ELIGIBILITY" ,headers);
		});
	}
	
	@Test
	public void saveChargeCreationDetailsTest() {
		Disbursement disbursement = new Disbursement();
		disbursement.setProspectcode("3123");
		RepaymentScheduleRequestBean repaymentScheduleRequestBean = new RepaymentScheduleRequestBean();
		repaymentScheduleRequestBean.setApplicationId("1");

		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.any(), Mockito.any()))
				.thenReturn(disbursement);
		ChargeCreationRequestBean chargeCreationRequestBean = new ChargeCreationRequestBean();
		List<ChargeCreationRequestDetails> chargeCreationRequestDetailsList = new ArrayList<>();
		ChargeCreationRequestDetails chargeCreationRequestDetails = new ChargeCreationRequestDetails();
		chargeCreationRequestDetails.setActualChargeAmount("ac");
		chargeCreationRequestDetails.setAdjustWithImd("asc");
		chargeCreationRequestDetails.setAmountTobeDeducted("sdas");
		chargeCreationRequestDetails.setAmountTobeWaived("scs");
		Reference reference = new Reference();
		reference.setCode("ascas");
		chargeCreationRequestDetails.setAppfee(reference);
		chargeCreationRequestDetailsList.add(chargeCreationRequestDetails);
		chargeCreationRequestBean.setChargeCreationRequestDetails(chargeCreationRequestDetailsList);
		String response = "{\n"
				+ "    \"STATUS\": \"S\",\n"
				+ "    \"MESSAGE\": \"VALIDATE SUCCESSFULLY\",\n"
				+ "    \"PROSPECT_CODE\": [\n"
				+ "        {\n"
				+ "            \"PROSPECTID\": 1000000174,\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000173\"\n"
				+ "        }\n"
				+ "    ]\n"
				+ "}";
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		QmLoanCharge qmLoanCharge = new QmLoanCharge();
		when(qmLoanChargeRepository.findByLoscodeAndIsactive(Mockito.any(), Mockito.any())).thenReturn(qmLoanCharge);
		LmsBusinessDate lmsBusinessDate = new LmsBusinessDate();
		lmsBusinessDate.setLmsblockedflag(false);
		when(lmsBusinessDateRepository.findByIsactive(Mockito.any())).thenReturn(lmsBusinessDate);
		lmsApiIntegrationServiceImpl.saveChargeCreationDetails(chargeCreationRequestBean, 1l, headers);
		
	}
	@Test
	public void saveChargeCreationDetailsFailure() {
		Disbursement disbursement = new Disbursement();

		RepaymentScheduleRequestBean repaymentScheduleRequestBean = new RepaymentScheduleRequestBean();
		repaymentScheduleRequestBean.setApplicationId("1");

		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.any(), Mockito.any()))
				.thenReturn(disbursement);
		assertThrows(VridhiIntegrationServiceException.class, () -> {
			lmsApiIntegrationServiceImpl.saveChargeCreationDetails(null, null, headers);
		});
	}
	@Test
	public void fetchRepaymentScheduleTestFailure() {
		Disbursement disbursement = new Disbursement();

		RepaymentScheduleRequestBean repaymentScheduleRequestBean = new RepaymentScheduleRequestBean();
		repaymentScheduleRequestBean.setApplicationId("1");

		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.any(), Mockito.any()))
				.thenReturn(disbursement);
		assertThrows(VridhiIntegrationServiceException.class, () -> {
			lmsApiIntegrationServiceImpl.fetchRepaymentSchedule(repaymentScheduleRequestBean, headers);
		});
	}
	@Test
	public void fetchRepaymentScheduleTestFailure1() {
		Disbursement disbursement = new Disbursement();
		disbursement.setProspectcode("123");

		RepaymentScheduleRequestBean repaymentScheduleRequestBean = new RepaymentScheduleRequestBean();
		repaymentScheduleRequestBean.setApplicationId("1");

		LocationInfo locationInfo = new LocationInfo();
		locationInfo.setIpAddress("ip");
		locationInfo.setLatitude("lat");
		locationInfo.setLongitude("long");

		repaymentScheduleRequestBean.setLocationInfo(locationInfo);

		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.any(), Mockito.any()))
				.thenReturn(disbursement);

		String repaymentResponseJson = "{\n" + "    \"STATUS\": \"S\",\n"
				+ "    \"MESSAGE\": \"DATA FETCHED SUCESSFULLY\",\n" + "    \"REPAYMENT_SUMMARY\": [\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"40,00,000.00\",\n"
				+ "            \"CL_PRINCIPAL\": \"40,00,000.00\",\n" + "            \"DUE_DATE\": \"05-OCT-2023\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"0.00\",\n" + "            \"INSTL_AMT\": \"42,850.00\",\n"
				+ "            \"INSTL_NUM\": 1,\n" + "            \"RATE_PER\": 23,\n"
				+ "            \"INTEREST\": \"42,850.00\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"40,00,000.00\",\n"
				+ "            \"CL_PRINCIPAL\": \"38,68,542.99\",\n" + "            \"DUE_DATE\": \"05-NOV-2023\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,31,457.01\",\n" + "            \"INSTL_AMT\": \"2,09,594.00\",\n"
				+ "            \"INSTL_NUM\": 2,\n" + "            \"RATE_PER\": 23,\n"
				+ "            \"INTEREST\": \"78,136.99\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"38,68,542.99\",\n"
				+ "            \"CL_PRINCIPAL\": \"37,32,080.35\",\n" + "            \"DUE_DATE\": \"05-DEC-2023\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,36,462.64\",\n" + "            \"INSTL_AMT\": \"2,09,594.00\",\n"
				+ "            \"INSTL_NUM\": 3,\n" + "            \"RATE_PER\": 23,\n"
				+ "            \"INTEREST\": \"73,131.36\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"37,32,080.35\",\n"
				+ "            \"CL_PRINCIPAL\": \"35,95,389.73\",\n" + "            \"DUE_DATE\": \"05-JAN-2024\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,36,690.62\",\n" + "            \"INSTL_AMT\": \"2,09,594.00\",\n"
				+ "            \"INSTL_NUM\": 4,\n" + "            \"RATE_PER\": 23,\n"
				+ "            \"INTEREST\": \"72,903.38\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"35,95,389.73\",\n"
				+ "            \"CL_PRINCIPAL\": \"34,58,957.69\",\n" + "            \"DUE_DATE\": \"05-FEB-2024\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,36,432.04\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 5,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"63,337.96\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"34,58,957.69\",\n"
				+ "            \"CL_PRINCIPAL\": \"33,05,907.31\",\n" + "            \"DUE_DATE\": \"05-MAR-2024\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,53,050.38\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 6,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"46,719.62\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"33,05,907.31\",\n"
				+ "            \"CL_PRINCIPAL\": \"31,53,869.18\",\n" + "            \"DUE_DATE\": \"05-APR-2024\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,52,038.13\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 7,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"47,731.87\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"31,53,869.18\",\n"
				+ "            \"CL_PRINCIPAL\": \"29,98,166.94\",\n" + "            \"DUE_DATE\": \"05-MAY-2024\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,55,702.24\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 8,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"44,067.76\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"29,98,166.94\",\n"
				+ "            \"CL_PRINCIPAL\": \"28,41,685.54\",\n" + "            \"DUE_DATE\": \"05-JUN-2024\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,56,481.40\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 9,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"43,288.60\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"28,41,685.54\",\n"
				+ "            \"CL_PRINCIPAL\": \"26,81,621.28\",\n" + "            \"DUE_DATE\": \"05-JUL-2024\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,60,064.26\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 10,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"39,705.74\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"26,81,621.28\",\n"
				+ "            \"CL_PRINCIPAL\": \"25,20,569.48\",\n" + "            \"DUE_DATE\": \"05-AUG-2024\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,61,051.80\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 11,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"38,718.20\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"25,20,569.48\",\n"
				+ "            \"CL_PRINCIPAL\": \"23,57,192.36\",\n" + "            \"DUE_DATE\": \"05-SEP-2024\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,63,377.12\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 12,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"36,392.88\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"23,57,192.36\",\n"
				+ "            \"CL_PRINCIPAL\": \"21,90,358.47\",\n" + "            \"DUE_DATE\": \"05-OCT-2024\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,66,833.89\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 13,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"32,936.11\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"21,90,358.47\",\n"
				+ "            \"CL_PRINCIPAL\": \"20,22,213.65\",\n" + "            \"DUE_DATE\": \"05-NOV-2024\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,68,144.82\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 14,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"31,625.18\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"20,22,213.65\",\n"
				+ "            \"CL_PRINCIPAL\": \"18,50,699.24\",\n" + "            \"DUE_DATE\": \"05-DEC-2024\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,71,514.41\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 15,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"28,255.59\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"18,50,699.24\",\n"
				+ "            \"CL_PRINCIPAL\": \"16,77,650.29\",\n" + "            \"DUE_DATE\": \"05-JAN-2025\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,73,048.95\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 16,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"26,721.05\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"16,77,650.29\",\n"
				+ "            \"CL_PRINCIPAL\": \"15,02,102.80\",\n" + "            \"DUE_DATE\": \"05-FEB-2025\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,75,547.49\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 17,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"24,222.51\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"15,02,102.80\",\n"
				+ "            \"CL_PRINCIPAL\": \"13,21,921.87\",\n" + "            \"DUE_DATE\": \"05-MAR-2025\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,80,180.93\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 18,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"19,589.07\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"13,21,921.87\",\n"
				+ "            \"CL_PRINCIPAL\": \"11,41,238.25\",\n" + "            \"DUE_DATE\": \"05-APR-2025\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,80,683.62\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 19,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"19,086.38\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"11,41,238.25\",\n"
				+ "            \"CL_PRINCIPAL\": \"9,57,414.32\",\n" + "            \"DUE_DATE\": \"05-MAY-2025\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,83,823.93\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 20,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"15,946.07\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"9,57,414.32\",\n"
				+ "            \"CL_PRINCIPAL\": \"7,71,467.81\",\n" + "            \"DUE_DATE\": \"05-JUN-2025\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,85,946.51\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 21,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"13,823.49\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"7,71,467.81\",\n"
				+ "            \"CL_PRINCIPAL\": \"5,82,477.22\",\n" + "            \"DUE_DATE\": \"05-JUL-2025\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,88,990.59\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 22,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"10,779.41\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"5,82,477.22\",\n"
				+ "            \"CL_PRINCIPAL\": \"3,91,117.23\",\n" + "            \"DUE_DATE\": \"05-AUG-2025\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,91,359.99\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 23,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"8,410.01\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"3,91,117.23\",\n"
				+ "            \"CL_PRINCIPAL\": \"1,96,994.32\",\n" + "            \"DUE_DATE\": \"05-SEP-2025\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,94,122.91\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 24,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"5,647.09\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"1,96,994.32\",\n" + "            \"CL_PRINCIPAL\": \"0.00\",\n"
				+ "            \"DUE_DATE\": \"05-OCT-2025\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,96,994.32\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 25,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"2,775.68\"\n" + "        }\n" + "    ],\n"
				+ "    \"REPAYMENT_SCHEDULE\": [\n" + "        {\n" + "            \"BRANCH\": \"BANGARAPET\",\n"
				+ "            \"CURRENCY\": \"INR\",\n" + "            \"TENURE\": 25,\n"
				+ "            \"ASSET_VALUE\": 0,\n" + "            \"STATE\": \"KARNATAKA\",\n"
				+ "            \"CITY\": \"BANGARAPET\",\n" + "            \"CUSTOMER_NAME\": \"RAMAN  SHARMA\",\n"
				+ "            \"AGREEMENT_NO\": \"VHF100000000111\",\n" + "            \"ADVANCE_EMI\": 0,\n"
				+ "            \"LOAN_TYPE\": \"LOAN\",\n" + "            \"FREQUENCY\": \"MONTHLY\",\n"
				+ "            \"NET_DISBURSED_AMOUNT\": 3976400,\n"
				+ "            \"AGREEMENT_DATE\": \"18-SEP-2023\",\n" + "            \"INTEREST_RATE\": 17,\n"
				+ "            \"TOTAL_INSTALLMENT\": 25,\n" + "            \"AMOUNT_FINANCED\": 2500000\n"
				+ "        }\n" + "    ]\n" + "}";
		when(lmsApiHelper.callLmsApi(Mockito.any(), Mockito.any())).thenReturn(repaymentResponseJson);

		List<DisbursementStage> disbursementStageList = new ArrayList<>();
		disbursementStageList.add(new DisbursementStage());

		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(Mockito.any(), Mockito.any(),
				Mockito.any())).thenThrow(RuntimeException.class);

		when(mongoDBRepository.insertMongoDB(Mockito.any(), Mockito.any(), Mockito.any())).thenReturn(null);
		assertThrows(VridhiIntegrationServiceException.class, () -> {
			lmsApiIntegrationServiceImpl.fetchRepaymentSchedule(repaymentScheduleRequestBean, headers);
		});
	}
	
	@Test
	public void fetchRepaymentScheduleTest() {
		Disbursement disbursement = new Disbursement();
		disbursement.setProspectcode("123");

		RepaymentScheduleRequestBean repaymentScheduleRequestBean = new RepaymentScheduleRequestBean();
		repaymentScheduleRequestBean.setApplicationId("1");

		LocationInfo locationInfo = new LocationInfo();
		locationInfo.setIpAddress("ip");
		locationInfo.setLatitude("lat");
		locationInfo.setLongitude("long");

		repaymentScheduleRequestBean.setLocationInfo(locationInfo);

		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.any(), Mockito.any()))
				.thenReturn(disbursement);

		String repaymentResponseJson = "{\n" + "    \"STATUS\": \"S\",\n"
				+ "    \"MESSAGE\": \"DATA FETCHED SUCESSFULLY\",\n" + "    \"REPAYMENT_SUMMARY\": [\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"40,00,000.00\",\n"
				+ "            \"CL_PRINCIPAL\": \"40,00,000.00\",\n" + "            \"DUE_DATE\": \"05-OCT-2023\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"0.00\",\n" + "            \"INSTL_AMT\": \"42,850.00\",\n"
				+ "            \"INSTL_NUM\": 1,\n" + "            \"RATE_PER\": 23,\n"
				+ "            \"INTEREST\": \"42,850.00\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"40,00,000.00\",\n"
				+ "            \"CL_PRINCIPAL\": \"38,68,542.99\",\n" + "            \"DUE_DATE\": \"05-NOV-2023\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,31,457.01\",\n" + "            \"INSTL_AMT\": \"2,09,594.00\",\n"
				+ "            \"INSTL_NUM\": 2,\n" + "            \"RATE_PER\": 23,\n"
				+ "            \"INTEREST\": \"78,136.99\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"38,68,542.99\",\n"
				+ "            \"CL_PRINCIPAL\": \"37,32,080.35\",\n" + "            \"DUE_DATE\": \"05-DEC-2023\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,36,462.64\",\n" + "            \"INSTL_AMT\": \"2,09,594.00\",\n"
				+ "            \"INSTL_NUM\": 3,\n" + "            \"RATE_PER\": 23,\n"
				+ "            \"INTEREST\": \"73,131.36\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"37,32,080.35\",\n"
				+ "            \"CL_PRINCIPAL\": \"35,95,389.73\",\n" + "            \"DUE_DATE\": \"05-JAN-2024\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,36,690.62\",\n" + "            \"INSTL_AMT\": \"2,09,594.00\",\n"
				+ "            \"INSTL_NUM\": 4,\n" + "            \"RATE_PER\": 23,\n"
				+ "            \"INTEREST\": \"72,903.38\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"35,95,389.73\",\n"
				+ "            \"CL_PRINCIPAL\": \"34,58,957.69\",\n" + "            \"DUE_DATE\": \"05-FEB-2024\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,36,432.04\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 5,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"63,337.96\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"34,58,957.69\",\n"
				+ "            \"CL_PRINCIPAL\": \"33,05,907.31\",\n" + "            \"DUE_DATE\": \"05-MAR-2024\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,53,050.38\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 6,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"46,719.62\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"33,05,907.31\",\n"
				+ "            \"CL_PRINCIPAL\": \"31,53,869.18\",\n" + "            \"DUE_DATE\": \"05-APR-2024\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,52,038.13\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 7,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"47,731.87\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"31,53,869.18\",\n"
				+ "            \"CL_PRINCIPAL\": \"29,98,166.94\",\n" + "            \"DUE_DATE\": \"05-MAY-2024\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,55,702.24\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 8,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"44,067.76\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"29,98,166.94\",\n"
				+ "            \"CL_PRINCIPAL\": \"28,41,685.54\",\n" + "            \"DUE_DATE\": \"05-JUN-2024\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,56,481.40\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 9,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"43,288.60\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"28,41,685.54\",\n"
				+ "            \"CL_PRINCIPAL\": \"26,81,621.28\",\n" + "            \"DUE_DATE\": \"05-JUL-2024\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,60,064.26\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 10,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"39,705.74\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"26,81,621.28\",\n"
				+ "            \"CL_PRINCIPAL\": \"25,20,569.48\",\n" + "            \"DUE_DATE\": \"05-AUG-2024\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,61,051.80\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 11,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"38,718.20\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"25,20,569.48\",\n"
				+ "            \"CL_PRINCIPAL\": \"23,57,192.36\",\n" + "            \"DUE_DATE\": \"05-SEP-2024\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,63,377.12\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 12,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"36,392.88\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"23,57,192.36\",\n"
				+ "            \"CL_PRINCIPAL\": \"21,90,358.47\",\n" + "            \"DUE_DATE\": \"05-OCT-2024\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,66,833.89\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 13,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"32,936.11\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"21,90,358.47\",\n"
				+ "            \"CL_PRINCIPAL\": \"20,22,213.65\",\n" + "            \"DUE_DATE\": \"05-NOV-2024\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,68,144.82\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 14,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"31,625.18\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"20,22,213.65\",\n"
				+ "            \"CL_PRINCIPAL\": \"18,50,699.24\",\n" + "            \"DUE_DATE\": \"05-DEC-2024\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,71,514.41\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 15,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"28,255.59\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"18,50,699.24\",\n"
				+ "            \"CL_PRINCIPAL\": \"16,77,650.29\",\n" + "            \"DUE_DATE\": \"05-JAN-2025\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,73,048.95\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 16,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"26,721.05\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"16,77,650.29\",\n"
				+ "            \"CL_PRINCIPAL\": \"15,02,102.80\",\n" + "            \"DUE_DATE\": \"05-FEB-2025\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,75,547.49\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 17,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"24,222.51\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"15,02,102.80\",\n"
				+ "            \"CL_PRINCIPAL\": \"13,21,921.87\",\n" + "            \"DUE_DATE\": \"05-MAR-2025\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,80,180.93\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 18,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"19,589.07\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"13,21,921.87\",\n"
				+ "            \"CL_PRINCIPAL\": \"11,41,238.25\",\n" + "            \"DUE_DATE\": \"05-APR-2025\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,80,683.62\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 19,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"19,086.38\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"11,41,238.25\",\n"
				+ "            \"CL_PRINCIPAL\": \"9,57,414.32\",\n" + "            \"DUE_DATE\": \"05-MAY-2025\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,83,823.93\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 20,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"15,946.07\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"9,57,414.32\",\n"
				+ "            \"CL_PRINCIPAL\": \"7,71,467.81\",\n" + "            \"DUE_DATE\": \"05-JUN-2025\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,85,946.51\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 21,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"13,823.49\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"7,71,467.81\",\n"
				+ "            \"CL_PRINCIPAL\": \"5,82,477.22\",\n" + "            \"DUE_DATE\": \"05-JUL-2025\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,88,990.59\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 22,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"10,779.41\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"5,82,477.22\",\n"
				+ "            \"CL_PRINCIPAL\": \"3,91,117.23\",\n" + "            \"DUE_DATE\": \"05-AUG-2025\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,91,359.99\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 23,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"8,410.01\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"3,91,117.23\",\n"
				+ "            \"CL_PRINCIPAL\": \"1,96,994.32\",\n" + "            \"DUE_DATE\": \"05-SEP-2025\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,94,122.91\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 24,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"5,647.09\"\n" + "        },\n" + "        {\n"
				+ "            \"OP_PRINCIPAL\": \"1,96,994.32\",\n" + "            \"CL_PRINCIPAL\": \"0.00\",\n"
				+ "            \"DUE_DATE\": \"05-OCT-2025\",\n"
				+ "            \"PROSPECTCODE\": \"VHF100000000111\",\n" + "            \"DUE_TYPE\": \"EMI\",\n"
				+ "            \"PRINCIPAL\": \"1,96,994.32\",\n" + "            \"INSTL_AMT\": \"1,99,770.00\",\n"
				+ "            \"INSTL_NUM\": 25,\n" + "            \"RATE_PER\": 17,\n"
				+ "            \"INTEREST\": \"2,775.68\"\n" + "        }\n" + "    ],\n"
				+ "    \"REPAYMENT_SCHEDULE\": [\n" + "        {\n" + "            \"BRANCH\": \"BANGARAPET\",\n"
				+ "            \"CURRENCY\": \"INR\",\n" + "            \"TENURE\": 25,\n"
				+ "            \"ASSET_VALUE\": 0,\n" + "            \"STATE\": \"KARNATAKA\",\n"
				+ "            \"CITY\": \"BANGARAPET\",\n" + "            \"CUSTOMER_NAME\": \"RAMAN  SHARMA\",\n"
				+ "            \"AGREEMENT_NO\": \"VHF100000000111\",\n" + "            \"ADVANCE_EMI\": 0,\n"
				+ "            \"LOAN_TYPE\": \"LOAN\",\n" + "            \"FREQUENCY\": \"MONTHLY\",\n"
				+ "            \"NET_DISBURSED_AMOUNT\": 3976400,\n"
				+ "            \"AGREEMENT_DATE\": \"18-SEP-2023\",\n" + "            \"INTEREST_RATE\": 17,\n"
				+ "            \"TOTAL_INSTALLMENT\": 25,\n" + "            \"AMOUNT_FINANCED\": 2500000\n"
				+ "        }\n" + "    ]\n" + "}";
		when(lmsApiHelper.callLmsApi(Mockito.any(), Mockito.any())).thenReturn(repaymentResponseJson);

		List<DisbursementStage> disbursementStageList = new ArrayList<>();
		disbursementStageList.add(new DisbursementStage());

		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(Mockito.any(), Mockito.any(),
				Mockito.any())).thenReturn(disbursementStageList);

		when(mongoDBRepository.insertMongoDB(Mockito.any(), Mockito.any(), Mockito.any())).thenReturn(null);
		LmsBusinessDate lmsBusinessDate = new LmsBusinessDate();
		lmsBusinessDate.setLmsblockedflag(false);
		when(lmsBusinessDateRepository.findByIsactive(Mockito.any())).thenReturn(lmsBusinessDate);
		lmsApiIntegrationServiceImpl.fetchRepaymentSchedule(repaymentScheduleRequestBean, headers);
	}
	
	@Test
	public void savePersonalInsuranceInfoTest() {
		PersonalInsuranceRequestBean personalInsuranceRequestBean = new PersonalInsuranceRequestBean();
		LocationInfo locationInfo = new LocationInfo();
		personalInsuranceRequestBean.setLocationInfo(locationInfo);
		Reference reference = new Reference();
		personalInsuranceRequestBean.setNomineeRelationship(reference);
		personalInsuranceRequestBean.setPaymentOption(reference);
		personalInsuranceRequestBean.setCompanyName(reference);
		personalInsuranceRequestBean.setInsuranceType(reference);
		personalInsuranceRequestBean.setLosInsuranceId("123");
		LmsBusinessDate lmsBusinessDate = new LmsBusinessDate();
		lmsBusinessDate.setLmsblockedflag(false);
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(1L);
		disbursement.setProspectcode("3123");
		QmRelation qmRelation = new QmRelation();
		qmRelation.setLmskey("abc");
		QmInsurancePaymentOption qmInsurancePaymentOption = new QmInsurancePaymentOption();
		qmInsurancePaymentOption.setLmskey("abc");
		QmInsuranceCompany qmInsuranceCompany = new QmInsuranceCompany();
		QmInsuranceType qmInsuranceType = new QmInsuranceType();
		String response ="{\n"
				+ "  \"STATUS\": \"S\",\n"
				+ "  \"MESSAGE\": \"INSURANCE DETAILS HAVE BEEN ADDED/UPDATED/REMOVED SUCCESSFULLY.\",\n"
				+ "  \"INSURANCE_DETAILS\": [\n"
				+ "    {\n"
				+ "      \"PERSONAL_INS_ID\": 1000000164,\n"
				+ "      \"PROSPECTID\": 1000000916,\n"
				+ "      \"PROSPECTCODE\": \"VHF100000000907\",\n"
				+ "      \"APPLICATIONCODE\": \"CN0000000000605\"\n"
				+ "    }\n"
				+ "  ]\n"
				+ "}";
		PersonalInsuranceResponseBean personalInsuranceResponseBean = new PersonalInsuranceResponseBean();
		personalInsuranceResponseBean.setMessage("abc");
		InsuranceDetails insuranceDetails = new InsuranceDetails();
		insuranceDetails.setSendtolms(false);
		insuranceDetails.setIsactive(1);
		InsuranceNomineeDetails insuranceNomineeDetails = new InsuranceNomineeDetails();
		insuranceNomineeDetails.setNomineename("test");
		insuranceNomineeDetails.setNomineerelationship("SPOUSE");
		insuranceDetails.setInsuranceNomineeDetails(List.of(insuranceNomineeDetails));

		when(insuranceDetailsRepository.findByInsurancedetkey(Mockito.anyLong())).thenReturn(insuranceDetails);
		when(lmsBusinessDateRepository.findByIsactive(Mockito.any())).thenReturn(lmsBusinessDate);
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.any(), Mockito.any())).thenReturn(disbursement);
		when(qmRelationRepository.findByLoscodeAndIsactive(Mockito.any(), Mockito.any())).thenReturn(qmRelation);
		when(qmInsurancePaymentOptionRepository.findByLoscodeAndIsactive(Mockito.any(), Mockito.any())).thenReturn(qmInsurancePaymentOption);
		when(qmInsuranceCompanyRepository.findByLoscodeAndIsactive(Mockito.any(), Mockito.any())).thenReturn(qmInsuranceCompany);
		when(qmInsuranceTypeRepository.findByLoscodeAndIsactive(Mockito.any(), Mockito.any())).thenReturn(qmInsuranceType);
		when(lmsApiHelper.callLmsApi(Mockito.any(), Mockito.any())).thenReturn(response);
		lmsApiIntegrationServiceImpl.savePersonalInsuranceInfo(personalInsuranceRequestBean, "123", headers);		
	}
	
	@Test
	public void savePersonalInsuranceInfoTest_InsuranceSuccess() {
		PersonalInsuranceRequestBean personalInsuranceRequestBean = new PersonalInsuranceRequestBean();
		LocationInfo locationInfo = new LocationInfo();
		personalInsuranceRequestBean.setLocationInfo(locationInfo);
		Reference reference = new Reference();
		personalInsuranceRequestBean.setNomineeRelationship(reference);
		personalInsuranceRequestBean.setPaymentOption(reference);
		personalInsuranceRequestBean.setCompanyName(reference);
		personalInsuranceRequestBean.setInsuranceType(reference);
		personalInsuranceRequestBean.setLosInsuranceId("1231");
		LmsBusinessDate lmsBusinessDate = new LmsBusinessDate();
		lmsBusinessDate.setLmsblockedflag(false);
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(1L);
		disbursement.setProspectcode("3123");
		QmRelation qmRelation = new QmRelation();
		qmRelation.setLmskey("abc");
		QmInsurancePaymentOption qmInsurancePaymentOption = new QmInsurancePaymentOption();
		qmInsurancePaymentOption.setLmskey("abc");
		QmInsuranceCompany qmInsuranceCompany = new QmInsuranceCompany();
		QmInsuranceType qmInsuranceType = new QmInsuranceType();
		String response ="{\n"
				+ "  \"STATUS\": \"S\",\n"
				+ "  \"MESSAGE\": \"INSURANCE DETAILS HAVE BEEN ADDED/UPDATED/REMOVED SUCCESSFULLY.\",\n"
				+ "  \"INSURANCE_DETAILS\": [\n"
				+ "    {\n"
				+ "      \"PERSONAL_INS_ID\": 1000000164,\n"
				+ "      \"PROSPECTID\": 1000000916,\n"
				+ "      \"PROSPECTCODE\": \"VHF100000000907\",\n"
				+ "      \"APPLICATIONCODE\": \"CN0000000000605\"\n"
				+ "    }\n"
				+ "  ]\n"
				+ "}";
		String mongoData = "{\n"
				+ "    \"applicationId\": \"1100000000038583\",\n"
				+ "        \"dateTime\": \"Apr 16, 2024, 3:48:31 PM\",\n"
				+ "    \"apiName\": \"PERSONAL INSURANCE API\",\n"
				+ "    \"losIdentifier\": \"123\",\n"
				+ "    \"apiUrl\": \"https://atlasuat.vridhihomefinance.in/miFinServices/api/savePersonalInsurance.do\",\n"
				+ "    \"request\": {\n"
				+ "        \"AUTHENTICATION\": {\n"
				+ "            \"APP_NAME\": \"MIFIN\",\n"
				+ "            \"APP_PASS\": \"PASS@123\",\n"
				+ "            \"IPADDRESS\": \"10.1.6.219\",\n"
				+ "            \"DEVICE_ID\": \"CRM360\",\n"
				+ "            \"LONGITUDE\": \"73.9098734\",\n"
				+ "            \"LATITUDE\": \"18.5450253\",\n"
				+ "            \"UNIQUE_REQUEST_ID\": \"TAnBNM3LYjSeXXi8sALQNmem3\",\n"
				+ "            \"APP_VERSION\": \"\",\n"
				+ "            \"USER_ID\": \"1000000023\"\n"
				+ "        },\n"
				+ "        \"BASICINFO\": {\n"
				+ "            \"PROSPECT_CODE\": \"VHF100000000557\",\n"
				+ "            \"APPLICANT_CODE\": \"889327113\",\n"
				+ "            \"PERSONAL_INSURANCE_ID\": \"\",\n"
				+ "            \"INSURANCE_TYPE\": \"1000000003\",\n"
				+ "            \"COMPANY_NAME\": \"1000000003\",\n"
				+ "            \"POLICY_NAME\": \"\",\n"
				+ "            \"POLICY_NUMBER\": \"9183619863\",\n"
				+ "            \"INSURED_AMOUNT\": \"200000\",\n"
				+ "            \"PAYMENT_OPTION\": \"1000000002\",\n"
				+ "            \"PREMIUM_AMOUNT\": \"2500\",\n"
				+ "            \"ST_ON_PREMIUM_AMOUNT\": \"\",\n"
				+ "            \"POLICY_STARTDATE\": \"\",\n"
				+ "            \"POLICY_ENDDATE\": \"\",\n"
				+ "            \"NOMINEE_NAME\": \"test user\",\n"
				+ "            \"NOMINEE_RELATIONSHIP\": \"1000000002\",\n"
				+ "            \"DELETE_FLAG\": \"\",\n"
				+ "            \"INSURANCE_TENOR\": \"24\"\n"
				+ "        }\n"
				+ "    },\n"
				+ "    \"response\": {\n"
				+ "        \"STATUS\": \"S\",\n"
				+ "        \"MESSAGE\": \"INSURANCE DETAILS HAVE BEEN ADDED/UPDATED/REMOVED SUCCESSFULLY.\",\n"
				+ "        \"INSURANCE_DETAILS\": [\n"
				+ "            {\n"
				+ "                \"PERSONAL_INS_ID\": 1000000397,\n"
				+ "                \"PROSPECTID\": 1000000558,\n"
				+ "                \"PROSPECTCODE\": \"VHF100000000557\",\n"
				+ "                \"APPLICATIONCODE\": \"889327113\"\n"
				+ "            }\n"
				+ "        ]\n"
				+ "    }\n"
				+ "}";
		Gson gson = new Gson();
		ExternalApiMongodata externalApiMongodata = gson.fromJson(mongoData, ExternalApiMongodata.class);
		List<ExternalApiMongodata> insuranceMongoDataList = new ArrayList<>();
		insuranceMongoDataList.add(externalApiMongodata);
		PersonalInsuranceResponseBean personalInsuranceResponseBean = new PersonalInsuranceResponseBean();
		personalInsuranceResponseBean.setMessage("abc");
		InsuranceDetails insuranceDetails = new InsuranceDetails();
		insuranceDetails.setSendtolms(false);
		insuranceDetails.setIsactive(1);
		InsuranceNomineeDetails insuranceNomineeDetails = new InsuranceNomineeDetails();
		insuranceNomineeDetails.setNomineename("test");
		insuranceNomineeDetails.setNomineerelationship("SPOUSE");
		insuranceDetails.setInsuranceNomineeDetails(List.of(insuranceNomineeDetails));

		when(insuranceDetailsRepository.findByInsurancedetkey(Mockito.anyLong())).thenReturn(insuranceDetails);
		when(mongoDBRepository.fetchObjectByApplicationIdAndLosIdentifierAndLmsApiName(any(), anyString(), anyString(), anyString(), anyString())).thenReturn(insuranceMongoDataList);
		when(lmsBusinessDateRepository.findByIsactive(Mockito.any())).thenReturn(lmsBusinessDate);
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.any(), Mockito.any())).thenReturn(disbursement);
		when(qmRelationRepository.findByLoscodeAndIsactive(Mockito.any(), Mockito.any())).thenReturn(qmRelation);
		when(qmInsurancePaymentOptionRepository.findByLoscodeAndIsactive(Mockito.any(), Mockito.any())).thenReturn(qmInsurancePaymentOption);
		when(qmInsuranceCompanyRepository.findByLoscodeAndIsactive(Mockito.any(), Mockito.any())).thenReturn(qmInsuranceCompany);
		when(qmInsuranceTypeRepository.findByLoscodeAndIsactive(Mockito.any(), Mockito.any())).thenReturn(qmInsuranceType);
		when(lmsApiHelper.callLmsApi(Mockito.any(), Mockito.any())).thenReturn(response);
		lmsApiIntegrationServiceImpl.savePersonalInsuranceInfo(personalInsuranceRequestBean, "123", headers);		
	}
	
	@Test
	public void savePersonalInsuranceInfoTest_Failure() {
		PersonalInsuranceRequestBean personalInsuranceRequestBean = new PersonalInsuranceRequestBean();
		LmsBusinessDate lmsBusinessDate = new LmsBusinessDate();
		lmsBusinessDate.setLmsblockedflag(false);
		InsuranceDetails insuranceDetails = new InsuranceDetails();
		insuranceDetails.setSendtolms(false);
		when(insuranceDetailsRepository.findByInsurancedetkey(Mockito.anyLong())).thenReturn(insuranceDetails);
		when(lmsBusinessDateRepository.findByIsactive(Mockito.any())).thenReturn(lmsBusinessDate);
		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.savePersonalInsuranceInfo(personalInsuranceRequestBean, "123", headers);;
		});
	}
	
	@Test
	public void savePersonalInsuranceInfoTest_Failure2() {
		PersonalInsuranceRequestBean personalInsuranceRequestBean = new PersonalInsuranceRequestBean();
		LmsBusinessDate lmsBusinessDate = new LmsBusinessDate();
		lmsBusinessDate.setLmsblockedflag(true);
		InsuranceDetails insuranceDetails = new InsuranceDetails();
		insuranceDetails.setSendtolms(false);
		when(insuranceDetailsRepository.findByInsurancedetkey(Mockito.anyLong())).thenReturn(insuranceDetails);
		when(lmsBusinessDateRepository.findByIsactive(Mockito.any())).thenReturn(lmsBusinessDate);
		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.savePersonalInsuranceInfo(personalInsuranceRequestBean, "123", headers);;
		});
	}
	
	@Test
	public void savePersonalInsuranceInfoTest_Failure3() {
		PersonalInsuranceRequestBean personalInsuranceRequestBean = new PersonalInsuranceRequestBean();
		LocationInfo locationInfo = new LocationInfo();
		personalInsuranceRequestBean.setLocationInfo(locationInfo);
		Reference reference = new Reference();
		personalInsuranceRequestBean.setNomineeRelationship(reference);
		personalInsuranceRequestBean.setPaymentOption(reference);
		personalInsuranceRequestBean.setCompanyName(reference);
		personalInsuranceRequestBean.setInsuranceType(reference);
		LmsBusinessDate lmsBusinessDate = new LmsBusinessDate();
		lmsBusinessDate.setLmsblockedflag(false);
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(1L);
		QmRelationship qmRelationship = new QmRelationship();
		qmRelationship.setLmskey("abc");
		QmInsurancePaymentOption qmInsurancePaymentOption = new QmInsurancePaymentOption();
		qmInsurancePaymentOption.setLmskey("abc");
		QmInsuranceCompany qmInsuranceCompany = new QmInsuranceCompany();
		QmInsuranceType qmInsuranceType = new QmInsuranceType();
		String response ="{\n"
				+ "\n"
				+ "    \"AUTHENTICATION\": {\n"
				+ "\n"
				+ "        \"APP_NAME\": \"MIFIN\",\n"
				+ "\n"
				+ "        \"USER_ID\": \"1000000023\",\n"
				+ "\n"
				+ "        \"APP_PASS\": \"PASS@123\",\n"
				+ "\n"
				+ "        \"IPADDRESS\": \"10.1.6.219\",\n"
				+ "\n"
				+ "        \"DEVICE_ID\": \"CRM360\",\n"
				+ "\n"
				+ "        \"LONGITUDE\": \"77.3877269\",\n"
				+ "\n"
				+ "        \"LATITUDE\": \"28.6127356\",\n"
				+ "\n"
				+ "        \"APP_VERSION\": \"\",\n"
				+ "\n"
				+ "        \"UNIQUE_REQUEST_ID\": \"PIN000755\"\n"
				+ "\n"
				+ "    },\n"
				+ "\n"
				+ "    \"BASICINFO\": {\n"
				+ "\n"
				+ "        \"PROSPECT_CODE\": \"VHF100000000907\",\n"
				+ "\n"
				+ "        \"APPLICANT_CODE\": \"CN0000000000605\",\n"
				+ "\n"
				+ "        \"PERSONAL_INSURANCE_ID\": \"\",\n"
				+ "\n"
				+ "        \"INSURANCE_TYPE\": \"1000000002\",\n"
				+ "\n"
				+ "        \"COMPANY_NAME\": \"1000000001\",\n"
				+ "\n"
				+ "        \"POLICY_NAME\": \"1000000006\",\n"
				+ "\n"
				+ "        \"POLICY_NUMBER\": \"100024\",\n"
				+ "\n"
				+ "        \"INSURED_AMOUNT\": \"30000\",\n"
				+ "\n"
				+ "        \"PAYMENT_OPTION\": \"1000000002\",\n"
				+ "\n"
				+ "        \"PREMIUM_AMOUNT\": \"20000\",\n"
				+ "\n"
				+ "        \"ST_ON_PREMIUM_AMOUNT\": \"0\",\n"
				+ "\n"
				+ "        \"POLICY_STARTDATE\": \"\",\n"
				+ "\n"
				+ "        \"POLICY_ENDDATE\": \"\",\n"
				+ "\n"
				+ "        \"NOMINEE_NAME\": \"STEFAN\",\n"
				+ "\n"
				+ "        \"NOMINEE_RELATIONSHIP\": \"1000000001\",\n"
				+ "\n"
				+ "        \"DELETE_FLAG\": \"\",\n"
				+ "\n"
				+ "        \"INSURANCE_TENOR\": \"24\"\n"
				+ "\n"
				+ "    }\n"
				+ "\n"
				+ "}";
		PersonalInsuranceResponseBean personalInsuranceResponseBean = new PersonalInsuranceResponseBean();
		personalInsuranceResponseBean.setMessage("abc");
		InsuranceDetails insuranceDetails = new InsuranceDetails();
		insuranceDetails.setSendtolms(false);
		when(insuranceDetailsRepository.findByInsurancedetkey(Mockito.anyLong())).thenReturn(insuranceDetails);
		when(lmsBusinessDateRepository.findByIsactive(Mockito.any())).thenReturn(lmsBusinessDate);
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.any(), Mockito.any())).thenReturn(disbursement);
		when(qmRelationshipRepository.findByLoscodeAndIsactive(Mockito.any(), Mockito.any())).thenReturn(qmRelationship);
		when(qmInsurancePaymentOptionRepository.findByLoscodeAndIsactive(Mockito.any(), Mockito.any())).thenReturn(qmInsurancePaymentOption);
		when(qmInsuranceCompanyRepository.findByLoscodeAndIsactive(Mockito.any(), Mockito.any())).thenReturn(qmInsuranceCompany);
		when(qmInsuranceTypeRepository.findByLoscodeAndIsactive(Mockito.any(), Mockito.any())).thenReturn(qmInsuranceType);
		when(lmsApiHelper.callLmsApi(Mockito.any(), Mockito.any())).thenReturn(response);
		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.savePersonalInsuranceInfo(personalInsuranceRequestBean, "123", headers);;
		});
	}

	@Test
	public void saveAssetInsuranceInfoTest() {
		AssetInsuranceRequestBean personalInsuranceRequestBean = new AssetInsuranceRequestBean();
		LocationInfo locationInfo = new LocationInfo();
		personalInsuranceRequestBean.setLocationInfo(locationInfo);
		Reference reference = new Reference();
		personalInsuranceRequestBean.setNomineeRelationship(reference);
		personalInsuranceRequestBean.setPaymentOption(reference);
		personalInsuranceRequestBean.setCompanyName(reference);
		personalInsuranceRequestBean.setInsuranceType(reference);
		personalInsuranceRequestBean.setLosInsuranceId("123");
		LmsBusinessDate lmsBusinessDate = new LmsBusinessDate();
		lmsBusinessDate.setLmsblockedflag(false);
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(1L);
		disbursement.setProspectcode("3123");
		QmRelation qmRelation = new QmRelation();
		qmRelation.setLmskey("abc");
		QmInsurancePaymentOption qmInsurancePaymentOption = new QmInsurancePaymentOption();
		qmInsurancePaymentOption.setLmskey("abc");
		QmInsuranceCompany qmInsuranceCompany = new QmInsuranceCompany();
		QmInsuranceType qmInsuranceType = new QmInsuranceType();
		String response ="{\n"
				+ "    \"STATUS\": \"S\",\n"
				+ "    \"MESSAGE\": \"INSURANCE DETAILS HAVE BEEN ADDED/UPDATED/REMOVED SUCCESSFULLY.\",\n"
				+ "    \"ASSET_INSURANCE_INFO\":[{\n"
				+ "    \"PROSPECTID\":1,\n"
				+ "    \"INSURANCEID\":1\n"
				+ "    }]\n"
				+ "}";
		PersonalInsuranceResponseBean personalInsuranceResponseBean = new PersonalInsuranceResponseBean();
		personalInsuranceResponseBean.setMessage("abc");
		InsuranceDetails insuranceDetails = new InsuranceDetails();
		insuranceDetails.setSendtolms(false);
		insuranceDetails.setIsactive(1);
		when(insuranceDetailsRepository.findByInsurancedetkey(Mockito.anyLong())).thenReturn(insuranceDetails);
		when(lmsBusinessDateRepository.findByIsactive(Mockito.any())).thenReturn(lmsBusinessDate);
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.any(), Mockito.any())).thenReturn(disbursement);
		when(qmRelationRepository.findByLoscodeAndIsactive(Mockito.any(), Mockito.any())).thenReturn(qmRelation);
		when(qmInsurancePaymentOptionRepository.findByLoscodeAndIsactive(Mockito.any(), Mockito.any())).thenReturn(qmInsurancePaymentOption);
		when(qmInsuranceCompanyRepository.findByLoscodeAndIsactive(Mockito.any(), Mockito.any())).thenReturn(qmInsuranceCompany);
		when(qmInsuranceTypeRepository.findByLoscodeAndIsactive(Mockito.any(), Mockito.any())).thenReturn(qmInsuranceType);
		when(lmsApiHelper.callLmsApi(Mockito.any(), Mockito.any())).thenReturn(response);
		lmsApiIntegrationServiceImpl.saveAssetInsuranceInfo(personalInsuranceRequestBean, "123", headers);		
	}
	
	@Test
	public void saveAssetInsuranceInfoTest_InsuranceSuccess() {
		AssetInsuranceRequestBean personalInsuranceRequestBean = new AssetInsuranceRequestBean();
		LocationInfo locationInfo = new LocationInfo();
		personalInsuranceRequestBean.setLocationInfo(locationInfo);
		Reference reference = new Reference();
		personalInsuranceRequestBean.setNomineeRelationship(reference);
		personalInsuranceRequestBean.setPaymentOption(reference);
		personalInsuranceRequestBean.setCompanyName(reference);
		personalInsuranceRequestBean.setInsuranceType(reference);
		personalInsuranceRequestBean.setLosInsuranceId("1234");
		LmsBusinessDate lmsBusinessDate = new LmsBusinessDate();
		lmsBusinessDate.setLmsblockedflag(false);
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(1L);
		disbursement.setProspectcode("3123");
		QmRelation qmRelation = new QmRelation();
		qmRelation.setLmskey("abc");
		QmInsurancePaymentOption qmInsurancePaymentOption = new QmInsurancePaymentOption();
		qmInsurancePaymentOption.setLmskey("abc");
		QmInsuranceCompany qmInsuranceCompany = new QmInsuranceCompany();
		QmInsuranceType qmInsuranceType = new QmInsuranceType();
		String response ="{\n"
				+ "    \"STATUS\": \"S\",\n"
				+ "    \"MESSAGE\": \"INSURANCE DETAILS HAVE BEEN ADDED/UPDATED/REMOVED SUCCESSFULLY.\",\n"
				+ "    \"ASSET_INSURANCE_INFO\":[{\n"
				+ "    \"PROSPECTID\":1,\n"
				+ "    \"INSURANCEID\":1\n"
				+ "    }]\n"
				+ "}";
		PersonalInsuranceResponseBean personalInsuranceResponseBean = new PersonalInsuranceResponseBean();
		String mongoData = "{\n"
				+ "    \"applicationId\": \"1100000000038583\",\n"
				+ "        \"dateTime\": \"Apr 16, 2024, 3:48:31 PM\",\n"
				+ "    \"apiName\": \"ASSET INSURANCE API\",\n"
				+ "    \"losIdentifier\": \"12345\",\n"
				+ "    \"apiUrl\": \"https://atlasuat.vridhihomefinance.in/miFinServices/api/saveAssetInsu.do\",\n"
				+ "    \"request\": {\n"
				+ "        \"AUTHENTICATION\": {\n"
				+ "            \"APP_NAME\": \"MIFIN\",\n"
				+ "            \"APP_PASS\": \"PASS@123\",\n"
				+ "            \"IPADDRESS\": \"10.1.1.3\",\n"
				+ "            \"DEVICE_ID\": \"CRM360\",\n"
				+ "            \"LONGITUDE\": \"77.3877269\",\n"
				+ "            \"LATITUDE\": \"28.6127356\",\n"
				+ "            \"UNIQUE_REQUEST_ID\": \"wNy4aNpiWyu7qScnLBWfGlnWn\",\n"
				+ "            \"APP_VERSION\": \"\",\n"
				+ "            \"USER_ID\": \"1000000023\"\n"
				+ "        },\n"
				+ "        \"BASICINFO\": {\n"
				+ "            \"PROSPECT_CODE\": \"VHF100000000557\",\n"
				+ "            \"ASSET_INSURANCE_ID\": \"\",\n"
				+ "            \"ASSET_CODE\": \"7866986hjg\",\n"
				+ "            \"ASSETOWNER_NAME\": \"\",\n"
				+ "            \"INSURANCE_TYPE\": \"1000000001\",\n"
				+ "            \"COMPANY_NAME\": \"1000000003\",\n"
				+ "            \"POLICY_NAME\": \"\",\n"
				+ "            \"POLICY_NUMBER\": \"100024\",\n"
				+ "            \"INSURED_AMOUNT\": \"30000\",\n"
				+ "            \"PAYMENT_OPTION\": \"1000000002\",\n"
				+ "            \"PREMIUM_AMOUNT\": \"20000\",\n"
				+ "            \"ST_ON_PREMIUM_AMOUNT\": \"0\",\n"
				+ "            \"POLICY_STARTDATE\": \"\",\n"
				+ "            \"POLICY_ENDDATE\": \"\",\n"
				+ "            \"NOMINEE_NAME\": \"STEFAN\",\n"
				+ "            \"NOMINEE_RELATIONSHIP\": \"1000000008\",\n"
				+ "            \"DELETE_FLAG\": \"\",\n"
				+ "            \"INSURANCE_TENOR\": \"24\"\n"
				+ "        }\n"
				+ "    },\n"
				+ "    \"response\": {\n"
				+ "        \"STATUS\": \"S\",\n"
				+ "        \"MESSAGE\": \"INSURANCE DETAILS HAVE BEEN ADDED/UPDATED/REMOVED SUCCESSFULLY.\",\n"
				+ "        \"ASSET_INSURANCE_INFO\": [\n"
				+ "            {\n"
				+ "                \"PROSPECTID\": 1000000558,\n"
				+ "                \"INSURANCEID\": 1000000400\n"
				+ "            },\n"
				+ "            {\n"
				+ "                \"PROSPECTID\": 1000000558,\n"
				+ "                \"INSURANCEID\": 1000000399\n"
				+ "            },\n"
				+ "            {\n"
				+ "                \"PROSPECTID\": 1000000558,\n"
				+ "                \"INSURANCEID\": 1000000398\n"
				+ "            }\n"
				+ "        ]\n"
				+ "    }\n"
				+ "}";
		Gson gson = new Gson();
		ExternalApiMongodata externalApiMongodata = gson.fromJson(mongoData, ExternalApiMongodata.class);
		List<ExternalApiMongodata> vridhiLmsApiMongodataList = new ArrayList<>();
		vridhiLmsApiMongodataList.add(externalApiMongodata);
		personalInsuranceResponseBean.setMessage("abc");
		InsuranceDetails insuranceDetails = new InsuranceDetails();
		insuranceDetails.setSendtolms(false);
		insuranceDetails.setIsactive(1);
		when(insuranceDetailsRepository.findByInsurancedetkey(Mockito.anyLong())).thenReturn(insuranceDetails);
		when(mongoDBRepository.fetchObjectByApplicationIdAndLosIdentifierAndLmsApiName(any(), anyString(), anyString(), anyString(), anyString())).thenReturn(vridhiLmsApiMongodataList);
		when(lmsBusinessDateRepository.findByIsactive(Mockito.any())).thenReturn(lmsBusinessDate);
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.any(), Mockito.any())).thenReturn(disbursement);
		when(qmRelationRepository.findByLoscodeAndIsactive(Mockito.any(), Mockito.any())).thenReturn(qmRelation);
		when(qmInsurancePaymentOptionRepository.findByLoscodeAndIsactive(Mockito.any(), Mockito.any())).thenReturn(qmInsurancePaymentOption);
		when(qmInsuranceCompanyRepository.findByLoscodeAndIsactive(Mockito.any(), Mockito.any())).thenReturn(qmInsuranceCompany);
		when(qmInsuranceTypeRepository.findByLoscodeAndIsactive(Mockito.any(), Mockito.any())).thenReturn(qmInsuranceType);
		when(lmsApiHelper.callLmsApi(Mockito.any(), Mockito.any())).thenReturn(response);
		lmsApiIntegrationServiceImpl.saveAssetInsuranceInfo(personalInsuranceRequestBean, "123", headers);		
	}
	
	@Test
	public void saveAssetInsuranceInfoTest_Failure() {
		AssetInsuranceRequestBean personalInsuranceRequestBean = new AssetInsuranceRequestBean();
		LmsBusinessDate lmsBusinessDate = new LmsBusinessDate();
		lmsBusinessDate.setLmsblockedflag(false);
		when(lmsBusinessDateRepository.findByIsactive(Mockito.any())).thenReturn(lmsBusinessDate);
		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.saveAssetInsuranceInfo(personalInsuranceRequestBean, "123", headers);;
		});
	}
	
	@Test
	public void saveAssetInsuranceInfoTest_Failure2() {
		AssetInsuranceRequestBean personalInsuranceRequestBean = new AssetInsuranceRequestBean();
		LmsBusinessDate lmsBusinessDate = new LmsBusinessDate();
		lmsBusinessDate.setLmsblockedflag(true);
		InsuranceDetails insuranceDetails = new InsuranceDetails();
		insuranceDetails.setSendtolms(false);
		when(insuranceDetailsRepository.findByInsurancedetkey(Mockito.anyLong())).thenReturn(insuranceDetails);
		when(lmsBusinessDateRepository.findByIsactive(Mockito.any())).thenReturn(lmsBusinessDate);
		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.saveAssetInsuranceInfo(personalInsuranceRequestBean, "123", headers);;
		});
	}
	
	@Test
	public void saveAssetInsuranceInfoTest_Failure3() {
		AssetInsuranceRequestBean personalInsuranceRequestBean = new AssetInsuranceRequestBean();
		LocationInfo locationInfo = new LocationInfo();
		personalInsuranceRequestBean.setLocationInfo(locationInfo);
		Reference reference = new Reference();
		personalInsuranceRequestBean.setNomineeRelationship(reference);
		personalInsuranceRequestBean.setPaymentOption(reference);
		personalInsuranceRequestBean.setCompanyName(reference);
		personalInsuranceRequestBean.setInsuranceType(reference);
		LmsBusinessDate lmsBusinessDate = new LmsBusinessDate();
		lmsBusinessDate.setLmsblockedflag(false);
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(1L);
		QmRelationship qmRelationship = new QmRelationship();
		qmRelationship.setLmskey("abc");
		QmInsurancePaymentOption qmInsurancePaymentOption = new QmInsurancePaymentOption();
		qmInsurancePaymentOption.setLmskey("abc");
		QmInsuranceCompany qmInsuranceCompany = new QmInsuranceCompany();
		QmInsuranceType qmInsuranceType = new QmInsuranceType();
		String response ="{\n"
				+ "\n"
				+ "    \"AUTHENTICATION\": {\n"
				+ "\n"
				+ "        \"APP_NAME\": \"MIFIN\",\n"
				+ "\n"
				+ "        \"USER_ID\": \"1000000023\",\n"
				+ "\n"
				+ "        \"APP_PASS\": \"PASS@123\",\n"
				+ "\n"
				+ "        \"IPADDRESS\": \"10.1.6.219\",\n"
				+ "\n"
				+ "        \"DEVICE_ID\": \"CRM360\",\n"
				+ "\n"
				+ "        \"LONGITUDE\": \"77.3877269\",\n"
				+ "\n"
				+ "        \"LATITUDE\": \"28.6127356\",\n"
				+ "\n"
				+ "        \"APP_VERSION\": \"\",\n"
				+ "\n"
				+ "        \"UNIQUE_REQUEST_ID\": \"PIN000755\"\n"
				+ "\n"
				+ "    },\n"
				+ "\n"
				+ "    \"BASICINFO\": {\n"
				+ "\n"
				+ "        \"PROSPECT_CODE\": \"VHF100000000907\",\n"
				+ "\n"
				+ "        \"APPLICANT_CODE\": \"CN0000000000605\",\n"
				+ "\n"
				+ "        \"PERSONAL_INSURANCE_ID\": \"\",\n"
				+ "\n"
				+ "        \"INSURANCE_TYPE\": \"1000000002\",\n"
				+ "\n"
				+ "        \"COMPANY_NAME\": \"1000000001\",\n"
				+ "\n"
				+ "        \"POLICY_NAME\": \"1000000006\",\n"
				+ "\n"
				+ "        \"POLICY_NUMBER\": \"100024\",\n"
				+ "\n"
				+ "        \"INSURED_AMOUNT\": \"30000\",\n"
				+ "\n"
				+ "        \"PAYMENT_OPTION\": \"1000000002\",\n"
				+ "\n"
				+ "        \"PREMIUM_AMOUNT\": \"20000\",\n"
				+ "\n"
				+ "        \"ST_ON_PREMIUM_AMOUNT\": \"0\",\n"
				+ "\n"
				+ "        \"POLICY_STARTDATE\": \"\",\n"
				+ "\n"
				+ "        \"POLICY_ENDDATE\": \"\",\n"
				+ "\n"
				+ "        \"NOMINEE_NAME\": \"STEFAN\",\n"
				+ "\n"
				+ "        \"NOMINEE_RELATIONSHIP\": \"1000000001\",\n"
				+ "\n"
				+ "        \"DELETE_FLAG\": \"\",\n"
				+ "\n"
				+ "        \"INSURANCE_TENOR\": \"24\"\n"
				+ "\n"
				+ "    }\n"
				+ "\n"
				+ "}";
		PersonalInsuranceResponseBean personalInsuranceResponseBean = new PersonalInsuranceResponseBean();
		personalInsuranceResponseBean.setMessage("abc");
		InsuranceDetails insuranceDetails = new InsuranceDetails();
		insuranceDetails.setSendtolms(false);
		when(insuranceDetailsRepository.findByInsurancedetkey(Mockito.anyLong())).thenReturn(insuranceDetails);
		when(lmsBusinessDateRepository.findByIsactive(Mockito.any())).thenReturn(lmsBusinessDate);
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.any(), Mockito.any())).thenReturn(disbursement);
		when(qmRelationshipRepository.findByLoscodeAndIsactive(Mockito.any(), Mockito.any())).thenReturn(qmRelationship);
		when(qmInsurancePaymentOptionRepository.findByLoscodeAndIsactive(Mockito.any(), Mockito.any())).thenReturn(qmInsurancePaymentOption);
		when(qmInsuranceCompanyRepository.findByLoscodeAndIsactive(Mockito.any(), Mockito.any())).thenReturn(qmInsuranceCompany);
		when(qmInsuranceTypeRepository.findByLoscodeAndIsactive(Mockito.any(), Mockito.any())).thenReturn(qmInsuranceType);
		when(lmsApiHelper.callLmsApi(Mockito.any(), Mockito.any())).thenReturn(response);
		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.saveAssetInsuranceInfo(personalInsuranceRequestBean, "123", headers);;
		});
	}
	@Test
	public void customerSwapTest() {
		String response = "{\n" +
				"    \"STATUS\": \"S\",\n" +
				"    \"MESSAGE\": \"APPLICANT CODE HAS BEEN CHANGED SUCCESSFULLY\",\n" +
				"    \"PROSPECT_CODE\": \"VHF100000000202\",\n" +
				"    \"OLD_APPLICANT_CODE\": \"21244884323\",\n" +
				"    \"NEW_APPLICANT_CODE\": \"2124488432389\"\n" +
				"}";

		LocationInfo locationInfo = new LocationInfo();
		CustomerSwapRequestBean customerSwapRequestBean = new CustomerSwapRequestBean();
		customerSwapRequestBean.setLocationInfo(locationInfo);
		customerSwapRequestBean.setOldCustomerId("23456475673");

		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123l);
		disbursement.setProspectcode("code");
		AuthenticationBean authenticationBean = new AuthenticationBean();
		List<DisbursementStage> disbursementStageList = new ArrayList<>();
		DisbursementStage disbursementStage = new DisbursementStage();
		disbursementStage.setDisbursementkey(123L);
		disbursementStageList.add(disbursementStage);

		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt())).thenReturn(disbursement);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(Mockito.anyLong(), Mockito.anyString(), Mockito.anyInt())).thenReturn(disbursementStageList);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		CustomerSwapResponseBean actualResponse = lmsApiIntegrationServiceImpl.customerSwap("1234", customerSwapRequestBean, headers);
		assertEquals("APPLICANT CODE HAS BEEN CHANGED SUCCESSFULLY",actualResponse.getMessage());
	}

	@Test
	public void customerSwapTest_MongoFailure() {
		String response = "{\n" +
				"    \"status\": \"S\",\n" +
				"    \"MESSAGE\": \"APPLICANT CODE HAS BEEN CHANGED SUCCESSFULLY\",\n" +
				"    \"PROSPECT_CODE\": \"VHF100000000202\",\n" +
				"    \"OLD_APPLICANT_CODE\": \"21244884323\",\n" +
				"    \"NEW_APPLICANT_CODE\": \"2124488432389\",\n" +
				"}";

		LocationInfo locationInfo = new LocationInfo();
		CustomerSwapRequestBean customerSwapRequestBean = new CustomerSwapRequestBean();
		customerSwapRequestBean.setLocationInfo(locationInfo);
		customerSwapRequestBean.setOldCustomerId("23456475673");

		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123l);
		disbursement.setProspectcode("code");
		AuthenticationBean authenticationBean = new AuthenticationBean();
		List<DisbursementStage> disbursementStageList = new ArrayList<>();
		DisbursementStage disbursementStage = new DisbursementStage();
		disbursementStage.setDisbursementkey(123L);
		disbursementStageList.add(disbursementStage);

		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt())).thenReturn(disbursement);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(Mockito.anyLong(), Mockito.anyString(), Mockito.anyInt())).thenReturn(disbursementStageList);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		assertThrows(VridhiIntegrationServiceException.class, () -> {
			lmsApiIntegrationServiceImpl.customerSwap("1234", customerSwapRequestBean, headers);;
		});
	}

	@Test
	public void customerSwapTest_Failure() {
		LocationInfo locationInfo = new LocationInfo();
		CustomerSwapRequestBean customerSwapRequestBean = new CustomerSwapRequestBean();
		customerSwapRequestBean.setLocationInfo(locationInfo);
		customerSwapRequestBean.setOldCustomerId("null");

		Disbursement disbursement = new Disbursement();
		disbursement.setProspectcode("null");

		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt())).thenReturn(disbursement);
		assertThrows(VridhiIntegrationServiceException.class, () -> {
			lmsApiIntegrationServiceImpl.customerSwap("1234", customerSwapRequestBean, headers);;
		});
	}

	@Test
	public void getCustomerDetailsTest_MongoFailure() {
		String response ="";

		LocationInfo locationInfo = new LocationInfo();
		CustomerDetailsRequestBean customerDetailsRequestBean = new CustomerDetailsRequestBean();
		customerDetailsRequestBean.setLocationInfo(locationInfo);
		customerDetailsRequestBean.setCustomerId("23456475673");
		customerDetailsRequestBean.setStage("S");

		CustomerDetailsBasicInfo customerDetailsBasicInfo = new CustomerDetailsBasicInfo();
		customerDetailsBasicInfo.setAPPLICANTCODE("1234");
		customerDetailsBasicInfo.setPROSPECT_ID("abcd");

		Disbursement disbursement = new Disbursement();
		disbursement.setProspectcode("code");

		List<DisbursementStage> disbursementStageList = new ArrayList<>();
		DisbursementStage disbursementStage = new DisbursementStage();
		disbursementStage.setDisbursementkey(123L);
		disbursementStageList.add(disbursementStage);

		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt())).thenReturn(disbursement);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(Mockito.anyLong(), Mockito.anyString(), Mockito.anyInt())).thenReturn(disbursementStageList);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		assertThrows(VridhiIntegrationServiceException.class, () -> {
			lmsApiIntegrationServiceImpl.getCustomerDetails("1234", customerDetailsRequestBean, headers);
		});
	}

	@Test
	public void getCustomerDetailsTest_DisbursementFailure() {
		LocationInfo locationInfo = new LocationInfo();
		CustomerDetailsRequestBean customerDetailsRequestBean = new CustomerDetailsRequestBean();
		customerDetailsRequestBean.setLocationInfo(locationInfo);
		customerDetailsRequestBean.setCustomerId("23456475673");
		customerDetailsRequestBean.setStage("S");

		CustomerDetailsBasicInfo customerDetailsBasicInfo = new CustomerDetailsBasicInfo();
		customerDetailsBasicInfo.setAPPLICANTCODE("1234");
		customerDetailsBasicInfo.setPROSPECT_ID("abcd");

		Disbursement disbursement = new Disbursement();
		disbursement.setProspectcode("null");

		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt())).thenReturn(disbursement);
		assertThrows(VridhiIntegrationServiceException.class, () -> {
			lmsApiIntegrationServiceImpl.getCustomerDetails("1234", customerDetailsRequestBean, headers);
		});
	}

	@Test
	public void getCustomerDetailsTest() {
		String response ="{\n" +
				"    \"STATUS\": \"S\",\n" +
				"    \"MESSAGE\": \"SUCCESS\",\n" +
				"    \"PERSONALINFO\": [\n" +
				"        {\n" +
				"            \"APPLICANTCODE\": \"79876\",\n" +
				"            \"APPLICANTID\": \"1000000023\",\n" +
				"            \"APPLICANTTYPE\": \"1\",\n" +
				"            \"CREATEDBY\": \"CODE\",\n" +
				"            \"TITLE\": \"CRM\",\n" +
				"            \"FIRSTNAME\": \"TEST\",\n" +
				"            \"MIDDLENAME\": \"TEST\",\n" +
				"            \"LASTNAME\": \"TEST\",\n" +
				"            \"CLUSTERVAL\": \"PIN000755\"\n" +
				"        }\n" +
				"    ],\n" +
				"    \"RES_ADDRESS\": [\n" +
				"        {\n" +
				"            \"ADDRESSID\": \"907\",\n" +
				"            \"APPLICANTID\": \"CN0000000000605\",\n" +
				"            \"APPLICANTTYPE\": \"1\",\n" +
				"            \"ADDRESSTYPE\": \"2\",\n" +
				"            \"BUILDINGNAME\": \"TEST\",\n" +
				"            \"FLOORNO\": \"6\",\n" +
				"            \"FLATNO\": \"100024\",\n" +
				"            \"CITY\": \"TEST\",\n" +
				"            \"LOCALITY\": \"TEST\",\n" +
				"            \"LANDMARK\": \"TEST\",\n" +
				"            \"CITYNAME\": \"TEST\",\n" +
				"            \"STATE\": \"TEST\",\n" +
				"            \"STATENAME\": \"TEST\",\n" +
				"            \"PINCODE\": \"319066\",\n" +
				"            \"ZIPCODE\": \"7890\",\n" +
				"            \"DESTINATIONADDRESS\": \"TEST\",\n" +
				"            \"MAILINGADDRESS\": \"TEST\"\n" +
				"        }\n" +
				"    ],\n" +
				"    \"PER_ADDRESS\": [\n" +
				"        {\n" +
				"            \"ADDRESSID\": \"907\",\n" +
				"            \"APPLICANTID\": \"CN0000000000605\",\n" +
				"            \"APPLICANTTYPE\": \"1\",\n" +
				"            \"ADDRESSTYPE\": \"2\",\n" +
				"            \"BUILDINGNAME\": \"TEST\",\n" +
				"            \"FLOORNO\": \"6\",\n" +
				"            \"FLATNO\": \"100024\",\n" +
				"            \"CITY\": \"TEST\",\n" +
				"            \"LOCALITY\": \"TEST\",\n" +
				"            \"LANDMARK\": \"TEST\",\n" +
				"            \"CITYNAME\": \"TEST\",\n" +
				"            \"STATE\": \"TEST\",\n" +
				"            \"STATENAME\": \"TEST\",\n" +
				"            \"PINCODE\": \"319066\",\n" +
				"            \"ZIPCODE\": \"7890\",\n" +
				"            \"DESTINATIONADDRESS\": \"TEST\",\n" +
				"            \"MAILINGADDRESS\": \"TEST\"\n" +
				"        }\n" +
				"    ],\n" +
				"    \"OFF_ADDRESS\": [\n" +
				"        {\n" +
				"            \"ADDRESSID\": \"907\",\n" +
				"            \"APPLICANTID\": \"CN0000000000605\",\n" +
				"            \"APPLICANTTYPE\": \"1\",\n" +
				"            \"ADDRESSTYPE\": \"2\",\n" +
				"            \"BUILDINGNAME\": \"TEST\",\n" +
				"            \"FLOORNO\": \"6\",\n" +
				"            \"FLATNO\": \"100024\",\n" +
				"            \"CITY\": \"TEST\",\n" +
				"            \"LOCALITY\": \"TEST\",\n" +
				"            \"LANDMARK\": \"TEST\",\n" +
				"            \"CITYNAME\": \"TEST\",\n" +
				"            \"STATE\": \"TEST\",\n" +
				"            \"STATENAME\": \"TEST\",\n" +
				"            \"PINCODE\": \"319066\",\n" +
				"            \"ZIPCODE\": \"7890\",\n" +
				"            \"DESTINATIONADDRESS\": \"TEST\",\n" +
				"            \"MAILINGADDRESS\": \"TEST\"\n" +
				"        }\n" +
				"    ]\n" +
				"}";

		LocationInfo locationInfo = new LocationInfo();
		CustomerDetailsRequestBean customerDetailsRequestBean = new CustomerDetailsRequestBean();
		customerDetailsRequestBean.setLocationInfo(locationInfo);
		customerDetailsRequestBean.setCustomerId("23456475673");
		customerDetailsRequestBean.setStage("S");

		CustomerDetailsApiResponse customerDetailsApiResponse = new CustomerDetailsApiResponse();
		CustomerDetailsBasicInfo customerDetailsBasicInfo = new CustomerDetailsBasicInfo();
		customerDetailsBasicInfo.setAPPLICANTCODE("1234");
		customerDetailsBasicInfo.setPROSPECT_ID("abcd");

		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123l);
		disbursement.setProspectcode("code");
		List<DisbursementStage> disbursementStageList = new ArrayList<>();
		DisbursementStage disbursementStage = new DisbursementStage();
		disbursementStage.setDisbursementkey(123L);
		disbursementStageList.add(disbursementStage);

		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt())).thenReturn(disbursement);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(Mockito.anyLong(), Mockito.anyString(), Mockito.anyInt())).thenReturn(disbursementStageList);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);

		CustomerDetailsResponseBean actualResponse = lmsApiIntegrationServiceImpl.getCustomerDetails("1234", customerDetailsRequestBean, headers);
		assertEquals("SUCCESS",actualResponse.getMessage());
	}
	
	@Test
	public void saveCreateCustomerDetailsTest_Failure() {
		ApplicationInformationBean applicationInformationBean = new ApplicationInformationBean();
		LmsBusinessDate lmsBusinessDate = new LmsBusinessDate();
		lmsBusinessDate.setLmsblockedflag(true);
		when(lmsBusinessDateRepository.findByIsactive(any())).thenReturn(lmsBusinessDate);
		assertThrows(VridhiIntegrationServiceException.class, () -> {
			lmsApiIntegrationServiceImpl.saveCreateCustomerDetails(applicationInformationBean, headers);
		});
	}
	
	@Test
	public void saveCreateCustomerDetailsTest_Failure2() {
		ApplicationInformationBean applicationInformationBean = new ApplicationInformationBean();
		applicationInformationBean.setCustId("1223224234234");
		applicationInformationBean.setApplicationId("1223");
		LmsBusinessDate lmsBusinessDate = new LmsBusinessDate();
		lmsBusinessDate.setLmsblockedflag(false);
		Disbursement disbursement = new Disbursement();
		disbursement.setProspectcode("abc");
		String response = "{\n" +
				"    \"STATUS\": \"S\",\n" +
				"    \"MESSAGE\": \"SUCCESS\",\n" +
				"    \"PERSONALINFO\": [\n" +
				"        {\n" +
				"            \"APPLICANTCODE\": \"79876\",\n" +
				"            \"APPLICANTID\": \"1000000023\",\n" +
				"            \"APPLICANTTYPE\": \"1\",\n" +
				"            \"CREATEDBY\": \"CODE\",\n" +
				"            \"TITLE\": \"CRM\",\n" +
				"            \"FIRSTNAME\": \"TEST\",\n" +
				"            \"MIDDLENAME\": \"TEST\",\n" +
				"            \"LASTNAME\": \"TEST\",\n" +
				"            \"CLUSTERVAL\": \"PIN000755\"\n" +
				"        }\n" +
				"    ],\n" +
				"    \"RES_ADDRESS\": [\n" +
				"        {\n" +
				"            \"ADDRESSID\": \"907\",\n" +
				"            \"APPLICANTID\": \"CN0000000000605\",\n" +
				"            \"APPLICANTTYPE\": \"1\",\n" +
				"            \"ADDRESSTYPE\": \"2\",\n" +
				"            \"BUILDINGNAME\": \"TEST\",\n" +
				"            \"FLOORNO\": \"6\",\n" +
				"            \"FLATNO\": \"100024\",\n" +
				"            \"CITY\": \"TEST\",\n" +
				"            \"LOCALITY\": \"TEST\",\n" +
				"            \"LANDMARK\": \"TEST\",\n" +
				"            \"CITYNAME\": \"TEST\",\n" +
				"            \"STATE\": \"TEST\",\n" +
				"            \"STATENAME\": \"TEST\",\n" +
				"            \"PINCODE\": \"319066\",\n" +
				"            \"ZIPCODE\": \"7890\",\n" +
				"            \"DESTINATIONADDRESS\": \"TEST\",\n" +
				"            \"MAILINGADDRESS\": \"TEST\"\n" +
				"        }\n" +
				"    ],\n" +
				"    \"PER_ADDRESS\": [\n" +
				"        {\n" +
				"            \"ADDRESSID\": \"907\",\n" +
				"            \"APPLICANTID\": \"CN0000000000605\",\n" +
				"            \"APPLICANTTYPE\": \"1\",\n" +
				"            \"ADDRESSTYPE\": \"2\",\n" +
				"            \"BUILDINGNAME\": \"TEST\",\n" +
				"            \"FLOORNO\": \"6\",\n" +
				"            \"FLATNO\": \"100024\",\n" +
				"            \"CITY\": \"TEST\",\n" +
				"            \"LOCALITY\": \"TEST\",\n" +
				"            \"LANDMARK\": \"TEST\",\n" +
				"            \"CITYNAME\": \"TEST\",\n" +
				"            \"STATE\": \"TEST\",\n" +
				"            \"STATENAME\": \"TEST\",\n" +
				"            \"PINCODE\": \"319066\",\n" +
				"            \"ZIPCODE\": \"7890\",\n" +
				"            \"DESTINATIONADDRESS\": \"TEST\",\n" +
				"            \"MAILINGADDRESS\": \"TEST\"\n" +
				"        }\n" +
				"    ],\n" +
				"    \"OFF_ADDRESS\": [\n" +
				"        {\n" +
				"            \"ADDRESSID\": \"907\",\n" +
				"            \"APPLICANTID\": \"CN0000000000605\",\n" +
				"            \"APPLICANTTYPE\": \"1\",\n" +
				"            \"ADDRESSTYPE\": \"2\",\n" +
				"            \"BUILDINGNAME\": \"TEST\",\n" +
				"            \"FLOORNO\": \"6\",\n" +
				"            \"FLATNO\": \"100024\",\n" +
				"            \"CITY\": \"TEST\",\n" +
				"            \"LOCALITY\": \"TEST\",\n" +
				"            \"LANDMARK\": \"TEST\",\n" +
				"            \"CITYNAME\": \"TEST\",\n" +
				"            \"STATE\": \"TEST\",\n" +
				"            \"STATENAME\": \"TEST\",\n" +
				"            \"PINCODE\": \"319066\",\n" +
				"            \"ZIPCODE\": \"7890\",\n" +
				"            \"DESTINATIONADDRESS\": \"TEST\",\n" +
				"            \"MAILINGADDRESS\": \"TEST\"\n" +
				"        }\n" +
				"    ]\n" +
				"}";
		when(lmsBusinessDateRepository.findByIsactive(any())).thenReturn(lmsBusinessDate);
		when(disbursementRespository.findByApplicationkeyAndIsactive(any(), any())).thenReturn(disbursement);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		assertThrows(VridhiIntegrationServiceException.class, () -> {
			lmsApiIntegrationServiceImpl.saveCreateCustomerDetails(applicationInformationBean, headers);
		});

	}
	
	@Test
	public void saveCreateCustomerDetailsTest() {
		Gson gson = new Gson();
		String json = "{\n"
				+ "    \"applicationId\": \"22423999631\",\n"
				+ "    \"custId\": \"88932711773348423\",\n"
				+ "    \"stage\": \"\",\n"
				+ "    \"locationInfo\": {\n"
				+ "        \"ipAddress\": \"10.1.6.219\",\n"
				+ "        \"latitude\": \"28.6127356\",\n"
				+ "        \"longitude\": \"77.3877269\"\n"
				+ "    },\n"
				+ "    \"demographicInformation\": {\n"
				+ "        \"name\": {\n"
				+ "            \"firstName\": \"firstname\",\n"
				+ "            \"middleName\": null,\n"
				+ "            \"lastName\": \"lastName\"\n"
				+ "        },\n"
				+ "        \"phoneNumber\": \"9876567283\",\n"
				+ "        \"dateOfBirth\": \"1998-03-31\",\n"
				+ "        \"gender\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"M\",\n"
				+ "            \"value\": \"Male\"\n"
				+ "        },\n"
				+ "        \"maritalStatus\": {\n"
				+ "            \"key\": 1,\n"
				+ "            \"code\": \"S\",\n"
				+ "            \"value\": \"Single\"\n"
				+ "        },\n"
				+ "        \"personalPanNumber\": \"BJMPO8767J\",\n"
				+ "        \"nameAsPerPan\": \"\",\n"
				+ "        \"fatherName\": {\n"
				+ "            \"firstName\": \"father firstname\",\n"
				+ "            \"middleName\": null,\n"
				+ "            \"lastName\": \"father lastName\"\n"
				+ "        }\n"
				+ "    },\n"
				+ "    \"addressInfo\": [\n"
				+ "        {\n"
				+ "            \"addressKey\": 2,\n"
				+ "            \"addressType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"CURRENT\",\n"
				+ "                \"value\": \"Office\"\n"
				+ "            },\n"
				+ "            \"addressLine1\": \"addressLine1\",\n"
				+ "            \"addressLine2\": \"addressLine2\",\n"
				+ "            \"pincode\": \"143001\",\n"
				+ "            \"city\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"2127\",\n"
				+ "                \"value\": \"\"\n"
				+ "            },\n"
				+ "            \"state\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"PB\",\n"
				+ "                \"value\": \"\"\n"
				+ "            },\n"
				+ "            \"country\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"IND\",\n"
				+ "                \"value\": \"India\"\n"
				+ "            },\n"
				+ "            \"addressSource\": \"JOURNEY\",\n"
				+ "            \"residenceType\": {\n"
				+ "                \"key\": 1,\n"
				+ "                \"code\": \"RENTED\",\n"
				+ "                \"value\": \"Own\"\n"
				+ "            },\n"
				+ "            \"yearsAtAdd\": \"10\",\n"
				+ "            \"monthsAtAdd\": \"2\"\n"
				+ "        }\n"
				+ "    ],\n"
				+ "    \"productInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"HL\",\n"
				+ "        \"value\": \"\"\n"
				+ "    },\n"
				+ "    \"businessInfo\": {\n"
				+ "        \"key\": 1,\n"
				+ "        \"code\": \"SAL\",\n"
				+ "        \"value\": \"\"\n"
				+ "    }\n"
				+ "}";
		ApplicationInformationBean applicationInformationBean = gson.fromJson(json, ApplicationInformationBean.class);
//		applicationInformationBean.setCustId("1223224234234");
//		applicationInformationBean.setApplicationId("1223");
//		Reference reference = new Reference();
//		reference.setCode("abc");
//		applicationInformationBean.setBusinessInfo(reference);
//		applicationInformationBean.setProductInfo(reference);
//		List<AddressInfo> addressInfoList = new ArrayList<>();
//		AddressInfo addressInfo = new AddressInfo();
//		addressInfo.setAddressLine1("abc");
//		addressInfo.setAddressType(reference);
//		addressInfo.setState(reference);
//		addressInfo.setCity(reference);
//		addressInfoList.add(addressInfo);
//		applicationInformationBean.setAddressInfo(addressInfoList);
//		
//		DemographicInformation demographicInformation = new DemographicInformation();
//		demographicInformation.setGender(reference);
//		demographicInformation.setMaritalStatus(reference);
//		demographicInformation.setDateOfBirth("2000-11-11");
//		demographicInformation.setPersonalPanNumber("abc");
//		
//		Name name = new Name();
//		name.setFirstName("first");
//		name.setLastName("first");
//		demographicInformation.setName(name);
//		demographicInformation.setFatherName(name);
//		applicationInformationBean.setDemographicInformation(demographicInformation);
//		LocationInfo locationInfo = new LocationInfo();
//		locationInfo.setLatitude("abc");
//		locationInfo.setIpAddress("abc");
//		locationInfo.setLongitude("abc");
//		applicationInformationBean.setLocationInfo(locationInfo);
		LmsBusinessDate lmsBusinessDate = new LmsBusinessDate();
		lmsBusinessDate.setLmsblockedflag(false);
		Disbursement disbursement = new Disbursement();
		disbursement.setProspectcode("abc");
		String response = "{\"STATUS\":\"F\",\"MESSAGE\":\"APPLICANT CODE DOES NOT EXIST\"}";
		QmConstitution qmConstitution = new QmConstitution();
		qmConstitution.setLmskey("abc");
		QmCustEntityType custEntityType = new QmCustEntityType();
		custEntityType.setLmskey("abc");
		QmGender genderModelBean = new QmGender();
		genderModelBean.setLmskey("abc");
		QmMaritalStatus maritalStatus = new QmMaritalStatus();
		maritalStatus.setLmskey("abc");
		QmAddressType addressType = new QmAddressType();
		addressType.setLmskey("abc");
		QmCityMaster cityMaster = new QmCityMaster();
		cityMaster.setLmskey("abc");
		QmStateMaster stateMaster = new QmStateMaster();
		stateMaster.setLmskey("abc");
		when(lmsBusinessDateRepository.findByIsactive(any())).thenReturn(lmsBusinessDate);
		when(disbursementRespository.findByApplicationkeyAndIsactive(any(), any())).thenReturn(disbursement);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		when(qmConstitutionRepository.findByLoscodeAndIsactive(Mockito.any(), Mockito.any())).thenReturn(qmConstitution);
		when(qmCustEntityTypeRepository.findByLoscodeAndIsactive(Mockito.anyString(), Mockito.anyInt())).thenReturn(custEntityType);
		when(qmGenderRepository.findByLoscodeAndIsactive(any(), any())).thenReturn(genderModelBean);
		when(qmMaritalStatusRepository.findByLoscodeAndIsactive(any(), any())).thenReturn(maritalStatus);
		when(qmAddressTypeRepository.findByLoscodeAndIsactive(any(), any())).thenReturn(addressType);
		when(qmCityMasterRepository.findByLoscodeAndIsactive(any(), any())).thenReturn(cityMaster);
		when(qmStateMasterRepository.findByLoscodeAndIsactive(any(), any())).thenReturn(stateMaster);
		lmsApiIntegrationServiceImpl.saveCreateCustomerDetails(applicationInformationBean, headers);

	}
	
	@Test
	public void testInitiateVridhiDisbursement() {
		String jsonString= "{ \"applicationId\": \"67567567456\", \"custId\": \"8893271136\", \"stage\": \"\", \"locationInfo\": { \"ipAddress\": \"10.1.6.219\", \"latitude\": \"28.6127356\", \"longitude\": \"77.3877269\" }, \"customerBasicInfos\": " +
				"[ { \"demographicInformation\": { \"custId\": \"8893271136\", \"appAttrbKey\": \"12345\", \"name\": { \"firstName\": \"firstname\", \"middleName\": null, \"lastName\": \"lastName\" }, " +
				"\"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], " +
				"\"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, \"personalPanNumber\": \"AJMOT8767N\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname1\", \"middleName\": null, \"lastName\": \"lastName\" }," +
				" \"applicantType\": { \"key\": 1, \"code\": \"1\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\":" +
				" { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, " +
				"{ \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] }, { \"demographicInformation\": { \"custId\": \"562502\", \"appAttrbKey\": \"123456\", \"name\": { \"firstName\": \"firstname2\", " +
				"\"middleName\": null, \"lastName\": \"lastName\" }, \"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], \"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, " +
				"\"personalPanNumber\": \"AJMOT8767P\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname3\", \"middleName\": null, \"lastName\": \"lastName\" }, \"applicantType\": { \"key\": 1, \"code\": \"2\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": " +
				"\"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\"," +
				" \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", " +
				"\"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\"," +
				" \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] } ], \"productInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"businessInfo\": " +
				"{ \"key\": 1, \"code\": \"SAL\", \"value\": \"\" }, \"productTypeInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"productSubTypeInfo\": { \"key\": 1, \"code\": \"PLOTPURCHASEPLUSCONST\", \"value\": \"\" }, \"schemeType\": " +
				"{ \"key\": 1, \"code\": \"HL360\", \"value\": \"\" }, \"branchInfo\": { \"key\": 1, \"code\": \"3094\", \"value\": \"\" }, \"loanInformation\": { \"requestedLoanAmount\": \"200000.0\", \"sanctionLoanAmount\": \"200000.0\", \"tenure\": \"36\", \"roi\": \"15\", \"dueDay\": \"5\", \"spread\": \"3\", \"baseRateType\": { \"key\": 1, \"code\": \"MCLR\", \"value\": \"\" }, " +
				"\"repaymentMode\": { \"key\": 1, \"code\": \"CHEQUE\", \"value\": \"\" } }, \"bankDetails\": [ { \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"REPAYMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, " +
				"{ \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, { \"appAttrbKey\": 123456, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": " +
				"{ \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" } ], \"assetDetials\": [ { \"propertyId\": \"453453453\", \"assetCategory\": { \"key\": 1, \"code\": \"RESIDENTIAL\", \"value\": \"\" }, \"propertyType\": { \"key\": 1, \"code\": \"BUNGLOW\", \"value\": \"\" }, \"propertyUsage\": { \"key\": 1, \"code\": \"VACANT\", \"value\": \"\" }," +
				" \"estimateValAmount\": \"1000000\", \"assetCost\": \"1200000\", \"assetAddress\": { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } } ], \"trancheInfo\": { \"tranchKey\": 123, \"finalDisbursal\": true, \"grossTrancheDisbursalAmount\": \"200000\", \"preEmiAsCharge\": true, \"principleRecoveryFlag\": true, \"disbursalDate\": \"2024-04-11\" } }";
		JSONObject jsonObject=new JSONObject(jsonString);

		Disbursement disbursment=new Disbursement();
		disbursment.setApplicationkey(67567567456l);
		disbursment.setDisbursementkey(1L);
		disbursment.setProspectcode("123");

		String authtoken = "token";

		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),anyInt())).thenReturn(disbursment);
		List<DisbursementStage> disbStageList=new ArrayList<>();
		DisbursementStage disbStage=new DisbursementStage();
		disbStage.setStatus("S");
		disbStage.setStatusmessage("Success");
		disbStageList.add(disbStage);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(anyLong(),anyString(),anyInt())).thenReturn(disbStageList);
		String lmsResponse="{ \"STATUS\": \"S\", \"MESSAGE\": \"SUCCESS\", \"DISBURAL_DETAILS\": [ { \"LOANCHARGEID\": 1000006053, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 400000, \"CHARGENAME\": \"Disbursal Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000003 }, " +
				"{ \"LOANCHARGEID\": 1000006046, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 0, \"CHARGENAME\": \"Upfront Interest Pre-D\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000102 }, { \"LOANCHARGEID\": 1000006055, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 1320, \"CHARGENAME\": \"Excess Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000104 }, " +
				"{ \"LOANCHARGEID\": 1000006049, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Processing Fee Pre-D\", \"DISBURSAL_ID\": 1000000233, " +
				"\"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000111 }, { \"LOANCHARGEID\": 1000006047, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 2500, \"CHARGENAME\": \"IMD\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000120 }, { \"LOANCHARGEID\": 1000006054, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 40000," +
				" \"CHARGENAME\": \"INSURANCE - TATA AIG INSURANCE\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100314 }, { \"LOANCHARGEID\": 1000006048," +
				" \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Technical Fee\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100319 } ] }";
		when(lmsApiHelper.callLmsApi(anyString(), anyString())).thenReturn(lmsResponse);
		when(mongoDBRepository.insertMongoDB(any(), anyString(),
				anyString())).thenReturn("saved");
		List<Tranche> trancheDetails=new ArrayList<>();
		Tranche tranche =new Tranche();
		tranche.setTrancheDetKey(1l);
		trancheDetails.add(tranche);
		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(),anyInt())).thenReturn(trancheDetails);

		List<Beneficiary> benefitaryDetails=new ArrayList<>();
		Beneficiary beneficiary=new Beneficiary();
		beneficiary.setBeneficiaryDetKey(1l);
		beneficiary.setAppAttrbKey(12345l);
		beneficiary.setBeneficiaryType("APPLICANT");
		benefitaryDetails.add(beneficiary);
		when(beneficiaryDetailsRepository
				.findByTrancheDetKeyAndIsActive(anyLong(), anyInt())).thenReturn(benefitaryDetails);


		QmThirdPartyType thirdPartyType=new QmThirdPartyType();
		thirdPartyType.setLmskey("1");
		when(qmThirdPartyTypeRepository.findByLoscodeAndIsactive(anyString(), anyInt())).thenReturn(thirdPartyType);
		QmInstrumentType qmInstrumentType=new QmInstrumentType();
		qmInstrumentType.setLmskey("1");
		when(qmInstrumentTypeRepository
				.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmInstrumentType);
		QmApplicantType applicantType=new QmApplicantType();
		applicantType.setLmskey("1");
		when( qmApplicantTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(applicantType);

		QmGender qmGender=new QmGender();
		when(qmGenderRepository.findByLoscodeAndIsactive(any()
				,	anyInt())).thenReturn(qmGender);
		QmMaritalStatus qmMaritalStatus=new QmMaritalStatus();
		qmMaritalStatus.setLmskey("1");
		when(qmMaritalStatusRepository.findByLoscodeAndIsactive(
				any(),anyInt())).thenReturn(qmMaritalStatus);
		QmAccountType accountType=new QmAccountType();
		accountType.setLmskey("1");
		when(qmAccountTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(accountType);
		QmConstitution qmConst=new QmConstitution();
		qmConst.setLmskey("1");
		when(qmConstitutionRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmConst);

		QmCustEntityType qmCust=new QmCustEntityType();
		qmCust.setLmskey("1");
		when(qmCustEntityTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCust);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),
				anyInt())).thenReturn(disbursment);
		QmProduct qmProd =new QmProduct();

		qmProd.setLmskey("1");
		when(qmProductRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmProd);
		QmPurposeOfLoan qmPurpose=new QmPurposeOfLoan();
		//when(qmPurposeOfLoanRepository.findByLoscodeAndLmskeyAndIsactive(any(),anyInt())).thenReturn(qmPurpose);
		QmGeo qmGeo=new QmGeo();
		qmGeo.setLmskey("1");
		when(qmGeoRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmGeo);
		QmCityMaster qmCity=new QmCityMaster();
		qmCity.setLmskey("1");

		when(qmCityMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCity);
		QmStateMaster qmState=new QmStateMaster();
		qmState.setLmskey("1");
		when(qmStateMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmState);
		QmResiType qmResiType=new QmResiType();
		qmResiType.setLmskey("1");
		when(qmResiTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmResiType);


		QmAssetCategory assetCategory=new QmAssetCategory();
		when(qmAssetCategoryRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(assetCategory);
		QmPropertyType propertyType = new QmPropertyType();

		when(qmPropertyTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(propertyType);
		QmConstructionStatus constStatus = new QmConstructionStatus();
		when(qmConstructionStatusRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(constStatus);

		when(qmPurposeOfLoanRepository.findByLoscodeAndQmproductlmskeyAndIsactive(
				anyString(), anyString(),
				anyInt())).thenReturn(qmPurpose);
		QmBaseRateType qmBaseRateType = new QmBaseRateType();
		when(qmBaseRateTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmBaseRateType);

		QmRepaymentMode repaymentMode = new QmRepaymentMode();
		when(qmRepaymentModeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(repaymentMode);

		when(disbursementStageRepository
				.findByDisbursementkeyAndApinameAndIsactive(anyLong(),
						anyString(), anyInt())).thenReturn(disbStageList);
		when(disbursementStageRepository.saveAndFlush(any())).thenReturn(disbStage);
		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(), anyInt())).thenReturn(trancheDetails);
		LmsBusinessDate lmsBusinessDate = new LmsBusinessDate();
		lmsBusinessDate.setLmsblockedflag(false);
		when(lmsBusinessDateRepository.findByIsactive(anyInt())).thenReturn(lmsBusinessDate);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndStatusAndIsactive(anyLong(), anyString(), anyString(), anyInt())).thenReturn(disbStageList);
		List<ExternalApiMongodata> apiMongodatas = new ArrayList<>();
		ExternalApiMongodata apiMongodata = new ExternalApiMongodata();
		apiMongodatas.add(apiMongodata);
		when(mongoDBRepository.fetchObjectByApplicationIdAndLosIdentifierAndLmsApiName(any(), any(), any(), any(),
				any())).thenReturn(apiMongodatas);
		lmsApiIntegrationServiceImpl.initiateVridhiDisbursement(jsonObject, authtoken);
//		verify(disbursementStageRepository,times(1)).save(any());
	}
	
	@Test
	public void testInitiateVridhiDisbursement_BeneficiaryType2() {
		String jsonString= "{ \"applicationId\": \"67567567456\", \"custId\": \"8893271136\",\"oldCustId\": \"8893271137\",\"customerSwapFlag\": false, \"stage\": \"\", \"locationInfo\": { \"ipAddress\": \"10.1.6.219\", \"latitude\": \"28.6127356\", \"longitude\": \"77.3877269\" }, \"customerBasicInfos\": " +
				"[ { \"demographicInformation\": { \"custId\": \"8893271136\", \"appAttrbKey\": \"12345\", \"name\": { \"firstName\": \"firstname\", \"middleName\": null, \"lastName\": \"lastName\" }, " +
				"\"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], " +
				"\"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, \"personalPanNumber\": \"AJMOT8767N\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname1\", \"middleName\": null, \"lastName\": \"lastName\" }," +
				" \"applicantType\": { \"key\": 1, \"code\": \"1\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\":" +
				" { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, " +
				"{ \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] }, { \"demographicInformation\": { \"custId\": \"562502\", \"appAttrbKey\": \"123456\", \"name\": { \"firstName\": \"firstname2\", " +
				"\"middleName\": null, \"lastName\": \"lastName\" }, \"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], \"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, " +
				"\"personalPanNumber\": \"AJMOT8767P\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname3\", \"middleName\": null, \"lastName\": \"lastName\" }, \"applicantType\": { \"key\": 1, \"code\": \"2\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": " +
				"\"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\"," +
				" \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", " +
				"\"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\"," +
				" \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] } ], \"productInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"businessInfo\": " +
				"{ \"key\": 1, \"code\": \"SAL\", \"value\": \"\" }, \"productTypeInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"productSubTypeInfo\": { \"key\": 1, \"code\": \"PLOTPURCHASEPLUSCONST\", \"value\": \"\" }, \"schemeType\": " +
				"{ \"key\": 1, \"code\": \"HL360\", \"value\": \"\" }, \"branchInfo\": { \"key\": 1, \"code\": \"3094\", \"value\": \"\" }, \"loanInformation\": { \"requestedLoanAmount\": \"200000.0\", \"sanctionLoanAmount\": \"200000.0\", \"tenure\": \"36\", \"roi\": \"15\", \"dueDay\": \"5\", \"spread\": \"3\", \"baseRateType\": { \"key\": 1, \"code\": \"MCLR\", \"value\": \"\" }, " +
				"\"repaymentMode\": { \"key\": 1, \"code\": \"CHEQUE\", \"value\": \"\" } }, \"bankDetails\": [ { \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"REPAYMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, " +
				"{ \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, { \"appAttrbKey\": 123456, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": " +
				"{ \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" } ], \"assetDetials\": [ { \"propertyId\": \"453453453\", \"assetCategory\": { \"key\": 1, \"code\": \"RESIDENTIAL\", \"value\": \"\" }, \"propertyType\": { \"key\": 1, \"code\": \"BUNGLOW\", \"value\": \"\" }, \"propertyUsage\": { \"key\": 1, \"code\": \"VACANT\", \"value\": \"\" }," +
				" \"estimateValAmount\": \"1000000\", \"marketValue\":1, \"assetCost\": \"1200000\", \"assetAddress\": { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } } ], \"trancheInfo\": { \"tranchKey\": 123, \"finalDisbursal\": true, \"grossTrancheDisbursalAmount\": \"200000\", \"preEmiAsCharge\": true, \"principleRecoveryFlag\": true, \"disbursalDate\": \"2024-04-11\" } }";
		JSONObject jsonObject=new JSONObject(jsonString);
		Disbursement disbursment=new Disbursement();
		disbursment.setApplicationkey(67567567456l);
		disbursment.setProspectcode("123");
		disbursment.setDisbursementkey(1L);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),anyInt())).thenReturn(disbursment);
		List<DisbursementStage> disbStageList=new ArrayList<>();
		DisbursementStage disbStage=new DisbursementStage();
		disbStage.setStatus("S");
		disbStage.setStatusmessage("Success");
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(anyLong(),anyString(),anyInt())).thenReturn(disbStageList);
		String lmsResponse="{ \"STATUS\": \"S\", \"MESSAGE\": \"SUCCESS\", \"DISBURAL_DETAILS\": [ { \"LOANCHARGEID\": 1000006053, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 400000, \"CHARGENAME\": \"Disbursal Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000003 }, " +
				"{ \"LOANCHARGEID\": 1000006046, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 0, \"CHARGENAME\": \"Upfront Interest Pre-D\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000102 }, { \"LOANCHARGEID\": 1000006055, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 1320, \"CHARGENAME\": \"Excess Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000104 }, " +
				"{ \"LOANCHARGEID\": 1000006049, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Processing Fee Pre-D\", \"DISBURSAL_ID\": 1000000233, " +
				"\"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000111 }, { \"LOANCHARGEID\": 1000006047, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 2500, \"CHARGENAME\": \"IMD\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000120 }, { \"LOANCHARGEID\": 1000006054, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 40000," +
				" \"CHARGENAME\": \"INSURANCE - TATA AIG INSURANCE\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100314 }, { \"LOANCHARGEID\": 1000006048," +
				" \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Technical Fee\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100319 } ] }";
		when(lmsApiHelper.callLmsApi(anyString(), anyString())).thenReturn(lmsResponse);
		when(mongoDBRepository.insertMongoDB(any(), anyString(),
				anyString())).thenReturn("saved");
		List<Tranche> trancheDetails=new ArrayList<>();
		Tranche tranche =new Tranche();
		tranche.setTrancheDetKey(1l);
		trancheDetails.add(tranche);
		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(),anyInt())).thenReturn(trancheDetails);

		List<Beneficiary> benefitaryDetails=new ArrayList<>();
		Beneficiary beneficiary=new Beneficiary();
		beneficiary.setBeneficiaryDetKey(1l);
		beneficiary.setAppAttrbKey(12345l);
		beneficiary.setBeneficiaryType("CO-APPLICANT");
		benefitaryDetails.add(beneficiary);
		when(beneficiaryDetailsRepository
				.findByTrancheDetKeyAndIsActive(anyLong(), anyInt())).thenReturn(benefitaryDetails);


		QmThirdPartyType thirdPartyType=new QmThirdPartyType();
		thirdPartyType.setLmskey("1");
		when(qmThirdPartyTypeRepository.findByLoscodeAndIsactive(anyString(), anyInt())).thenReturn(thirdPartyType);
		QmInstrumentType qmInstrumentType=new QmInstrumentType();
		qmInstrumentType.setLmskey("1");
		when(qmInstrumentTypeRepository
				.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmInstrumentType);
		QmApplicantType applicantType=new QmApplicantType();
		applicantType.setLmskey("1");
		when( qmApplicantTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(applicantType);

		QmGender qmGender=new QmGender();
		when(qmGenderRepository.findByLoscodeAndIsactive(any()
				,	anyInt())).thenReturn(qmGender);
		QmMaritalStatus qmMaritalStatus=new QmMaritalStatus();
		qmMaritalStatus.setLmskey("1");
		when(qmMaritalStatusRepository.findByLoscodeAndIsactive(
				any(),anyInt())).thenReturn(qmMaritalStatus);
		QmAccountType accountType=new QmAccountType();
		accountType.setLmskey("1");
		when(qmAccountTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(accountType);

		QmConstitution qmConst=new QmConstitution();
		qmConst.setLmskey("1");
		when(qmConstitutionRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmConst);

		QmCustEntityType qmCust=new QmCustEntityType();
		qmCust.setLmskey("1");
		when(qmCustEntityTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCust);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),
				anyInt())).thenReturn(disbursment);
		QmProduct qmProd =new QmProduct();

		qmProd.setLmskey("1");
		when(qmProductRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmProd);
		QmPurposeOfLoan qmPurpose=new QmPurposeOfLoan();
		//when(qmPurposeOfLoanRepository.findByLoscodeAndLmskeyAndIsactive(any(),anyInt())).thenReturn(qmPurpose);
		QmGeo qmGeo=new QmGeo();
		qmGeo.setLmskey("1");
		when(qmGeoRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmGeo);
		QmCityMaster qmCity=new QmCityMaster();
		qmCity.setLmskey("1");

		when(qmCityMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCity);
		QmStateMaster qmState=new QmStateMaster();
		qmState.setLmskey("1");
		when(qmStateMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmState);
		QmResiType qmResiType=new QmResiType();
		qmResiType.setLmskey("1");
		when(qmResiTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmResiType);


		QmAssetCategory assetCategory=new QmAssetCategory();
		when(qmAssetCategoryRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(assetCategory);
		QmPropertyType propertyType = new QmPropertyType();

		when(qmPropertyTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(propertyType);
		QmConstructionStatus constStatus = new QmConstructionStatus();
		when(qmConstructionStatusRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(constStatus);

		when(qmPurposeOfLoanRepository.findByLoscodeAndQmproductlmskeyAndIsactive(
				anyString(), anyString(),
				anyInt())).thenReturn(qmPurpose);
		QmBaseRateType qmBaseRateType = new QmBaseRateType();
		when(qmBaseRateTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmBaseRateType);

		QmRepaymentMode repaymentMode = new QmRepaymentMode();
		when(qmRepaymentModeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(repaymentMode);

		when(disbursementStageRepository
				.findByDisbursementkeyAndApinameAndIsactive(anyLong(),
						anyString(), anyInt())).thenReturn(disbStageList);
		when(disbursementStageRepository.saveAndFlush(any())).thenReturn(disbStage);
		QmAddressType qmAddressType=new QmAddressType();
		qmAddressType.setLmskey("1");
		when(qmAddressTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(qmAddressType);
		List<ExternalApiMongodata> apiMongodatas = new ArrayList<>();
		ExternalApiMongodata apiMongodata = new ExternalApiMongodata();
		apiMongodatas.add(apiMongodata);
		when(mongoDBRepository.fetchObjectByApplicationIdAndLosIdentifierAndLmsApiName(any(), any(), any(), any(),
				any())).thenReturn(apiMongodatas);
		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
			anyString(), anyInt())).thenReturn(trancheDetails);
		LmsBusinessDate lmsBusinessDate = new LmsBusinessDate();
		lmsBusinessDate.setLmsblockedflag(false);
		when(lmsBusinessDateRepository.findByIsactive(anyInt())).thenReturn(lmsBusinessDate);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndStatusAndIsactive(anyLong(), anyString(), anyString(), anyInt())).thenReturn(disbStageList);
		lmsApiIntegrationServiceImpl.initiateVridhiDisbursement(jsonObject, "test");
	}
	@Test
	public void testInitiateVridhiDisbursement_BeneficiaryType3() {
		String jsonString= "{ \"applicationId\": \"67567567456\", \"custId\": \"8893271136\", \"stage\": \"\", \"locationInfo\": { \"ipAddress\": \"10.1.6.219\", \"latitude\": \"28.6127356\", \"longitude\": \"77.3877269\" }, \"customerBasicInfos\": " +
				"[ { \"demographicInformation\": { \"custId\": \"8893271136\", \"appAttrbKey\": \"12345\", \"name\": { \"firstName\": \"firstname\", \"middleName\": null, \"lastName\": \"lastName\" }, " +
				"\"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], " +
				"\"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, \"personalPanNumber\": \"AJMOT8767N\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname1\", \"middleName\": null, \"lastName\": \"lastName\" }," +
				" \"applicantType\": { \"key\": 1, \"code\": \"1\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\":" +
				" { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, " +
				"{ \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] }, { \"demographicInformation\": { \"custId\": \"562502\", \"appAttrbKey\": \"123456\", \"name\": { \"firstName\": \"firstname2\", " +
				"\"middleName\": null, \"lastName\": \"lastName\" }, \"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], \"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, " +
				"\"personalPanNumber\": \"AJMOT8767P\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname3\", \"middleName\": null, \"lastName\": \"lastName\" }, \"applicantType\": { \"key\": 1, \"code\": \"2\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": " +
				"\"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\"," +
				" \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", " +
				"\"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\"," +
				" \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] } ], \"productInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"businessInfo\": " +
				"{ \"key\": 1, \"code\": \"SAL\", \"value\": \"\" }, \"productTypeInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"productSubTypeInfo\": { \"key\": 1, \"code\": \"PLOTPURCHASEPLUSCONST\", \"value\": \"\" }, \"schemeType\": " +
				"{ \"key\": 1, \"code\": \"HL360\", \"value\": \"\" }, \"branchInfo\": { \"key\": 1, \"code\": \"3094\", \"value\": \"\" }, \"loanInformation\": { \"requestedLoanAmount\": \"200000.0\", \"sanctionLoanAmount\": \"200000.0\", \"tenure\": \"36\", \"roi\": \"15\", \"dueDay\": \"5\", \"spread\": \"3\", \"baseRateType\": { \"key\": 1, \"code\": \"MCLR\", \"value\": \"\" }, " +
				"\"repaymentMode\": { \"key\": 1, \"code\": \"CHEQUE\", \"value\": \"\" } }, \"bankDetails\": [ { \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"REPAYMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, " +
				"{ \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, { \"appAttrbKey\": 123456, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": " +
				"{ \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" } ], \"assetDetials\": [ { \"propertyId\": \"453453453\", \"assetCategory\": { \"key\": 1, \"code\": \"RESIDENTIAL\", \"value\": \"\" }, \"propertyType\": { \"key\": 1, \"code\": \"BUNGLOW\", \"value\": \"\" }, \"propertyUsage\": { \"key\": 1, \"code\": \"VACANT\", \"value\": \"\" }," +
				" \"estimateValAmount\": \"1000000\", \"assetCost\": \"1200000\", \"assetAddress\": { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } } ], \"trancheInfo\": { \"tranchKey\": 123, \"finalDisbursal\": true, \"grossTrancheDisbursalAmount\": \"200000\", \"preEmiAsCharge\": true, \"principleRecoveryFlag\": true, \"disbursalDate\": \"2024-04-11\" } }";

		JSONObject jsonObject=new JSONObject(jsonString);

		Disbursement disbursment=new Disbursement();
		disbursment.setApplicationkey(67567567456l);
		disbursment.setProspectcode("123");
		disbursment.setDisbursementkey(1L);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),anyInt())).thenReturn(disbursment);
		List<DisbursementStage> disbStageList=new ArrayList<>();
		DisbursementStage disbStage=new DisbursementStage();
		disbStage.setStatus("S");
		disbStage.setStatusmessage("Success");
		disbStageList.add(disbStage);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(anyLong(),anyString(),anyInt())).thenReturn(disbStageList);
		String lmsResponse="{ \"STATUS\": \"S\", \"MESSAGE\": \"SUCCESS\", \"DISBURAL_DETAILS\": [ { \"LOANCHARGEID\": 1000006053, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 400000, \"CHARGENAME\": \"Disbursal Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000003 }, " +
				"{ \"LOANCHARGEID\": 1000006046, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 0, \"CHARGENAME\": \"Upfront Interest Pre-D\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000102 }, { \"LOANCHARGEID\": 1000006055, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 1320, \"CHARGENAME\": \"Excess Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000104 }, " +
				"{ \"LOANCHARGEID\": 1000006049, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Processing Fee Pre-D\", \"DISBURSAL_ID\": 1000000233, " +
				"\"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000111 }, { \"LOANCHARGEID\": 1000006047, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 2500, \"CHARGENAME\": \"IMD\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000120 }, { \"LOANCHARGEID\": 1000006054, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 40000," +
				" \"CHARGENAME\": \"INSURANCE - TATA AIG INSURANCE\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100314 }, { \"LOANCHARGEID\": 1000006048," +
				" \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Technical Fee\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100319 } ] }";
		when(lmsApiHelper.callLmsApi(anyString(), anyString())).thenReturn(lmsResponse);
		when(mongoDBRepository.insertMongoDB(any(), anyString(),
				anyString())).thenReturn("saved");
		List<Tranche> trancheDetails=new ArrayList<>();
		Tranche tranche =new Tranche();
		tranche.setTrancheDetKey(1l);
		trancheDetails.add(tranche);
		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(),anyInt())).thenReturn(trancheDetails);

		List<Beneficiary> benefitaryDetails=new ArrayList<>();
		Beneficiary beneficiary=new Beneficiary();
		beneficiary.setBeneficiaryDetKey(1l);
		beneficiary.setAppAttrbKey(12345l);
		beneficiary.setBeneficiaryType("COMPANY");
		benefitaryDetails.add(beneficiary);
		when(beneficiaryDetailsRepository
				.findByTrancheDetKeyAndIsActive(anyLong(), anyInt())).thenReturn(benefitaryDetails);


		QmThirdPartyType thirdPartyType=new QmThirdPartyType();
		thirdPartyType.setLmskey("1");
		when(qmThirdPartyTypeRepository.findByLoscodeAndIsactive(anyString(), anyInt())).thenReturn(thirdPartyType);
		QmInstrumentType qmInstrumentType=new QmInstrumentType();
		qmInstrumentType.setLmskey("1");
		when(qmInstrumentTypeRepository
				.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmInstrumentType);
		QmApplicantType applicantType=new QmApplicantType();
		applicantType.setLmskey("1");
		when( qmApplicantTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(applicantType);

		QmGender qmGender=new QmGender();
		when(qmGenderRepository.findByLoscodeAndIsactive(any()
				,	anyInt())).thenReturn(qmGender);
		QmMaritalStatus qmMaritalStatus=new QmMaritalStatus();
		qmMaritalStatus.setLmskey("1");
		when(qmMaritalStatusRepository.findByLoscodeAndIsactive(
				any(),anyInt())).thenReturn(qmMaritalStatus);
		QmAccountType accountType=new QmAccountType();
		accountType.setLmskey("1");
		when(qmAccountTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(accountType);

		QmConstitution qmConst=new QmConstitution();
		qmConst.setLmskey("1");
		when(qmConstitutionRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmConst);

		QmCustEntityType qmCust=new QmCustEntityType();
		qmCust.setLmskey("1");
		when(qmCustEntityTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCust);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),
				anyInt())).thenReturn(disbursment);
		QmProduct qmProd =new QmProduct();

		qmProd.setLmskey("1");
		when(qmProductRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmProd);
		QmPurposeOfLoan qmPurpose=new QmPurposeOfLoan();
		//when(qmPurposeOfLoanRepository.findByLoscodeAndLmskeyAndIsactive(any(),anyInt())).thenReturn(qmPurpose);
		QmGeo qmGeo=new QmGeo();
		qmGeo.setLmskey("1");
		when(qmGeoRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmGeo);
		QmCityMaster qmCity=new QmCityMaster();
		qmCity.setLmskey("1");

		when(qmCityMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCity);
		QmStateMaster qmState=new QmStateMaster();
		qmState.setLmskey("1");
		when(qmStateMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmState);
		QmResiType qmResiType=new QmResiType();
		qmResiType.setLmskey("1");
		when(qmResiTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmResiType);


		QmAssetCategory assetCategory=new QmAssetCategory();
		when(qmAssetCategoryRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(assetCategory);
		QmPropertyType propertyType = new QmPropertyType();

		when(qmPropertyTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(propertyType);
		QmConstructionStatus constStatus = new QmConstructionStatus();
		when(qmConstructionStatusRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(constStatus);

		when(qmPurposeOfLoanRepository.findByLoscodeAndQmproductlmskeyAndIsactive(
				anyString(), anyString(),
				anyInt())).thenReturn(qmPurpose);
		QmBaseRateType qmBaseRateType = new QmBaseRateType();
		when(qmBaseRateTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmBaseRateType);

		QmRepaymentMode repaymentMode = new QmRepaymentMode();
		when(qmRepaymentModeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(repaymentMode);

		when(disbursementStageRepository
				.findByDisbursementkeyAndApinameAndIsactive(anyLong(),
						anyString(), anyInt())).thenReturn(disbStageList);
		when(disbursementStageRepository.saveAndFlush(any())).thenReturn(disbStage);
		QmAddressType qmAddressType=new QmAddressType();
		qmAddressType.setLmskey("1");
		when(qmAddressTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(qmAddressType);
		LmsBusinessDate lmsBusinessDate = new LmsBusinessDate();
		lmsBusinessDate.setLmsblockedflag(false);
		
		List<ExternalApiMongodata> apiMongodatas = new ArrayList<>();
		ExternalApiMongodata apiMongodata = new ExternalApiMongodata();
		apiMongodatas.add(apiMongodata);
		when(mongoDBRepository.fetchObjectByApplicationIdAndLosIdentifierAndLmsApiName(any(), any(), any(), any(),
				any())).thenReturn(apiMongodatas);
		when(lmsBusinessDateRepository.findByIsactive(anyInt())).thenReturn(lmsBusinessDate);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndStatusAndIsactive(anyLong(), anyString(), anyString(), anyInt())).thenReturn(disbStageList);
		lmsApiIntegrationServiceImpl.initiateVridhiDisbursement(jsonObject, "token");
//		verify(disbursementStageRepository,times(1)).save(any());
	}



	@Test
	public void testInitiateVridhiDisbursement_NoApplicantCode() {
		String jsonString= "{ \"applicationId\": \"67567567456\", \"custId\": \"8893271136\", \"stage\": \"\", \"locationInfo\": { \"ipAddress\": \"10.1.6.219\", \"latitude\": \"28.6127356\", \"longitude\": \"77.3877269\" }, \"customerBasicInfos\": " +
				"[ { \"demographicInformation\": { \"custId\": \"8893271136\", \"appAttrbKey\": \"12345\", \"name\": { \"firstName\": \"firstname\", \"middleName\": null, \"lastName\": \"lastName\" }, " +
				"\"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], " +
				"\"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, \"personalPanNumber\": \"AJMOT8767N\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname1\", \"middleName\": null, \"lastName\": \"lastName\" }," +
				" \"applicantType\": { \"key\": 1, \"code\": \"1\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\":" +
				" { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, " +
				"{ \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] }, { \"demographicInformation\": { \"custId\": \"562502\", \"appAttrbKey\": \"123456\", \"name\": { \"firstName\": \"firstname2\", " +
				"\"middleName\": null, \"lastName\": \"lastName\" }, \"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], \"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, " +
				"\"personalPanNumber\": \"AJMOT8767P\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname3\", \"middleName\": null, \"lastName\": \"lastName\" }, \"applicantType\": { \"key\": 1, \"code\": \"\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": " +
				"\"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\"," +
				" \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", " +
				"\"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\"," +
				" \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] } ], \"productInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"businessInfo\": " +
				"{ \"key\": 1, \"code\": \"SAL\", \"value\": \"\" }, \"productTypeInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"productSubTypeInfo\": { \"key\": 1, \"code\": \"PLOTPURCHASEPLUSCONST\", \"value\": \"\" }, \"schemeType\": " +
				"{ \"key\": 1, \"code\": \"HL360\", \"value\": \"\" }, \"branchInfo\": { \"key\": 1, \"code\": \"3094\", \"value\": \"\" }, \"loanInformation\": { \"requestedLoanAmount\": \"200000.0\", \"sanctionLoanAmount\": \"200000.0\", \"tenure\": \"36\", \"roi\": \"15\", \"dueDay\": \"5\", \"spread\": \"3\", \"baseRateType\": { \"key\": 1, \"code\": \"MCLR\", \"value\": \"\" }, " +
				"\"repaymentMode\": { \"key\": 1, \"code\": \"CHEQUE\", \"value\": \"\" } }, \"bankDetails\": [ { \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"REPAYMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, " +
				"{ \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, { \"appAttrbKey\": 123456, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": " +
				"{ \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" } ], \"assetDetials\": [ { \"propertyId\": \"453453453\", \"assetCategory\": { \"key\": 1, \"code\": \"RESIDENTIAL\", \"value\": \"\" }, \"propertyType\": { \"key\": 1, \"code\": \"BUNGLOW\", \"value\": \"\" }, \"propertyUsage\": { \"key\": 1, \"code\": \"VACANT\", \"value\": \"\" }," +
				" \"estimateValAmount\": \"1000000\", \"assetCost\": \"1200000\", \"assetAddress\": { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } } ], \"trancheInfo\": { \"tranchKey\": 123, \"finalDisbursal\": true, \"grossTrancheDisbursalAmount\": \"200000\", \"preEmiAsCharge\": true, \"principleRecoveryFlag\": true, \"disbursalDate\": \"2024-04-11\" } }";

		JSONObject jsonObject=new JSONObject(jsonString);

		Disbursement disbursment=new Disbursement();
		disbursment.setApplicationkey(67567567456l);
		disbursment.setProspectcode("123");
		disbursment.setDisbursementkey(1L);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),anyInt())).thenReturn(disbursment);
		List<DisbursementStage> disbStageList=new ArrayList<>();
		DisbursementStage disbStage=new DisbursementStage();
		disbStage.setStatus("F");
		disbStage.setStatusmessage("Failed");
		disbStageList.add(disbStage);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(anyLong(),anyString(),anyInt())).thenReturn(disbStageList);
		String lmsResponse="{ \"STATUS\": \"F\", \"MESSAGE\": \"ISSUE IN SECTION WHILE VALIDATING DISB_MAKER_BASICINFO DESC: EITHER PROSPECT_CODE DOES NOT EXSISTS OR CHECK LOAN STAGE $\", \"DISBURAL_DETAILS\": \"\" }";
		when(lmsApiHelper.callLmsApi(anyString(), anyString())).thenReturn(lmsResponse);
		when(mongoDBRepository.insertMongoDB(any(), anyString(),
				anyString())).thenReturn("saved");
		List<Tranche> trancheDetails=new ArrayList<>();
		Tranche tranche =new Tranche();
		tranche.setTrancheDetKey(1l);
		trancheDetails.add(tranche);
		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(),anyInt())).thenReturn(trancheDetails);

		List<Beneficiary> benefitaryDetails=new ArrayList<>();
		Beneficiary beneficiary=new Beneficiary();
		beneficiary.setBeneficiaryDetKey(1l);
		beneficiary.setAppAttrbKey(12345l);
		beneficiary.setBeneficiaryType("COMPANY");
		benefitaryDetails.add(beneficiary);
		when(beneficiaryDetailsRepository
				.findByTrancheDetKeyAndIsActive(anyLong(), anyInt())).thenReturn(benefitaryDetails);


		QmThirdPartyType thirdPartyType=new QmThirdPartyType();
		thirdPartyType.setLmskey("1");
		when(qmThirdPartyTypeRepository.findByLoscodeAndIsactive(anyString(), anyInt())).thenReturn(thirdPartyType);
		QmInstrumentType qmInstrumentType=new QmInstrumentType();
		qmInstrumentType.setLmskey("1");
		when(qmInstrumentTypeRepository
				.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmInstrumentType);

		QmGender qmGender=new QmGender();
		when(qmGenderRepository.findByLoscodeAndIsactive(any()
				,	anyInt())).thenReturn(qmGender);
		QmMaritalStatus qmMaritalStatus=new QmMaritalStatus();
		qmMaritalStatus.setLmskey("1");
		when(qmMaritalStatusRepository.findByLoscodeAndIsactive(
				any(),anyInt())).thenReturn(qmMaritalStatus);
		QmAccountType accountType=new QmAccountType();
		accountType.setLmskey("1");
		when(qmAccountTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(accountType);

		QmConstitution qmConst=new QmConstitution();
		qmConst.setLmskey("1");
		when(qmConstitutionRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmConst);

		QmApplicantType applicantType=new QmApplicantType();
		applicantType.setLmskey("1");
		when( qmApplicantTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(applicantType);

		QmCustEntityType qmCust=new QmCustEntityType();
		qmCust.setLmskey("1");
		when(qmCustEntityTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCust);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),
				anyInt())).thenReturn(disbursment);
		QmProduct qmProd =new QmProduct();

		qmProd.setLmskey("1");
		when(qmProductRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmProd);
		QmPurposeOfLoan qmPurpose=new QmPurposeOfLoan();
		//when(qmPurposeOfLoanRepository.findByLoscodeAndLmskeyAndIsactive(any(),anyInt())).thenReturn(qmPurpose);
		QmGeo qmGeo=new QmGeo();
		qmGeo.setLmskey("1");
		when(qmGeoRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmGeo);
		QmCityMaster qmCity=new QmCityMaster();
		qmCity.setLmskey("1");

		when(qmCityMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCity);
		QmStateMaster qmState=new QmStateMaster();
		qmState.setLmskey("1");
		when(qmStateMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmState);
		QmResiType qmResiType=new QmResiType();
		qmResiType.setLmskey("1");
		when(qmResiTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmResiType);


		QmAssetCategory assetCategory=new QmAssetCategory();
		when(qmAssetCategoryRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(assetCategory);
		QmPropertyType propertyType = new QmPropertyType();

		when(qmPropertyTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(propertyType);
		QmConstructionStatus constStatus = new QmConstructionStatus();
		when(qmConstructionStatusRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(constStatus);

		when(qmPurposeOfLoanRepository.findByLoscodeAndQmproductlmskeyAndIsactive(
				anyString(), anyString(),
				anyInt())).thenReturn(qmPurpose);
		QmBaseRateType qmBaseRateType = new QmBaseRateType();
		when(qmBaseRateTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmBaseRateType);

		QmRepaymentMode repaymentMode = new QmRepaymentMode();
		when(qmRepaymentModeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(repaymentMode);

		when(disbursementStageRepository
				.findByDisbursementkeyAndApinameAndIsactive(anyLong(),
						anyString(), anyInt())).thenReturn(disbStageList);
		when(disbursementStageRepository.saveAndFlush(any())).thenReturn(disbStage);
		QmAddressType qmAddressType=new QmAddressType();
		qmAddressType.setLmskey("1");
		when(qmAddressTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(qmAddressType);
		assertThrows(Exception.class,()->lmsApiIntegrationServiceImpl.initiateVridhiDisbursement(jsonObject, "token"));
	}

	@Test
	public void testInitiateVridhiDisbursement_exception() {
		String jsonString= "{ \"applicationId\": \"67567567456\", \"custId\": \"8893271136\", \"stage\": \"\", \"locationInfo\": { \"ipAddress\": \"10.1.6.219\", \"latitude\": \"28.6127356\", \"longitude\": \"77.3877269\" }, \"customerBasicInfos\": " +
				"[ { \"demographicInformation\": { \"custId\": \"8893271136\", \"appAttrbKey\": \"12345\", \"name\": { \"firstName\": \"firstname\", \"middleName\": null, \"lastName\": \"lastName\" }, " +
				"\"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], " +
				"\"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, \"personalPanNumber\": \"AJMOT8767N\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname1\", \"middleName\": null, \"lastName\": \"lastName\" }," +
				" \"applicantType\": { \"key\": 1, \"code\": \"1\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\":" +
				" { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, " +
				"{ \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] }, { \"demographicInformation\": { \"custId\": \"562502\", \"appAttrbKey\": \"123456\", \"name\": { \"firstName\": \"firstname2\", " +
				"\"middleName\": null, \"lastName\": \"lastName\" }, \"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], \"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, " +
				"\"personalPanNumber\": \"AJMOT8767P\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname3\", \"middleName\": null, \"lastName\": \"lastName\" }, \"applicantType\": { \"key\": 1, \"code\": \"2\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": " +
				"\"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\"," +
				" \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", " +
				"\"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\"," +
				" \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] } ], \"productInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"businessInfo\": " +
				"{ \"key\": 1, \"code\": \"SAL\", \"value\": \"\" }, \"productTypeInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"productSubTypeInfo\": { \"key\": 1, \"code\": \"PLOTPURCHASEPLUSCONST\", \"value\": \"\" }, \"schemeType\": " +
				"{ \"key\": 1, \"code\": \"HL360\", \"value\": \"\" }, \"branchInfo\": { \"key\": 1, \"code\": \"3094\", \"value\": \"\" }, \"loanInformation\": { \"requestedLoanAmount\": \"200000.0\", \"sanctionLoanAmount\": \"200000.0\", \"tenure\": \"36\", \"roi\": \"15\", \"dueDay\": \"5\", \"spread\": \"3\", \"baseRateType\": { \"key\": 1, \"code\": \"MCLR\", \"value\": \"\" }, " +
				"\"repaymentMode\": { \"key\": 1, \"code\": \"CHEQUE\", \"value\": \"\" } }, \"bankDetails\": [ { \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"REPAYMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, " +
				"{ \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, { \"appAttrbKey\": 123456, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": " +
				"{ \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" } ], \"assetDetials\": [ { \"propertyId\": \"453453453\", \"assetCategory\": { \"key\": 1, \"code\": \"RESIDENTIAL\", \"value\": \"\" }, \"propertyType\": { \"key\": 1, \"code\": \"BUNGLOW\", \"value\": \"\" }, \"propertyUsage\": { \"key\": 1, \"code\": \"VACANT\", \"value\": \"\" }," +
				" \"estimateValAmount\": \"1000000\", \"assetCost\": \"1200000\", \"assetAddress\": { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } } ], \"trancheInfo\": { \"tranchKey\": 123, \"finalDisbursal\": true, \"grossTrancheDisbursalAmount\": \"200000\", \"preEmiAsCharge\": true, \"principleRecoveryFlag\": true, \"disbursalDate\": \"2024-04-11\" } }";

		JSONObject jsonObject=new JSONObject(jsonString);

		Disbursement disbursment=new Disbursement();
		disbursment.setApplicationkey(67567567456l);
		disbursment.setProspectcode("123");
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),anyInt())).thenReturn(disbursment);
		List<DisbursementStage> disbStageList=new ArrayList<>();
		DisbursementStage disbStage=new DisbursementStage();
		disbStage.setStatus("F");
		disbStage.setStatusmessage("Failed");
		disbStageList.add(disbStage);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(anyLong(),anyString(),anyInt())).thenReturn(disbStageList);
		String lmsResponse="{ \"STATUS\": \"F\", \"MESSAGE\": \"ISSUE IN SECTION WHILE VALIDATING DISB_MAKER_BASICINFO DESC: EITHER PROSPECT_CODE DOES NOT EXSISTS OR CHECK LOAN STAGE $\", \"DISBURAL_DETAILS\": \"\" }";
		when(lmsApiHelper.callLmsApi(anyString(), anyString())).thenThrow(new IllegalArgumentException("eerr"));
		when(mongoDBRepository.insertMongoDB(any(), anyString(),
				anyString())).thenReturn("saved");
		List<Tranche> trancheDetails=new ArrayList<>();
		Tranche tranche =new Tranche();
		tranche.setTrancheDetKey(1l);
		trancheDetails.add(tranche);
		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(),anyInt())).thenReturn(trancheDetails);

		List<Beneficiary> benefitaryDetails=new ArrayList<>();
		Beneficiary beneficiary=new Beneficiary();
		beneficiary.setBeneficiaryDetKey(1l);
		beneficiary.setAppAttrbKey(12345l);
		beneficiary.setBeneficiaryType("APPLICANT");
		benefitaryDetails.add(beneficiary);
		when(beneficiaryDetailsRepository
				.findByTrancheDetKeyAndIsActive(anyLong(), anyInt())).thenReturn(benefitaryDetails);


		QmThirdPartyType thirdPartyType=new QmThirdPartyType();
		thirdPartyType.setLmskey("1");
		when(qmThirdPartyTypeRepository.findByLoscodeAndIsactive(anyString(), anyInt())).thenReturn(thirdPartyType);
		QmInstrumentType qmInstrumentType=new QmInstrumentType();
		qmInstrumentType.setLmskey("1");
		when(qmInstrumentTypeRepository
				.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmInstrumentType);
		QmAddressType qmAddressType=new QmAddressType();
		qmAddressType.setLmskey("1");
		when(qmAddressTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(qmAddressType);

		assertThrows(Exception.class,()->lmsApiIntegrationServiceImpl.initiateVridhiDisbursement(jsonObject, "token"));
	}

	@Test
	public void testInitiateVridhiDisbursement_NullQMThirdPartyType() {
		String jsonString= "{ \"applicationId\": \"67567567456\", \"custId\": \"8893271136\", \"stage\": \"\", \"locationInfo\": { \"ipAddress\": \"10.1.6.219\", \"latitude\": \"28.6127356\", \"longitude\": \"77.3877269\" }, \"customerBasicInfos\": " +
				"[ { \"demographicInformation\": { \"custId\": \"8893271136\", \"appAttrbKey\": \"12345\", \"name\": { \"firstName\": \"firstname\", \"middleName\": null, \"lastName\": \"lastName\" }, " +
				"\"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], " +
				"\"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, \"personalPanNumber\": \"AJMOT8767N\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname1\", \"middleName\": null, \"lastName\": \"lastName\" }," +
				" \"applicantType\": { \"key\": 1, \"code\": \"1\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\":" +
				" { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, " +
				"{ \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] }, { \"demographicInformation\": { \"custId\": \"562502\", \"appAttrbKey\": \"123456\", \"name\": { \"firstName\": \"firstname2\", " +
				"\"middleName\": null, \"lastName\": \"lastName\" }, \"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], \"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, " +
				"\"personalPanNumber\": \"AJMOT8767P\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname3\", \"middleName\": null, \"lastName\": \"lastName\" }, \"applicantType\": { \"key\": 1, \"code\": \"2\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": " +
				"\"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\"," +
				" \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", " +
				"\"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\"," +
				" \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] } ], \"productInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"businessInfo\": " +
				"{ \"key\": 1, \"code\": \"SAL\", \"value\": \"\" }, \"productTypeInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"productSubTypeInfo\": { \"key\": 1, \"code\": \"PLOTPURCHASEPLUSCONST\", \"value\": \"\" }, \"schemeType\": " +
				"{ \"key\": 1, \"code\": \"HL360\", \"value\": \"\" }, \"branchInfo\": { \"key\": 1, \"code\": \"3094\", \"value\": \"\" }, \"loanInformation\": { \"requestedLoanAmount\": \"200000.0\", \"sanctionLoanAmount\": \"200000.0\", \"tenure\": \"36\", \"roi\": \"15\", \"dueDay\": \"5\", \"spread\": \"3\", \"baseRateType\": { \"key\": 1, \"code\": \"MCLR\", \"value\": \"\" }, " +
				"\"repaymentMode\": { \"key\": 1, \"code\": \"CHEQUE\", \"value\": \"\" } }, \"bankDetails\": [ { \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"REPAYMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, " +
				"{ \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, { \"appAttrbKey\": 123456, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": " +
				"{ \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" } ], \"assetDetials\": [ { \"propertyId\": \"453453453\", \"assetCategory\": { \"key\": 1, \"code\": \"RESIDENTIAL\", \"value\": \"\" }, \"propertyType\": { \"key\": 1, \"code\": \"BUNGLOW\", \"value\": \"\" }, \"propertyUsage\": { \"key\": 1, \"code\": \"VACANT\", \"value\": \"\" }," +
				" \"estimateValAmount\": \"1000000\", \"assetCost\": \"1200000\", \"assetAddress\": { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } } ], \"trancheInfo\": { \"tranchKey\": 123, \"finalDisbursal\": true, \"grossTrancheDisbursalAmount\": \"200000\", \"preEmiAsCharge\": true, \"principleRecoveryFlag\": true, \"disbursalDate\": \"2024-04-11\" } }";

		JSONObject jsonObject=new JSONObject(jsonString);

		Disbursement disbursment=Mockito.mock(Disbursement.class);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),anyInt())).thenReturn(disbursment);
		List<DisbursementStage> disbStageList=new ArrayList<>();
		DisbursementStage disbStage=new DisbursementStage();
		disbStage.setStatus("S");
		disbStageList.add(disbStage);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(anyLong(),anyString(),anyInt())).thenReturn(disbStageList);
		String lmsResponse="{ \"STATUS\": \"F\", \"MESSAGE\": \"ISSUE IN SECTION WHILE VALIDATING DISB_MAKER_BASICINFO DESC: EITHER PROSPECT_CODE DOES NOT EXSISTS OR CHECK LOAN STAGE $\", \"DISBURAL_DETAILS\": \"\" }";
		when(lmsApiHelper.callLmsApi(anyString(), anyString())).thenReturn(lmsResponse);
		when(mongoDBRepository.insertMongoDB(any(), anyString(),
				anyString())).thenReturn("saved");
		List<Tranche> trancheDetails=new ArrayList<>();
		Tranche tranche =new Tranche();
		tranche.setTrancheDetKey(1l);
		trancheDetails.add(tranche);
		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(),anyInt())).thenReturn(trancheDetails);

		List<Beneficiary> benefitaryDetails=new ArrayList<>();
		Beneficiary beneficiary=new Beneficiary();
		beneficiary.setBeneficiaryDetKey(1l);
		beneficiary.setAppAttrbKey(12345l);
		beneficiary.setBeneficiaryType("COMPANY");
		benefitaryDetails.add(beneficiary);
		when(beneficiaryDetailsRepository
				.findByTrancheDetKeyAndIsActive(anyLong(), anyInt())).thenReturn(benefitaryDetails);


		QmThirdPartyType thirdPartyType=new QmThirdPartyType();
		thirdPartyType.setLmskey("1");
		when(qmThirdPartyTypeRepository.findByLoscodeAndIsactive(anyString(), anyInt())).thenReturn(null);
		QmInstrumentType qmInstrumentType=new QmInstrumentType();
		qmInstrumentType.setLmskey("1");

		when(qmInstrumentTypeRepository
				.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmInstrumentType);
		assertThrows(VridhiIntegrationServiceException.class ,()-> lmsApiIntegrationServiceImpl.initiateVridhiDisbursement(jsonObject, "token"));
	}

	@Test
	public void testInitiateVridhiDisbursement_Null_QmInstrumentType() {
		String jsonString= "{ \"applicationId\": \"67567567456\", \"custId\": \"8893271136\", \"stage\": \"\", \"locationInfo\": { \"ipAddress\": \"10.1.6.219\", \"latitude\": \"28.6127356\", \"longitude\": \"77.3877269\" }, \"customerBasicInfos\": " +
				"[ { \"demographicInformation\": { \"custId\": \"8893271136\", \"appAttrbKey\": \"12345\", \"name\": { \"firstName\": \"firstname\", \"middleName\": null, \"lastName\": \"lastName\" }, " +
				"\"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], " +
				"\"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, \"personalPanNumber\": \"AJMOT8767N\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname1\", \"middleName\": null, \"lastName\": \"lastName\" }," +
				" \"applicantType\": { \"key\": 1, \"code\": \"1\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\":" +
				" { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, " +
				"{ \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] }, { \"demographicInformation\": { \"custId\": \"562502\", \"appAttrbKey\": \"123456\", \"name\": { \"firstName\": \"firstname2\", " +
				"\"middleName\": null, \"lastName\": \"lastName\" }, \"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], \"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, " +
				"\"personalPanNumber\": \"AJMOT8767P\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname3\", \"middleName\": null, \"lastName\": \"lastName\" }, \"applicantType\": { \"key\": 1, \"code\": \"2\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": " +
				"\"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\"," +
				" \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", " +
				"\"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\"," +
				" \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] } ], \"productInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"businessInfo\": " +
				"{ \"key\": 1, \"code\": \"SAL\", \"value\": \"\" }, \"productTypeInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"productSubTypeInfo\": { \"key\": 1, \"code\": \"PLOTPURCHASEPLUSCONST\", \"value\": \"\" }, \"schemeType\": " +
				"{ \"key\": 1, \"code\": \"HL360\", \"value\": \"\" }, \"branchInfo\": { \"key\": 1, \"code\": \"3094\", \"value\": \"\" }, \"loanInformation\": { \"requestedLoanAmount\": \"200000.0\", \"sanctionLoanAmount\": \"200000.0\", \"tenure\": \"36\", \"roi\": \"15\", \"dueDay\": \"5\", \"spread\": \"3\", \"baseRateType\": { \"key\": 1, \"code\": \"MCLR\", \"value\": \"\" }, " +
				"\"repaymentMode\": { \"key\": 1, \"code\": \"CHEQUE\", \"value\": \"\" } }, \"bankDetails\": [ { \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"REPAYMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, " +
				"{ \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, { \"appAttrbKey\": 123456, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": " +
				"{ \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" } ], \"assetDetials\": [ { \"propertyId\": \"453453453\", \"assetCategory\": { \"key\": 1, \"code\": \"RESIDENTIAL\", \"value\": \"\" }, \"propertyType\": { \"key\": 1, \"code\": \"BUNGLOW\", \"value\": \"\" }, \"propertyUsage\": { \"key\": 1, \"code\": \"VACANT\", \"value\": \"\" }," +
				" \"estimateValAmount\": \"1000000\", \"assetCost\": \"1200000\", \"assetAddress\": { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } } ], \"trancheInfo\": { \"tranchKey\": 123, \"finalDisbursal\": true, \"grossTrancheDisbursalAmount\": \"200000\", \"preEmiAsCharge\": true, \"principleRecoveryFlag\": true, \"disbursalDate\": \"2024-04-11\" } }";

		JSONObject jsonObject=new JSONObject(jsonString);

		Disbursement disbursment=Mockito.mock(Disbursement.class);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),anyInt())).thenReturn(disbursment);
		List<DisbursementStage> disbStageList=new ArrayList<>();
		DisbursementStage disbStage=new DisbursementStage();
		disbStage.setStatus("S");
		disbStageList.add(disbStage);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(anyLong(),anyString(),anyInt())).thenReturn(disbStageList);
		String lmsResponse="{ \"STATUS\": \"F\", \"MESSAGE\": \"ISSUE IN SECTION WHILE VALIDATING DISB_MAKER_BASICINFO DESC: EITHER PROSPECT_CODE DOES NOT EXSISTS OR CHECK LOAN STAGE $\", \"DISBURAL_DETAILS\": \"\" }";
		when(lmsApiHelper.callLmsApi(anyString(), anyString())).thenReturn(lmsResponse);
		when(mongoDBRepository.insertMongoDB(any(), anyString(),
				anyString())).thenReturn("saved");
		List<Tranche> trancheDetails=new ArrayList<>();
		Tranche tranche =new Tranche();
		tranche.setTrancheDetKey(1l);
		trancheDetails.add(tranche);
		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(),anyInt())).thenReturn(trancheDetails);

		List<Beneficiary> benefitaryDetails=new ArrayList<>();
		Beneficiary beneficiary=new Beneficiary();
		beneficiary.setBeneficiaryDetKey(1l);
		beneficiary.setAppAttrbKey(12345l);
		beneficiary.setBeneficiaryType("COMPANY");
		benefitaryDetails.add(beneficiary);
		when(beneficiaryDetailsRepository
				.findByTrancheDetKeyAndIsActive(anyLong(), anyInt())).thenReturn(benefitaryDetails);


		QmThirdPartyType thirdPartyType=new QmThirdPartyType();
		thirdPartyType.setLmskey("1");
		when(qmThirdPartyTypeRepository.findByLoscodeAndIsactive(anyString(), anyInt())).thenReturn(thirdPartyType);
		QmInstrumentType qmInstrumentType=new QmInstrumentType();
		qmInstrumentType.setLmskey("1");
		when(qmInstrumentTypeRepository
				.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(null);
		assertThrows(VridhiIntegrationServiceException.class ,()-> lmsApiIntegrationServiceImpl.initiateVridhiDisbursement(jsonObject, "token"));
	}

	@Test
	public void testInitiateVridhiDisbursement_Null_Trunche() {
		String jsonString= "{ \"applicationId\": \"67567567456\", \"custId\": \"8893271136\", \"stage\": \"\", \"locationInfo\": { \"ipAddress\": \"10.1.6.219\", \"latitude\": \"28.6127356\", \"longitude\": \"77.3877269\" }, \"customerBasicInfos\": " +
				"[ { \"demographicInformation\": { \"custId\": \"8893271136\", \"appAttrbKey\": \"12345\", \"name\": { \"firstName\": \"firstname\", \"middleName\": null, \"lastName\": \"lastName\" }, " +
				"\"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], " +
				"\"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, \"personalPanNumber\": \"AJMOT8767N\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname1\", \"middleName\": null, \"lastName\": \"lastName\" }," +
				" \"applicantType\": { \"key\": 1, \"code\": \"1\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\":" +
				" { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, " +
				"{ \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] }, { \"demographicInformation\": { \"custId\": \"562502\", \"appAttrbKey\": \"123456\", \"name\": { \"firstName\": \"firstname2\", " +
				"\"middleName\": null, \"lastName\": \"lastName\" }, \"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], \"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, " +
				"\"personalPanNumber\": \"AJMOT8767P\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname3\", \"middleName\": null, \"lastName\": \"lastName\" }, \"applicantType\": { \"key\": 1, \"code\": \"2\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": " +
				"\"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\"," +
				" \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", " +
				"\"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\"," +
				" \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] } ], \"productInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"businessInfo\": " +
				"{ \"key\": 1, \"code\": \"SAL\", \"value\": \"\" }, \"productTypeInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"productSubTypeInfo\": { \"key\": 1, \"code\": \"PLOTPURCHASEPLUSCONST\", \"value\": \"\" }, \"schemeType\": " +
				"{ \"key\": 1, \"code\": \"HL360\", \"value\": \"\" }, \"branchInfo\": { \"key\": 1, \"code\": \"3094\", \"value\": \"\" }, \"loanInformation\": { \"requestedLoanAmount\": \"200000.0\", \"sanctionLoanAmount\": \"200000.0\", \"tenure\": \"36\", \"roi\": \"15\", \"dueDay\": \"5\", \"spread\": \"3\", \"baseRateType\": { \"key\": 1, \"code\": \"MCLR\", \"value\": \"\" }, " +
				"\"repaymentMode\": { \"key\": 1, \"code\": \"CHEQUE\", \"value\": \"\" } }, \"bankDetails\": [ { \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"REPAYMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, " +
				"{ \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, { \"appAttrbKey\": 123456, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": " +
				"{ \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" } ], \"assetDetials\": [ { \"propertyId\": \"453453453\", \"assetCategory\": { \"key\": 1, \"code\": \"RESIDENTIAL\", \"value\": \"\" }, \"propertyType\": { \"key\": 1, \"code\": \"BUNGLOW\", \"value\": \"\" }, \"propertyUsage\": { \"key\": 1, \"code\": \"VACANT\", \"value\": \"\" }," +
				" \"estimateValAmount\": \"1000000\", \"assetCost\": \"1200000\", \"assetAddress\": { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } } ], \"trancheInfo\": { \"tranchKey\": 123, \"finalDisbursal\": true, \"grossTrancheDisbursalAmount\": \"200000\", \"preEmiAsCharge\": true, \"principleRecoveryFlag\": true, \"disbursalDate\": \"2024-04-11\" } }";

		JSONObject jsonObject=new JSONObject(jsonString);

		Disbursement disbursment=Mockito.mock(Disbursement.class);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),anyInt())).thenReturn(disbursment);
		List<DisbursementStage> disbStageList=new ArrayList<>();
		DisbursementStage disbStage=new DisbursementStage();
		disbStage.setStatus("S");
		disbStageList.add(disbStage);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(anyLong(),anyString(),anyInt())).thenReturn(disbStageList);
		String lmsResponse="{ \"STATUS\": \"F\", \"MESSAGE\": \"ISSUE IN SECTION WHILE VALIDATING DISB_MAKER_BASICINFO DESC: EITHER PROSPECT_CODE DOES NOT EXSISTS OR CHECK LOAN STAGE $\", \"DISBURAL_DETAILS\": \"\" }";
		when(lmsApiHelper.callLmsApi(anyString(), anyString())).thenReturn(lmsResponse);
		when(mongoDBRepository.insertMongoDB(any(), anyString(),
				anyString())).thenReturn("saved");
		List<Tranche> trancheDetails=new ArrayList<>();
		Tranche tranche =new Tranche();
		tranche.setTrancheDetKey(1l);
		trancheDetails.add(tranche);
		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(),anyInt())).thenReturn(null);

		List<Beneficiary> benefitaryDetails=new ArrayList<>();
		Beneficiary beneficiary=new Beneficiary();
		beneficiary.setBeneficiaryDetKey(1l);
		beneficiary.setAppAttrbKey(12345l);
		beneficiary.setBeneficiaryType("COMPANY");
		benefitaryDetails.add(beneficiary);
		when(beneficiaryDetailsRepository
				.findByTrancheDetKeyAndIsActive(anyLong(), anyInt())).thenReturn(benefitaryDetails);


		QmThirdPartyType thirdPartyType=new QmThirdPartyType();
		thirdPartyType.setLmskey("1");
		when(qmThirdPartyTypeRepository.findByLoscodeAndIsactive(anyString(), anyInt())).thenReturn(null);
		QmInstrumentType qmInstrumentType=new QmInstrumentType();
		qmInstrumentType.setLmskey("1");
		when(qmInstrumentTypeRepository
				.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(null);
		assertThrows(VridhiIntegrationServiceException.class ,()-> lmsApiIntegrationServiceImpl.initiateVridhiDisbursement(jsonObject, "token"));
	}


	@Test
	public void testInitiateVridhiDisbursement_Null_Beneficiary() {
		String jsonString= "{ \"applicationId\": \"67567567456\", \"custId\": \"8893271136\", \"stage\": \"\", \"locationInfo\": { \"ipAddress\": \"10.1.6.219\", \"latitude\": \"28.6127356\", \"longitude\": \"77.3877269\" }, \"customerBasicInfos\": " +
				"[ { \"demographicInformation\": { \"custId\": \"8893271136\", \"appAttrbKey\": \"12345\", \"name\": { \"firstName\": \"firstname\", \"middleName\": null, \"lastName\": \"lastName\" }, " +
				"\"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], " +
				"\"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, \"personalPanNumber\": \"AJMOT8767N\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname1\", \"middleName\": null, \"lastName\": \"lastName\" }," +
				" \"applicantType\": { \"key\": 1, \"code\": \"1\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\":" +
				" { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, " +
				"{ \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] }, { \"demographicInformation\": { \"custId\": \"562502\", \"appAttrbKey\": \"123456\", \"name\": { \"firstName\": \"firstname2\", " +
				"\"middleName\": null, \"lastName\": \"lastName\" }, \"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], \"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, " +
				"\"personalPanNumber\": \"AJMOT8767P\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname3\", \"middleName\": null, \"lastName\": \"lastName\" }, \"applicantType\": { \"key\": 1, \"code\": \"2\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": " +
				"\"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\"," +
				" \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", " +
				"\"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\"," +
				" \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] } ], \"productInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"businessInfo\": " +
				"{ \"key\": 1, \"code\": \"SAL\", \"value\": \"\" }, \"productTypeInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"productSubTypeInfo\": { \"key\": 1, \"code\": \"PLOTPURCHASEPLUSCONST\", \"value\": \"\" }, \"schemeType\": " +
				"{ \"key\": 1, \"code\": \"HL360\", \"value\": \"\" }, \"branchInfo\": { \"key\": 1, \"code\": \"3094\", \"value\": \"\" }, \"loanInformation\": { \"requestedLoanAmount\": \"200000.0\", \"sanctionLoanAmount\": \"200000.0\", \"tenure\": \"36\", \"roi\": \"15\", \"dueDay\": \"5\", \"spread\": \"3\", \"baseRateType\": { \"key\": 1, \"code\": \"MCLR\", \"value\": \"\" }, " +
				"\"repaymentMode\": { \"key\": 1, \"code\": \"CHEQUE\", \"value\": \"\" } }, \"bankDetails\": [ { \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"REPAYMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, " +
				"{ \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, { \"appAttrbKey\": 123456, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": " +
				"{ \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" } ], \"assetDetials\": [ { \"propertyId\": \"453453453\", \"assetCategory\": { \"key\": 1, \"code\": \"RESIDENTIAL\", \"value\": \"\" }, \"propertyType\": { \"key\": 1, \"code\": \"BUNGLOW\", \"value\": \"\" }, \"propertyUsage\": { \"key\": 1, \"code\": \"VACANT\", \"value\": \"\" }," +
				" \"estimateValAmount\": \"1000000\", \"assetCost\": \"1200000\", \"assetAddress\": { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } } ], \"trancheInfo\": { \"tranchKey\": 123, \"finalDisbursal\": true, \"grossTrancheDisbursalAmount\": \"200000\", \"preEmiAsCharge\": true, \"principleRecoveryFlag\": true, \"disbursalDate\": \"2024-04-11\" } }";

		JSONObject jsonObject=new JSONObject(jsonString);

		Disbursement disbursment=Mockito.mock(Disbursement.class);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),anyInt())).thenReturn(disbursment);
		List<DisbursementStage> disbStageList=new ArrayList<>();
		DisbursementStage disbStage=new DisbursementStage();
		disbStage.setStatus("S");
		disbStageList.add(disbStage);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(anyLong(),anyString(),anyInt())).thenReturn(disbStageList);
		String lmsResponse="{ \"STATUS\": \"F\", \"MESSAGE\": \"ISSUE IN SECTION WHILE VALIDATING DISB_MAKER_BASICINFO DESC: EITHER PROSPECT_CODE DOES NOT EXSISTS OR CHECK LOAN STAGE $\", \"DISBURAL_DETAILS\": \"\" }";
		when(lmsApiHelper.callLmsApi(anyString(), anyString())).thenReturn(lmsResponse);
		when(mongoDBRepository.insertMongoDB(any(), anyString(),
				anyString())).thenReturn("saved");
		List<Tranche> trancheDetails=new ArrayList<>();
		Tranche tranche =new Tranche();
		tranche.setTrancheDetKey(1l);
		trancheDetails.add(tranche);
		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(),anyInt())).thenReturn(trancheDetails);

		List<Beneficiary> benefitaryDetails=new ArrayList<>();
		Beneficiary beneficiary=new Beneficiary();
		beneficiary.setBeneficiaryDetKey(1l);
		beneficiary.setAppAttrbKey(12345l);
		beneficiary.setBeneficiaryType("COMPANY");
		benefitaryDetails.add(beneficiary);
		when(beneficiaryDetailsRepository
				.findByTrancheDetKeyAndIsActive(anyLong(), anyInt())).thenReturn(null);


		QmThirdPartyType thirdPartyType=new QmThirdPartyType();
		thirdPartyType.setLmskey("1");
		when(qmThirdPartyTypeRepository.findByLoscodeAndIsactive(anyString(), anyInt())).thenReturn(null);
		QmInstrumentType qmInstrumentType=new QmInstrumentType();
		qmInstrumentType.setLmskey("1");
		when(qmInstrumentTypeRepository
				.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(null);
		assertThrows(VridhiIntegrationServiceException.class ,()-> lmsApiIntegrationServiceImpl.initiateVridhiDisbursement(jsonObject, "token"));
	}

	@Test
	public void testInitiateVridhiDisbursement_EmptyTranchInfo() {
		String jsonString= "{ \"applicationId\": \"67567567456\", \"custId\": \"8893271136\", \"stage\": \"\", \"locationInfo\": { \"ipAddress\": \"10.1.6.219\", \"latitude\": \"28.6127356\", \"longitude\": \"77.3877269\" }, \"customerBasicInfos\": " +
				"[ { \"demographicInformation\": { \"custId\": \"8893271136\", \"appAttrbKey\": \"12345\", \"name\": { \"firstName\": \"firstname\", \"middleName\": null, \"lastName\": \"lastName\" }, " +
				"\"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], " +
				"\"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, \"personalPanNumber\": \"AJMOT8767N\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname1\", \"middleName\": null, \"lastName\": \"lastName\" }," +
				" \"applicantType\": { \"key\": 1, \"code\": \"1\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\":" +
				" { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, " +
				"{ \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] }, { \"demographicInformation\": { \"custId\": \"562502\", \"appAttrbKey\": \"123456\", \"name\": { \"firstName\": \"firstname2\", " +
				"\"middleName\": null, \"lastName\": \"lastName\" }, \"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], \"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, " +
				"\"personalPanNumber\": \"AJMOT8767P\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname3\", \"middleName\": null, \"lastName\": \"lastName\" }, \"applicantType\": { \"key\": 1, \"code\": \"2\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": " +
				"\"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\"," +
				" \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", " +
				"\"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\"," +
				" \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] } ], \"productInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"businessInfo\": " +
				"{ \"key\": 1, \"code\": \"SAL\", \"value\": \"\" }, \"productTypeInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"productSubTypeInfo\": { \"key\": 1, \"code\": \"PLOTPURCHASEPLUSCONST\", \"value\": \"\" }, \"schemeType\": " +
				"{ \"key\": 1, \"code\": \"HL360\", \"value\": \"\" }, \"branchInfo\": { \"key\": 1, \"code\": \"3094\", \"value\": \"\" }, \"loanInformation\": { \"requestedLoanAmount\": \"200000.0\", \"sanctionLoanAmount\": \"200000.0\", \"tenure\": \"36\", \"roi\": \"15\", \"dueDay\": \"5\", \"spread\": \"3\", \"baseRateType\": { \"key\": 1, \"code\": \"MCLR\", \"value\": \"\" }, " +
				"\"repaymentMode\": { \"key\": 1, \"code\": \"CHEQUE\", \"value\": \"\" } }, \"bankDetails\": [ { \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"REPAYMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, " +
				"{ \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, { \"appAttrbKey\": 123456, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": " +
				"{ \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" } ], \"assetDetials\": [ { \"propertyId\": \"453453453\", \"assetCategory\": { \"key\": 1, \"code\": \"RESIDENTIAL\", \"value\": \"\" }, \"propertyType\": { \"key\": 1, \"code\": \"BUNGLOW\", \"value\": \"\" }, \"propertyUsage\": { \"key\": 1, \"code\": \"VACANT\", \"value\": \"\" }," +
				" \"estimateValAmount\": \"1000000\", \"assetCost\": \"1200000\", \"assetAddress\": { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } } ] }";

		JSONObject jsonObject=new JSONObject(jsonString);

		Disbursement disbursment=Mockito.mock(Disbursement.class);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),anyInt())).thenReturn(disbursment);
		List<DisbursementStage> disbStageList=new ArrayList<>();
		DisbursementStage disbStage=new DisbursementStage();
		disbStage.setStatus("S");
		disbStageList.add(disbStage);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(anyLong(),anyString(),anyInt())).thenReturn(disbStageList);
		String lmsResponse="{ \"STATUS\": \"F\", \"MESSAGE\": \"ISSUE IN SECTION WHILE VALIDATING DISB_MAKER_BASICINFO DESC: EITHER PROSPECT_CODE DOES NOT EXSISTS OR CHECK LOAN STAGE $\", \"DISBURAL_DETAILS\": \"\" }";
		when(lmsApiHelper.callLmsApi(anyString(), anyString())).thenReturn(lmsResponse);
		when(mongoDBRepository.insertMongoDB(any(), anyString(),
				anyString())).thenReturn("saved");
		List<Tranche> trancheDetails=new ArrayList<>();
		Tranche tranche =new Tranche();
		tranche.setTrancheDetKey(1l);
		trancheDetails.add(tranche);
		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(),anyInt())).thenReturn(trancheDetails);

		List<Beneficiary> benefitaryDetails=new ArrayList<>();
		Beneficiary beneficiary=new Beneficiary();
		beneficiary.setBeneficiaryDetKey(1l);
		beneficiary.setAppAttrbKey(12345l);
		beneficiary.setBeneficiaryType("COMPANY");
		benefitaryDetails.add(beneficiary);
		when(beneficiaryDetailsRepository
				.findByTrancheDetKeyAndIsActive(anyLong(), anyInt())).thenReturn(null);


		QmThirdPartyType thirdPartyType=new QmThirdPartyType();
		thirdPartyType.setLmskey("1");
		when(qmThirdPartyTypeRepository.findByLoscodeAndIsactive(anyString(), anyInt())).thenReturn(null);
		QmInstrumentType qmInstrumentType=new QmInstrumentType();
		qmInstrumentType.setLmskey("1");
		when(qmInstrumentTypeRepository
				.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(null);
		assertThrows(VridhiIntegrationServiceException.class ,()-> lmsApiIntegrationServiceImpl.initiateVridhiDisbursement(jsonObject, "token"));
	}

	@Test
	public void testInitiateVridhiDisbursement_NoAppId() {
		String jsonString= "{  \"applicationId\": \"\", \"custId\": \"8893271136\", \"stage\": \"\", \"locationInfo\": { \"ipAddress\": \"10.1.6.219\", \"latitude\": \"28.6127356\", \"longitude\": \"77.3877269\" }, \"customerBasicInfos\": " +
				"[ { \"demographicInformation\": { \"custId\": \"8893271136\", \"appAttrbKey\": \"12345\", \"name\": { \"firstName\": \"firstname\", \"middleName\": null, \"lastName\": \"lastName\" }, " +
				"\"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], " +
				"\"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, \"personalPanNumber\": \"AJMOT8767N\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname1\", \"middleName\": null, \"lastName\": \"lastName\" }," +
				" \"applicantType\": { \"key\": 1, \"code\": \"1\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\":" +
				" { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, " +
				"{ \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] }, { \"demographicInformation\": { \"custId\": \"562502\", \"appAttrbKey\": \"123456\", \"name\": { \"firstName\": \"firstname2\", " +
				"\"middleName\": null, \"lastName\": \"lastName\" }, \"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], \"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, " +
				"\"personalPanNumber\": \"AJMOT8767P\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname3\", \"middleName\": null, \"lastName\": \"lastName\" }, \"applicantType\": { \"key\": 1, \"code\": \"2\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": " +
				"\"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\"," +
				" \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", " +
				"\"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\"," +
				" \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] } ], \"productInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"businessInfo\": " +
				"{ \"key\": 1, \"code\": \"SAL\", \"value\": \"\" }, \"productTypeInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"productSubTypeInfo\": { \"key\": 1, \"code\": \"PLOTPURCHASEPLUSCONST\", \"value\": \"\" }, \"schemeType\": " +
				"{ \"key\": 1, \"code\": \"HL360\", \"value\": \"\" }, \"branchInfo\": { \"key\": 1, \"code\": \"3094\", \"value\": \"\" }, \"loanInformation\": { \"requestedLoanAmount\": \"200000.0\", \"sanctionLoanAmount\": \"200000.0\", \"tenure\": \"36\", \"roi\": \"15\", \"dueDay\": \"5\", \"spread\": \"3\", \"baseRateType\": { \"key\": 1, \"code\": \"MCLR\", \"value\": \"\" }, " +
				"\"repaymentMode\": { \"key\": 1, \"code\": \"CHEQUE\", \"value\": \"\" } }, \"bankDetails\": [ { \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"REPAYMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, " +
				"{ \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, { \"appAttrbKey\": 123456, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": " +
				"{ \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" } ], \"assetDetials\": [ { \"propertyId\": \"453453453\", \"assetCategory\": { \"key\": 1, \"code\": \"RESIDENTIAL\", \"value\": \"\" }, \"propertyType\": { \"key\": 1, \"code\": \"BUNGLOW\", \"value\": \"\" }, \"propertyUsage\": { \"key\": 1, \"code\": \"VACANT\", \"value\": \"\" }," +
				" \"estimateValAmount\": \"1000000\", \"assetCost\": \"1200000\", \"assetAddress\": { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } } ] }";

		JSONObject jsonObject=new JSONObject(jsonString);

		Disbursement disbursment=Mockito.mock(Disbursement.class);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),anyInt())).thenReturn(disbursment);
		List<DisbursementStage> disbStageList=new ArrayList<>();
		DisbursementStage disbStage=new DisbursementStage();
		disbStage.setStatus("S");
		disbStageList.add(disbStage);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(anyLong(),anyString(),anyInt())).thenReturn(disbStageList);
		String lmsResponse="{ \"STATUS\": \"F\", \"MESSAGE\": \"ISSUE IN SECTION WHILE VALIDATING DISB_MAKER_BASICINFO DESC: EITHER PROSPECT_CODE DOES NOT EXSISTS OR CHECK LOAN STAGE $\", \"DISBURAL_DETAILS\": \"\" }";
		when(lmsApiHelper.callLmsApi(anyString(), anyString())).thenReturn(lmsResponse);
		when(mongoDBRepository.insertMongoDB(any(), anyString(),
				anyString())).thenReturn("saved");
		List<Tranche> trancheDetails=new ArrayList<>();
		Tranche tranche =new Tranche();
		tranche.setTrancheDetKey(1l);
		trancheDetails.add(tranche);
		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(),anyInt())).thenReturn(trancheDetails);

		List<Beneficiary> benefitaryDetails=new ArrayList<>();
		Beneficiary beneficiary=new Beneficiary();
		beneficiary.setBeneficiaryDetKey(1l);
		beneficiary.setAppAttrbKey(12345l);
		beneficiary.setBeneficiaryType("COMPANY");
		benefitaryDetails.add(beneficiary);
		when(beneficiaryDetailsRepository
				.findByTrancheDetKeyAndIsActive(anyLong(), anyInt())).thenReturn(null);


		QmThirdPartyType thirdPartyType=new QmThirdPartyType();
		thirdPartyType.setLmskey("1");
		when(qmThirdPartyTypeRepository.findByLoscodeAndIsactive(anyString(), anyInt())).thenReturn(null);
		QmInstrumentType qmInstrumentType=new QmInstrumentType();
		qmInstrumentType.setLmskey("1");
		when(qmInstrumentTypeRepository
				.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(null);
		assertThrows(VridhiIntegrationServiceException.class ,()-> lmsApiIntegrationServiceImpl.initiateVridhiDisbursement(jsonObject, "token"));
	}


	@Test
	public void testInitiateVridhiDisbursement_NullGender() {
		String jsonString= "{ \"applicationId\": \"67567567456\", \"custId\": \"8893271136\", \"stage\": \"\", \"locationInfo\": { \"ipAddress\": \"10.1.6.219\", \"latitude\": \"28.6127356\", \"longitude\": \"77.3877269\" }, \"customerBasicInfos\": " +
				"[ { \"demographicInformation\": { \"custId\": \"8893271136\", \"appAttrbKey\": \"12345\", \"name\": { \"firstName\": \"firstname\", \"middleName\": null, \"lastName\": \"lastName\" }, " +
				"\"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], " +
				"\"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, \"personalPanNumber\": \"AJMOT8767N\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname1\", \"middleName\": null, \"lastName\": \"lastName\" }," +
				" \"applicantType\": { \"key\": 1, \"code\": \"1\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\":" +
				" { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, " +
				"{ \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] }, { \"demographicInformation\": { \"custId\": \"562502\", \"appAttrbKey\": \"123456\", \"name\": { \"firstName\": \"firstname2\", " +
				"\"middleName\": null, \"lastName\": \"lastName\" }, \"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], \"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, " +
				"\"personalPanNumber\": \"AJMOT8767P\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname3\", \"middleName\": null, \"lastName\": \"lastName\" }, \"applicantType\": { \"key\": 1, \"code\": \"2\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": " +
				"\"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\"," +
				" \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", " +
				"\"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\"," +
				" \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] } ], \"productInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"businessInfo\": " +
				"{ \"key\": 1, \"code\": \"SAL\", \"value\": \"\" }, \"productTypeInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"productSubTypeInfo\": { \"key\": 1, \"code\": \"PLOTPURCHASEPLUSCONST\", \"value\": \"\" }, \"schemeType\": " +
				"{ \"key\": 1, \"code\": \"HL360\", \"value\": \"\" }, \"branchInfo\": { \"key\": 1, \"code\": \"3094\", \"value\": \"\" }, \"loanInformation\": { \"requestedLoanAmount\": \"200000.0\", \"sanctionLoanAmount\": \"200000.0\", \"tenure\": \"36\", \"roi\": \"15\", \"dueDay\": \"5\", \"spread\": \"3\", \"baseRateType\": { \"key\": 1, \"code\": \"MCLR\", \"value\": \"\" }, " +
				"\"repaymentMode\": { \"key\": 1, \"code\": \"CHEQUE\", \"value\": \"\" } }, \"bankDetails\": [ { \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"REPAYMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, " +
				"{ \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, { \"appAttrbKey\": 123456, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": " +
				"{ \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" } ], \"assetDetials\": [ { \"propertyId\": \"453453453\", \"assetCategory\": { \"key\": 1, \"code\": \"RESIDENTIAL\", \"value\": \"\" }, \"propertyType\": { \"key\": 1, \"code\": \"BUNGLOW\", \"value\": \"\" }, \"propertyUsage\": { \"key\": 1, \"code\": \"VACANT\", \"value\": \"\" }," +
				" \"estimateValAmount\": \"1000000\", \"assetCost\": \"1200000\", \"assetAddress\": { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } } ], \"trancheInfo\": { \"tranchKey\": 123, \"finalDisbursal\": true, \"grossTrancheDisbursalAmount\": \"200000\", \"preEmiAsCharge\": true, \"principleRecoveryFlag\": true, \"disbursalDate\": \"2024-04-11\" } }";
		JSONObject jsonObject=new JSONObject(jsonString);

		Disbursement disbursment=new Disbursement();
		disbursment.setApplicationkey(67567567456l);
		disbursment.setProspectcode("123");
		disbursment.setDisbursementkey(1L);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),anyInt())).thenReturn(disbursment);
		List<DisbursementStage> disbStageList=new ArrayList<>();
		DisbursementStage disbStage=new DisbursementStage();
		disbStage.setStatus("S");
		disbStage.setStatusmessage("Success");
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(anyLong(),anyString(),anyInt())).thenReturn(disbStageList);
		String lmsResponse="{ \"STATUS\": \"S\", \"MESSAGE\": \"SUCCESS\", \"DISBURAL_DETAILS\": [ { \"LOANCHARGEID\": 1000006053, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 400000, \"CHARGENAME\": \"Disbursal Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000003 }, " +
				"{ \"LOANCHARGEID\": 1000006046, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 0, \"CHARGENAME\": \"Upfront Interest Pre-D\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000102 }, { \"LOANCHARGEID\": 1000006055, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 1320, \"CHARGENAME\": \"Excess Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000104 }, " +
				"{ \"LOANCHARGEID\": 1000006049, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Processing Fee Pre-D\", \"DISBURSAL_ID\": 1000000233, " +
				"\"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000111 }, { \"LOANCHARGEID\": 1000006047, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 2500, \"CHARGENAME\": \"IMD\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000120 }, { \"LOANCHARGEID\": 1000006054, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 40000," +
				" \"CHARGENAME\": \"INSURANCE - TATA AIG INSURANCE\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100314 }, { \"LOANCHARGEID\": 1000006048," +
				" \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Technical Fee\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100319 } ] }";
		when(lmsApiHelper.callLmsApi(anyString(), anyString())).thenReturn(lmsResponse);
		when(mongoDBRepository.insertMongoDB(any(), anyString(),
				anyString())).thenReturn("saved");
		List<Tranche> trancheDetails=new ArrayList<>();
		Tranche tranche =new Tranche();
		tranche.setTrancheDetKey(1l);
		trancheDetails.add(tranche);
		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(),anyInt())).thenReturn(trancheDetails);

		List<Beneficiary> benefitaryDetails=new ArrayList<>();
		Beneficiary beneficiary=new Beneficiary();
		beneficiary.setBeneficiaryDetKey(1l);
		beneficiary.setAppAttrbKey(12345l);
		beneficiary.setBeneficiaryType("CO-APPLICANT");
		benefitaryDetails.add(beneficiary);
		when(beneficiaryDetailsRepository
				.findByTrancheDetKeyAndIsActive(anyLong(), anyInt())).thenReturn(benefitaryDetails);


		QmThirdPartyType thirdPartyType=new QmThirdPartyType();
		thirdPartyType.setLmskey("1");
		when(qmThirdPartyTypeRepository.findByLoscodeAndIsactive(anyString(), anyInt())).thenReturn(thirdPartyType);
		QmInstrumentType qmInstrumentType=new QmInstrumentType();
		qmInstrumentType.setLmskey("1");
		when(qmInstrumentTypeRepository
				.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmInstrumentType);
		QmApplicantType applicantType=new QmApplicantType();
		applicantType.setLmskey("1");
		when( qmApplicantTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(applicantType);

		QmGender qmGender=new QmGender();
		when(qmGenderRepository.findByLoscodeAndIsactive(any()
				,	anyInt())).thenReturn(null);
		QmMaritalStatus qmMaritalStatus=new QmMaritalStatus();
		qmMaritalStatus.setLmskey("1");
		when(qmMaritalStatusRepository.findByLoscodeAndIsactive(
				any(),anyInt())).thenReturn(qmMaritalStatus);
		QmAccountType accountType=new QmAccountType();
		accountType.setLmskey("1");
		when(qmAccountTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(accountType);

		QmConstitution qmConst=new QmConstitution();
		qmConst.setLmskey("1");
		when(qmConstitutionRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmConst);

		QmCustEntityType qmCust=new QmCustEntityType();
		qmCust.setLmskey("1");
		when(qmCustEntityTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCust);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),
				anyInt())).thenReturn(disbursment);
		QmProduct qmProd =new QmProduct();

		qmProd.setLmskey("1");
		when(qmProductRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmProd);
		QmPurposeOfLoan qmPurpose=new QmPurposeOfLoan();
		//when(qmPurposeOfLoanRepository.findByLoscodeAndLmskeyAndIsactive(any(),anyInt())).thenReturn(qmPurpose);
		QmGeo qmGeo=new QmGeo();
		qmGeo.setLmskey("1");
		when(qmGeoRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmGeo);
		QmCityMaster qmCity=new QmCityMaster();
		qmCity.setLmskey("1");

		when(qmCityMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCity);
		QmStateMaster qmState=new QmStateMaster();
		qmState.setLmskey("1");
		when(qmStateMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmState);
		QmResiType qmResiType=new QmResiType();
		qmResiType.setLmskey("1");
		when(qmResiTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmResiType);


		QmAssetCategory assetCategory=new QmAssetCategory();
		when(qmAssetCategoryRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(assetCategory);
		QmPropertyType propertyType = new QmPropertyType();

		when(qmPropertyTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(propertyType);
		QmConstructionStatus constStatus = new QmConstructionStatus();
		when(qmConstructionStatusRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(constStatus);

		when(qmPurposeOfLoanRepository.findByLoscodeAndQmproductlmskeyAndIsactive(
				anyString(), anyString(),
				anyInt())).thenReturn(qmPurpose);
		QmBaseRateType qmBaseRateType = new QmBaseRateType();
		when(qmBaseRateTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmBaseRateType);

		QmRepaymentMode repaymentMode = new QmRepaymentMode();
		when(qmRepaymentModeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(repaymentMode);

		when(disbursementStageRepository
				.findByDisbursementkeyAndApinameAndIsactive(anyLong(),
						anyString(), anyInt())).thenReturn(disbStageList);
		when(disbursementStageRepository.saveAndFlush(any())).thenReturn(disbStage);
		QmAddressType qmAddressType=new QmAddressType();
		qmAddressType.setLmskey("1");
		when(qmAddressTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(qmAddressType);

		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(), anyInt())).thenReturn(trancheDetails);
		assertThrows(VridhiIntegrationServiceException.class ,()->lmsApiIntegrationServiceImpl.initiateVridhiDisbursement(jsonObject, "token"));
	}


	@Test
	public void testInitiateVridhiDisbursement_NullMaritalStatus() {
		String jsonString= "{ \"applicationId\": \"67567567456\", \"custId\": \"8893271136\", \"stage\": \"\", \"locationInfo\": { \"ipAddress\": \"10.1.6.219\", \"latitude\": \"28.6127356\", \"longitude\": \"77.3877269\" }, \"customerBasicInfos\": " +
				"[ { \"demographicInformation\": { \"custId\": \"8893271136\", \"appAttrbKey\": \"12345\", \"name\": { \"firstName\": \"firstname\", \"middleName\": null, \"lastName\": \"lastName\" }, " +
				"\"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], " +
				"\"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, \"personalPanNumber\": \"AJMOT8767N\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname1\", \"middleName\": null, \"lastName\": \"lastName\" }," +
				" \"applicantType\": { \"key\": 1, \"code\": \"1\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\":" +
				" { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, " +
				"{ \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] }, { \"demographicInformation\": { \"custId\": \"562502\", \"appAttrbKey\": \"123456\", \"name\": { \"firstName\": \"firstname2\", " +
				"\"middleName\": null, \"lastName\": \"lastName\" }, \"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], \"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, " +
				"\"personalPanNumber\": \"AJMOT8767P\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname3\", \"middleName\": null, \"lastName\": \"lastName\" }, \"applicantType\": { \"key\": 1, \"code\": \"2\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": " +
				"\"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\"," +
				" \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", " +
				"\"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\"," +
				" \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] } ], \"productInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"businessInfo\": " +
				"{ \"key\": 1, \"code\": \"SAL\", \"value\": \"\" }, \"productTypeInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"productSubTypeInfo\": { \"key\": 1, \"code\": \"PLOTPURCHASEPLUSCONST\", \"value\": \"\" }, \"schemeType\": " +
				"{ \"key\": 1, \"code\": \"HL360\", \"value\": \"\" }, \"branchInfo\": { \"key\": 1, \"code\": \"3094\", \"value\": \"\" }, \"loanInformation\": { \"requestedLoanAmount\": \"200000.0\", \"sanctionLoanAmount\": \"200000.0\", \"tenure\": \"36\", \"roi\": \"15\", \"dueDay\": \"5\", \"spread\": \"3\", \"baseRateType\": { \"key\": 1, \"code\": \"MCLR\", \"value\": \"\" }, " +
				"\"repaymentMode\": { \"key\": 1, \"code\": \"CHEQUE\", \"value\": \"\" } }, \"bankDetails\": [ { \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"REPAYMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, " +
				"{ \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, { \"appAttrbKey\": 123456, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": " +
				"{ \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" } ], \"assetDetials\": [ { \"propertyId\": \"453453453\", \"assetCategory\": { \"key\": 1, \"code\": \"RESIDENTIAL\", \"value\": \"\" }, \"propertyType\": { \"key\": 1, \"code\": \"BUNGLOW\", \"value\": \"\" }, \"propertyUsage\": { \"key\": 1, \"code\": \"VACANT\", \"value\": \"\" }," +
				" \"estimateValAmount\": \"1000000\", \"assetCost\": \"1200000\", \"assetAddress\": { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } } ], \"trancheInfo\": { \"tranchKey\": 123, \"finalDisbursal\": true, \"grossTrancheDisbursalAmount\": \"200000\", \"preEmiAsCharge\": true, \"principleRecoveryFlag\": true, \"disbursalDate\": \"2024-04-11\" } }";
		JSONObject jsonObject=new JSONObject(jsonString);

		Disbursement disbursment=new Disbursement();
		disbursment.setApplicationkey(67567567456l);
		disbursment.setProspectcode("123");
		disbursment.setDisbursementkey(1L);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),anyInt())).thenReturn(disbursment);
		List<DisbursementStage> disbStageList=new ArrayList<>();
		DisbursementStage disbStage=new DisbursementStage();
		disbStage.setStatus("S");
		disbStage.setStatusmessage("Success");
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(anyLong(),anyString(),anyInt())).thenReturn(disbStageList);
		String lmsResponse="{ \"STATUS\": \"S\", \"MESSAGE\": \"SUCCESS\", \"DISBURAL_DETAILS\": [ { \"LOANCHARGEID\": 1000006053, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 400000, \"CHARGENAME\": \"Disbursal Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000003 }, " +
				"{ \"LOANCHARGEID\": 1000006046, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 0, \"CHARGENAME\": \"Upfront Interest Pre-D\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000102 }, { \"LOANCHARGEID\": 1000006055, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 1320, \"CHARGENAME\": \"Excess Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000104 }, " +
				"{ \"LOANCHARGEID\": 1000006049, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Processing Fee Pre-D\", \"DISBURSAL_ID\": 1000000233, " +
				"\"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000111 }, { \"LOANCHARGEID\": 1000006047, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 2500, \"CHARGENAME\": \"IMD\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000120 }, { \"LOANCHARGEID\": 1000006054, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 40000," +
				" \"CHARGENAME\": \"INSURANCE - TATA AIG INSURANCE\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100314 }, { \"LOANCHARGEID\": 1000006048," +
				" \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Technical Fee\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100319 } ] }";
		when(lmsApiHelper.callLmsApi(anyString(), anyString())).thenReturn(lmsResponse);
		when(mongoDBRepository.insertMongoDB(any(), anyString(),
				anyString())).thenReturn("saved");
		List<Tranche> trancheDetails=new ArrayList<>();
		Tranche tranche =new Tranche();
		tranche.setTrancheDetKey(1l);
		trancheDetails.add(tranche);
		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(),anyInt())).thenReturn(trancheDetails);

		List<Beneficiary> benefitaryDetails=new ArrayList<>();
		Beneficiary beneficiary=new Beneficiary();
		beneficiary.setBeneficiaryDetKey(1l);
		beneficiary.setAppAttrbKey(12345l);
		beneficiary.setBeneficiaryType("CO-APPLICANT");
		benefitaryDetails.add(beneficiary);
		when(beneficiaryDetailsRepository
				.findByTrancheDetKeyAndIsActive(anyLong(), anyInt())).thenReturn(benefitaryDetails);


		QmThirdPartyType thirdPartyType=new QmThirdPartyType();
		thirdPartyType.setLmskey("1");
		when(qmThirdPartyTypeRepository.findByLoscodeAndIsactive(anyString(), anyInt())).thenReturn(thirdPartyType);
		QmInstrumentType qmInstrumentType=new QmInstrumentType();
		qmInstrumentType.setLmskey("1");
		when(qmInstrumentTypeRepository
				.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmInstrumentType);
		QmApplicantType applicantType=new QmApplicantType();
		applicantType.setLmskey("1");
		when( qmApplicantTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(applicantType);

		QmGender qmGender=new QmGender();
		when(qmGenderRepository.findByLoscodeAndIsactive(any()
				,	anyInt())).thenReturn(qmGender);
		QmMaritalStatus qmMaritalStatus=new QmMaritalStatus();
		qmMaritalStatus.setLmskey("1");
		when(qmMaritalStatusRepository.findByLoscodeAndIsactive(
				any(),anyInt())).thenReturn(null);
		QmAccountType accountType=new QmAccountType();
		accountType.setLmskey("1");
		when(qmAccountTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(accountType);

		QmConstitution qmConst=new QmConstitution();
		qmConst.setLmskey("1");
		when(qmConstitutionRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmConst);

		QmCustEntityType qmCust=new QmCustEntityType();
		qmCust.setLmskey("1");
		when(qmCustEntityTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCust);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),
				anyInt())).thenReturn(disbursment);
		QmProduct qmProd =new QmProduct();

		qmProd.setLmskey("1");
		when(qmProductRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmProd);
		QmPurposeOfLoan qmPurpose=new QmPurposeOfLoan();
		//when(qmPurposeOfLoanRepository.findByLoscodeAndLmskeyAndIsactive(any(),anyInt())).thenReturn(qmPurpose);
		QmGeo qmGeo=new QmGeo();
		qmGeo.setLmskey("1");
		when(qmGeoRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmGeo);
		QmCityMaster qmCity=new QmCityMaster();
		qmCity.setLmskey("1");

		when(qmCityMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCity);
		QmStateMaster qmState=new QmStateMaster();
		qmState.setLmskey("1");
		when(qmStateMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmState);
		QmResiType qmResiType=new QmResiType();
		qmResiType.setLmskey("1");
		when(qmResiTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmResiType);


		QmAssetCategory assetCategory=new QmAssetCategory();
		when(qmAssetCategoryRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(assetCategory);
		QmPropertyType propertyType = new QmPropertyType();

		when(qmPropertyTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(propertyType);
		QmConstructionStatus constStatus = new QmConstructionStatus();
		when(qmConstructionStatusRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(constStatus);

		when(qmPurposeOfLoanRepository.findByLoscodeAndQmproductlmskeyAndIsactive(
				anyString(), anyString(),
				anyInt())).thenReturn(qmPurpose);
		QmBaseRateType qmBaseRateType = new QmBaseRateType();
		when(qmBaseRateTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmBaseRateType);

		QmRepaymentMode repaymentMode = new QmRepaymentMode();
		when(qmRepaymentModeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(repaymentMode);

		when(disbursementStageRepository
				.findByDisbursementkeyAndApinameAndIsactive(anyLong(),
						anyString(), anyInt())).thenReturn(disbStageList);
		when(disbursementStageRepository.saveAndFlush(any())).thenReturn(disbStage);
		QmAddressType qmAddressType=new QmAddressType();
		qmAddressType.setLmskey("1");
		when(qmAddressTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(qmAddressType);

		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(), anyInt())).thenReturn(trancheDetails);
		assertThrows(VridhiIntegrationServiceException.class ,()->lmsApiIntegrationServiceImpl.initiateVridhiDisbursement(jsonObject, "token"));
	}

	@Test
	public void testInitiateVridhiDisbursement_NullAddressType() {
		String jsonString= "{ \"applicationId\": \"67567567456\", \"custId\": \"8893271136\", \"stage\": \"\", \"locationInfo\": { \"ipAddress\": \"10.1.6.219\", \"latitude\": \"28.6127356\", \"longitude\": \"77.3877269\" }, \"customerBasicInfos\": " +
				"[ { \"demographicInformation\": { \"custId\": \"8893271136\", \"appAttrbKey\": \"12345\", \"name\": { \"firstName\": \"firstname\", \"middleName\": null, \"lastName\": \"lastName\" }, " +
				"\"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], " +
				"\"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, \"personalPanNumber\": \"AJMOT8767N\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname1\", \"middleName\": null, \"lastName\": \"lastName\" }," +
				" \"applicantType\": { \"key\": 1, \"code\": \"1\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\":" +
				" { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, " +
				"{ \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] }, { \"demographicInformation\": { \"custId\": \"562502\", \"appAttrbKey\": \"123456\", \"name\": { \"firstName\": \"firstname2\", " +
				"\"middleName\": null, \"lastName\": \"lastName\" }, \"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], \"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, " +
				"\"personalPanNumber\": \"AJMOT8767P\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname3\", \"middleName\": null, \"lastName\": \"lastName\" }, \"applicantType\": { \"key\": 1, \"code\": \"2\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": " +
				"\"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\"," +
				" \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", " +
				"\"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\"," +
				" \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] } ], \"productInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"businessInfo\": " +
				"{ \"key\": 1, \"code\": \"SAL\", \"value\": \"\" }, \"productTypeInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"productSubTypeInfo\": { \"key\": 1, \"code\": \"PLOTPURCHASEPLUSCONST\", \"value\": \"\" }, \"schemeType\": " +
				"{ \"key\": 1, \"code\": \"HL360\", \"value\": \"\" }, \"branchInfo\": { \"key\": 1, \"code\": \"3094\", \"value\": \"\" }, \"loanInformation\": { \"requestedLoanAmount\": \"200000.0\", \"sanctionLoanAmount\": \"200000.0\", \"tenure\": \"36\", \"roi\": \"15\", \"dueDay\": \"5\", \"spread\": \"3\", \"baseRateType\": { \"key\": 1, \"code\": \"MCLR\", \"value\": \"\" }, " +
				"\"repaymentMode\": { \"key\": 1, \"code\": \"CHEQUE\", \"value\": \"\" } }, \"bankDetails\": [ { \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"REPAYMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, " +
				"{ \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, { \"appAttrbKey\": 123456, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": " +
				"{ \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" } ], \"assetDetials\": [ { \"propertyId\": \"453453453\", \"assetCategory\": { \"key\": 1, \"code\": \"RESIDENTIAL\", \"value\": \"\" }, \"propertyType\": { \"key\": 1, \"code\": \"BUNGLOW\", \"value\": \"\" }, \"propertyUsage\": { \"key\": 1, \"code\": \"VACANT\", \"value\": \"\" }," +
				" \"estimateValAmount\": \"1000000\", \"assetCost\": \"1200000\", \"assetAddress\": { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } } ], \"trancheInfo\": { \"tranchKey\": 123, \"finalDisbursal\": true, \"grossTrancheDisbursalAmount\": \"200000\", \"preEmiAsCharge\": true, \"principleRecoveryFlag\": true, \"disbursalDate\": \"2024-04-11\" } }";
		JSONObject jsonObject=new JSONObject(jsonString);

		Disbursement disbursment=new Disbursement();
		disbursment.setApplicationkey(67567567456l);
		disbursment.setProspectcode("123");
		disbursment.setDisbursementkey(1L);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),anyInt())).thenReturn(disbursment);
		List<DisbursementStage> disbStageList=new ArrayList<>();
		DisbursementStage disbStage=new DisbursementStage();
		disbStage.setStatus("S");
		disbStage.setStatusmessage("Success");
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(anyLong(),anyString(),anyInt())).thenReturn(disbStageList);
		String lmsResponse="{ \"STATUS\": \"S\", \"MESSAGE\": \"SUCCESS\", \"DISBURAL_DETAILS\": [ { \"LOANCHARGEID\": 1000006053, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 400000, \"CHARGENAME\": \"Disbursal Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000003 }, " +
				"{ \"LOANCHARGEID\": 1000006046, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 0, \"CHARGENAME\": \"Upfront Interest Pre-D\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000102 }, { \"LOANCHARGEID\": 1000006055, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 1320, \"CHARGENAME\": \"Excess Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000104 }, " +
				"{ \"LOANCHARGEID\": 1000006049, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Processing Fee Pre-D\", \"DISBURSAL_ID\": 1000000233, " +
				"\"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000111 }, { \"LOANCHARGEID\": 1000006047, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 2500, \"CHARGENAME\": \"IMD\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000120 }, { \"LOANCHARGEID\": 1000006054, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 40000," +
				" \"CHARGENAME\": \"INSURANCE - TATA AIG INSURANCE\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100314 }, { \"LOANCHARGEID\": 1000006048," +
				" \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Technical Fee\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100319 } ] }";
		when(lmsApiHelper.callLmsApi(anyString(), anyString())).thenReturn(lmsResponse);
		when(mongoDBRepository.insertMongoDB(any(), anyString(),
				anyString())).thenReturn("saved");
		List<Tranche> trancheDetails=new ArrayList<>();
		Tranche tranche =new Tranche();
		tranche.setTrancheDetKey(1l);
		trancheDetails.add(tranche);
		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(),anyInt())).thenReturn(trancheDetails);

		List<Beneficiary> benefitaryDetails=new ArrayList<>();
		Beneficiary beneficiary=new Beneficiary();
		beneficiary.setBeneficiaryDetKey(1l);
		beneficiary.setAppAttrbKey(12345l);
		beneficiary.setBeneficiaryType("CO-APPLICANT");
		benefitaryDetails.add(beneficiary);
		when(beneficiaryDetailsRepository
				.findByTrancheDetKeyAndIsActive(anyLong(), anyInt())).thenReturn(benefitaryDetails);


		QmThirdPartyType thirdPartyType=new QmThirdPartyType();
		thirdPartyType.setLmskey("1");
		when(qmThirdPartyTypeRepository.findByLoscodeAndIsactive(anyString(), anyInt())).thenReturn(thirdPartyType);
		QmInstrumentType qmInstrumentType=new QmInstrumentType();
		qmInstrumentType.setLmskey("1");
		when(qmInstrumentTypeRepository
				.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmInstrumentType);
		QmApplicantType applicantType=new QmApplicantType();
		applicantType.setLmskey("1");
		when( qmApplicantTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(applicantType);

		QmGender qmGender=new QmGender();
		when(qmGenderRepository.findByLoscodeAndIsactive(any()
				,	anyInt())).thenReturn(qmGender);
		QmMaritalStatus qmMaritalStatus=new QmMaritalStatus();
		qmMaritalStatus.setLmskey("1");
		when(qmMaritalStatusRepository.findByLoscodeAndIsactive(
				any(),anyInt())).thenReturn(qmMaritalStatus);
		QmAccountType accountType=new QmAccountType();
		accountType.setLmskey("1");
		when(qmAccountTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(accountType);

		QmConstitution qmConst=new QmConstitution();
		qmConst.setLmskey("1");
		when(qmConstitutionRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmConst);

		QmCustEntityType qmCust=new QmCustEntityType();
		qmCust.setLmskey("1");
		when(qmCustEntityTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCust);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),
				anyInt())).thenReturn(disbursment);
		QmProduct qmProd =new QmProduct();

		qmProd.setLmskey("1");
		when(qmProductRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmProd);
		QmPurposeOfLoan qmPurpose=new QmPurposeOfLoan();
		//when(qmPurposeOfLoanRepository.findByLoscodeAndLmskeyAndIsactive(any(),anyInt())).thenReturn(qmPurpose);
		QmGeo qmGeo=new QmGeo();
		qmGeo.setLmskey("1");
		when(qmGeoRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmGeo);
		QmCityMaster qmCity=new QmCityMaster();
		qmCity.setLmskey("1");

		when(qmCityMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCity);
		QmStateMaster qmState=new QmStateMaster();
		qmState.setLmskey("1");
		when(qmStateMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmState);
		QmResiType qmResiType=new QmResiType();
		qmResiType.setLmskey("1");
		when(qmResiTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmResiType);


		QmAssetCategory assetCategory=new QmAssetCategory();
		when(qmAssetCategoryRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(assetCategory);
		QmPropertyType propertyType = new QmPropertyType();

		when(qmPropertyTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(propertyType);
		QmConstructionStatus constStatus = new QmConstructionStatus();
		when(qmConstructionStatusRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(constStatus);

		when(qmPurposeOfLoanRepository.findByLoscodeAndQmproductlmskeyAndIsactive(
				anyString(), anyString(),
				anyInt())).thenReturn(qmPurpose);
		QmBaseRateType qmBaseRateType = new QmBaseRateType();
		when(qmBaseRateTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmBaseRateType);

		QmRepaymentMode repaymentMode = new QmRepaymentMode();
		when(qmRepaymentModeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(repaymentMode);

		when(disbursementStageRepository
				.findByDisbursementkeyAndApinameAndIsactive(anyLong(),
						anyString(), anyInt())).thenReturn(disbStageList);
		when(disbursementStageRepository.saveAndFlush(any())).thenReturn(disbStage);
		QmAddressType qmAddressType=new QmAddressType();
		qmAddressType.setLmskey("1");
		when(qmAddressTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(null);

		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(), anyInt())).thenReturn(trancheDetails);
		assertThrows(VridhiIntegrationServiceException.class ,()->lmsApiIntegrationServiceImpl.initiateVridhiDisbursement(jsonObject, "token"));
	}


	@Test
	public void testInitiateVridhiDisbursement_NullRepaymant() {
		String jsonString= "{ \"applicationId\": \"67567567456\", \"custId\": \"8893271136\", \"stage\": \"\", \"locationInfo\": { \"ipAddress\": \"10.1.6.219\", \"latitude\": \"28.6127356\", \"longitude\": \"77.3877269\" }, \"customerBasicInfos\": " +
				"[ { \"demographicInformation\": { \"custId\": \"8893271136\", \"appAttrbKey\": \"12345\", \"name\": { \"firstName\": \"firstname\", \"middleName\": null, \"lastName\": \"lastName\" }, " +
				"\"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], " +
				"\"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, \"personalPanNumber\": \"AJMOT8767N\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname1\", \"middleName\": null, \"lastName\": \"lastName\" }," +
				" \"applicantType\": { \"key\": 1, \"code\": \"1\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\":" +
				" { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, " +
				"{ \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] }, { \"demographicInformation\": { \"custId\": \"562502\", \"appAttrbKey\": \"123456\", \"name\": { \"firstName\": \"firstname2\", " +
				"\"middleName\": null, \"lastName\": \"lastName\" }, \"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], \"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, " +
				"\"personalPanNumber\": \"AJMOT8767P\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname3\", \"middleName\": null, \"lastName\": \"lastName\" }, \"applicantType\": { \"key\": 1, \"code\": \"2\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": " +
				"\"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\"," +
				" \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", " +
				"\"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\"," +
				" \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] } ], \"productInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"businessInfo\": " +
				"{ \"key\": 1, \"code\": \"SAL\", \"value\": \"\" }, \"productTypeInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"productSubTypeInfo\": { \"key\": 1, \"code\": \"PLOTPURCHASEPLUSCONST\", \"value\": \"\" }, \"schemeType\": " +
				"{ \"key\": 1, \"code\": \"HL360\", \"value\": \"\" }, \"branchInfo\": { \"key\": 1, \"code\": \"3094\", \"value\": \"\" }, \"loanInformation\": { \"requestedLoanAmount\": \"200000.0\", \"sanctionLoanAmount\": \"200000.0\", \"tenure\": \"36\", \"roi\": \"15\", \"dueDay\": \"5\", \"spread\": \"3\", \"baseRateType\": { \"key\": 1, \"code\": \"MCLR\", \"value\": \"\" }, " +
				"\"repaymentMode\": { \"key\": 1, \"code\": \"CHEQUE\", \"value\": \"\" } }, \"bankDetails\": [ { \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"REPAYMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, " +
				"{ \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, { \"appAttrbKey\": 123456, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": " +
				"{ \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" } ], \"assetDetials\": [ { \"propertyId\": \"453453453\", \"assetCategory\": { \"key\": 1, \"code\": \"RESIDENTIAL\", \"value\": \"\" }, \"propertyType\": { \"key\": 1, \"code\": \"BUNGLOW\", \"value\": \"\" }, \"propertyUsage\": { \"key\": 1, \"code\": \"VACANT\", \"value\": \"\" }," +
				" \"estimateValAmount\": \"1000000\", \"assetCost\": \"1200000\", \"assetAddress\": { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } } ], \"trancheInfo\": { \"tranchKey\": 123, \"finalDisbursal\": true, \"grossTrancheDisbursalAmount\": \"200000\", \"preEmiAsCharge\": true, \"principleRecoveryFlag\": true, \"disbursalDate\": \"2024-04-11\" } }";
		JSONObject jsonObject=new JSONObject(jsonString);

		Disbursement disbursment=new Disbursement();
		disbursment.setApplicationkey(67567567456l);
		disbursment.setProspectcode("123");
		disbursment.setDisbursementkey(1L);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),anyInt())).thenReturn(disbursment);
		List<DisbursementStage> disbStageList=new ArrayList<>();
		DisbursementStage disbStage=new DisbursementStage();
		disbStage.setStatus("S");
		disbStage.setStatusmessage("Success");
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(anyLong(),anyString(),anyInt())).thenReturn(disbStageList);
		String lmsResponse="{ \"STATUS\": \"S\", \"MESSAGE\": \"SUCCESS\", \"DISBURAL_DETAILS\": [ { \"LOANCHARGEID\": 1000006053, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 400000, \"CHARGENAME\": \"Disbursal Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000003 }, " +
				"{ \"LOANCHARGEID\": 1000006046, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 0, \"CHARGENAME\": \"Upfront Interest Pre-D\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000102 }, { \"LOANCHARGEID\": 1000006055, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 1320, \"CHARGENAME\": \"Excess Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000104 }, " +
				"{ \"LOANCHARGEID\": 1000006049, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Processing Fee Pre-D\", \"DISBURSAL_ID\": 1000000233, " +
				"\"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000111 }, { \"LOANCHARGEID\": 1000006047, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 2500, \"CHARGENAME\": \"IMD\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000120 }, { \"LOANCHARGEID\": 1000006054, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 40000," +
				" \"CHARGENAME\": \"INSURANCE - TATA AIG INSURANCE\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100314 }, { \"LOANCHARGEID\": 1000006048," +
				" \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Technical Fee\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100319 } ] }";
		when(lmsApiHelper.callLmsApi(anyString(), anyString())).thenReturn(lmsResponse);
		when(mongoDBRepository.insertMongoDB(any(), anyString(),
				anyString())).thenReturn("saved");
		List<Tranche> trancheDetails=new ArrayList<>();
		Tranche tranche =new Tranche();
		tranche.setTrancheDetKey(1l);
		trancheDetails.add(tranche);
		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(),anyInt())).thenReturn(trancheDetails);

		List<Beneficiary> benefitaryDetails=new ArrayList<>();
		Beneficiary beneficiary=new Beneficiary();
		beneficiary.setBeneficiaryDetKey(1l);
		beneficiary.setAppAttrbKey(12345l);
		beneficiary.setBeneficiaryType("CO-APPLICANT");
		benefitaryDetails.add(beneficiary);
		when(beneficiaryDetailsRepository
				.findByTrancheDetKeyAndIsActive(anyLong(), anyInt())).thenReturn(benefitaryDetails);


		QmThirdPartyType thirdPartyType=new QmThirdPartyType();
		thirdPartyType.setLmskey("1");
		when(qmThirdPartyTypeRepository.findByLoscodeAndIsactive(anyString(), anyInt())).thenReturn(thirdPartyType);
		QmInstrumentType qmInstrumentType=new QmInstrumentType();
		qmInstrumentType.setLmskey("1");
		when(qmInstrumentTypeRepository
				.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmInstrumentType);
		QmApplicantType applicantType=new QmApplicantType();
		applicantType.setLmskey("1");
		when( qmApplicantTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(applicantType);

		QmGender qmGender=new QmGender();
		when(qmGenderRepository.findByLoscodeAndIsactive(any()
				,	anyInt())).thenReturn(qmGender);
		QmMaritalStatus qmMaritalStatus=new QmMaritalStatus();
		qmMaritalStatus.setLmskey("1");
		when(qmMaritalStatusRepository.findByLoscodeAndIsactive(
				any(),anyInt())).thenReturn(qmMaritalStatus);
		QmAccountType accountType=new QmAccountType();
		accountType.setLmskey("1");
		when(qmAccountTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(accountType);

		QmConstitution qmConst=new QmConstitution();
		qmConst.setLmskey("1");
		when(qmConstitutionRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmConst);

		QmCustEntityType qmCust=new QmCustEntityType();
		qmCust.setLmskey("1");
		when(qmCustEntityTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCust);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),
				anyInt())).thenReturn(disbursment);
		QmProduct qmProd =new QmProduct();

		qmProd.setLmskey("1");
		when(qmProductRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmProd);
		QmPurposeOfLoan qmPurpose=new QmPurposeOfLoan();
		//when(qmPurposeOfLoanRepository.findByLoscodeAndLmskeyAndIsactive(any(),anyInt())).thenReturn(qmPurpose);
		QmGeo qmGeo=new QmGeo();
		qmGeo.setLmskey("1");
		when(qmGeoRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmGeo);
		QmCityMaster qmCity=new QmCityMaster();
		qmCity.setLmskey("1");

		when(qmCityMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCity);
		QmStateMaster qmState=new QmStateMaster();
		qmState.setLmskey("1");
		when(qmStateMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmState);
		QmResiType qmResiType=new QmResiType();
		qmResiType.setLmskey("1");
		when(qmResiTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmResiType);


		QmAssetCategory assetCategory=new QmAssetCategory();
		when(qmAssetCategoryRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(assetCategory);
		QmPropertyType propertyType = new QmPropertyType();

		when(qmPropertyTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(propertyType);
		QmConstructionStatus constStatus = new QmConstructionStatus();
		when(qmConstructionStatusRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(constStatus);

		when(qmPurposeOfLoanRepository.findByLoscodeAndQmproductlmskeyAndIsactive(
				anyString(), anyString(),
				anyInt())).thenReturn(qmPurpose);
		QmBaseRateType qmBaseRateType = new QmBaseRateType();
		when(qmBaseRateTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmBaseRateType);

		QmRepaymentMode repaymentMode = new QmRepaymentMode();
		when(qmRepaymentModeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(null);

		when(disbursementStageRepository
				.findByDisbursementkeyAndApinameAndIsactive(anyLong(),
						anyString(), anyInt())).thenReturn(disbStageList);
		when(disbursementStageRepository.saveAndFlush(any())).thenReturn(disbStage);
		QmAddressType qmAddressType=new QmAddressType();
		qmAddressType.setLmskey("1");
		when(qmAddressTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(qmAddressType);

		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(), anyInt())).thenReturn(trancheDetails);
		assertThrows(VridhiIntegrationServiceException.class ,()->lmsApiIntegrationServiceImpl.initiateVridhiDisbursement(jsonObject, "token"));
	}

	@Test
	public void testInitiateVridhiDisbursement_NullPurposeOfLoan() {
		String jsonString= "{ \"applicationId\": \"67567567456\", \"custId\": \"8893271136\", \"stage\": \"\", \"locationInfo\": { \"ipAddress\": \"10.1.6.219\", \"latitude\": \"28.6127356\", \"longitude\": \"77.3877269\" }, \"customerBasicInfos\": " +
				"[ { \"demographicInformation\": { \"custId\": \"8893271136\", \"appAttrbKey\": \"12345\", \"name\": { \"firstName\": \"firstname\", \"middleName\": null, \"lastName\": \"lastName\" }, " +
				"\"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], " +
				"\"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, \"personalPanNumber\": \"AJMOT8767N\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname1\", \"middleName\": null, \"lastName\": \"lastName\" }," +
				" \"applicantType\": { \"key\": 1, \"code\": \"1\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\":" +
				" { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, " +
				"{ \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] }, { \"demographicInformation\": { \"custId\": \"562502\", \"appAttrbKey\": \"123456\", \"name\": { \"firstName\": \"firstname2\", " +
				"\"middleName\": null, \"lastName\": \"lastName\" }, \"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], \"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, " +
				"\"personalPanNumber\": \"AJMOT8767P\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname3\", \"middleName\": null, \"lastName\": \"lastName\" }, \"applicantType\": { \"key\": 1, \"code\": \"2\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": " +
				"\"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\"," +
				" \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", " +
				"\"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\"," +
				" \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] } ], \"productInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"businessInfo\": " +
				"{ \"key\": 1, \"code\": \"SAL\", \"value\": \"\" }, \"productTypeInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"productSubTypeInfo\": { \"key\": 1, \"code\": \"PLOTPURCHASEPLUSCONST\", \"value\": \"\" }, \"schemeType\": " +
				"{ \"key\": 1, \"code\": \"HL360\", \"value\": \"\" }, \"branchInfo\": { \"key\": 1, \"code\": \"3094\", \"value\": \"\" }, \"loanInformation\": { \"requestedLoanAmount\": \"200000.0\", \"sanctionLoanAmount\": \"200000.0\", \"tenure\": \"36\", \"roi\": \"15\", \"dueDay\": \"5\", \"spread\": \"3\", \"baseRateType\": { \"key\": 1, \"code\": \"MCLR\", \"value\": \"\" }, " +
				"\"repaymentMode\": { \"key\": 1, \"code\": \"CHEQUE\", \"value\": \"\" } }, \"bankDetails\": [ { \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"REPAYMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, " +
				"{ \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, { \"appAttrbKey\": 123456, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": " +
				"{ \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" } ], \"assetDetials\": [ { \"propertyId\": \"453453453\", \"assetCategory\": { \"key\": 1, \"code\": \"RESIDENTIAL\", \"value\": \"\" }, \"propertyType\": { \"key\": 1, \"code\": \"BUNGLOW\", \"value\": \"\" }, \"propertyUsage\": { \"key\": 1, \"code\": \"VACANT\", \"value\": \"\" }," +
				" \"estimateValAmount\": \"1000000\", \"assetCost\": \"1200000\", \"assetAddress\": { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } } ], \"trancheInfo\": { \"tranchKey\": 123, \"finalDisbursal\": true, \"grossTrancheDisbursalAmount\": \"200000\", \"preEmiAsCharge\": true, \"principleRecoveryFlag\": true, \"disbursalDate\": \"2024-04-11\" } }";
		JSONObject jsonObject=new JSONObject(jsonString);

		Disbursement disbursment=new Disbursement();
		disbursment.setApplicationkey(67567567456l);
		disbursment.setProspectcode("123");
		disbursment.setDisbursementkey(1L);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),anyInt())).thenReturn(disbursment);
		List<DisbursementStage> disbStageList=new ArrayList<>();
		DisbursementStage disbStage=new DisbursementStage();
		disbStage.setStatus("S");
		disbStage.setStatusmessage("Success");
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(anyLong(),anyString(),anyInt())).thenReturn(disbStageList);
		String lmsResponse="{ \"STATUS\": \"S\", \"MESSAGE\": \"SUCCESS\", \"DISBURAL_DETAILS\": [ { \"LOANCHARGEID\": 1000006053, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 400000, \"CHARGENAME\": \"Disbursal Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000003 }, " +
				"{ \"LOANCHARGEID\": 1000006046, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 0, \"CHARGENAME\": \"Upfront Interest Pre-D\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000102 }, { \"LOANCHARGEID\": 1000006055, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 1320, \"CHARGENAME\": \"Excess Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000104 }, " +
				"{ \"LOANCHARGEID\": 1000006049, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Processing Fee Pre-D\", \"DISBURSAL_ID\": 1000000233, " +
				"\"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000111 }, { \"LOANCHARGEID\": 1000006047, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 2500, \"CHARGENAME\": \"IMD\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000120 }, { \"LOANCHARGEID\": 1000006054, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 40000," +
				" \"CHARGENAME\": \"INSURANCE - TATA AIG INSURANCE\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100314 }, { \"LOANCHARGEID\": 1000006048," +
				" \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Technical Fee\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100319 } ] }";
		when(lmsApiHelper.callLmsApi(anyString(), anyString())).thenReturn(lmsResponse);
		when(mongoDBRepository.insertMongoDB(any(), anyString(),
				anyString())).thenReturn("saved");
		List<Tranche> trancheDetails=new ArrayList<>();
		Tranche tranche =new Tranche();
		tranche.setTrancheDetKey(1l);
		trancheDetails.add(tranche);
		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(),anyInt())).thenReturn(trancheDetails);

		List<Beneficiary> benefitaryDetails=new ArrayList<>();
		Beneficiary beneficiary=new Beneficiary();
		beneficiary.setBeneficiaryDetKey(1l);
		beneficiary.setAppAttrbKey(12345l);
		beneficiary.setBeneficiaryType("CO-APPLICANT");
		benefitaryDetails.add(beneficiary);
		when(beneficiaryDetailsRepository
				.findByTrancheDetKeyAndIsActive(anyLong(), anyInt())).thenReturn(benefitaryDetails);


		QmThirdPartyType thirdPartyType=new QmThirdPartyType();
		thirdPartyType.setLmskey("1");
		when(qmThirdPartyTypeRepository.findByLoscodeAndIsactive(anyString(), anyInt())).thenReturn(thirdPartyType);
		QmInstrumentType qmInstrumentType=new QmInstrumentType();
		qmInstrumentType.setLmskey("1");
		when(qmInstrumentTypeRepository
				.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmInstrumentType);
		QmApplicantType applicantType=new QmApplicantType();
		applicantType.setLmskey("1");
		when( qmApplicantTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(applicantType);

		QmGender qmGender=new QmGender();
		when(qmGenderRepository.findByLoscodeAndIsactive(any()
				,	anyInt())).thenReturn(qmGender);
		QmMaritalStatus qmMaritalStatus=new QmMaritalStatus();
		qmMaritalStatus.setLmskey("1");
		when(qmMaritalStatusRepository.findByLoscodeAndIsactive(
				any(),anyInt())).thenReturn(qmMaritalStatus);
		QmAccountType accountType=new QmAccountType();
		accountType.setLmskey("1");
		when(qmAccountTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(accountType);

		QmConstitution qmConst=new QmConstitution();
		qmConst.setLmskey("1");
		when(qmConstitutionRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmConst);

		QmCustEntityType qmCust=new QmCustEntityType();
		qmCust.setLmskey("1");
		when(qmCustEntityTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCust);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),
				anyInt())).thenReturn(disbursment);
		QmProduct qmProd =new QmProduct();

		qmProd.setLmskey("1");
		when(qmProductRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmProd);
		QmPurposeOfLoan qmPurpose=new QmPurposeOfLoan();
		//when(qmPurposeOfLoanRepository.findByLoscodeAndLmskeyAndIsactive(any(),anyInt())).thenReturn(qmPurpose);
		QmGeo qmGeo=new QmGeo();
		qmGeo.setLmskey("1");
		when(qmGeoRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmGeo);
		QmCityMaster qmCity=new QmCityMaster();
		qmCity.setLmskey("1");

		when(qmCityMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCity);
		QmStateMaster qmState=new QmStateMaster();
		qmState.setLmskey("1");
		when(qmStateMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmState);
		QmResiType qmResiType=new QmResiType();
		qmResiType.setLmskey("1");
		when(qmResiTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmResiType);


		QmAssetCategory assetCategory=new QmAssetCategory();
		when(qmAssetCategoryRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(assetCategory);
		QmPropertyType propertyType = new QmPropertyType();

		when(qmPropertyTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(propertyType);
		QmConstructionStatus constStatus = new QmConstructionStatus();
		when(qmConstructionStatusRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(constStatus);

		when(qmPurposeOfLoanRepository.findByLoscodeAndQmproductlmskeyAndIsactive(
				anyString(), anyString(),
				anyInt())).thenReturn(null);
		QmBaseRateType qmBaseRateType = new QmBaseRateType();
		when(qmBaseRateTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(null);

		QmRepaymentMode repaymentMode = new QmRepaymentMode();
		when(qmRepaymentModeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(repaymentMode);

		when(disbursementStageRepository
				.findByDisbursementkeyAndApinameAndIsactive(anyLong(),
						anyString(), anyInt())).thenReturn(disbStageList);
		when(disbursementStageRepository.saveAndFlush(any())).thenReturn(null);
		QmAddressType qmAddressType=new QmAddressType();
		qmAddressType.setLmskey("1");
		when(qmAddressTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(qmAddressType);

		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(), anyInt())).thenReturn(trancheDetails);
		assertThrows(VridhiIntegrationServiceException.class ,()->lmsApiIntegrationServiceImpl.initiateVridhiDisbursement(jsonObject, "token"));
	}


	@Test
	public void testInitiateVridhiDisbursement_NullPropertyType() {
		String jsonString= "{ \"applicationId\": \"67567567456\", \"custId\": \"8893271136\", \"stage\": \"\", \"locationInfo\": { \"ipAddress\": \"10.1.6.219\", \"latitude\": \"28.6127356\", \"longitude\": \"77.3877269\" }, \"customerBasicInfos\": " +
				"[ { \"demographicInformation\": { \"custId\": \"8893271136\", \"appAttrbKey\": \"12345\", \"name\": { \"firstName\": \"firstname\", \"middleName\": null, \"lastName\": \"lastName\" }, " +
				"\"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], " +
				"\"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, \"personalPanNumber\": \"AJMOT8767N\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname1\", \"middleName\": null, \"lastName\": \"lastName\" }," +
				" \"applicantType\": { \"key\": 1, \"code\": \"1\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\":" +
				" { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, " +
				"{ \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] }, { \"demographicInformation\": { \"custId\": \"562502\", \"appAttrbKey\": \"123456\", \"name\": { \"firstName\": \"firstname2\", " +
				"\"middleName\": null, \"lastName\": \"lastName\" }, \"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], \"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, " +
				"\"personalPanNumber\": \"AJMOT8767P\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname3\", \"middleName\": null, \"lastName\": \"lastName\" }, \"applicantType\": { \"key\": 1, \"code\": \"2\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": " +
				"\"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\"," +
				" \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", " +
				"\"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\"," +
				" \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] } ], \"productInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"businessInfo\": " +
				"{ \"key\": 1, \"code\": \"SAL\", \"value\": \"\" }, \"productTypeInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"productSubTypeInfo\": { \"key\": 1, \"code\": \"PLOTPURCHASEPLUSCONST\", \"value\": \"\" }, \"schemeType\": " +
				"{ \"key\": 1, \"code\": \"HL360\", \"value\": \"\" }, \"branchInfo\": { \"key\": 1, \"code\": \"3094\", \"value\": \"\" }, \"loanInformation\": { \"requestedLoanAmount\": \"200000.0\", \"sanctionLoanAmount\": \"200000.0\", \"tenure\": \"36\", \"roi\": \"15\", \"dueDay\": \"5\", \"spread\": \"3\", \"baseRateType\": { \"key\": 1, \"code\": \"MCLR\", \"value\": \"\" }, " +
				"\"repaymentMode\": { \"key\": 1, \"code\": \"CHEQUE\", \"value\": \"\" } }, \"bankDetails\": [ { \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"REPAYMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, " +
				"{ \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, { \"appAttrbKey\": 123456, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": " +
				"{ \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" } ], \"assetDetials\": [ { \"propertyId\": \"453453453\", \"assetCategory\": { \"key\": 1, \"code\": \"RESIDENTIAL\", \"value\": \"\" }, \"propertyType\": { \"key\": 1, \"code\": \"BUNGLOW\", \"value\": \"\" }, \"propertyUsage\": { \"key\": 1, \"code\": \"VACANT\", \"value\": \"\" }," +
				" \"estimateValAmount\": \"1000000\", \"assetCost\": \"1200000\", \"assetAddress\": { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } } ], \"trancheInfo\": { \"tranchKey\": 123, \"finalDisbursal\": true, \"grossTrancheDisbursalAmount\": \"200000\", \"preEmiAsCharge\": true, \"principleRecoveryFlag\": true, \"disbursalDate\": \"2024-04-11\" } }";
		JSONObject jsonObject=new JSONObject(jsonString);

		Disbursement disbursment=new Disbursement();
		disbursment.setApplicationkey(67567567456l);
		disbursment.setProspectcode("123");
		disbursment.setDisbursementkey(1L);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),anyInt())).thenReturn(disbursment);
		List<DisbursementStage> disbStageList=new ArrayList<>();
		DisbursementStage disbStage=new DisbursementStage();
		disbStage.setStatus("S");
		disbStage.setStatusmessage("Success");
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(anyLong(),anyString(),anyInt())).thenReturn(disbStageList);
		String lmsResponse="{ \"STATUS\": \"S\", \"MESSAGE\": \"SUCCESS\", \"DISBURAL_DETAILS\": [ { \"LOANCHARGEID\": 1000006053, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 400000, \"CHARGENAME\": \"Disbursal Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000003 }, " +
				"{ \"LOANCHARGEID\": 1000006046, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 0, \"CHARGENAME\": \"Upfront Interest Pre-D\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000102 }, { \"LOANCHARGEID\": 1000006055, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 1320, \"CHARGENAME\": \"Excess Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000104 }, " +
				"{ \"LOANCHARGEID\": 1000006049, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Processing Fee Pre-D\", \"DISBURSAL_ID\": 1000000233, " +
				"\"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000111 }, { \"LOANCHARGEID\": 1000006047, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 2500, \"CHARGENAME\": \"IMD\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000120 }, { \"LOANCHARGEID\": 1000006054, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 40000," +
				" \"CHARGENAME\": \"INSURANCE - TATA AIG INSURANCE\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100314 }, { \"LOANCHARGEID\": 1000006048," +
				" \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Technical Fee\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100319 } ] }";
		when(lmsApiHelper.callLmsApi(anyString(), anyString())).thenReturn(lmsResponse);
		when(mongoDBRepository.insertMongoDB(any(), anyString(),
				anyString())).thenReturn("saved");
		List<Tranche> trancheDetails=new ArrayList<>();
		Tranche tranche =new Tranche();
		tranche.setTrancheDetKey(1l);
		trancheDetails.add(tranche);
		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(),anyInt())).thenReturn(trancheDetails);

		List<Beneficiary> benefitaryDetails=new ArrayList<>();
		Beneficiary beneficiary=new Beneficiary();
		beneficiary.setBeneficiaryDetKey(1l);
		beneficiary.setAppAttrbKey(12345l);
		beneficiary.setBeneficiaryType("CO-APPLICANT");
		benefitaryDetails.add(beneficiary);
		when(beneficiaryDetailsRepository
				.findByTrancheDetKeyAndIsActive(anyLong(), anyInt())).thenReturn(benefitaryDetails);


		QmThirdPartyType thirdPartyType=new QmThirdPartyType();
		thirdPartyType.setLmskey("1");
		when(qmThirdPartyTypeRepository.findByLoscodeAndIsactive(anyString(), anyInt())).thenReturn(thirdPartyType);
		QmInstrumentType qmInstrumentType=new QmInstrumentType();
		qmInstrumentType.setLmskey("1");
		when(qmInstrumentTypeRepository
				.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmInstrumentType);
		QmApplicantType applicantType=new QmApplicantType();
		applicantType.setLmskey("1");
		when( qmApplicantTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(applicantType);

		QmGender qmGender=new QmGender();
		when(qmGenderRepository.findByLoscodeAndIsactive(any()
				,	anyInt())).thenReturn(qmGender);
		QmMaritalStatus qmMaritalStatus=new QmMaritalStatus();
		qmMaritalStatus.setLmskey("1");
		when(qmMaritalStatusRepository.findByLoscodeAndIsactive(
				any(),anyInt())).thenReturn(qmMaritalStatus);
		QmAccountType accountType=new QmAccountType();
		accountType.setLmskey("1");
		when(qmAccountTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(accountType);

		QmConstitution qmConst=new QmConstitution();
		qmConst.setLmskey("1");
		when(qmConstitutionRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmConst);

		QmCustEntityType qmCust=new QmCustEntityType();
		qmCust.setLmskey("1");
		when(qmCustEntityTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCust);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),
				anyInt())).thenReturn(disbursment);
		QmProduct qmProd =new QmProduct();

		qmProd.setLmskey("1");
		when(qmProductRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmProd);
		QmPurposeOfLoan qmPurpose=new QmPurposeOfLoan();
		//when(qmPurposeOfLoanRepository.findByLoscodeAndLmskeyAndIsactive(any(),anyInt())).thenReturn(qmPurpose);
		QmGeo qmGeo=new QmGeo();
		qmGeo.setLmskey("1");
		when(qmGeoRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmGeo);
		QmCityMaster qmCity=new QmCityMaster();
		qmCity.setLmskey("1");

		when(qmCityMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCity);
		QmStateMaster qmState=new QmStateMaster();
		qmState.setLmskey("1");
		when(qmStateMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmState);
		QmResiType qmResiType=new QmResiType();
		qmResiType.setLmskey("1");
		when(qmResiTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmResiType);


		QmAssetCategory assetCategory=new QmAssetCategory();
		when(qmAssetCategoryRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(assetCategory);
		QmPropertyType propertyType = new QmPropertyType();

		when(qmPropertyTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(null);
		QmConstructionStatus constStatus = new QmConstructionStatus();
		when(qmConstructionStatusRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(constStatus);

		when(qmPurposeOfLoanRepository.findByLoscodeAndQmproductlmskeyAndIsactive(
				anyString(), anyString(),
				anyInt())).thenReturn(qmPurpose);
		QmBaseRateType qmBaseRateType = new QmBaseRateType();
		when(qmBaseRateTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmBaseRateType);

		QmRepaymentMode repaymentMode = new QmRepaymentMode();
		when(qmRepaymentModeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(repaymentMode);

		when(disbursementStageRepository
				.findByDisbursementkeyAndApinameAndIsactive(anyLong(),
						anyString(), anyInt())).thenReturn(disbStageList);
		when(disbursementStageRepository.saveAndFlush(any())).thenReturn(disbStage);
		QmAddressType qmAddressType=new QmAddressType();
		qmAddressType.setLmskey("1");
		when(qmAddressTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(qmAddressType);

		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(), anyInt())).thenReturn(trancheDetails);
		assertThrows(VridhiIntegrationServiceException.class ,()->lmsApiIntegrationServiceImpl.initiateVridhiDisbursement(jsonObject, "token"));
	}

	@Test
	public void testInitiateVridhiDisbursement_NullCustEntity() {
		String jsonString= "{ \"applicationId\": \"67567567456\", \"custId\": \"8893271136\", \"stage\": \"\", \"locationInfo\": { \"ipAddress\": \"10.1.6.219\", \"latitude\": \"28.6127356\", \"longitude\": \"77.3877269\" }, \"customerBasicInfos\": " +
				"[ { \"demographicInformation\": { \"custId\": \"8893271136\", \"appAttrbKey\": \"12345\", \"name\": { \"firstName\": \"firstname\", \"middleName\": null, \"lastName\": \"lastName\" }, " +
				"\"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], " +
				"\"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, \"personalPanNumber\": \"AJMOT8767N\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname1\", \"middleName\": null, \"lastName\": \"lastName\" }," +
				" \"applicantType\": { \"key\": 1, \"code\": \"1\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\":" +
				" { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, " +
				"{ \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] }, { \"demographicInformation\": { \"custId\": \"562502\", \"appAttrbKey\": \"123456\", \"name\": { \"firstName\": \"firstname2\", " +
				"\"middleName\": null, \"lastName\": \"lastName\" }, \"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], \"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, " +
				"\"personalPanNumber\": \"AJMOT8767P\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname3\", \"middleName\": null, \"lastName\": \"lastName\" }, \"applicantType\": { \"key\": 1, \"code\": \"2\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": " +
				"\"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\"," +
				" \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", " +
				"\"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\"," +
				" \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] } ], \"productInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"businessInfo\": " +
				"{ \"key\": 1, \"code\": \"SAL\", \"value\": \"\" }, \"productTypeInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"productSubTypeInfo\": { \"key\": 1, \"code\": \"PLOTPURCHASEPLUSCONST\", \"value\": \"\" }, \"schemeType\": " +
				"{ \"key\": 1, \"code\": \"HL360\", \"value\": \"\" }, \"branchInfo\": { \"key\": 1, \"code\": \"3094\", \"value\": \"\" }, \"loanInformation\": { \"requestedLoanAmount\": \"200000.0\", \"sanctionLoanAmount\": \"200000.0\", \"tenure\": \"36\", \"roi\": \"15\", \"dueDay\": \"5\", \"spread\": \"3\", \"baseRateType\": { \"key\": 1, \"code\": \"MCLR\", \"value\": \"\" }, " +
				"\"repaymentMode\": { \"key\": 1, \"code\": \"CHEQUE\", \"value\": \"\" } }, \"bankDetails\": [ { \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"REPAYMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, " +
				"{ \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, { \"appAttrbKey\": 123456, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": " +
				"{ \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" } ], \"assetDetials\": [ { \"propertyId\": \"453453453\", \"assetCategory\": { \"key\": 1, \"code\": \"RESIDENTIAL\", \"value\": \"\" }, \"propertyType\": { \"key\": 1, \"code\": \"BUNGLOW\", \"value\": \"\" }, \"propertyUsage\": { \"key\": 1, \"code\": \"VACANT\", \"value\": \"\" }," +
				" \"estimateValAmount\": \"1000000\", \"assetCost\": \"1200000\", \"assetAddress\": { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } } ], \"trancheInfo\": { \"tranchKey\": 123, \"finalDisbursal\": true, \"grossTrancheDisbursalAmount\": \"200000\", \"preEmiAsCharge\": true, \"principleRecoveryFlag\": true, \"disbursalDate\": \"2024-04-11\" } }";
		JSONObject jsonObject=new JSONObject(jsonString);

		Disbursement disbursment=new Disbursement();
		disbursment.setApplicationkey(67567567456l);
		disbursment.setProspectcode("123");
		disbursment.setDisbursementkey(1L);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),anyInt())).thenReturn(disbursment);
		List<DisbursementStage> disbStageList=new ArrayList<>();
		DisbursementStage disbStage=new DisbursementStage();
		disbStage.setStatus("S");
		disbStage.setStatusmessage("Success");
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(anyLong(),anyString(),anyInt())).thenReturn(disbStageList);
		String lmsResponse="{ \"STATUS\": \"S\", \"MESSAGE\": \"SUCCESS\", \"DISBURAL_DETAILS\": [ { \"LOANCHARGEID\": 1000006053, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 400000, \"CHARGENAME\": \"Disbursal Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000003 }, " +
				"{ \"LOANCHARGEID\": 1000006046, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 0, \"CHARGENAME\": \"Upfront Interest Pre-D\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000102 }, { \"LOANCHARGEID\": 1000006055, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 1320, \"CHARGENAME\": \"Excess Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000104 }, " +
				"{ \"LOANCHARGEID\": 1000006049, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Processing Fee Pre-D\", \"DISBURSAL_ID\": 1000000233, " +
				"\"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000111 }, { \"LOANCHARGEID\": 1000006047, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 2500, \"CHARGENAME\": \"IMD\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000120 }, { \"LOANCHARGEID\": 1000006054, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 40000," +
				" \"CHARGENAME\": \"INSURANCE - TATA AIG INSURANCE\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100314 }, { \"LOANCHARGEID\": 1000006048," +
				" \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Technical Fee\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100319 } ] }";
		when(lmsApiHelper.callLmsApi(anyString(), anyString())).thenReturn(lmsResponse);
		when(mongoDBRepository.insertMongoDB(any(), anyString(),
				anyString())).thenReturn("saved");
		List<Tranche> trancheDetails=new ArrayList<>();
		Tranche tranche =new Tranche();
		tranche.setTrancheDetKey(1l);
		trancheDetails.add(tranche);
		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(),anyInt())).thenReturn(trancheDetails);

		List<Beneficiary> benefitaryDetails=new ArrayList<>();
		Beneficiary beneficiary=new Beneficiary();
		beneficiary.setBeneficiaryDetKey(1l);
		beneficiary.setAppAttrbKey(12345l);
		beneficiary.setBeneficiaryType("CO-APPLICANT");
		benefitaryDetails.add(beneficiary);
		when(beneficiaryDetailsRepository
				.findByTrancheDetKeyAndIsActive(anyLong(), anyInt())).thenReturn(benefitaryDetails);


		QmThirdPartyType thirdPartyType=new QmThirdPartyType();
		thirdPartyType.setLmskey("1");
		when(qmThirdPartyTypeRepository.findByLoscodeAndIsactive(anyString(), anyInt())).thenReturn(thirdPartyType);
		QmInstrumentType qmInstrumentType=new QmInstrumentType();
		qmInstrumentType.setLmskey("1");
		when(qmInstrumentTypeRepository
				.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmInstrumentType);
		QmApplicantType applicantType=new QmApplicantType();
		applicantType.setLmskey("1");
		when( qmApplicantTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(applicantType);

		QmGender qmGender=new QmGender();
		when(qmGenderRepository.findByLoscodeAndIsactive(any()
				,	anyInt())).thenReturn(qmGender);
		QmMaritalStatus qmMaritalStatus=new QmMaritalStatus();
		qmMaritalStatus.setLmskey("1");
		when(qmMaritalStatusRepository.findByLoscodeAndIsactive(
				any(),anyInt())).thenReturn(qmMaritalStatus);
		QmAccountType accountType=new QmAccountType();
		accountType.setLmskey("1");
		when(qmAccountTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(accountType);

		QmConstitution qmConst=new QmConstitution();
		qmConst.setLmskey("1");
		when(qmConstitutionRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmConst);

		QmCustEntityType qmCust=new QmCustEntityType();
		qmCust.setLmskey("1");
		when(qmCustEntityTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(null);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),
				anyInt())).thenReturn(disbursment);
		QmProduct qmProd =new QmProduct();

		qmProd.setLmskey("1");
		when(qmProductRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmProd);
		QmPurposeOfLoan qmPurpose=new QmPurposeOfLoan();
		//when(qmPurposeOfLoanRepository.findByLoscodeAndLmskeyAndIsactive(any(),anyInt())).thenReturn(qmPurpose);
		QmGeo qmGeo=new QmGeo();
		qmGeo.setLmskey("1");
		when(qmGeoRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmGeo);
		QmCityMaster qmCity=new QmCityMaster();
		qmCity.setLmskey("1");

		when(qmCityMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCity);
		QmStateMaster qmState=new QmStateMaster();
		qmState.setLmskey("1");
		when(qmStateMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmState);
		QmResiType qmResiType=new QmResiType();
		qmResiType.setLmskey("1");
		when(qmResiTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmResiType);


		QmAssetCategory assetCategory=new QmAssetCategory();
		when(qmAssetCategoryRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(assetCategory);
		QmPropertyType propertyType = new QmPropertyType();

		when(qmPropertyTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(propertyType);
		QmConstructionStatus constStatus = new QmConstructionStatus();
		when(qmConstructionStatusRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(constStatus);

		when(qmPurposeOfLoanRepository.findByLoscodeAndQmproductlmskeyAndIsactive(
				anyString(), anyString(),
				anyInt())).thenReturn(qmPurpose);
		QmBaseRateType qmBaseRateType = new QmBaseRateType();
		when(qmBaseRateTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmBaseRateType);

		QmRepaymentMode repaymentMode = new QmRepaymentMode();
		when(qmRepaymentModeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(repaymentMode);

		when(disbursementStageRepository
				.findByDisbursementkeyAndApinameAndIsactive(anyLong(),
						anyString(), anyInt())).thenReturn(disbStageList);
		when(disbursementStageRepository.saveAndFlush(any())).thenReturn(disbStage);
		QmAddressType qmAddressType=new QmAddressType();
		qmAddressType.setLmskey("1");
		when(qmAddressTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(qmAddressType);

		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(), anyInt())).thenReturn(trancheDetails);
		assertThrows(VridhiIntegrationServiceException.class ,()->lmsApiIntegrationServiceImpl.initiateVridhiDisbursement(jsonObject, "token"));
	}

	@Test
	public void testInitiateVridhiDisbursement_NullQmConstructionStatus() {
		String jsonString= "{ \"applicationId\": \"67567567456\", \"custId\": \"8893271136\", \"stage\": \"\", \"locationInfo\": { \"ipAddress\": \"10.1.6.219\", \"latitude\": \"28.6127356\", \"longitude\": \"77.3877269\" }, \"customerBasicInfos\": " +
				"[ { \"demographicInformation\": { \"custId\": \"8893271136\", \"appAttrbKey\": \"12345\", \"name\": { \"firstName\": \"firstname\", \"middleName\": null, \"lastName\": \"lastName\" }, " +
				"\"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], " +
				"\"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, \"personalPanNumber\": \"AJMOT8767N\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname1\", \"middleName\": null, \"lastName\": \"lastName\" }," +
				" \"applicantType\": { \"key\": 1, \"code\": \"1\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\":" +
				" { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, " +
				"{ \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] }, { \"demographicInformation\": { \"custId\": \"562502\", \"appAttrbKey\": \"123456\", \"name\": { \"firstName\": \"firstname2\", " +
				"\"middleName\": null, \"lastName\": \"lastName\" }, \"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], \"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, " +
				"\"personalPanNumber\": \"AJMOT8767P\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname3\", \"middleName\": null, \"lastName\": \"lastName\" }, \"applicantType\": { \"key\": 1, \"code\": \"2\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": " +
				"\"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\"," +
				" \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", " +
				"\"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\"," +
				" \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] } ], \"productInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"businessInfo\": " +
				"{ \"key\": 1, \"code\": \"SAL\", \"value\": \"\" }, \"productTypeInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"productSubTypeInfo\": { \"key\": 1, \"code\": \"PLOTPURCHASEPLUSCONST\", \"value\": \"\" }, \"schemeType\": " +
				"{ \"key\": 1, \"code\": \"HL360\", \"value\": \"\" }, \"branchInfo\": { \"key\": 1, \"code\": \"3094\", \"value\": \"\" }, \"loanInformation\": { \"requestedLoanAmount\": \"200000.0\", \"sanctionLoanAmount\": \"200000.0\", \"tenure\": \"36\", \"roi\": \"15\", \"dueDay\": \"5\", \"spread\": \"3\", \"baseRateType\": { \"key\": 1, \"code\": \"MCLR\", \"value\": \"\" }, " +
				"\"repaymentMode\": { \"key\": 1, \"code\": \"CHEQUE\", \"value\": \"\" } }, \"bankDetails\": [ { \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"REPAYMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, " +
				"{ \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, { \"appAttrbKey\": 123456, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": " +
				"{ \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" } ], \"assetDetials\": [ { \"propertyId\": \"453453453\", \"assetCategory\": { \"key\": 1, \"code\": \"RESIDENTIAL\", \"value\": \"\" }, \"propertyType\": { \"key\": 1, \"code\": \"BUNGLOW\", \"value\": \"\" }, \"propertyUsage\": { \"key\": 1, \"code\": \"VACANT\", \"value\": \"\" }," +
				" \"estimateValAmount\": \"1000000\", \"assetCost\": \"1200000\", \"assetAddress\": { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } } ], \"trancheInfo\": { \"tranchKey\": 123, \"finalDisbursal\": true, \"grossTrancheDisbursalAmount\": \"200000\", \"preEmiAsCharge\": true, \"principleRecoveryFlag\": true, \"disbursalDate\": \"2024-04-11\" } }";
		JSONObject jsonObject=new JSONObject(jsonString);

		Disbursement disbursment=new Disbursement();
		disbursment.setApplicationkey(67567567456l);
		disbursment.setProspectcode("123");
		disbursment.setDisbursementkey(1L);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),anyInt())).thenReturn(disbursment);
		List<DisbursementStage> disbStageList=new ArrayList<>();
		DisbursementStage disbStage=new DisbursementStage();
		disbStage.setStatus("S");
		disbStage.setStatusmessage("Success");
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(anyLong(),anyString(),anyInt())).thenReturn(disbStageList);
		String lmsResponse="{ \"STATUS\": \"S\", \"MESSAGE\": \"SUCCESS\", \"DISBURAL_DETAILS\": [ { \"LOANCHARGEID\": 1000006053, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 400000, \"CHARGENAME\": \"Disbursal Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000003 }, " +
				"{ \"LOANCHARGEID\": 1000006046, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 0, \"CHARGENAME\": \"Upfront Interest Pre-D\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000102 }, { \"LOANCHARGEID\": 1000006055, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 1320, \"CHARGENAME\": \"Excess Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000104 }, " +
				"{ \"LOANCHARGEID\": 1000006049, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Processing Fee Pre-D\", \"DISBURSAL_ID\": 1000000233, " +
				"\"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000111 }, { \"LOANCHARGEID\": 1000006047, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 2500, \"CHARGENAME\": \"IMD\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000120 }, { \"LOANCHARGEID\": 1000006054, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 40000," +
				" \"CHARGENAME\": \"INSURANCE - TATA AIG INSURANCE\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100314 }, { \"LOANCHARGEID\": 1000006048," +
				" \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Technical Fee\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100319 } ] }";
		when(lmsApiHelper.callLmsApi(anyString(), anyString())).thenReturn(lmsResponse);
		when(mongoDBRepository.insertMongoDB(any(), anyString(),
				anyString())).thenReturn("saved");
		List<Tranche> trancheDetails=new ArrayList<>();
		Tranche tranche =new Tranche();
		tranche.setTrancheDetKey(1l);
		trancheDetails.add(tranche);
		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(),anyInt())).thenReturn(trancheDetails);

		List<Beneficiary> benefitaryDetails=new ArrayList<>();
		Beneficiary beneficiary=new Beneficiary();
		beneficiary.setBeneficiaryDetKey(1l);
		beneficiary.setAppAttrbKey(12345l);
		beneficiary.setBeneficiaryType("CO-APPLICANT");
		benefitaryDetails.add(beneficiary);
		when(beneficiaryDetailsRepository
				.findByTrancheDetKeyAndIsActive(anyLong(), anyInt())).thenReturn(benefitaryDetails);


		QmThirdPartyType thirdPartyType=new QmThirdPartyType();
		thirdPartyType.setLmskey("1");
		when(qmThirdPartyTypeRepository.findByLoscodeAndIsactive(anyString(), anyInt())).thenReturn(thirdPartyType);
		QmInstrumentType qmInstrumentType=new QmInstrumentType();
		qmInstrumentType.setLmskey("1");
		when(qmInstrumentTypeRepository
				.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmInstrumentType);
		QmApplicantType applicantType=new QmApplicantType();
		applicantType.setLmskey("1");
		when( qmApplicantTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(applicantType);

		QmGender qmGender=new QmGender();
		when(qmGenderRepository.findByLoscodeAndIsactive(any()
				,	anyInt())).thenReturn(qmGender);
		QmMaritalStatus qmMaritalStatus=new QmMaritalStatus();
		qmMaritalStatus.setLmskey("1");
		when(qmMaritalStatusRepository.findByLoscodeAndIsactive(
				any(),anyInt())).thenReturn(qmMaritalStatus);
		QmAccountType accountType=new QmAccountType();
		accountType.setLmskey("1");
		when(qmAccountTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(accountType);

		QmConstitution qmConst=new QmConstitution();
		qmConst.setLmskey("1");
		when(qmConstitutionRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmConst);

		QmCustEntityType qmCust=new QmCustEntityType();
		qmCust.setLmskey("1");
		when(qmCustEntityTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(null);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),
				anyInt())).thenReturn(disbursment);
		QmProduct qmProd =new QmProduct();

		qmProd.setLmskey("1");
		when(qmProductRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmProd);
		QmPurposeOfLoan qmPurpose=new QmPurposeOfLoan();
		//when(qmPurposeOfLoanRepository.findByLoscodeAndLmskeyAndIsactive(any(),anyInt())).thenReturn(qmPurpose);
		QmGeo qmGeo=new QmGeo();
		qmGeo.setLmskey("1");
		when(qmGeoRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmGeo);
		QmCityMaster qmCity=new QmCityMaster();
		qmCity.setLmskey("1");

		when(qmCityMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCity);
		QmStateMaster qmState=new QmStateMaster();
		qmState.setLmskey("1");
		when(qmStateMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmState);
		QmResiType qmResiType=new QmResiType();
		qmResiType.setLmskey("1");
		when(qmResiTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmResiType);


		QmAssetCategory assetCategory=new QmAssetCategory();
		when(qmAssetCategoryRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(assetCategory);
		QmPropertyType propertyType = new QmPropertyType();

		when(qmPropertyTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(propertyType);
		QmConstructionStatus constStatus = new QmConstructionStatus();
		when(qmConstructionStatusRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(null);

		when(qmPurposeOfLoanRepository.findByLoscodeAndQmproductlmskeyAndIsactive(
				anyString(), anyString(),
				anyInt())).thenReturn(qmPurpose);
		QmBaseRateType qmBaseRateType = new QmBaseRateType();
		when(qmBaseRateTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmBaseRateType);

		QmRepaymentMode repaymentMode = new QmRepaymentMode();
		when(qmRepaymentModeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(repaymentMode);

		when(disbursementStageRepository
				.findByDisbursementkeyAndApinameAndIsactive(anyLong(),
						anyString(), anyInt())).thenReturn(disbStageList);
		when(disbursementStageRepository.saveAndFlush(any())).thenReturn(disbStage);
		QmAddressType qmAddressType=new QmAddressType();
		qmAddressType.setLmskey("1");
		when(qmAddressTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(qmAddressType);

		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(), anyInt())).thenReturn(trancheDetails);
		assertThrows(VridhiIntegrationServiceException.class ,()->lmsApiIntegrationServiceImpl.initiateVridhiDisbursement(jsonObject, "token"));
	}

	@Test
	public void testInitiateVridhiDisbursement_NullAssetCategory() {
		String jsonString= "{ \"applicationId\": \"67567567456\", \"custId\": \"8893271136\", \"stage\": \"\", \"locationInfo\": { \"ipAddress\": \"10.1.6.219\", \"latitude\": \"28.6127356\", \"longitude\": \"77.3877269\" }, \"customerBasicInfos\": " +
				"[ { \"demographicInformation\": { \"custId\": \"8893271136\", \"appAttrbKey\": \"12345\", \"name\": { \"firstName\": \"firstname\", \"middleName\": null, \"lastName\": \"lastName\" }, " +
				"\"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], " +
				"\"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, \"personalPanNumber\": \"AJMOT8767N\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname1\", \"middleName\": null, \"lastName\": \"lastName\" }," +
				" \"applicantType\": { \"key\": 1, \"code\": \"1\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\":" +
				" { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, " +
				"{ \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] }, { \"demographicInformation\": { \"custId\": \"562502\", \"appAttrbKey\": \"123456\", \"name\": { \"firstName\": \"firstname2\", " +
				"\"middleName\": null, \"lastName\": \"lastName\" }, \"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], \"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, " +
				"\"personalPanNumber\": \"AJMOT8767P\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname3\", \"middleName\": null, \"lastName\": \"lastName\" }, \"applicantType\": { \"key\": 1, \"code\": \"2\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": " +
				"\"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\"," +
				" \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", " +
				"\"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\"," +
				" \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] } ], \"productInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"businessInfo\": " +
				"{ \"key\": 1, \"code\": \"SAL\", \"value\": \"\" }, \"productTypeInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"productSubTypeInfo\": { \"key\": 1, \"code\": \"PLOTPURCHASEPLUSCONST\", \"value\": \"\" }, \"schemeType\": " +
				"{ \"key\": 1, \"code\": \"HL360\", \"value\": \"\" }, \"branchInfo\": { \"key\": 1, \"code\": \"3094\", \"value\": \"\" }, \"loanInformation\": { \"requestedLoanAmount\": \"200000.0\", \"sanctionLoanAmount\": \"200000.0\", \"tenure\": \"36\", \"roi\": \"15\", \"dueDay\": \"5\", \"spread\": \"3\", \"baseRateType\": { \"key\": 1, \"code\": \"MCLR\", \"value\": \"\" }, " +
				"\"repaymentMode\": { \"key\": 1, \"code\": \"CHEQUE\", \"value\": \"\" } }, \"bankDetails\": [ { \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"REPAYMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, " +
				"{ \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, { \"appAttrbKey\": 123456, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": " +
				"{ \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" } ], \"assetDetials\": [ { \"propertyId\": \"453453453\", \"assetCategory\": { \"key\": 1, \"code\": \"RESIDENTIAL\", \"value\": \"\" }, \"propertyType\": { \"key\": 1, \"code\": \"BUNGLOW\", \"value\": \"\" }, \"propertyUsage\": { \"key\": 1, \"code\": \"VACANT\", \"value\": \"\" }," +
				" \"estimateValAmount\": \"1000000\", \"assetCost\": \"1200000\", \"assetAddress\": { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } } ], \"trancheInfo\": { \"tranchKey\": 123, \"finalDisbursal\": true, \"grossTrancheDisbursalAmount\": \"200000\", \"preEmiAsCharge\": true, \"principleRecoveryFlag\": true, \"disbursalDate\": \"2024-04-11\" } }";
		JSONObject jsonObject=new JSONObject(jsonString);

		Disbursement disbursment=new Disbursement();
		disbursment.setApplicationkey(67567567456l);
		disbursment.setProspectcode("123");
		disbursment.setDisbursementkey(1L);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),anyInt())).thenReturn(disbursment);
		List<DisbursementStage> disbStageList=new ArrayList<>();
		DisbursementStage disbStage=new DisbursementStage();
		disbStage.setStatus("S");
		disbStage.setStatusmessage("Success");
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(anyLong(),anyString(),anyInt())).thenReturn(disbStageList);
		String lmsResponse="{ \"STATUS\": \"S\", \"MESSAGE\": \"SUCCESS\", \"DISBURAL_DETAILS\": [ { \"LOANCHARGEID\": 1000006053, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 400000, \"CHARGENAME\": \"Disbursal Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000003 }, " +
				"{ \"LOANCHARGEID\": 1000006046, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 0, \"CHARGENAME\": \"Upfront Interest Pre-D\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000102 }, { \"LOANCHARGEID\": 1000006055, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 1320, \"CHARGENAME\": \"Excess Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000104 }, " +
				"{ \"LOANCHARGEID\": 1000006049, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Processing Fee Pre-D\", \"DISBURSAL_ID\": 1000000233, " +
				"\"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000111 }, { \"LOANCHARGEID\": 1000006047, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 2500, \"CHARGENAME\": \"IMD\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000120 }, { \"LOANCHARGEID\": 1000006054, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 40000," +
				" \"CHARGENAME\": \"INSURANCE - TATA AIG INSURANCE\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100314 }, { \"LOANCHARGEID\": 1000006048," +
				" \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Technical Fee\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100319 } ] }";
		when(lmsApiHelper.callLmsApi(anyString(), anyString())).thenReturn(lmsResponse);
		when(mongoDBRepository.insertMongoDB(any(), anyString(),
				anyString())).thenReturn("saved");
		List<Tranche> trancheDetails=new ArrayList<>();
		Tranche tranche =new Tranche();
		tranche.setTrancheDetKey(1l);
		trancheDetails.add(tranche);
		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(),anyInt())).thenReturn(trancheDetails);

		List<Beneficiary> benefitaryDetails=new ArrayList<>();
		Beneficiary beneficiary=new Beneficiary();
		beneficiary.setBeneficiaryDetKey(1l);
		beneficiary.setAppAttrbKey(12345l);
		beneficiary.setBeneficiaryType("CO-APPLICANT");
		benefitaryDetails.add(beneficiary);
		when(beneficiaryDetailsRepository
				.findByTrancheDetKeyAndIsActive(anyLong(), anyInt())).thenReturn(benefitaryDetails);


		QmThirdPartyType thirdPartyType=new QmThirdPartyType();
		thirdPartyType.setLmskey("1");
		when(qmThirdPartyTypeRepository.findByLoscodeAndIsactive(anyString(), anyInt())).thenReturn(thirdPartyType);
		QmInstrumentType qmInstrumentType=new QmInstrumentType();
		qmInstrumentType.setLmskey("1");
		when(qmInstrumentTypeRepository
				.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmInstrumentType);
		QmApplicantType applicantType=new QmApplicantType();
		applicantType.setLmskey("1");
		when( qmApplicantTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(applicantType);

		QmGender qmGender=new QmGender();
		when(qmGenderRepository.findByLoscodeAndIsactive(any()
				,	anyInt())).thenReturn(qmGender);
		QmMaritalStatus qmMaritalStatus=new QmMaritalStatus();
		qmMaritalStatus.setLmskey("1");
		when(qmMaritalStatusRepository.findByLoscodeAndIsactive(
				any(),anyInt())).thenReturn(qmMaritalStatus);
		QmAccountType accountType=new QmAccountType();
		accountType.setLmskey("1");
		when(qmAccountTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(accountType);

		QmConstitution qmConst=new QmConstitution();
		qmConst.setLmskey("1");
		when(qmConstitutionRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmConst);

		QmCustEntityType qmCust=new QmCustEntityType();
		qmCust.setLmskey("1");
		when(qmCustEntityTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCust);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),
				anyInt())).thenReturn(disbursment);
		QmProduct qmProd =new QmProduct();

		qmProd.setLmskey("1");
		when(qmProductRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmProd);
		QmPurposeOfLoan qmPurpose=new QmPurposeOfLoan();
		//when(qmPurposeOfLoanRepository.findByLoscodeAndLmskeyAndIsactive(any(),anyInt())).thenReturn(qmPurpose);
		QmGeo qmGeo=new QmGeo();
		qmGeo.setLmskey("1");
		when(qmGeoRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmGeo);
		QmCityMaster qmCity=new QmCityMaster();
		qmCity.setLmskey("1");

		when(qmCityMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCity);
		QmStateMaster qmState=new QmStateMaster();
		qmState.setLmskey("1");
		when(qmStateMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmState);
		QmResiType qmResiType=new QmResiType();
		qmResiType.setLmskey("1");
		when(qmResiTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmResiType);


		QmAssetCategory assetCategory=new QmAssetCategory();
		when(qmAssetCategoryRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(null);
		QmPropertyType propertyType = new QmPropertyType();

		when(qmPropertyTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(propertyType);
		QmConstructionStatus constStatus = new QmConstructionStatus();
		when(qmConstructionStatusRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(constStatus);

		when(qmPurposeOfLoanRepository.findByLoscodeAndQmproductlmskeyAndIsactive(
				anyString(), anyString(),
				anyInt())).thenReturn(qmPurpose);
		QmBaseRateType qmBaseRateType = new QmBaseRateType();
		when(qmBaseRateTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmBaseRateType);

		QmRepaymentMode repaymentMode = new QmRepaymentMode();
		when(qmRepaymentModeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(repaymentMode);

		when(disbursementStageRepository
				.findByDisbursementkeyAndApinameAndIsactive(anyLong(),
						anyString(), anyInt())).thenReturn(disbStageList);
		when(disbursementStageRepository.saveAndFlush(any())).thenReturn(disbStage);
		QmAddressType qmAddressType=new QmAddressType();
		qmAddressType.setLmskey("1");
		when(qmAddressTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(qmAddressType);

		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(), anyInt())).thenReturn(trancheDetails);
		assertThrows(VridhiIntegrationServiceException.class ,()->lmsApiIntegrationServiceImpl.initiateVridhiDisbursement(jsonObject, "token"));
	}

	@Test
	public void testInitiateVridhiDisbursement_NullConstitution() {
		String jsonString= "{ \"applicationId\": \"67567567456\", \"custId\": \"8893271136\", \"stage\": \"\", \"locationInfo\": { \"ipAddress\": \"10.1.6.219\", \"latitude\": \"28.6127356\", \"longitude\": \"77.3877269\" }, \"customerBasicInfos\": " +
				"[ { \"demographicInformation\": { \"custId\": \"8893271136\", \"appAttrbKey\": \"12345\", \"name\": { \"firstName\": \"firstname\", \"middleName\": null, \"lastName\": \"lastName\" }, " +
				"\"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], " +
				"\"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, \"personalPanNumber\": \"AJMOT8767N\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname1\", \"middleName\": null, \"lastName\": \"lastName\" }," +
				" \"applicantType\": { \"key\": 1, \"code\": \"1\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\":" +
				" { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, " +
				"{ \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] }, { \"demographicInformation\": { \"custId\": \"562502\", \"appAttrbKey\": \"123456\", \"name\": { \"firstName\": \"firstname2\", " +
				"\"middleName\": null, \"lastName\": \"lastName\" }, \"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], \"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, " +
				"\"personalPanNumber\": \"AJMOT8767P\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname3\", \"middleName\": null, \"lastName\": \"lastName\" }, \"applicantType\": { \"key\": 1, \"code\": \"2\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": " +
				"\"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\"," +
				" \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", " +
				"\"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\"," +
				" \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] } ], \"productInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"businessInfo\": " +
				"{ \"key\": 1, \"code\": \"SAL\", \"value\": \"\" }, \"productTypeInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"productSubTypeInfo\": { \"key\": 1, \"code\": \"PLOTPURCHASEPLUSCONST\", \"value\": \"\" }, \"schemeType\": " +
				"{ \"key\": 1, \"code\": \"HL360\", \"value\": \"\" }, \"branchInfo\": { \"key\": 1, \"code\": \"3094\", \"value\": \"\" }, \"loanInformation\": { \"requestedLoanAmount\": \"200000.0\", \"sanctionLoanAmount\": \"200000.0\", \"tenure\": \"36\", \"roi\": \"15\", \"dueDay\": \"5\", \"spread\": \"3\", \"baseRateType\": { \"key\": 1, \"code\": \"MCLR\", \"value\": \"\" }, " +
				"\"repaymentMode\": { \"key\": 1, \"code\": \"CHEQUE\", \"value\": \"\" } }, \"bankDetails\": [ { \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"REPAYMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, " +
				"{ \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, { \"appAttrbKey\": 123456, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": " +
				"{ \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" } ], \"assetDetials\": [ { \"propertyId\": \"453453453\", \"assetCategory\": { \"key\": 1, \"code\": \"RESIDENTIAL\", \"value\": \"\" }, \"propertyType\": { \"key\": 1, \"code\": \"BUNGLOW\", \"value\": \"\" }, \"propertyUsage\": { \"key\": 1, \"code\": \"VACANT\", \"value\": \"\" }," +
				" \"estimateValAmount\": \"1000000\", \"assetCost\": \"1200000\", \"assetAddress\": { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } } ], \"trancheInfo\": { \"tranchKey\": 123, \"finalDisbursal\": true, \"grossTrancheDisbursalAmount\": \"200000\", \"preEmiAsCharge\": true, \"principleRecoveryFlag\": true, \"disbursalDate\": \"2024-04-11\" } }";
		JSONObject jsonObject=new JSONObject(jsonString);

		Disbursement disbursment=new Disbursement();
		disbursment.setApplicationkey(67567567456l);
		disbursment.setProspectcode("123");
		disbursment.setDisbursementkey(1L);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),anyInt())).thenReturn(disbursment);
		List<DisbursementStage> disbStageList=new ArrayList<>();
		DisbursementStage disbStage=new DisbursementStage();
		disbStage.setStatus("S");
		disbStage.setStatusmessage("Success");
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(anyLong(),anyString(),anyInt())).thenReturn(disbStageList);
		String lmsResponse="{ \"STATUS\": \"S\", \"MESSAGE\": \"SUCCESS\", \"DISBURAL_DETAILS\": [ { \"LOANCHARGEID\": 1000006053, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 400000, \"CHARGENAME\": \"Disbursal Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000003 }, " +
				"{ \"LOANCHARGEID\": 1000006046, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 0, \"CHARGENAME\": \"Upfront Interest Pre-D\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000102 }, { \"LOANCHARGEID\": 1000006055, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 1320, \"CHARGENAME\": \"Excess Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000104 }, " +
				"{ \"LOANCHARGEID\": 1000006049, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Processing Fee Pre-D\", \"DISBURSAL_ID\": 1000000233, " +
				"\"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000111 }, { \"LOANCHARGEID\": 1000006047, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 2500, \"CHARGENAME\": \"IMD\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000120 }, { \"LOANCHARGEID\": 1000006054, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 40000," +
				" \"CHARGENAME\": \"INSURANCE - TATA AIG INSURANCE\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100314 }, { \"LOANCHARGEID\": 1000006048," +
				" \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Technical Fee\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100319 } ] }";
		when(lmsApiHelper.callLmsApi(anyString(), anyString())).thenReturn(lmsResponse);
		when(mongoDBRepository.insertMongoDB(any(), anyString(),
				anyString())).thenReturn("saved");
		List<Tranche> trancheDetails=new ArrayList<>();
		Tranche tranche =new Tranche();
		tranche.setTrancheDetKey(1l);
		trancheDetails.add(tranche);
		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(),anyInt())).thenReturn(trancheDetails);

		List<Beneficiary> benefitaryDetails=new ArrayList<>();
		Beneficiary beneficiary=new Beneficiary();
		beneficiary.setBeneficiaryDetKey(1l);
		beneficiary.setAppAttrbKey(12345l);
		beneficiary.setBeneficiaryType("CO-APPLICANT");
		benefitaryDetails.add(beneficiary);
		when(beneficiaryDetailsRepository
				.findByTrancheDetKeyAndIsActive(anyLong(), anyInt())).thenReturn(benefitaryDetails);


		QmThirdPartyType thirdPartyType=new QmThirdPartyType();
		thirdPartyType.setLmskey("1");
		when(qmThirdPartyTypeRepository.findByLoscodeAndIsactive(anyString(), anyInt())).thenReturn(thirdPartyType);
		QmInstrumentType qmInstrumentType=new QmInstrumentType();
		qmInstrumentType.setLmskey("1");
		when(qmInstrumentTypeRepository
				.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmInstrumentType);
		QmApplicantType applicantType=new QmApplicantType();
		applicantType.setLmskey("1");
		when( qmApplicantTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(applicantType);

		QmGender qmGender=new QmGender();
		when(qmGenderRepository.findByLoscodeAndIsactive(any()
				,	anyInt())).thenReturn(qmGender);
		QmMaritalStatus qmMaritalStatus=new QmMaritalStatus();
		qmMaritalStatus.setLmskey("1");
		when(qmMaritalStatusRepository.findByLoscodeAndIsactive(
				any(),anyInt())).thenReturn(qmMaritalStatus);
		QmAccountType accountType=new QmAccountType();
		accountType.setLmskey("1");
		when(qmAccountTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(accountType);

		QmConstitution qmConst=new QmConstitution();
		qmConst.setLmskey("1");
		when(qmConstitutionRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(null);

		QmCustEntityType qmCust=new QmCustEntityType();
		qmCust.setLmskey("1");
		when(qmCustEntityTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCust);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),
				anyInt())).thenReturn(disbursment);
		QmProduct qmProd =new QmProduct();

		qmProd.setLmskey("1");
		when(qmProductRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmProd);
		QmPurposeOfLoan qmPurpose=new QmPurposeOfLoan();
		//when(qmPurposeOfLoanRepository.findByLoscodeAndLmskeyAndIsactive(any(),anyInt())).thenReturn(qmPurpose);
		QmGeo qmGeo=new QmGeo();
		qmGeo.setLmskey("1");
		when(qmGeoRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmGeo);
		QmCityMaster qmCity=new QmCityMaster();
		qmCity.setLmskey("1");

		when(qmCityMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCity);
		QmStateMaster qmState=new QmStateMaster();
		qmState.setLmskey("1");
		when(qmStateMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmState);
		QmResiType qmResiType=new QmResiType();
		qmResiType.setLmskey("1");
		when(qmResiTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmResiType);


		QmAssetCategory assetCategory=new QmAssetCategory();
		when(qmAssetCategoryRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(assetCategory);
		QmPropertyType propertyType = new QmPropertyType();

		when(qmPropertyTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(propertyType);
		QmConstructionStatus constStatus = new QmConstructionStatus();
		when(qmConstructionStatusRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(constStatus);

		when(qmPurposeOfLoanRepository.findByLoscodeAndQmproductlmskeyAndIsactive(
				anyString(), anyString(),
				anyInt())).thenReturn(qmPurpose);
		QmBaseRateType qmBaseRateType = new QmBaseRateType();
		when(qmBaseRateTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmBaseRateType);

		QmRepaymentMode repaymentMode = new QmRepaymentMode();
		when(qmRepaymentModeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(repaymentMode);

		when(disbursementStageRepository
				.findByDisbursementkeyAndApinameAndIsactive(anyLong(),
						anyString(), anyInt())).thenReturn(disbStageList);
		when(disbursementStageRepository.saveAndFlush(any())).thenReturn(disbStage);
		QmAddressType qmAddressType=new QmAddressType();
		qmAddressType.setLmskey("1");
		when(qmAddressTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(qmAddressType);

		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(), anyInt())).thenReturn(trancheDetails);
		assertThrows(VridhiIntegrationServiceException.class ,()->lmsApiIntegrationServiceImpl.initiateVridhiDisbursement(jsonObject, "token"));
	}


	@Test
	public void testInitiateVridhiDisbursement_NullAccountType() {
		String jsonString= "{ \"applicationId\": \"67567567456\", \"custId\": \"8893271136\", \"stage\": \"\", \"locationInfo\": { \"ipAddress\": \"10.1.6.219\", \"latitude\": \"28.6127356\", \"longitude\": \"77.3877269\" }, \"customerBasicInfos\": " +
				"[ { \"demographicInformation\": { \"custId\": \"8893271136\", \"appAttrbKey\": \"12345\", \"name\": { \"firstName\": \"firstname\", \"middleName\": null, \"lastName\": \"lastName\" }, " +
				"\"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], " +
				"\"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, \"personalPanNumber\": \"AJMOT8767N\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname1\", \"middleName\": null, \"lastName\": \"lastName\" }," +
				" \"applicantType\": { \"key\": 1, \"code\": \"1\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\":" +
				" { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, " +
				"{ \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] }, { \"demographicInformation\": { \"custId\": \"562502\", \"appAttrbKey\": \"123456\", \"name\": { \"firstName\": \"firstname2\", " +
				"\"middleName\": null, \"lastName\": \"lastName\" }, \"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], \"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, " +
				"\"personalPanNumber\": \"AJMOT8767P\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname3\", \"middleName\": null, \"lastName\": \"lastName\" }, \"applicantType\": { \"key\": 1, \"code\": \"2\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": " +
				"\"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\"," +
				" \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", " +
				"\"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\"," +
				" \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] } ], \"productInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"businessInfo\": " +
				"{ \"key\": 1, \"code\": \"SAL\", \"value\": \"\" }, \"productTypeInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"productSubTypeInfo\": { \"key\": 1, \"code\": \"PLOTPURCHASEPLUSCONST\", \"value\": \"\" }, \"schemeType\": " +
				"{ \"key\": 1, \"code\": \"HL360\", \"value\": \"\" }, \"branchInfo\": { \"key\": 1, \"code\": \"3094\", \"value\": \"\" }, \"loanInformation\": { \"requestedLoanAmount\": \"200000.0\", \"sanctionLoanAmount\": \"200000.0\", \"tenure\": \"36\", \"roi\": \"15\", \"dueDay\": \"5\", \"spread\": \"3\", \"baseRateType\": { \"key\": 1, \"code\": \"MCLR\", \"value\": \"\" }, " +
				"\"repaymentMode\": { \"key\": 1, \"code\": \"CHEQUE\", \"value\": \"\" } }, \"bankDetails\": [ { \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"REPAYMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, " +
				"{ \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, { \"appAttrbKey\": 123456, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": " +
				"{ \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" } ], \"assetDetials\": [ { \"propertyId\": \"453453453\", \"assetCategory\": { \"key\": 1, \"code\": \"RESIDENTIAL\", \"value\": \"\" }, \"propertyType\": { \"key\": 1, \"code\": \"BUNGLOW\", \"value\": \"\" }, \"propertyUsage\": { \"key\": 1, \"code\": \"VACANT\", \"value\": \"\" }," +
				" \"estimateValAmount\": \"1000000\", \"assetCost\": \"1200000\", \"assetAddress\": { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } } ], \"trancheInfo\": { \"tranchKey\": 123, \"finalDisbursal\": true, \"grossTrancheDisbursalAmount\": \"200000\", \"preEmiAsCharge\": true, \"principleRecoveryFlag\": true, \"disbursalDate\": \"2024-04-11\" } }";
		JSONObject jsonObject=new JSONObject(jsonString);

		Disbursement disbursment=new Disbursement();
		disbursment.setApplicationkey(67567567456l);
		disbursment.setProspectcode("123");
		disbursment.setDisbursementkey(1L);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),anyInt())).thenReturn(disbursment);
		List<DisbursementStage> disbStageList=new ArrayList<>();
		DisbursementStage disbStage=new DisbursementStage();
		disbStage.setStatus("S");
		disbStage.setStatusmessage("Success");
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(anyLong(),anyString(),anyInt())).thenReturn(disbStageList);
		String lmsResponse="{ \"STATUS\": \"S\", \"MESSAGE\": \"SUCCESS\", \"DISBURAL_DETAILS\": [ { \"LOANCHARGEID\": 1000006053, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 400000, \"CHARGENAME\": \"Disbursal Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000003 }, " +
				"{ \"LOANCHARGEID\": 1000006046, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 0, \"CHARGENAME\": \"Upfront Interest Pre-D\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000102 }, { \"LOANCHARGEID\": 1000006055, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 1320, \"CHARGENAME\": \"Excess Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000104 }, " +
				"{ \"LOANCHARGEID\": 1000006049, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Processing Fee Pre-D\", \"DISBURSAL_ID\": 1000000233, " +
				"\"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000111 }, { \"LOANCHARGEID\": 1000006047, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 2500, \"CHARGENAME\": \"IMD\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000120 }, { \"LOANCHARGEID\": 1000006054, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 40000," +
				" \"CHARGENAME\": \"INSURANCE - TATA AIG INSURANCE\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100314 }, { \"LOANCHARGEID\": 1000006048," +
				" \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Technical Fee\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100319 } ] }";
		when(lmsApiHelper.callLmsApi(anyString(), anyString())).thenReturn(lmsResponse);
		when(mongoDBRepository.insertMongoDB(any(), anyString(),
				anyString())).thenReturn("saved");
		List<Tranche> trancheDetails=new ArrayList<>();
		Tranche tranche =new Tranche();
		tranche.setTrancheDetKey(1l);
		trancheDetails.add(tranche);
		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(),anyInt())).thenReturn(trancheDetails);

		List<Beneficiary> benefitaryDetails=new ArrayList<>();
		Beneficiary beneficiary=new Beneficiary();
		beneficiary.setBeneficiaryDetKey(1l);
		beneficiary.setAppAttrbKey(12345l);
		beneficiary.setBeneficiaryType("CO-APPLICANT");
		benefitaryDetails.add(beneficiary);
		when(beneficiaryDetailsRepository
				.findByTrancheDetKeyAndIsActive(anyLong(), anyInt())).thenReturn(benefitaryDetails);


		QmThirdPartyType thirdPartyType=new QmThirdPartyType();
		thirdPartyType.setLmskey("1");
		when(qmThirdPartyTypeRepository.findByLoscodeAndIsactive(anyString(), anyInt())).thenReturn(thirdPartyType);
		QmInstrumentType qmInstrumentType=new QmInstrumentType();
		qmInstrumentType.setLmskey("1");
		when(qmInstrumentTypeRepository
				.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmInstrumentType);
		QmApplicantType applicantType=new QmApplicantType();
		applicantType.setLmskey("1");
		when( qmApplicantTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(applicantType);

		QmGender qmGender=new QmGender();
		when(qmGenderRepository.findByLoscodeAndIsactive(any()
				,	anyInt())).thenReturn(qmGender);
		QmMaritalStatus qmMaritalStatus=new QmMaritalStatus();
		qmMaritalStatus.setLmskey("1");
		when(qmMaritalStatusRepository.findByLoscodeAndIsactive(
				any(),anyInt())).thenReturn(qmMaritalStatus);
		QmAccountType accountType=new QmAccountType();
		accountType.setLmskey("1");
		when(qmAccountTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(null);

		QmConstitution qmConst=new QmConstitution();
		qmConst.setLmskey("1");
		when(qmConstitutionRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmConst);

		QmCustEntityType qmCust=new QmCustEntityType();
		qmCust.setLmskey("1");
		when(qmCustEntityTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCust);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),
				anyInt())).thenReturn(disbursment);
		QmProduct qmProd =new QmProduct();

		qmProd.setLmskey("1");
		when(qmProductRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmProd);
		QmPurposeOfLoan qmPurpose=new QmPurposeOfLoan();
		//when(qmPurposeOfLoanRepository.findByLoscodeAndLmskeyAndIsactive(any(),anyInt())).thenReturn(qmPurpose);
		QmGeo qmGeo=new QmGeo();
		qmGeo.setLmskey("1");
		when(qmGeoRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmGeo);
		QmCityMaster qmCity=new QmCityMaster();
		qmCity.setLmskey("1");

		when(qmCityMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCity);
		QmStateMaster qmState=new QmStateMaster();
		qmState.setLmskey("1");
		when(qmStateMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmState);
		QmResiType qmResiType=new QmResiType();
		qmResiType.setLmskey("1");
		when(qmResiTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmResiType);


		QmAssetCategory assetCategory=new QmAssetCategory();
		when(qmAssetCategoryRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(assetCategory);
		QmPropertyType propertyType = new QmPropertyType();

		when(qmPropertyTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(propertyType);
		QmConstructionStatus constStatus = new QmConstructionStatus();
		when(qmConstructionStatusRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(constStatus);

		when(qmPurposeOfLoanRepository.findByLoscodeAndQmproductlmskeyAndIsactive(
				anyString(), anyString(),
				anyInt())).thenReturn(qmPurpose);
		QmBaseRateType qmBaseRateType = new QmBaseRateType();
		when(qmBaseRateTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmBaseRateType);

		QmRepaymentMode repaymentMode = new QmRepaymentMode();
		when(qmRepaymentModeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(repaymentMode);

		when(disbursementStageRepository
				.findByDisbursementkeyAndApinameAndIsactive(anyLong(),
						anyString(), anyInt())).thenReturn(disbStageList);
		when(disbursementStageRepository.saveAndFlush(any())).thenReturn(disbStage);
		QmAddressType qmAddressType=new QmAddressType();
		qmAddressType.setLmskey("1");
		when(qmAddressTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(qmAddressType);

		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(), anyInt())).thenReturn(trancheDetails);
		assertThrows(VridhiIntegrationServiceException.class ,()->lmsApiIntegrationServiceImpl.initiateVridhiDisbursement(jsonObject, "token"));
	}


	@Test
	public void testInitiateVridhiDisbursement_NullCityMaster() {
		String jsonString= "{ \"applicationId\": \"67567567456\", \"custId\": \"8893271136\", \"stage\": \"\", \"locationInfo\": { \"ipAddress\": \"10.1.6.219\", \"latitude\": \"28.6127356\", \"longitude\": \"77.3877269\" }, \"customerBasicInfos\": " +
				"[ { \"demographicInformation\": { \"custId\": \"8893271136\", \"appAttrbKey\": \"12345\", \"name\": { \"firstName\": \"firstname\", \"middleName\": null, \"lastName\": \"lastName\" }, " +
				"\"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], " +
				"\"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, \"personalPanNumber\": \"AJMOT8767N\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname1\", \"middleName\": null, \"lastName\": \"lastName\" }," +
				" \"applicantType\": { \"key\": 1, \"code\": \"1\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\":" +
				" { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, " +
				"{ \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] }, { \"demographicInformation\": { \"custId\": \"562502\", \"appAttrbKey\": \"123456\", \"name\": { \"firstName\": \"firstname2\", " +
				"\"middleName\": null, \"lastName\": \"lastName\" }, \"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], \"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, " +
				"\"personalPanNumber\": \"AJMOT8767P\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname3\", \"middleName\": null, \"lastName\": \"lastName\" }, \"applicantType\": { \"key\": 1, \"code\": \"2\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": " +
				"\"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\"," +
				" \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", " +
				"\"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\"," +
				" \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] } ], \"productInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"businessInfo\": " +
				"{ \"key\": 1, \"code\": \"SAL\", \"value\": \"\" }, \"productTypeInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"productSubTypeInfo\": { \"key\": 1, \"code\": \"PLOTPURCHASEPLUSCONST\", \"value\": \"\" }, \"schemeType\": " +
				"{ \"key\": 1, \"code\": \"HL360\", \"value\": \"\" }, \"branchInfo\": { \"key\": 1, \"code\": \"3094\", \"value\": \"\" }, \"loanInformation\": { \"requestedLoanAmount\": \"200000.0\", \"sanctionLoanAmount\": \"200000.0\", \"tenure\": \"36\", \"roi\": \"15\", \"dueDay\": \"5\", \"spread\": \"3\", \"baseRateType\": { \"key\": 1, \"code\": \"MCLR\", \"value\": \"\" }, " +
				"\"repaymentMode\": { \"key\": 1, \"code\": \"CHEQUE\", \"value\": \"\" } }, \"bankDetails\": [ { \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"REPAYMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, " +
				"{ \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, { \"appAttrbKey\": 123456, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": " +
				"{ \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" } ], \"assetDetials\": [ { \"propertyId\": \"453453453\", \"assetCategory\": { \"key\": 1, \"code\": \"RESIDENTIAL\", \"value\": \"\" }, \"propertyType\": { \"key\": 1, \"code\": \"BUNGLOW\", \"value\": \"\" }, \"propertyUsage\": { \"key\": 1, \"code\": \"VACANT\", \"value\": \"\" }," +
				" \"estimateValAmount\": \"1000000\", \"assetCost\": \"1200000\", \"assetAddress\": { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } } ], \"trancheInfo\": { \"tranchKey\": 123, \"finalDisbursal\": true, \"grossTrancheDisbursalAmount\": \"200000\", \"preEmiAsCharge\": true, \"principleRecoveryFlag\": true, \"disbursalDate\": \"2024-04-11\" } }";
		JSONObject jsonObject=new JSONObject(jsonString);

		Disbursement disbursment=new Disbursement();
		disbursment.setApplicationkey(67567567456l);
		disbursment.setProspectcode("123");
		disbursment.setDisbursementkey(1L);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),anyInt())).thenReturn(disbursment);
		List<DisbursementStage> disbStageList=new ArrayList<>();
		DisbursementStage disbStage=new DisbursementStage();
		disbStage.setStatus("S");
		disbStage.setStatusmessage("Success");
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(anyLong(),anyString(),anyInt())).thenReturn(disbStageList);
		String lmsResponse="{ \"STATUS\": \"S\", \"MESSAGE\": \"SUCCESS\", \"DISBURAL_DETAILS\": [ { \"LOANCHARGEID\": 1000006053, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 400000, \"CHARGENAME\": \"Disbursal Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000003 }, " +
				"{ \"LOANCHARGEID\": 1000006046, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 0, \"CHARGENAME\": \"Upfront Interest Pre-D\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000102 }, { \"LOANCHARGEID\": 1000006055, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 1320, \"CHARGENAME\": \"Excess Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000104 }, " +
				"{ \"LOANCHARGEID\": 1000006049, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Processing Fee Pre-D\", \"DISBURSAL_ID\": 1000000233, " +
				"\"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000111 }, { \"LOANCHARGEID\": 1000006047, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 2500, \"CHARGENAME\": \"IMD\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000120 }, { \"LOANCHARGEID\": 1000006054, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 40000," +
				" \"CHARGENAME\": \"INSURANCE - TATA AIG INSURANCE\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100314 }, { \"LOANCHARGEID\": 1000006048," +
				" \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Technical Fee\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100319 } ] }";
		when(lmsApiHelper.callLmsApi(anyString(), anyString())).thenReturn(lmsResponse);
		when(mongoDBRepository.insertMongoDB(any(), anyString(),
				anyString())).thenReturn("saved");
		List<Tranche> trancheDetails=new ArrayList<>();
		Tranche tranche =new Tranche();
		tranche.setTrancheDetKey(1l);
		trancheDetails.add(tranche);
		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(),anyInt())).thenReturn(trancheDetails);

		List<Beneficiary> benefitaryDetails=new ArrayList<>();
		Beneficiary beneficiary=new Beneficiary();
		beneficiary.setBeneficiaryDetKey(1l);
		beneficiary.setAppAttrbKey(12345l);
		beneficiary.setBeneficiaryType("CO-APPLICANT");
		benefitaryDetails.add(beneficiary);
		when(beneficiaryDetailsRepository
				.findByTrancheDetKeyAndIsActive(anyLong(), anyInt())).thenReturn(benefitaryDetails);


		QmThirdPartyType thirdPartyType=new QmThirdPartyType();
		thirdPartyType.setLmskey("1");
		when(qmThirdPartyTypeRepository.findByLoscodeAndIsactive(anyString(), anyInt())).thenReturn(thirdPartyType);
		QmInstrumentType qmInstrumentType=new QmInstrumentType();
		qmInstrumentType.setLmskey("1");
		when(qmInstrumentTypeRepository
				.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmInstrumentType);
		QmApplicantType applicantType=new QmApplicantType();
		applicantType.setLmskey("1");
		when( qmApplicantTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(applicantType);

		QmGender qmGender=new QmGender();
		when(qmGenderRepository.findByLoscodeAndIsactive(any()
				,	anyInt())).thenReturn(qmGender);
		QmMaritalStatus qmMaritalStatus=new QmMaritalStatus();
		qmMaritalStatus.setLmskey("1");
		when(qmMaritalStatusRepository.findByLoscodeAndIsactive(
				any(),anyInt())).thenReturn(qmMaritalStatus);
		QmAccountType accountType=new QmAccountType();
		accountType.setLmskey("1");
		when(qmAccountTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(accountType);

		QmConstitution qmConst=new QmConstitution();
		qmConst.setLmskey("1");
		when(qmConstitutionRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmConst);

		QmCustEntityType qmCust=new QmCustEntityType();
		qmCust.setLmskey("1");
		when(qmCustEntityTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCust);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),
				anyInt())).thenReturn(disbursment);
		QmProduct qmProd =new QmProduct();

		qmProd.setLmskey("1");
		when(qmProductRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmProd);
		QmPurposeOfLoan qmPurpose=new QmPurposeOfLoan();
		//when(qmPurposeOfLoanRepository.findByLoscodeAndLmskeyAndIsactive(any(),anyInt())).thenReturn(qmPurpose);
		QmGeo qmGeo=new QmGeo();
		qmGeo.setLmskey("1");
		when(qmGeoRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmGeo);
		QmCityMaster qmCity=new QmCityMaster();
		qmCity.setLmskey("1");

		when(qmCityMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(null);
		QmStateMaster qmState=new QmStateMaster();
		qmState.setLmskey("1");
		when(qmStateMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmState);
		QmResiType qmResiType=new QmResiType();
		qmResiType.setLmskey("1");
		when(qmResiTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmResiType);


		QmAssetCategory assetCategory=new QmAssetCategory();
		when(qmAssetCategoryRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(assetCategory);
		QmPropertyType propertyType = new QmPropertyType();

		when(qmPropertyTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(propertyType);
		QmConstructionStatus constStatus = new QmConstructionStatus();
		when(qmConstructionStatusRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(constStatus);

		when(qmPurposeOfLoanRepository.findByLoscodeAndQmproductlmskeyAndIsactive(
				anyString(), anyString(),
				anyInt())).thenReturn(qmPurpose);
		QmBaseRateType qmBaseRateType = new QmBaseRateType();
		when(qmBaseRateTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmBaseRateType);

		QmRepaymentMode repaymentMode = new QmRepaymentMode();
		when(qmRepaymentModeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(repaymentMode);

		when(disbursementStageRepository
				.findByDisbursementkeyAndApinameAndIsactive(anyLong(),
						anyString(), anyInt())).thenReturn(disbStageList);
		when(disbursementStageRepository.saveAndFlush(any())).thenReturn(disbStage);
		QmAddressType qmAddressType=new QmAddressType();
		qmAddressType.setLmskey("1");
		when(qmAddressTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(qmAddressType);

		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(), anyInt())).thenReturn(trancheDetails);
		assertThrows(VridhiIntegrationServiceException.class ,()->lmsApiIntegrationServiceImpl.initiateVridhiDisbursement(jsonObject, "token"));
	}

	@Test
	public void testInitiateVridhiDisbursement_NullStateMaster() {
		String jsonString= "{ \"applicationId\": \"67567567456\", \"custId\": \"8893271136\", \"stage\": \"\", \"locationInfo\": { \"ipAddress\": \"10.1.6.219\", \"latitude\": \"28.6127356\", \"longitude\": \"77.3877269\" }, \"customerBasicInfos\": " +
				"[ { \"demographicInformation\": { \"custId\": \"8893271136\", \"appAttrbKey\": \"12345\", \"name\": { \"firstName\": \"firstname\", \"middleName\": null, \"lastName\": \"lastName\" }, " +
				"\"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], " +
				"\"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, \"personalPanNumber\": \"AJMOT8767N\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname1\", \"middleName\": null, \"lastName\": \"lastName\" }," +
				" \"applicantType\": { \"key\": 1, \"code\": \"1\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\":" +
				" { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, " +
				"{ \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] }, { \"demographicInformation\": { \"custId\": \"562502\", \"appAttrbKey\": \"123456\", \"name\": { \"firstName\": \"firstname2\", " +
				"\"middleName\": null, \"lastName\": \"lastName\" }, \"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], \"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, " +
				"\"personalPanNumber\": \"AJMOT8767P\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname3\", \"middleName\": null, \"lastName\": \"lastName\" }, \"applicantType\": { \"key\": 1, \"code\": \"2\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": " +
				"\"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\"," +
				" \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", " +
				"\"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\"," +
				" \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] } ], \"productInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"businessInfo\": " +
				"{ \"key\": 1, \"code\": \"SAL\", \"value\": \"\" }, \"productTypeInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"productSubTypeInfo\": { \"key\": 1, \"code\": \"PLOTPURCHASEPLUSCONST\", \"value\": \"\" }, \"schemeType\": " +
				"{ \"key\": 1, \"code\": \"HL360\", \"value\": \"\" }, \"branchInfo\": { \"key\": 1, \"code\": \"3094\", \"value\": \"\" }, \"loanInformation\": { \"requestedLoanAmount\": \"200000.0\", \"sanctionLoanAmount\": \"200000.0\", \"tenure\": \"36\", \"roi\": \"15\", \"dueDay\": \"5\", \"spread\": \"3\", \"baseRateType\": { \"key\": 1, \"code\": \"MCLR\", \"value\": \"\" }, " +
				"\"repaymentMode\": { \"key\": 1, \"code\": \"CHEQUE\", \"value\": \"\" } }, \"bankDetails\": [ { \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"REPAYMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, " +
				"{ \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, { \"appAttrbKey\": 123456, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": " +
				"{ \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" } ], \"assetDetials\": [ { \"propertyId\": \"453453453\", \"assetCategory\": { \"key\": 1, \"code\": \"RESIDENTIAL\", \"value\": \"\" }, \"propertyType\": { \"key\": 1, \"code\": \"BUNGLOW\", \"value\": \"\" }, \"propertyUsage\": { \"key\": 1, \"code\": \"VACANT\", \"value\": \"\" }," +
				" \"estimateValAmount\": \"1000000\", \"assetCost\": \"1200000\", \"assetAddress\": { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } } ], \"trancheInfo\": { \"tranchKey\": 123, \"finalDisbursal\": true, \"grossTrancheDisbursalAmount\": \"200000\", \"preEmiAsCharge\": true, \"principleRecoveryFlag\": true, \"disbursalDate\": \"2024-04-11\" } }";
		JSONObject jsonObject=new JSONObject(jsonString);

		Disbursement disbursment=new Disbursement();
		disbursment.setApplicationkey(67567567456l);
		disbursment.setProspectcode("123");
		disbursment.setDisbursementkey(1L);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),anyInt())).thenReturn(disbursment);
		List<DisbursementStage> disbStageList=new ArrayList<>();
		DisbursementStage disbStage=new DisbursementStage();
		disbStage.setStatus("S");
		disbStage.setStatusmessage("Success");
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(anyLong(),anyString(),anyInt())).thenReturn(disbStageList);
		String lmsResponse="{ \"STATUS\": \"S\", \"MESSAGE\": \"SUCCESS\", \"DISBURAL_DETAILS\": [ { \"LOANCHARGEID\": 1000006053, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 400000, \"CHARGENAME\": \"Disbursal Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000003 }, " +
				"{ \"LOANCHARGEID\": 1000006046, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 0, \"CHARGENAME\": \"Upfront Interest Pre-D\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000102 }, { \"LOANCHARGEID\": 1000006055, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 1320, \"CHARGENAME\": \"Excess Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000104 }, " +
				"{ \"LOANCHARGEID\": 1000006049, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Processing Fee Pre-D\", \"DISBURSAL_ID\": 1000000233, " +
				"\"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000111 }, { \"LOANCHARGEID\": 1000006047, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 2500, \"CHARGENAME\": \"IMD\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000120 }, { \"LOANCHARGEID\": 1000006054, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 40000," +
				" \"CHARGENAME\": \"INSURANCE - TATA AIG INSURANCE\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100314 }, { \"LOANCHARGEID\": 1000006048," +
				" \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Technical Fee\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100319 } ] }";
		when(lmsApiHelper.callLmsApi(anyString(), anyString())).thenReturn(lmsResponse);
		when(mongoDBRepository.insertMongoDB(any(), anyString(),
				anyString())).thenReturn("saved");
		List<Tranche> trancheDetails=new ArrayList<>();
		Tranche tranche =new Tranche();
		tranche.setTrancheDetKey(1l);
		trancheDetails.add(tranche);
		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(),anyInt())).thenReturn(trancheDetails);

		List<Beneficiary> benefitaryDetails=new ArrayList<>();
		Beneficiary beneficiary=new Beneficiary();
		beneficiary.setBeneficiaryDetKey(1l);
		beneficiary.setAppAttrbKey(12345l);
		beneficiary.setBeneficiaryType("CO-APPLICANT");
		benefitaryDetails.add(beneficiary);
		when(beneficiaryDetailsRepository
				.findByTrancheDetKeyAndIsActive(anyLong(), anyInt())).thenReturn(benefitaryDetails);


		QmThirdPartyType thirdPartyType=new QmThirdPartyType();
		thirdPartyType.setLmskey("1");
		when(qmThirdPartyTypeRepository.findByLoscodeAndIsactive(anyString(), anyInt())).thenReturn(thirdPartyType);
		QmInstrumentType qmInstrumentType=new QmInstrumentType();
		qmInstrumentType.setLmskey("1");
		when(qmInstrumentTypeRepository
				.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmInstrumentType);
		QmApplicantType applicantType=new QmApplicantType();
		applicantType.setLmskey("1");
		when( qmApplicantTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(applicantType);

		QmGender qmGender=new QmGender();
		when(qmGenderRepository.findByLoscodeAndIsactive(any()
				,	anyInt())).thenReturn(qmGender);
		QmMaritalStatus qmMaritalStatus=new QmMaritalStatus();
		qmMaritalStatus.setLmskey("1");
		when(qmMaritalStatusRepository.findByLoscodeAndIsactive(
				any(),anyInt())).thenReturn(qmMaritalStatus);
		QmAccountType accountType=new QmAccountType();
		accountType.setLmskey("1");
		when(qmAccountTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(accountType);

		QmConstitution qmConst=new QmConstitution();
		qmConst.setLmskey("1");
		when(qmConstitutionRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmConst);

		QmCustEntityType qmCust=new QmCustEntityType();
		qmCust.setLmskey("1");
		when(qmCustEntityTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCust);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),
				anyInt())).thenReturn(disbursment);
		QmProduct qmProd =new QmProduct();

		qmProd.setLmskey("1");
		when(qmProductRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmProd);
		QmPurposeOfLoan qmPurpose=new QmPurposeOfLoan();
		//when(qmPurposeOfLoanRepository.findByLoscodeAndLmskeyAndIsactive(any(),anyInt())).thenReturn(qmPurpose);
		QmGeo qmGeo=new QmGeo();
		qmGeo.setLmskey("1");
		when(qmGeoRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmGeo);
		QmCityMaster qmCity=new QmCityMaster();
		qmCity.setLmskey("1");

		when(qmCityMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCity);
		QmStateMaster qmState=new QmStateMaster();
		qmState.setLmskey("1");
		when(qmStateMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(null);
		QmResiType qmResiType=new QmResiType();
		qmResiType.setLmskey("1");
		when(qmResiTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmResiType);


		QmAssetCategory assetCategory=new QmAssetCategory();
		when(qmAssetCategoryRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(assetCategory);
		QmPropertyType propertyType = new QmPropertyType();

		when(qmPropertyTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(propertyType);
		QmConstructionStatus constStatus = new QmConstructionStatus();
		when(qmConstructionStatusRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(constStatus);

		when(qmPurposeOfLoanRepository.findByLoscodeAndQmproductlmskeyAndIsactive(
				anyString(), anyString(),
				anyInt())).thenReturn(qmPurpose);
		QmBaseRateType qmBaseRateType = new QmBaseRateType();
		when(qmBaseRateTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmBaseRateType);

		QmRepaymentMode repaymentMode = new QmRepaymentMode();
		when(qmRepaymentModeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(repaymentMode);

		when(disbursementStageRepository
				.findByDisbursementkeyAndApinameAndIsactive(anyLong(),
						anyString(), anyInt())).thenReturn(disbStageList);
		when(disbursementStageRepository.saveAndFlush(any())).thenReturn(disbStage);
		QmAddressType qmAddressType=new QmAddressType();
		qmAddressType.setLmskey("1");
		when(qmAddressTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(qmAddressType);

		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(), anyInt())).thenReturn(trancheDetails);
		assertThrows(VridhiIntegrationServiceException.class ,()->lmsApiIntegrationServiceImpl.initiateVridhiDisbursement(jsonObject, "token"));
	}

	@Test
	public void testInitiateVridhiDisbursement_NullResidency() {
		String jsonString= "{ \"applicationId\": \"67567567456\", \"custId\": \"8893271136\", \"stage\": \"\", \"locationInfo\": { \"ipAddress\": \"10.1.6.219\", \"latitude\": \"28.6127356\", \"longitude\": \"77.3877269\" }, \"customerBasicInfos\": " +
				"[ { \"demographicInformation\": { \"custId\": \"8893271136\", \"appAttrbKey\": \"12345\", \"name\": { \"firstName\": \"firstname\", \"middleName\": null, \"lastName\": \"lastName\" }, " +
				"\"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], " +
				"\"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, \"personalPanNumber\": \"AJMOT8767N\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname1\", \"middleName\": null, \"lastName\": \"lastName\" }," +
				" \"applicantType\": { \"key\": 1, \"code\": \"1\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\":" +
				" { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, " +
				"{ \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] }, { \"demographicInformation\": { \"custId\": \"562502\", \"appAttrbKey\": \"123456\", \"name\": { \"firstName\": \"firstname2\", " +
				"\"middleName\": null, \"lastName\": \"lastName\" }, \"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], \"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, " +
				"\"personalPanNumber\": \"AJMOT8767P\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname3\", \"middleName\": null, \"lastName\": \"lastName\" }, \"applicantType\": { \"key\": 1, \"code\": \"2\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": " +
				"\"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"\"," +
				" \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", " +
				"\"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\"," +
				" \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] } ], \"productInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"businessInfo\": " +
				"{ \"key\": 1, \"code\": \"SAL\", \"value\": \"\" }, \"productTypeInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"productSubTypeInfo\": { \"key\": 1, \"code\": \"PLOTPURCHASEPLUSCONST\", \"value\": \"\" }, \"schemeType\": " +
				"{ \"key\": 1, \"code\": \"HL360\", \"value\": \"\" }, \"branchInfo\": { \"key\": 1, \"code\": \"3094\", \"value\": \"\" }, \"loanInformation\": { \"requestedLoanAmount\": \"200000.0\", \"sanctionLoanAmount\": \"200000.0\", \"tenure\": \"36\", \"roi\": \"15\", \"dueDay\": \"5\", \"spread\": \"3\", \"baseRateType\": { \"key\": 1, \"code\": \"MCLR\", \"value\": \"\" }, " +
				"\"repaymentMode\": { \"key\": 1, \"code\": \"CHEQUE\", \"value\": \"\" } }, \"bankDetails\": [ { \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"REPAYMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, " +
				"{ \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, { \"appAttrbKey\": 123456, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": " +
				"{ \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" } ], \"assetDetials\": [ { \"propertyId\": \"453453453\", \"assetCategory\": { \"key\": 1, \"code\": \"\", \"value\": \"\" }, \"propertyType\": { \"key\": 1, \"code\": \"BUNGLOW\", \"value\": \"\" }, \"propertyUsage\": { \"key\": 1, \"code\": \"VACANT\", \"value\": \"\" }," +
				" \"estimateValAmount\": \"1000000\", \"assetCost\": \"1200000\", \"assetAddress\": { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } } ], \"trancheInfo\": { \"tranchKey\": 123, \"finalDisbursal\": true, \"grossTrancheDisbursalAmount\": \"200000\", \"preEmiAsCharge\": true, \"principleRecoveryFlag\": true, \"disbursalDate\": \"2024-04-11\" } }";
		JSONObject jsonObject=new JSONObject(jsonString);

		Disbursement disbursment=new Disbursement();
		disbursment.setApplicationkey(67567567456l);
		disbursment.setProspectcode("123");
		disbursment.setDisbursementkey(1L);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),anyInt())).thenReturn(disbursment);
		List<DisbursementStage> disbStageList=new ArrayList<>();
		DisbursementStage disbStage=new DisbursementStage();
		disbStage.setStatus("S");
		disbStage.setStatusmessage("Success");
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(anyLong(),anyString(),anyInt())).thenReturn(disbStageList);
		String lmsResponse="{ \"STATUS\": \"S\", \"MESSAGE\": \"SUCCESS\", \"DISBURAL_DETAILS\": [ { \"LOANCHARGEID\": 1000006053, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 400000, \"CHARGENAME\": \"Disbursal Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000003 }, " +
				"{ \"LOANCHARGEID\": 1000006046, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 0, \"CHARGENAME\": \"Upfront Interest Pre-D\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000102 }, { \"LOANCHARGEID\": 1000006055, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 1320, \"CHARGENAME\": \"Excess Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000104 }, " +
				"{ \"LOANCHARGEID\": 1000006049, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Processing Fee Pre-D\", \"DISBURSAL_ID\": 1000000233, " +
				"\"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000111 }, { \"LOANCHARGEID\": 1000006047, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 2500, \"CHARGENAME\": \"IMD\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000120 }, { \"LOANCHARGEID\": 1000006054, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 40000," +
				" \"CHARGENAME\": \"INSURANCE - TATA AIG INSURANCE\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100314 }, { \"LOANCHARGEID\": 1000006048," +
				" \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Technical Fee\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100319 } ] }";
		when(lmsApiHelper.callLmsApi(anyString(), anyString())).thenReturn(lmsResponse);
		when(mongoDBRepository.insertMongoDB(any(), anyString(),
				anyString())).thenReturn("saved");
		List<Tranche> trancheDetails=new ArrayList<>();
		Tranche tranche =new Tranche();
		tranche.setTrancheDetKey(1l);
		trancheDetails.add(tranche);
		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(),anyInt())).thenReturn(trancheDetails);

		List<Beneficiary> benefitaryDetails=new ArrayList<>();
		Beneficiary beneficiary=new Beneficiary();
		beneficiary.setBeneficiaryDetKey(1l);
		beneficiary.setAppAttrbKey(12345l);
		beneficiary.setBeneficiaryType("CO-APPLICANT");
		benefitaryDetails.add(beneficiary);
		when(beneficiaryDetailsRepository
				.findByTrancheDetKeyAndIsActive(anyLong(), anyInt())).thenReturn(benefitaryDetails);


		QmThirdPartyType thirdPartyType=new QmThirdPartyType();
		thirdPartyType.setLmskey("1");
		when(qmThirdPartyTypeRepository.findByLoscodeAndIsactive(anyString(), anyInt())).thenReturn(thirdPartyType);
		QmInstrumentType qmInstrumentType=new QmInstrumentType();
		qmInstrumentType.setLmskey("1");
		when(qmInstrumentTypeRepository
				.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmInstrumentType);
		QmApplicantType applicantType=new QmApplicantType();
		applicantType.setLmskey("1");
		when( qmApplicantTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(applicantType);

		QmGender qmGender=new QmGender();
		when(qmGenderRepository.findByLoscodeAndIsactive(any()
				,	anyInt())).thenReturn(qmGender);
		QmMaritalStatus qmMaritalStatus=new QmMaritalStatus();
		qmMaritalStatus.setLmskey("1");
		when(qmMaritalStatusRepository.findByLoscodeAndIsactive(
				any(),anyInt())).thenReturn(qmMaritalStatus);
		QmAccountType accountType=new QmAccountType();
		accountType.setLmskey("1");
		when(qmAccountTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(accountType);

		QmConstitution qmConst=new QmConstitution();
		qmConst.setLmskey("1");
		when(qmConstitutionRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmConst);

		QmCustEntityType qmCust=new QmCustEntityType();
		qmCust.setLmskey("1");
		when(qmCustEntityTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCust);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),
				anyInt())).thenReturn(disbursment);
		QmProduct qmProd =new QmProduct();

		qmProd.setLmskey("1");
		when(qmProductRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmProd);
		QmPurposeOfLoan qmPurpose=new QmPurposeOfLoan();
		//when(qmPurposeOfLoanRepository.findByLoscodeAndLmskeyAndIsactive(any(),anyInt())).thenReturn(qmPurpose);
		QmGeo qmGeo=new QmGeo();
		qmGeo.setLmskey("1");
		when(qmGeoRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmGeo);
		QmCityMaster qmCity=new QmCityMaster();
		qmCity.setLmskey("1");

		when(qmCityMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCity);
		QmStateMaster qmState=new QmStateMaster();
		qmState.setLmskey("1");
		when(qmStateMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmState);
		QmResiType qmResiType=new QmResiType();
		qmResiType.setLmskey("1");
		when(qmResiTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(null);


		QmAssetCategory assetCategory=new QmAssetCategory();
		when(qmAssetCategoryRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(assetCategory);
		QmPropertyType propertyType = new QmPropertyType();

		when(qmPropertyTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(propertyType);
		QmConstructionStatus constStatus = new QmConstructionStatus();
		when(qmConstructionStatusRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(constStatus);

		when(qmPurposeOfLoanRepository.findByLoscodeAndQmproductlmskeyAndIsactive(
				anyString(), anyString(),
				anyInt())).thenReturn(qmPurpose);
		QmBaseRateType qmBaseRateType = new QmBaseRateType();
		when(qmBaseRateTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmBaseRateType);

		QmRepaymentMode repaymentMode = new QmRepaymentMode();
		when(qmRepaymentModeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(repaymentMode);

		when(disbursementStageRepository
				.findByDisbursementkeyAndApinameAndIsactive(anyLong(),
						anyString(), anyInt())).thenReturn(disbStageList);
		when(disbursementStageRepository.saveAndFlush(any())).thenReturn(disbStage);
		QmAddressType qmAddressType=new QmAddressType();
		qmAddressType.setLmskey("1");
		when(qmAddressTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(qmAddressType);

		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(), anyInt())).thenReturn(trancheDetails);
		assertThrows(VridhiIntegrationServiceException.class ,()->lmsApiIntegrationServiceImpl.initiateVridhiDisbursement(jsonObject, "token"));
	}


	@Test
	public void testInitiateVridhiDisbursement_NullTranchDetails() {
		String jsonString= "{ \"applicationId\": \"67567567456\", \"custId\": \"8893271136\", \"stage\": \"\", \"locationInfo\": { \"ipAddress\": \"10.1.6.219\", \"latitude\": \"28.6127356\", \"longitude\": \"77.3877269\" }, \"customerBasicInfos\": " +
				"[ { \"demographicInformation\": { \"custId\": \"8893271136\", \"appAttrbKey\": \"12345\", \"name\": { \"firstName\": \"firstname\", \"middleName\": null, \"lastName\": \"lastName\" }, " +
				"\"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], " +
				"\"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, \"personalPanNumber\": \"AJMOT8767N\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname1\", \"middleName\": null, \"lastName\": \"lastName\" }," +
				" \"applicantType\": { \"key\": 1, \"code\": \"1\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\":" +
				" { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, " +
				"{ \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] }, { \"demographicInformation\": { \"custId\": \"562502\", \"appAttrbKey\": \"123456\", \"name\": { \"firstName\": \"firstname2\", " +
				"\"middleName\": null, \"lastName\": \"lastName\" }, \"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], \"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, " +
				"\"personalPanNumber\": \"AJMOT8767P\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname3\", \"middleName\": null, \"lastName\": \"lastName\" }, \"applicantType\": { \"key\": 1, \"code\": \"2\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": " +
				"\"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\"," +
				" \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", " +
				"\"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\"," +
				" \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] } ], \"productInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"businessInfo\": " +
				"{ \"key\": 1, \"code\": \"SAL\", \"value\": \"\" }, \"productTypeInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"productSubTypeInfo\": { \"key\": 1, \"code\": \"PLOTPURCHASEPLUSCONST\", \"value\": \"\" }, \"schemeType\": " +
				"{ \"key\": 1, \"code\": \"HL360\", \"value\": \"\" }, \"branchInfo\": { \"key\": 1, \"code\": \"3094\", \"value\": \"\" }, \"loanInformation\": { \"requestedLoanAmount\": \"200000.0\", \"sanctionLoanAmount\": \"200000.0\", \"tenure\": \"36\", \"roi\": \"15\", \"dueDay\": \"5\", \"spread\": \"3\", \"baseRateType\": { \"key\": 1, \"code\": \"MCLR\", \"value\": \"\" }, " +
				"\"repaymentMode\": { \"key\": 1, \"code\": \"CHEQUE\", \"value\": \"\" } }, \"bankDetails\": [ { \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"REPAYMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, " +
				"{ \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, { \"appAttrbKey\": 123456, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": " +
				"{ \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" } ], \"assetDetials\": [ { \"propertyId\": \"453453453\", \"assetCategory\": { \"key\": 1, \"code\": \"RESIDENTIAL\", \"value\": \"\" }, \"propertyType\": { \"key\": 1, \"code\": \"BUNGLOW\", \"value\": \"\" }, \"propertyUsage\": { \"key\": 1, \"code\": \"VACANT\", \"value\": \"\" }," +
				" \"estimateValAmount\": \"1000000\", \"assetCost\": \"1200000\", \"assetAddress\": { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } } ], \"trancheInfo\": { \"tranchKey\": 123, \"finalDisbursal\": true, \"grossTrancheDisbursalAmount\": \"200000\", \"preEmiAsCharge\": true, \"principleRecoveryFlag\": true, \"disbursalDate\": \"2024-04-11\" } }";
		JSONObject jsonObject=new JSONObject(jsonString);

		Disbursement disbursment=new Disbursement();
		disbursment.setApplicationkey(67567567456l);
		disbursment.setProspectcode("123");
		disbursment.setDisbursementkey(1L);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),anyInt())).thenReturn(disbursment);
		List<DisbursementStage> disbStageList=new ArrayList<>();
		DisbursementStage disbStage=new DisbursementStage();
		disbStage.setStatus("S");
		disbStage.setStatusmessage("Success");
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(anyLong(),anyString(),anyInt())).thenReturn(disbStageList);
		String lmsResponse="{ \"STATUS\": \"S\", \"MESSAGE\": \"SUCCESS\", \"DISBURAL_DETAILS\": [ { \"LOANCHARGEID\": 1000006053, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 400000, \"CHARGENAME\": \"Disbursal Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000003 }, " +
				"{ \"LOANCHARGEID\": 1000006046, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 0, \"CHARGENAME\": \"Upfront Interest Pre-D\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000102 }, { \"LOANCHARGEID\": 1000006055, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 1320, \"CHARGENAME\": \"Excess Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000104 }, " +
				"{ \"LOANCHARGEID\": 1000006049, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Processing Fee Pre-D\", \"DISBURSAL_ID\": 1000000233, " +
				"\"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000111 }, { \"LOANCHARGEID\": 1000006047, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 2500, \"CHARGENAME\": \"IMD\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000120 }, { \"LOANCHARGEID\": 1000006054, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 40000," +
				" \"CHARGENAME\": \"INSURANCE - TATA AIG INSURANCE\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100314 }, { \"LOANCHARGEID\": 1000006048," +
				" \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Technical Fee\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100319 } ] }";
		when(lmsApiHelper.callLmsApi(anyString(), anyString())).thenReturn(lmsResponse);
		when(mongoDBRepository.insertMongoDB(any(), anyString(),
				anyString())).thenReturn("saved");
		List<Tranche> trancheDetails=new ArrayList<>();
		Tranche tranche =new Tranche();
		tranche.setTrancheDetKey(1l);
		trancheDetails.add(tranche);
		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(),anyInt())).thenReturn(trancheDetails);

		List<Beneficiary> benefitaryDetails=new ArrayList<>();
		Beneficiary beneficiary=new Beneficiary();
		beneficiary.setBeneficiaryDetKey(1l);
		beneficiary.setAppAttrbKey(12345l);
		beneficiary.setBeneficiaryType("CO-APPLICANT");
		benefitaryDetails.add(beneficiary);
		when(beneficiaryDetailsRepository
				.findByTrancheDetKeyAndIsActive(anyLong(), anyInt())).thenReturn(benefitaryDetails);


		QmThirdPartyType thirdPartyType=new QmThirdPartyType();
		thirdPartyType.setLmskey("1");
		when(qmThirdPartyTypeRepository.findByLoscodeAndIsactive(anyString(), anyInt())).thenReturn(thirdPartyType);
		QmInstrumentType qmInstrumentType=new QmInstrumentType();
		qmInstrumentType.setLmskey("1");
		when(qmInstrumentTypeRepository
				.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmInstrumentType);
		QmApplicantType applicantType=new QmApplicantType();
		applicantType.setLmskey("1");
		when( qmApplicantTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(applicantType);

		QmGender qmGender=new QmGender();
		when(qmGenderRepository.findByLoscodeAndIsactive(any()
				,	anyInt())).thenReturn(qmGender);
		QmMaritalStatus qmMaritalStatus=new QmMaritalStatus();
		qmMaritalStatus.setLmskey("1");
		when(qmMaritalStatusRepository.findByLoscodeAndIsactive(
				any(),anyInt())).thenReturn(qmMaritalStatus);
		QmAccountType accountType=new QmAccountType();
		accountType.setLmskey("1");
		when(qmAccountTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(accountType);

		QmConstitution qmConst=new QmConstitution();
		qmConst.setLmskey("1");
		when(qmConstitutionRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmConst);

		QmCustEntityType qmCust=new QmCustEntityType();
		qmCust.setLmskey("1");
		when(qmCustEntityTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCust);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),
				anyInt())).thenReturn(disbursment);
		QmProduct qmProd =new QmProduct();

		qmProd.setLmskey("1");
		when(qmProductRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmProd);
		QmPurposeOfLoan qmPurpose=new QmPurposeOfLoan();
		//when(qmPurposeOfLoanRepository.findByLoscodeAndLmskeyAndIsactive(any(),anyInt())).thenReturn(qmPurpose);
		QmGeo qmGeo=new QmGeo();
		qmGeo.setLmskey("1");
		when(qmGeoRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmGeo);
		QmCityMaster qmCity=new QmCityMaster();
		qmCity.setLmskey("1");

		when(qmCityMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCity);
		QmStateMaster qmState=new QmStateMaster();
		qmState.setLmskey("1");
		when(qmStateMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmState);
		QmResiType qmResiType=new QmResiType();
		qmResiType.setLmskey("1");
		when(qmResiTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmResiType);


		QmAssetCategory assetCategory=new QmAssetCategory();
		when(qmAssetCategoryRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(assetCategory);
		QmPropertyType propertyType = new QmPropertyType();

		when(qmPropertyTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(propertyType);
		QmConstructionStatus constStatus = new QmConstructionStatus();
		when(qmConstructionStatusRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(constStatus);

		when(qmPurposeOfLoanRepository.findByLoscodeAndQmproductlmskeyAndIsactive(
				anyString(), anyString(),
				anyInt())).thenReturn(qmPurpose);
		QmBaseRateType qmBaseRateType = new QmBaseRateType();
		when(qmBaseRateTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmBaseRateType);

		QmRepaymentMode repaymentMode = new QmRepaymentMode();
		when(qmRepaymentModeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(repaymentMode);

		when(disbursementStageRepository
				.findByDisbursementkeyAndApinameAndIsactive(anyLong(),
						anyString(), anyInt())).thenReturn(disbStageList);
		when(disbursementStageRepository.saveAndFlush(any())).thenReturn(disbStage);
		QmAddressType qmAddressType=new QmAddressType();
		qmAddressType.setLmskey("1");
		when(qmAddressTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(qmAddressType);

		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(), anyInt())).thenReturn(null);
		assertThrows(VridhiIntegrationServiceException.class ,()->lmsApiIntegrationServiceImpl.initiateVridhiDisbursement(jsonObject, "token"));
	}

	@Test
	public void testInitiateVridhiDisbursement_EmptyStateCode() {
		String jsonString= "{ \"applicationId\": \"67567567456\", \"custId\": \"8893271136\", \"stage\": \"\", \"locationInfo\": { \"ipAddress\": \"10.1.6.219\", \"latitude\": \"28.6127356\", \"longitude\": \"77.3877269\" }, \"customerBasicInfos\": " +
				"[ { \"demographicInformation\": { \"custId\": \"8893271136\", \"appAttrbKey\": \"12345\", \"name\": { \"firstName\": \"firstname\", \"middleName\": null, \"lastName\": \"lastName\" }, " +
				"\"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], " +
				"\"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, \"personalPanNumber\": \"AJMOT8767N\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname1\", \"middleName\": null, \"lastName\": \"lastName\" }," +
				" \"applicantType\": { \"key\": 1, \"code\": \"1\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\":" +
				" { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, " +
				"{ \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] }, { \"demographicInformation\": { \"custId\": \"562502\", \"appAttrbKey\": \"123456\", \"name\": { \"firstName\": \"firstname2\", " +
				"\"middleName\": null, \"lastName\": \"lastName\" }, \"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], \"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, " +
				"\"personalPanNumber\": \"AJMOT8767P\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname3\", \"middleName\": null, \"lastName\": \"lastName\" }, \"applicantType\": { \"key\": 1, \"code\": \"2\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": " +
				"\"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\"," +
				" \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", " +
				"\"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\"," +
				" \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] } ], \"productInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"businessInfo\": " +
				"{ \"key\": 1, \"code\": \"SAL\", \"value\": \"\" }, \"productTypeInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"productSubTypeInfo\": { \"key\": 1, \"code\": \"PLOTPURCHASEPLUSCONST\", \"value\": \"\" }, \"schemeType\": " +
				"{ \"key\": 1, \"code\": \"HL360\", \"value\": \"\" }, \"branchInfo\": { \"key\": 1, \"code\": \"3094\", \"value\": \"\" }, \"loanInformation\": { \"requestedLoanAmount\": \"200000.0\", \"sanctionLoanAmount\": \"200000.0\", \"tenure\": \"36\", \"roi\": \"15\", \"dueDay\": \"5\", \"spread\": \"3\", \"baseRateType\": { \"key\": 1, \"code\": \"MCLR\", \"value\": \"\" }, " +
				"\"repaymentMode\": { \"key\": 1, \"code\": \"CHEQUE\", \"value\": \"\" } }, \"bankDetails\": [ { \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"REPAYMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, " +
				"{ \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, { \"appAttrbKey\": 123456, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": " +
				"{ \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" } ], \"assetDetials\": [ { \"propertyId\": \"453453453\", \"assetCategory\": { \"key\": 1, \"code\": \"RESIDENTIAL\", \"value\": \"\" }, \"propertyType\": { \"key\": 1, \"code\": \"BUNGLOW\", \"value\": \"\" }, \"propertyUsage\": { \"key\": 1, \"code\": \"VACANT\", \"value\": \"\" }," +
				" \"estimateValAmount\": \"1000000\", \"assetCost\": \"1200000\", \"assetAddress\": { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } } ], \"trancheInfo\": { \"tranchKey\": 123, \"finalDisbursal\": true, \"grossTrancheDisbursalAmount\": \"200000\", \"preEmiAsCharge\": true, \"principleRecoveryFlag\": true, \"disbursalDate\": \"2024-04-11\" } }";
		JSONObject jsonObject=new JSONObject(jsonString);

		Disbursement disbursment=new Disbursement();
		disbursment.setApplicationkey(67567567456l);
		disbursment.setProspectcode("123");
		disbursment.setDisbursementkey(1L);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),anyInt())).thenReturn(disbursment);
		List<DisbursementStage> disbStageList=new ArrayList<>();
		DisbursementStage disbStage=new DisbursementStage();
		disbStage.setStatus("S");
		disbStage.setStatusmessage("Success");
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(anyLong(),anyString(),anyInt())).thenReturn(disbStageList);
		String lmsResponse="{ \"STATUS\": \"S\", \"MESSAGE\": \"SUCCESS\", \"DISBURAL_DETAILS\": [ { \"LOANCHARGEID\": 1000006053, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 400000, \"CHARGENAME\": \"Disbursal Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000003 }, " +
				"{ \"LOANCHARGEID\": 1000006046, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 0, \"CHARGENAME\": \"Upfront Interest Pre-D\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000102 }, { \"LOANCHARGEID\": 1000006055, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 1320, \"CHARGENAME\": \"Excess Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000104 }, " +
				"{ \"LOANCHARGEID\": 1000006049, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Processing Fee Pre-D\", \"DISBURSAL_ID\": 1000000233, " +
				"\"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000111 }, { \"LOANCHARGEID\": 1000006047, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 2500, \"CHARGENAME\": \"IMD\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000120 }, { \"LOANCHARGEID\": 1000006054, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 40000," +
				" \"CHARGENAME\": \"INSURANCE - TATA AIG INSURANCE\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100314 }, { \"LOANCHARGEID\": 1000006048," +
				" \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Technical Fee\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100319 } ] }";
		when(lmsApiHelper.callLmsApi(anyString(), anyString())).thenReturn(lmsResponse);
		when(mongoDBRepository.insertMongoDB(any(), anyString(),
				anyString())).thenReturn("saved");
		List<Tranche> trancheDetails=new ArrayList<>();
		Tranche tranche =new Tranche();
		tranche.setTrancheDetKey(1l);
		trancheDetails.add(tranche);
		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(),anyInt())).thenReturn(trancheDetails);

		List<Beneficiary> benefitaryDetails=new ArrayList<>();
		Beneficiary beneficiary=new Beneficiary();
		beneficiary.setBeneficiaryDetKey(1l);
		beneficiary.setAppAttrbKey(12345l);
		beneficiary.setBeneficiaryType("CO-APPLICANT");
		benefitaryDetails.add(beneficiary);
		when(beneficiaryDetailsRepository
				.findByTrancheDetKeyAndIsActive(anyLong(), anyInt())).thenReturn(benefitaryDetails);


		QmThirdPartyType thirdPartyType=new QmThirdPartyType();
		thirdPartyType.setLmskey("1");
		when(qmThirdPartyTypeRepository.findByLoscodeAndIsactive(anyString(), anyInt())).thenReturn(thirdPartyType);
		QmInstrumentType qmInstrumentType=new QmInstrumentType();
		qmInstrumentType.setLmskey("1");
		when(qmInstrumentTypeRepository
				.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmInstrumentType);
		QmApplicantType applicantType=new QmApplicantType();
		applicantType.setLmskey("1");
		when( qmApplicantTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(applicantType);

		QmGender qmGender=new QmGender();
		when(qmGenderRepository.findByLoscodeAndIsactive(any()
				,	anyInt())).thenReturn(qmGender);
		QmMaritalStatus qmMaritalStatus=new QmMaritalStatus();
		qmMaritalStatus.setLmskey("1");
		when(qmMaritalStatusRepository.findByLoscodeAndIsactive(
				any(),anyInt())).thenReturn(qmMaritalStatus);
		QmAccountType accountType=new QmAccountType();
		accountType.setLmskey("1");
		when(qmAccountTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(accountType);

		QmConstitution qmConst=new QmConstitution();
		qmConst.setLmskey("1");
		when(qmConstitutionRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmConst);

		QmCustEntityType qmCust=new QmCustEntityType();
		qmCust.setLmskey("1");
		when(qmCustEntityTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCust);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),
				anyInt())).thenReturn(disbursment);
		QmProduct qmProd =new QmProduct();

		qmProd.setLmskey("1");
		when(qmProductRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmProd);
		QmPurposeOfLoan qmPurpose=new QmPurposeOfLoan();
		//when(qmPurposeOfLoanRepository.findByLoscodeAndLmskeyAndIsactive(any(),anyInt())).thenReturn(qmPurpose);
		QmGeo qmGeo=new QmGeo();
		qmGeo.setLmskey("1");
		when(qmGeoRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmGeo);
		QmCityMaster qmCity=new QmCityMaster();
		qmCity.setLmskey("1");

		when(qmCityMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCity);
		QmStateMaster qmState=new QmStateMaster();
		qmState.setLmskey("1");
		when(qmStateMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmState);
		QmResiType qmResiType=new QmResiType();
		qmResiType.setLmskey("1");
		when(qmResiTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmResiType);


		QmAssetCategory assetCategory=new QmAssetCategory();
		when(qmAssetCategoryRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(assetCategory);
		QmPropertyType propertyType = new QmPropertyType();

		when(qmPropertyTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(propertyType);
		QmConstructionStatus constStatus = new QmConstructionStatus();
		when(qmConstructionStatusRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(constStatus);

		when(qmPurposeOfLoanRepository.findByLoscodeAndQmproductlmskeyAndIsactive(
				anyString(), anyString(),
				anyInt())).thenReturn(qmPurpose);
		QmBaseRateType qmBaseRateType = new QmBaseRateType();
		when(qmBaseRateTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmBaseRateType);

		QmRepaymentMode repaymentMode = new QmRepaymentMode();
		when(qmRepaymentModeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(repaymentMode);

		when(disbursementStageRepository
				.findByDisbursementkeyAndApinameAndIsactive(anyLong(),
						anyString(), anyInt())).thenReturn(disbStageList);
		when(disbursementStageRepository.saveAndFlush(any())).thenReturn(disbStage);
		QmAddressType qmAddressType=new QmAddressType();
		qmAddressType.setLmskey("1");
		when(qmAddressTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(qmAddressType);

		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(), anyInt())).thenReturn(trancheDetails);
		assertThrows(VridhiIntegrationServiceException.class ,()->lmsApiIntegrationServiceImpl.initiateVridhiDisbursement(jsonObject, "token"));
	}

	@Test
	public void testInitiateVridhiDisbursement_EmptyName() {
		String jsonString= "{ \"applicationId\": \"67567567456\", \"custId\": \"8893271136\", \"stage\": \"\", \"locationInfo\": { \"ipAddress\": \"10.1.6.219\", \"latitude\": \"28.6127356\", \"longitude\": \"77.3877269\" }, \"customerBasicInfos\": " +
				"[ { \"demographicInformation\": { \"custId\": \"8893271136\", \"appAttrbKey\": \"12345\", \"name\": { \"firstName\": null, \"middleName\": null, \"lastName\": \"\" }, " +
				"\"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], " +
				"\"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, \"personalPanNumber\": \"AJMOT8767N\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname1\", \"middleName\": null, \"lastName\": \"lastName\" }," +
				" \"applicantType\": { \"key\": 1, \"code\": \"1\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\":" +
				" { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, " +
				"{ \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] }, { \"demographicInformation\": { \"custId\": \"562502\", \"appAttrbKey\": \"123456\", \"name\": { \"firstName\": \"firstname2\", " +
				"\"middleName\": null, \"lastName\": \"lastName\" }, \"phoneNumber\": \"9876567283\", \"dateOfBirth\": \"1998-03-31\", \"gender\": { \"key\": 1, \"code\": \"M\", \"value\": \"Male\" }, \"email\": [ { \"emailKey\": 1, \"emailTypeCd\": \"Personal\", \"email\": \"email@gmail.com\" } ], \"maritalStatus\": { \"key\": 1, \"code\": \"S\", \"value\": \"Single\" }, " +
				"\"personalPanNumber\": \"AJMOT8767P\", \"nameAsPerPan\": \"\", \"fatherName\": { \"firstName\": \"firstname3\", \"middleName\": null, \"lastName\": \"lastName\" }, \"applicantType\": { \"key\": 1, \"code\": \"2\", \"value\": \"\" } }, \"addressInfo\": [ { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"CURRENT\", \"value\": \"Office\" }, \"addressLine1\": " +
				"\"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\"," +
				" \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" }, { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", " +
				"\"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": { \"key\": 1, \"code\": \"IND\"," +
				" \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } ] } ], \"productInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"businessInfo\": " +
				"{ \"key\": 1, \"code\": \"SAL\", \"value\": \"\" }, \"productTypeInfo\": { \"key\": 1, \"code\": \"HL\", \"value\": \"\" }, \"productSubTypeInfo\": { \"key\": 1, \"code\": \"PLOTPURCHASEPLUSCONST\", \"value\": \"\" }, \"schemeType\": " +
				"{ \"key\": 1, \"code\": \"HL360\", \"value\": \"\" }, \"branchInfo\": { \"key\": 1, \"code\": \"3094\", \"value\": \"\" }, \"loanInformation\": { \"requestedLoanAmount\": \"200000.0\", \"sanctionLoanAmount\": \"200000.0\", \"tenure\": \"36\", \"roi\": \"15\", \"dueDay\": \"5\", \"spread\": \"3\", \"baseRateType\": { \"key\": 1, \"code\": \"MCLR\", \"value\": \"\" }, " +
				"\"repaymentMode\": { \"key\": 1, \"code\": \"CHEQUE\", \"value\": \"\" } }, \"bankDetails\": [ { \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"REPAYMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, " +
				"{ \"appAttrbKey\": 12345, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": { \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" }, { \"appAttrbKey\": 123456, \"bankAccountNumber\": \"7465647384657\", \"ifscCode\": \"HDFC0000088\", \"accountType\": { \"key\": 1, \"code\": \"CA\", \"value\": \"\" }, \"accountCategory\": " +
				"{ \"key\": 1, \"code\": \"DISBURSEMENT\", \"value\": \"\" }, \"appBankDetailKey\": \"4234232\", \"beneficiaryName\": \"test 1\" } ], \"assetDetials\": [ { \"propertyId\": \"453453453\", \"assetCategory\": { \"key\": 1, \"code\": \"RESIDENTIAL\", \"value\": \"\" }, \"propertyType\": { \"key\": 1, \"code\": \"BUNGLOW\", \"value\": \"\" }, \"propertyUsage\": { \"key\": 1, \"code\": \"VACANT\", \"value\": \"\" }," +
				" \"estimateValAmount\": \"1000000\", \"assetCost\": \"1200000\", \"assetAddress\": { \"addressKey\": 2, \"addressType\": { \"key\": 1, \"code\": \"OFFICE\", \"value\": \"Office\" }, \"addressLine1\": \"addressLine1\", \"addressLine2\": \"addressLine2\", \"landmark\": \"landmark\", \"pincode\": \"143001\", \"city\": { \"key\": 1, \"code\": \"2127\", \"value\": \"\" }, \"state\": { \"key\": 1, \"code\": \"PB\", \"value\": \"\" }, \"country\": " +
				"{ \"key\": 1, \"code\": \"IND\", \"value\": \"India\" }, \"addressSource\": \"JOURNEY\", \"residenceType\": { \"key\": 1, \"code\": \"RENTED\", \"value\": \"Own\" }, \"yearsAtAdd\": \"10\", \"monthsAtAdd\": \"2\" } } ], \"trancheInfo\": { \"tranchKey\": 123, \"finalDisbursal\": true, \"grossTrancheDisbursalAmount\": \"200000\", \"preEmiAsCharge\": true, \"principleRecoveryFlag\": true, \"disbursalDate\": \"2024-04-11\" } }";
		JSONObject jsonObject=new JSONObject(jsonString);

		Disbursement disbursment=new Disbursement();
		disbursment.setApplicationkey(67567567456l);
		disbursment.setProspectcode("123");
		disbursment.setDisbursementkey(1L);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),anyInt())).thenReturn(disbursment);
		List<DisbursementStage> disbStageList=new ArrayList<>();
		DisbursementStage disbStage=new DisbursementStage();
		disbStage.setStatus("S");
		disbStage.setStatusmessage("Success");
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(anyLong(),anyString(),anyInt())).thenReturn(disbStageList);
		String lmsResponse="{ \"STATUS\": \"S\", \"MESSAGE\": \"SUCCESS\", \"DISBURAL_DETAILS\": [ { \"LOANCHARGEID\": 1000006053, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 400000, \"CHARGENAME\": \"Disbursal Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000003 }, " +
				"{ \"LOANCHARGEID\": 1000006046, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 0, \"CHARGENAME\": \"Upfront Interest Pre-D\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000102 }, { \"LOANCHARGEID\": 1000006055, \"PROSPECT_CODE\": \"VHF100000000313\"," +
				" \"CHARGE_AMOUNT\": 1320, \"CHARGENAME\": \"Excess Amount\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000104 }, " +
				"{ \"LOANCHARGEID\": 1000006049, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Processing Fee Pre-D\", \"DISBURSAL_ID\": 1000000233, " +
				"\"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000111 }, { \"LOANCHARGEID\": 1000006047, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 2500, \"CHARGENAME\": \"IMD\", " +
				"\"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000000120 }, { \"LOANCHARGEID\": 1000006054, \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 40000," +
				" \"CHARGENAME\": \"INSURANCE - TATA AIG INSURANCE\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100314 }, { \"LOANCHARGEID\": 1000006048," +
				" \"PROSPECT_CODE\": \"VHF100000000313\", \"CHARGE_AMOUNT\": 590, \"CHARGENAME\": \"Technical Fee\", \"DISBURSAL_ID\": 1000000233, \"PROSPECT_ID\": 1000000314, \"CHARGE_ID\": 1000100319 } ] }";
		when(lmsApiHelper.callLmsApi(anyString(), anyString())).thenReturn(lmsResponse);
		when(mongoDBRepository.insertMongoDB(any(), anyString(),
				anyString())).thenReturn("saved");
		List<Tranche> trancheDetails=new ArrayList<>();
		Tranche tranche =new Tranche();
		tranche.setTrancheDetKey(1l);
		trancheDetails.add(tranche);
		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(),anyInt())).thenReturn(trancheDetails);

		List<Beneficiary> benefitaryDetails=new ArrayList<>();
		Beneficiary beneficiary=new Beneficiary();
		beneficiary.setBeneficiaryDetKey(1l);
		beneficiary.setAppAttrbKey(12345l);
		beneficiary.setBeneficiaryType("CO-APPLICANT");
		benefitaryDetails.add(beneficiary);
		when(beneficiaryDetailsRepository
				.findByTrancheDetKeyAndIsActive(anyLong(), anyInt())).thenReturn(benefitaryDetails);


		QmThirdPartyType thirdPartyType=new QmThirdPartyType();
		thirdPartyType.setLmskey("1");
		when(qmThirdPartyTypeRepository.findByLoscodeAndIsactive(anyString(), anyInt())).thenReturn(thirdPartyType);
		QmInstrumentType qmInstrumentType=new QmInstrumentType();
		qmInstrumentType.setLmskey("1");
		when(qmInstrumentTypeRepository
				.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmInstrumentType);
		QmApplicantType applicantType=new QmApplicantType();
		applicantType.setLmskey("1");
		when( qmApplicantTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(applicantType);

		QmGender qmGender=new QmGender();
		when(qmGenderRepository.findByLoscodeAndIsactive(any()
				,	anyInt())).thenReturn(qmGender);
		QmMaritalStatus qmMaritalStatus=new QmMaritalStatus();
		qmMaritalStatus.setLmskey("1");
		when(qmMaritalStatusRepository.findByLoscodeAndIsactive(
				any(),anyInt())).thenReturn(qmMaritalStatus);
		QmAccountType accountType=new QmAccountType();
		accountType.setLmskey("1");
		when(qmAccountTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(accountType);

		QmConstitution qmConst=new QmConstitution();
		qmConst.setLmskey("1");
		when(qmConstitutionRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmConst);

		QmCustEntityType qmCust=new QmCustEntityType();
		qmCust.setLmskey("1");
		when(qmCustEntityTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCust);
		when(disbursementRespository.findByApplicationkeyAndIsactive(anyLong(),
				anyInt())).thenReturn(disbursment);
		QmProduct qmProd =new QmProduct();

		qmProd.setLmskey("1");
		when(qmProductRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmProd);
		QmPurposeOfLoan qmPurpose=new QmPurposeOfLoan();
		//when(qmPurposeOfLoanRepository.findByLoscodeAndLmskeyAndIsactive(any(),anyInt())).thenReturn(qmPurpose);
		QmGeo qmGeo=new QmGeo();
		qmGeo.setLmskey("1");
		when(qmGeoRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmGeo);
		QmCityMaster qmCity=new QmCityMaster();
		qmCity.setLmskey("1");

		when(qmCityMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmCity);
		QmStateMaster qmState=new QmStateMaster();
		qmState.setLmskey("1");
		when(qmStateMasterRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmState);
		QmResiType qmResiType=new QmResiType();
		qmResiType.setLmskey("1");
		when(qmResiTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmResiType);


		QmAssetCategory assetCategory=new QmAssetCategory();
		when(qmAssetCategoryRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(assetCategory);
		QmPropertyType propertyType = new QmPropertyType();

		when(qmPropertyTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(propertyType);
		QmConstructionStatus constStatus = new QmConstructionStatus();
		when(qmConstructionStatusRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(constStatus);

		when(qmPurposeOfLoanRepository.findByLoscodeAndQmproductlmskeyAndIsactive(
				anyString(), anyString(),
				anyInt())).thenReturn(qmPurpose);
		QmBaseRateType qmBaseRateType = new QmBaseRateType();
		when(qmBaseRateTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(qmBaseRateType);

		QmRepaymentMode repaymentMode = new QmRepaymentMode();
		when(qmRepaymentModeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(repaymentMode);

		when(disbursementStageRepository
				.findByDisbursementkeyAndApinameAndIsactive(anyLong(),
						anyString(), anyInt())).thenReturn(disbStageList);
		when(disbursementStageRepository.saveAndFlush(any())).thenReturn(disbStage);
		QmAddressType qmAddressType=new QmAddressType();
		qmAddressType.setLmskey("1");
		when(qmAddressTypeRepository.findByLoscodeAndIsactive(
				anyString(), anyInt())).thenReturn(qmAddressType);

		when(trancheRepository.findByDisbursementKeyAndStatusAndIsActive(anyLong(),
				anyString(), anyInt())).thenReturn(trancheDetails);
		assertThrows(VridhiIntegrationServiceException.class ,()->lmsApiIntegrationServiceImpl.initiateVridhiDisbursement(jsonObject, "token"));
	}

	@Test
	public void deleteIMDMakerTest() {
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(1L);
		disbursement.setProspectcode("oiub234354");
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.any(), Mockito.any()))
				.thenReturn(disbursement);
		ReceiptCancellationRequestBean requestBean = new ReceiptCancellationRequestBean();
		LocationInfo locationInfo = new LocationInfo();
		locationInfo.setIpAddress("ip");
		locationInfo.setLatitude("lat");
		locationInfo.setLongitude("long");
		String response = "{\n" + "    \"STATUS\": \"S\",\n" + "    \"MESSAGE\": \"RECEIPT SUCCESSFULLY SAVED.\",\n"
				+ "    \"RECEIPT_DETAILS\": " + "        {\n" + "            \"PROSPECT_CODE\": \"HL0000000000045\",\n"
				+ "            \"RECIEPT_NO\": 1000000045\n" + "        }\n" + "}";
		requestBean.setLocationInfo(locationInfo);
		List<DisbursementStage> existingdisbursementStageList =  new ArrayList<DisbursementStage>();
		DisbursementStage disbursementStage = new DisbursementStage();
		existingdisbursementStageList.add(disbursementStage);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndStatusAndIsactive(Mockito.anyLong(),
				Mockito.any(), Mockito.anyString(), Mockito.anyInt())).thenReturn(existingdisbursementStageList);
		lmsApiIntegrationServiceImpl.cancelIMD(requestBean, 1L, headers);
	}
	
	

	@Test
	public void callPdeApiTest() {
		String request = "{\n"
				+ "    \"applicationId\": \"1100000000042555\",\n"
				+ "    \"pdeData\": [\n"
				+ "        {\n"
				+ "            \"custId\": \"CN2000000000229\",\n"
				+ "            \"pdePersonalDetail\": {\n"
				+ "                \"salutation\": \"Mr\",\n"
				+ "                \"maritalStatusKey\": 28,\n"
				+ "                 \"firstNameSpouse\": \"ytr\",\n"
				+ "                 \"middleNameSpouse\": \"ytr\",\n"
				+ "                 \"lastNameSpouse\": \"ytr\",\n"
				+ "                \"educationQualification\": \"Post-Graduate\",\n"
				+ "                \"caste\": \"General\",\n"
				+ "                \"religion\": \"Hindu\",\n"
				+ "                \"maritalCode\": \"1\",\n"
				+ "                \"isUpdate\": true\n"
				+ "            },\n"
				+ "            \"pdeKYCInformation\": {\n"
				+ "                \"pan\": \"ERFPW2345R\",\n"
				+ "                \"isUpdate\": true\n"
				+ "            },\n"
				+ "            \"pdeDemographicContactDetails\": {\n"
				+ "                \"residenceAddress\": {\n"
				+ "                    \"addressTypeKey\": \"48\",\n"
				+ "                    \"addressLine1\": \"pune 411017\",\n"
				+ "                    \"addressLine2\": \"pune 411017\",\n"
				+ "                    \"addressLine3\": \"pune 411017\",\n"
				+ "                    \"pincode\": \"560019\",\n"
				+ "                    \"pincodeKey\": \"12709\",\n"
				+ "                    \"cityKey\": \"13\",\n"
				+ "                    \"stateKey\": \"KA\",\n"
				+ "                    \"countryKey\": \"91\",\n"
				+ "                    \"postOfficeName\": \"Gaviopuram Extension S.O\",\n"
				+ "                    \"postOfficeCode\": \"GAVIOPURA_EXTENSION_S_O\",\n"
				+ "                    \"postofficeKey\": \"17\"\n"
				+ "                },\n"
				+ "                \"permanentAddress\": {\n"
				+ "                    \"addressTypeKey\": \"50\",\n"
				+ "                    \"addressLine1\": \"pune 411017\",\n"
				+ "                    \"addressLine2\": \"pune 411017\",\n"
				+ "                    \"addressLine3\": \"pune 411017\",\n"
				+ "                    \"pincode\": \"560019\",\n"
				+ "                    \"pincodeKey\": \"12709\",\n"
				+ "                    \"cityKey\": \"13\",\n"
				+ "                    \"stateKey\": \"KA\",\n"
				+ "                    \"countryKey\": \"91\",\n"
				+ "                    \"postOfficeName\": \"Gaviopuram Extension S.O\",\n"
				+ "                    \"postOfficeCode\": \"GAVIOPURA_EXTENSION_S_O\",\n"
				+ "                    \"postofficeKey\": \"17\"\n"
				+ "                },\n"
				+ "                \"residenceKey\": 5,\n"
				+ "                \"email\": {\n"
				+ "                    \"typeKey\": 70,\n"
				+ "                    \"email\": \"testsanctio@gmail.com\"\n"
				+ "                },\n"
				+ "                \"isCurrAddressSameAsComm\": true,\n"
				+ "                \"isUpdate\": true\n"
				+ "            },\n"
				+ "            \"pdeBusinessDetails\": {\n"
				+ "                \"businessName\": \"test sanction\",\n"
				+ "                \"officeTelephoneNumber\": \"6843513513484\",\n"
				+ "                \"isUpdate\": true,\n"
				+ "                \"officeAddressLine1\": \"pune 411017\",\n"
				+ "                \"officeAddressLine2\": \"Address Line 1\",\n"
				+ "                \"officePinKey\": \"12709\",\n"
				+ "                \"officePincode\": \"560019\",\n"
				+ "                \"officeCountryKey\": \"91\",\n"
				+ "                \"officeStateKey\": \"KA\",\n"
				+ "                \"officeCityKey\": \"13\",\n"
				+ "                \"postOfficeName\": \"Gaviopuram Extension S.O\",\n"
				+ "                \"postOfficeCode\": \"GAVIOPURA_EXTENSION_S_O\"\n"
				+ "            }\n"
				+ "        }\n"
				+ "    ],\n"
				+ "    \"bankDetails\": [],\n"
				+ "    \"locationInfo\": {\n"
				+ "        \"ipAddress\": \"10.1.6.219\",\n"
				+ "        \"latitude\": \"18.598944\",\n"
				+ "        \"longitude\": \"73.765274\"\n"
				+ "    }\n"
				+ "}";
		
		
		Gson g = new Gson();  
		PdeRequest pdeRequest = g.fromJson(request, PdeRequest.class) ;
		Long applicationId =  1100000000042555l;
		Disbursement disbursement = new Disbursement();
		disbursement.setProspectcode("oiub234354");
		QmMaritalStatus qmMaritalStatus=new QmMaritalStatus();
		qmMaritalStatus.setLmskey("1");
		when(qmMaritalStatusRepository.findByLoscodeAndIsactive(
				any(),anyInt())).thenReturn(qmMaritalStatus);
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.any(), Mockito.any()))
				.thenReturn(disbursement);
		QmQualification qmQualification = new QmQualification();
		qmQualification.setLmskey("1");	
		when(qmQualificationRepository.findByLoscodeAndIsactive(
						any(),anyInt())).thenReturn(qmQualification);
		QmReligion qmReligion = new QmReligion(); 
		qmReligion.setLmskey("1");
		when(qmReligionRepository.findByLoscodeAndIsactive(
				any(),anyInt())).thenReturn(qmReligion);
		
		List<DisbursementStage> disbursementStageList = new ArrayList<>();
		disbursementStageList.add(new DisbursementStage());

		when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(Mockito.any(), Mockito.any(),
				Mockito.any())).thenReturn(disbursementStageList);
		
		QmAddressType addressType =new  QmAddressType();
		addressType.setLmskey("1");
		when(qmAddressTypeRepository.findByLoscodeAndIsactive(any(),anyInt())).thenReturn(addressType);
		
		QmCityMaster qmCityMaster = new QmCityMaster();
		qmCityMaster.setLmskey("1");
		when(qmCityMasterRepository.findByLoscodeAndIsactive(
				any(),anyInt())).thenReturn(qmCityMaster);
		
		QmStateMaster qmStateMaster = new QmStateMaster();
		qmStateMaster.setLmskey("1");		
		when(qmStateMasterRepository.findByLoscodeAndIsactive(
						any(),anyInt())).thenReturn(qmStateMaster);
		lmsApiIntegrationServiceImpl.callPdeApi(pdeRequest, applicationId, headers);
	}
	
	
	@Test
	public void callPdeApiTest_exception() {
		PdeRequest pdeRequest=new PdeRequest();
		pdeRequest.setApplicationId("213456");
		Disbursement disbursement = new Disbursement();
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.any(), Mockito.any()))
				.thenReturn(disbursement);
		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.callPdeApi(pdeRequest, 1234l, headers);
		});
	}

	@Test
	public void deleteIMDMakerTest1() {
		Disbursement disbursement = new Disbursement();
		disbursement.setProspectcode("oiub234354");
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.any(), Mockito.any()))
				.thenReturn(disbursement);
		ReceiptCancellationRequestBean requestBean = new ReceiptCancellationRequestBean();
		LocationInfo locationInfo = new LocationInfo();
		locationInfo.setIpAddress("ip");
		locationInfo.setLatitude("lat");
		locationInfo.setLongitude("long");
		String response = "{\n" + "    \"STATUS\": \"F\",\n" + "    \"MESSAGE\": \"RECEIPT SUCCESSFULLY SAVED.\",\n"
				+ "    \"RECEIPT_DETAILS\": " + "        {\n" + "            \"PROSPECT_CODE\": \"HL0000000000045\",\n"
				+ "            \"RECIEPT_NO\": 1000000045\n" + "        }\n" + "}";
		requestBean.setLocationInfo(locationInfo);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		lmsApiIntegrationServiceImpl.cancelIMD(requestBean, 1L, headers);
	}

	@Test
	public void deleteIMDMakerTestFailure() {
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.any(), Mockito.any())).thenReturn(null);
		ReceiptCancellationRequestBean receRequestBean = new ReceiptCancellationRequestBean();
		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.cancelIMD(receRequestBean, 1L, headers);
		});
	}

	@Test
	public void deleteIMDMakerTestFailureNull() {
		Disbursement disbursement = new Disbursement();
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.any(), Mockito.any()))
				.thenReturn(disbursement);
		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.cancelIMD(null, null, headers);
		});
	}
	
	@Test
	public void getPaymentHistoryDetailsTest() {
		String response = "{\n"
				+ "    \"status\": \"S\",\n"
				+ "    \"message\": \"DATA FETCHED SUCCESSFULLY\",\n"
				+ "    \"prospect_CODE\": \"VHF100000002266\",\n"
				+ "    \"payment_DETAILS\": [\n"
				+ "        {\n"
				+ "            \"reciept_ID\": \"OTCR007046\",\n"
				+ "            \"payment_MODE\": \"CASH\",\n"
				+ "            \"payment_AMOUNT\": \"2000\",\n"
				+ "            \"payment_DATE\": \"25-NOV-2030\"\n"
				+ "        }\n"
				+ "    ]\n"
				+ "}";

		LocationInfo locationInfo = new LocationInfo();
		locationInfo.setIpAddress("1.1.123");
		locationInfo.setLatitude("12.12131");
		locationInfo.setLongitude("23.23232");
		PaymentHistoryRequestBean customerSwapRequestBean = new PaymentHistoryRequestBean();
		customerSwapRequestBean.setLocationInfo(locationInfo);
		//customerSwapRequestBean.setOldCustomerId("23456475673");

		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123l);
		disbursement.setProspectcode("code");
		AuthenticationBean authenticationBean = new AuthenticationBean();
		List<DisbursementStage> disbursementStageList = new ArrayList<>();
		DisbursementStage disbursementStage = new DisbursementStage();
		disbursementStage.setDisbursementkey(123L);
		disbursementStageList.add(disbursementStage);

		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt())).thenReturn(disbursement);
		//when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(Mockito.anyLong(), Mockito.anyString(), Mockito.anyInt())).thenReturn(disbursementStageList);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		PaymentDetailsResponseBean actualResponse = lmsApiIntegrationServiceImpl.getPaymentHistoryDetails(customerSwapRequestBean,1234L, headers);
	//	assertEquals("APPLICANT CODE HAS BEEN CHANGED SUCCESSFULLY",actualResponse.getMessage());
	}
	
	@Test
	public void getPaymentHistoryDetailsTest_Ex() {
		LocationInfo locationInfo = new LocationInfo();
		locationInfo.setIpAddress("09876");
		locationInfo.setLatitude("09876");
		locationInfo.setLongitude("09876");
		PaymentHistoryRequestBean customerSwapRequestBean = new PaymentHistoryRequestBean();
		customerSwapRequestBean.setLocationInfo(locationInfo);
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123l);
		disbursement.setProspectcode("code");
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt()))
		.thenReturn(disbursement);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenThrow(new NullPointerException());

		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.getPaymentHistoryDetails(customerSwapRequestBean,1234L, headers);
		});
		
		}
	
	@Test
	public void getPaymentHistoryDetailsTest_Ex1() {
		
		LocationInfo locationInfo = new LocationInfo();
		locationInfo.setIpAddress("09876");
		locationInfo.setLatitude("09876");
		locationInfo.setLongitude("09876");
		PaymentHistoryRequestBean customerSwapRequestBean = new PaymentHistoryRequestBean();
		customerSwapRequestBean.setLocationInfo(locationInfo);
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123l);
		disbursement.setProspectcode("code");
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt()))
		.thenReturn(disbursement);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn("iuyt");

		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.getPaymentHistoryDetails(customerSwapRequestBean,1234L, headers);
		});
		
		}
	
	@Test
	public void getDocumentDetails() {
		DocumentRequestBean documentRequestBean=new DocumentRequestBean();
		DocumentDetailsResBean documentDetailsResBea=new DocumentDetailsResBean() ;
		String response = "{\n"
				+ "    \"MESSAGE\": \"GET REPORT API PROCESSED SUCCESSFULLY.\",\n"
				+ "    \"STATUS\": \"S\",\n"
				+ "    \"pdfFILE\": {\n"
				+ "        \"base64\": \"JVBERi0xLjQKJeLjz9MKNCAwIG9iago8PC9Db2xvclNwYWNlL0RldmljZUdyYXkvU3VidHlwZS9JbWFnZS9IZWlnaHQgNTg3L0ZpbHRlci9GbGF0ZURlY29kZS9UeXBlL1hPYmplY3QvV2lkdGggNTE4L0xlbmd0aCAxNDE0OC9CaXRzUGVyQ29tcG9uZW50IDg+PnN0cmVhbQp4nO2deaAO1f/H59r3NVkvIoQUouxu1ihLFKIslVLSvvyEVBSt39BuadOmUtpDX+mrEFG2EpJsyXZxufszv2ebmTMz58zM58z6PM/n9Ue5s5xt3s85n/==\"\n"
				+ "    }\n"
				+ "}";
		LocationInfo locationInfo = new LocationInfo();
		locationInfo.setIpAddress("1.1.123");
		locationInfo.setLatitude("12.12131");
		locationInfo.setLongitude("23.23232");
		documentRequestBean.setLocationInfo(locationInfo);
		documentDetailsResBea.setActionId("543");
		documentDetailsResBea.setEndDate("22/02/2000");
		documentDetailsResBea.setStartDate("22/02/2000");
		documentDetailsResBea.setProspectCode("code");
		documentRequestBean.setDocumentDetailsResBean(documentDetailsResBea)	;
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123l);
		disbursement.setProspectcode("code");
		AuthenticationBean authenticationBean = new AuthenticationBean();
		List<DisbursementStage> disbursementStageList = new ArrayList<>();
		DisbursementStage disbursementStage = new DisbursementStage();
		disbursementStage.setDisbursementkey(123L);
		disbursementStageList.add(disbursementStage);

		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt())).thenReturn(disbursement);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		
		DocumentDetailsResponseBean documentDetailsResponseBean = lmsApiIntegrationServiceImpl.getDocumentDetails(documentRequestBean,1234L, headers);

		
	}
	
	@Test
	public void getDocumentDetails_else() {
		DocumentRequestBean documentRequestBean=new DocumentRequestBean();
		DocumentDetailsResBean documentDetailsResBea=new DocumentDetailsResBean() ;
		String response = "{\n"
				+ "    \"MESSAGE\": \"GET REPORT API PROCESSED SUCCESSFULLY.\",\n"
				+ "    \"STATUS\": \"S\",\n"
				+ "    \"pdfFILE\": {\n"
				+ "        \"base64\": \"JVBERi0xLjQKJeLjz9MKNCAwIG9iago8PC9Db2xvclNwYWNlL0RldmljZUdyYXkvU3VidHlwZS9JbWFnZS9IZWlnaHQgNTg3L0ZpbHRlci9GbGF0ZURlY29kZS9UeXBlL1hPYmplY3QvV2lkdGggNTE4L0xlbmd0aCAxNDE0OC9CaXRzUGVyQ29tcG9uZW50IDg+PnN0cmVhbQp4nO2deaAO1f/H59r3NVkvIoQUouxu1ihLFKIslVLSvvyEVBSt39BuadOmUtpDX+mrEFG2EpJsyXZxufszv2ebmTMz58zM58z6PM/n9Ue5s5xt3s85n/==\"\n"
				+ "    }\n"
				+ "}";
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);

		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.getDocumentDetails(documentRequestBean,1234L, headers);		});
		
	}
	
	@Test
    void testGetFinancialHealth_Success() {
		String response = "{\n"
				+ "    \"STATUS\": \"S\",\n"
				+ "    \"MESSAGE\": \"EXPOSURE SUMMARY FETCHED SUCCESSFULLY\",\n"
				+ "    \"EXPOSURE_SUMMARY\": [\n"
				+ "        {\n"
				+ "            \"COMPLETED_TENURE\": 0.0,\n"
				+ "            \"TOTAL_EMI_BOUNCE\": 0.0,\n"
				+ "            \"PROSPECT_CODE\": \"VHF100000002266\",\n"
				+ "            \"TENURE\": 150.0,\n"
				+ "            \"DISBURSAL_DATE\": \"25-NOV-2030\",\n"
				+ "            \"APPLICANT_TYPE\": \"APPLICANT\",\n"
				+ "            \"OTHER_DUES\": 0.0,\n"
				+ "            \"EMI_BOUNCE_IN_LAST_6_MONTHS\": 0.0,\n"
				+ "            \"LAST_EMI_RECEIVED_DATE\": \"\",\n"
				+ "            \"LAST_PAYMENT_DATE\": \"\",\n"
				+ "            \"SANCTION_AMOUNT\": 2400000.0,\n"
				+ "            \"SCHEME\": \"HOME LOAN - HL - FLOATING\",\n"
				+ "            \"SANCTION_REJECT_DATE\": \"25-NOV-2030\",\n"
				+ "            \"PRINCIPAL_OUTSTANDING\": 1000000.0,\n"
				+ "            \"DPD_STRING\": \"0\",\n"
				+ "            \"GROSS_DISBURSED_AMOUNT\": 1000000.0,\n"
				+ "            \"DPD\": 0.0,\n"
				+ "            \"CURRENT_EMI_AMOUNT\": 6173.0,\n"
				+ "            \"CUSTOMER_CODE\": \"CN2000000000684\",\n"
				+ "            \"LOAN_STATUS\": \"AUTHORISED\",\n"
				+ "            \"CURRENT_ROI\": 22.22,\n"
				+ "            \"NPA_STAGE\": \"REGULAR\",\n"
				+ "            \"BALANCE_TENURE\": 151.0,\n"
				+ "            \"OVERDUE_EMI\": 0.0\n"
				+ "        }\n"
				+ "    ]\n"
				+ "}";

		LocationInfo locationInfo = new LocationInfo();
		locationInfo.setIpAddress("1.1.123");
		locationInfo.setLatitude("12.12131");
		locationInfo.setLongitude("23.23232");
		FinancialHealthRequestBean customerSwapRequestBean = new FinancialHealthRequestBean();
		customerSwapRequestBean.setLocationInfo(locationInfo);
		//customerSwapRequestBean.setOldCustomerId("23456475673");
		String result=null;
		Disbursement disbursement = new Disbursement();
		customerSwapRequestBean.setIsProspectCodeRequired(false);
		disbursement.setDisbursementkey(123l);
		disbursement.setProspectcode("code");
		AuthenticationBean authenticationBean = new AuthenticationBean();
		List<DisbursementStage> disbursementStageList = new ArrayList<>();
		DisbursementStage disbursementStage = new DisbursementStage();
		disbursementStage.setDisbursementkey(123L);
		disbursementStageList.add(disbursementStage);
		
	
		
        // Executing the test
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt())).thenReturn(disbursement);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		
		FinancialHealthRequest financialHealthRequest=new  FinancialHealthRequest();
		financialHealthRequest.setApplicationid("123");
		financialHealthRequest.setApplicantType("1");
		financialHealthRequest.setApplicationStatus("Approved");
		List<FinancialHealthRequest> financialHealthRequests=new ArrayList<>();
		financialHealthRequests.add(financialHealthRequest);
		customerSwapRequestBean.setFinancialHealthRequestsList(financialHealthRequests);
		
		InsuranceDetailsResponse detailsResponse=new InsuranceDetailsResponse();
		InsuranceDetail detail=new InsuranceDetail();
		List<InsuranceDetail> details=new ArrayList<>();
		detail.setApplicationKey(123l);
		detail.setPremiumAmmount("1234");
		
		details.add(detail);
		detailsResponse.setInsuranceDetails(details);
		when(insuranceDetailsServiceImpl.getInsuranceData(any(), any())).thenReturn(detailsResponse);
		
		
		LosDisbursementDataBean bean = new LosDisbursementDataBean();
		BusinessDate businessDate=new BusinessDate();
		businessDate.setBusinessDate("1234");
		String date="2345";
		bean.setDateOfDisbursement("234543234");
		when(losApiServiceImpl.fetchBusinessDate(any())).thenReturn(businessDate);
		
		
		 result = lmsApiIntegrationServiceImpl.getFinancialHealth(customerSwapRequestBean,123l, headers);
//         result = lmsApiIntegrationServiceImpl.getFinancialHealth(customerSwapRequestBean, 123l, headers);
       
        // Assertions
        assertNotNull(result);
        JSONObject responseJson = new JSONObject(result);
        assertTrue(responseJson.has("LMS"));
        assertTrue(responseJson.has("LOS"));
    }

	@Test
    void testGetFinancialHealthWithProspectCode_Success() {
		String response = "{\n"
				+ "    \"STATUS\": \"S\",\n"
				+ "    \"MESSAGE\": \"EXPOSURE SUMMARY FETCHED SUCCESSFULLY\",\n"
				+ "    \"EXPOSURE_SUMMARY\": [\n"
				+ "        {\n"
				+ "            \"COMPLETED_TENURE\": 0.0,\n"
				+ "            \"TOTAL_EMI_BOUNCE\": 0.0,\n"
				+ "            \"PROSPECT_CODE\": \"VHF100000002266\",\n"
				+ "            \"TENURE\": 150.0,\n"
				+ "            \"DISBURSAL_DATE\": \"25-NOV-2030\",\n"
				+ "            \"APPLICANT_TYPE\": \"APPLICANT\",\n"
				+ "            \"OTHER_DUES\": 0.0,\n"
				+ "            \"EMI_BOUNCE_IN_LAST_6_MONTHS\": 0.0,\n"
				+ "            \"LAST_EMI_RECEIVED_DATE\": \"\",\n"
				+ "            \"LAST_PAYMENT_DATE\": \"\",\n"
				+ "            \"SANCTION_AMOUNT\": 2400000.0,\n"
				+ "            \"SCHEME\": \"HOME LOAN - HL - FLOATING\",\n"
				+ "            \"SANCTION_REJECT_DATE\": \"25-NOV-2030\",\n"
				+ "            \"PRINCIPAL_OUTSTANDING\": 1000000.0,\n"
				+ "            \"DPD_STRING\": \"0\",\n"
				+ "            \"GROSS_DISBURSED_AMOUNT\": 1000000.0,\n"
				+ "            \"DPD\": 0.0,\n"
				+ "            \"CURRENT_EMI_AMOUNT\": 6173.0,\n"
				+ "            \"CUSTOMER_CODE\": \"CN2000000000684\",\n"
				+ "            \"LOAN_STATUS\": \"AUTHORISED\",\n"
				+ "            \"CURRENT_ROI\": 22.22,\n"
				+ "            \"NPA_STAGE\": \"REGULAR\",\n"
				+ "            \"BALANCE_TENURE\": 151.0,\n"
				+ "            \"OVERDUE_EMI\": 0.0\n"
				+ "        }\n"
				+ "    ]\n"
				+ "}";

		LocationInfo locationInfo = new LocationInfo();
		locationInfo.setIpAddress("1.1.123");
		locationInfo.setLatitude("12.12131");
		locationInfo.setLongitude("23.23232");
		FinancialHealthRequestBean customerSwapRequestBean = new FinancialHealthRequestBean();
		customerSwapRequestBean.setLocationInfo(locationInfo);
		//customerSwapRequestBean.setOldCustomerId("23456475673");
		String result=null;
		
		customerSwapRequestBean.setIsProspectCodeRequired(true);
		
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123l);
		disbursement.setProspectcode("code");
		AuthenticationBean authenticationBean = new AuthenticationBean();
		List<DisbursementStage> disbursementStageList = new ArrayList<>();
		DisbursementStage disbursementStage = new DisbursementStage();
		disbursementStage.setDisbursementkey(123L);
		disbursementStageList.add(disbursementStage);
	
		
        // Executing the test
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt())).thenReturn(disbursement);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		
		FinancialHealthRequest financialHealthRequest=new  FinancialHealthRequest();
		financialHealthRequest.setApplicationid("123");
		financialHealthRequest.setApplicantType("1");
		financialHealthRequest.setApplicationStatus("Approved");
		
		List<FinancialHealthRequest> financialHealthRequests=new ArrayList<>();
		financialHealthRequests.add(financialHealthRequest);
		customerSwapRequestBean.setFinancialHealthRequestsList(financialHealthRequests);
		
		InsuranceDetailsResponse detailsResponse=new InsuranceDetailsResponse();
		InsuranceDetail detail=new InsuranceDetail();
		List<InsuranceDetail> details=new ArrayList<>();
		detail.setApplicationKey(123l);
		detail.setPremiumAmmount("1234");
		
		details.add(detail);
		detailsResponse.setInsuranceDetails(details);
		when(insuranceDetailsServiceImpl.getInsuranceData(any(), any())).thenReturn(detailsResponse);
		
		
		LosDisbursementDataBean bean = new LosDisbursementDataBean();
		BusinessDate businessDate=new BusinessDate();
		businessDate.setBusinessDate("1234");
		String date="2345";
		bean.setDateOfDisbursement("234543234");
		when(losApiServiceImpl.fetchBusinessDate(any())).thenReturn(businessDate);
		
		 result = lmsApiIntegrationServiceImpl.getFinancialHealth(customerSwapRequestBean,123l, headers);
//         result = lmsApiIntegrationServiceImpl.getFinancialHealth(customerSwapRequestBean, 123l, headers);
       
        // Assertions
        assertNotNull(result);
        JSONObject responseJson = new JSONObject(result);
        assertTrue(responseJson.has("LMS"));
        assertTrue(responseJson.has("LOS"));
    }
	
	
	
	
	@Test
	public void getDocumentDetails_Ex() {
		LocationInfo locationInfo = new LocationInfo();
		DocumentDetailsResBean documentDetailsResBea=new DocumentDetailsResBean() ;

		String response = "xyz";
		locationInfo.setIpAddress("09876");
		locationInfo.setLatitude("09876");
		locationInfo.setLongitude("09876");
		DocumentRequestBean documentRequestBean=new DocumentRequestBean();
		documentRequestBean.setLocationInfo(locationInfo);
		documentDetailsResBea.setActionId("543");
		documentDetailsResBea.setEndDate("22/02/2000");
		documentDetailsResBea.setStartDate("22/02/2000");
		documentRequestBean.setDocumentDetailsResBean(documentDetailsResBea)	;
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123l);
		disbursement.setProspectcode("code");
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt()))
		.thenReturn(disbursement);
		when(lmsApiHelper.callLmsApi(Mockito.any(), Mockito.any())).thenReturn(response);

		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.getDocumentDetails(documentRequestBean,1234L, headers);	
			});
		
		}
	
	@Test
	public void getDocumentDetails_Ex1() {
		
		LocationInfo locationInfo = new LocationInfo();
		locationInfo.setIpAddress("09876");
		locationInfo.setLatitude("09876");
		locationInfo.setLongitude("09876");
		DocumentRequestBean documentRequestBean=new DocumentRequestBean();
		documentRequestBean.setLocationInfo(locationInfo);
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123l);
		disbursement.setProspectcode("code");
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt()))
		.thenReturn(disbursement);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn("iuyt");

		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.getDocumentDetails(documentRequestBean,1234L, headers);	
			});
		
		}
	
	@Test
	public void getFinancialHealthDetailsTest() {
		String response = "{\n"
				+ "    \"STATUS\": \"S\",\n"
				+ "    \"MESSAGE\": \"EXPOSURE SUMMARY FETCHED SUCCESSFULLY\",\n"
				+ "    \"EXPOSURE_SUMMARY\": [\n"
				+ "        {\n"
				+ "            \"COMPLETED_TENURE\": 0.0,\n"
				+ "            \"TOTAL_EMI_BOUNCE\": 0.0,\n"
				+ "            \"PROSPECT_CODE\": \"VHF100000002266\",\n"
				+ "            \"TENURE\": 150.0,\n"
				+ "            \"DISBURSAL_DATE\": \"25-NOV-2030\",\n"
				+ "            \"APPLICANT_TYPE\": \"APPLICANT\",\n"
				+ "            \"OTHER_DUES\": 0.0,\n"
				+ "            \"EMI_BOUNCE_IN_LAST_6_MONTHS\": 0.0,\n"
				+ "            \"LAST_EMI_RECEIVED_DATE\": \"\",\n"
				+ "            \"LAST_PAYMENT_DATE\": \"\",\n"
				+ "            \"SANCTION_AMOUNT\": 2400000.0,\n"
				+ "            \"SCHEME\": \"HOME LOAN - HL - FLOATING\",\n"
				+ "            \"SANCTION_REJECT_DATE\": \"25-NOV-2030\",\n"
				+ "            \"PRINCIPAL_OUTSTANDING\": 1000000.0,\n"
				+ "            \"DPD_STRING\": \"0\",\n"
				+ "            \"GROSS_DISBURSED_AMOUNT\": 1000000.0,\n"
				+ "            \"DPD\": 0.0,\n"
				+ "            \"CURRENT_EMI_AMOUNT\": 6173.0,\n"
				+ "            \"CUSTOMER_CODE\": \"CN2000000000684\",\n"
				+ "            \"LOAN_STATUS\": \"AUTHORISED\",\n"
				+ "            \"CURRENT_ROI\": 22.22,\n"
				+ "            \"NPA_STAGE\": \"REGULAR\",\n"
				+ "            \"BALANCE_TENURE\": 151.0,\n"
				+ "            \"OVERDUE_EMI\": 0.0\n"
				+ "        }\n"
				+ "    ]\n"
				+ "}";

		LocationInfo locationInfo = new LocationInfo();
		locationInfo.setIpAddress("1.1.123");
		locationInfo.setLatitude("12.12131");
		locationInfo.setLongitude("23.23232");
		FinancialHealthRequestBean customerSwapRequestBean = new FinancialHealthRequestBean();
		customerSwapRequestBean.setLocationInfo(locationInfo);
		//customerSwapRequestBean.setOldCustomerId("23456475673");

		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123l);
		disbursement.setProspectcode("code");
		AuthenticationBean authenticationBean = new AuthenticationBean();
		List<DisbursementStage> disbursementStageList = new ArrayList<>();
		DisbursementStage disbursementStage = new DisbursementStage();
		disbursementStage.setDisbursementkey(123L);
		disbursementStageList.add(disbursementStage);

		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt())).thenReturn(disbursement);
		//when(disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(Mockito.anyLong(), Mockito.anyString(), Mockito.anyInt())).thenReturn(disbursementStageList);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		Object actualResponse = lmsApiIntegrationServiceImpl.getFinancialHealthDetails(customerSwapRequestBean, headers);
	//	assertEquals("APPLICANT CODE HAS BEEN CHANGED SUCCESSFULLY",actualResponse.getMessage());
		
	}

	@Test
	public void getEmiDetails() {
		GetEmiRequestBean getEmiRequestBean = new GetEmiRequestBean();
		getEmiRequestBean.setProspectcode("9876");
		LocationInfo locationInfo = new LocationInfo();
		locationInfo.setIpAddress("09876");
		locationInfo.setLatitude("09876");
		locationInfo.setLongitude("09876");
		getEmiRequestBean.setLocationInfo(locationInfo);
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123l);
		disbursement.setProspectcode("code");
		String response = "{\"STATUS\":\"S\",\"MESSAGE\":\"DETAILS HAVE BEEN SUCCESSFULLY FETCHED\",\"PRPSPECT_CODE\":\"VHF100000001695\",\"OVERDUE_EMI\":[],\"NEXT_EMI\":[{\"INSURANCE_PRINCIPAL\":0,\"DUE_DATE\":\"05-DEC-2030\",\"PRINCIPAL\":0,\"PRE_EMI\":917,\"INSURANCE_PRE_EMI\":0,\"INSURANCE_INTEREST\":0,\"INTEREST\":0}],\"OTHER_OVERDUE_CHARGES\":[],\"DUE_CHARGES\":null}";
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt()))
				.thenReturn(disbursement);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn(response);
		BusinessDate businessDate=new BusinessDate();
		businessDate.setBusinessDate("01-01-1999");
		
		when(losApiServiceImpl.fetchBusinessDate(Mockito.any())).thenReturn(businessDate);

		lmsApiIntegrationServiceImpl.getEmiDetails(getEmiRequestBean, 1234L, headers);

	}
	
	@Test
	public void getEmiDetails_Ex() {
		GetEmiRequestBean getEmiRequestBean = new GetEmiRequestBean();
		getEmiRequestBean.setProspectcode("9876");
		LocationInfo locationInfo = new LocationInfo();
		locationInfo.setIpAddress("09876");
		locationInfo.setLatitude("09876");
		locationInfo.setLongitude("09876");
		getEmiRequestBean.setLocationInfo(locationInfo);
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123l);
		disbursement.setProspectcode("code");
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt()))
		.thenReturn(disbursement);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenThrow(new NullPointerException());

		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.getEmiDetails(getEmiRequestBean, 1234L, headers);
		});
		
		}
	
	@Test
	public void getEmiDetails_Ex1() {
		GetEmiRequestBean getEmiRequestBean = new GetEmiRequestBean();
		getEmiRequestBean.setProspectcode("9876");
		LocationInfo locationInfo = new LocationInfo();
		locationInfo.setIpAddress("09876");
		locationInfo.setLatitude("09876");
		locationInfo.setLongitude("09876");
		getEmiRequestBean.setLocationInfo(locationInfo);
		Disbursement disbursement = new Disbursement();
		disbursement.setDisbursementkey(123l);
		disbursement.setProspectcode("code");
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.anyLong(), Mockito.anyInt()))
		.thenReturn(disbursement);
		when(lmsApiHelper.callLmsApi(Mockito.anyString(), Mockito.anyString())).thenReturn("iuyt");

		assertThrows(Exception.class, () -> {
			lmsApiIntegrationServiceImpl.getEmiDetails(getEmiRequestBean, 1234L, headers);
		});
		
		}
	 
	@Test
	void generateNach() {
		NachGenerationRequestBean request = new NachGenerationRequestBean();
		request.setEmandateRegKey(1l);
		LmsBusinessDate businessDate = new LmsBusinessDate();
		businessDate.setLmsblockedflag(false);
		when(lmsBusinessDateRepository.findByIsactive(any())).thenReturn(businessDate);
		when(lmsApiHelper.callLmsApi(any(), any())).thenReturn("{\"STATUS\":\"S\",\"MESSAGE\":\"SUCCESS\",\"RESPONSE\":{\"MESSAGE\":\"NACH HAS BEEN REGISTERED SUCCESSFULLY\",\"STATUS\":\"S\",\"PROSPECTID\":1000002897,\"PROSPECTCODE\":\"VHF100000002894\"}}");
		Disbursement disbursement = new Disbursement();
		when(disbursementRespository.findByApplicationkeyAndIsactive(any(), any())).thenReturn(disbursement).thenReturn(disbursement);
		assertNotNull(lmsApiIntegrationServiceImpl.generateNach("123", request));
	}
	
	@Test
	void generateNach_LMS_Blocked() {
		NachGenerationRequestBean request = new NachGenerationRequestBean();
		request.setEmandateRegKey(1l);
		LmsBusinessDate businessDate = new LmsBusinessDate();
		businessDate.setLmsblockedflag(true);
		when(lmsBusinessDateRepository.findByIsactive(any())).thenReturn(businessDate);
		assertThrows(Exception.class, () -> lmsApiIntegrationServiceImpl.generateNach("123", request));
	}
	
	@Test
	void generateNach_Disbursement_NotFound() {
		NachGenerationRequestBean request = new NachGenerationRequestBean();
		request.setEmandateRegKey(1l);
		LmsBusinessDate businessDate = new LmsBusinessDate();
		businessDate.setLmsblockedflag(false);
		when(lmsBusinessDateRepository.findByIsactive(any())).thenReturn(businessDate);
		when(disbursementRespository.findByApplicationkeyAndIsactive(any(), any())).thenReturn(null);
		assertThrows(Exception.class, () -> lmsApiIntegrationServiceImpl.generateNach("123", request));
	}
	
	@Test
	void generateNach_VridhiIntegrationException() {
		NachGenerationRequestBean request = new NachGenerationRequestBean();
		request.setEmandateRegKey(1l);
		LmsBusinessDate businessDate = new LmsBusinessDate();
		businessDate.setLmsblockedflag(false);
		when(lmsBusinessDateRepository.findByIsactive(any())).thenReturn(businessDate);
		when(disbursementRespository.findByApplicationkeyAndIsactive(any(), any())).thenReturn(new Disbursement());
		when(lmsApiHelper.callLmsApi(any(), any())).thenThrow(VridhiIntegrationServiceException.class);
		assertThrows(Exception.class, () -> lmsApiIntegrationServiceImpl.generateNach("123", request));
	}
	
	@Test
	void generateNach_Exception() {
		NachGenerationRequestBean request = new NachGenerationRequestBean();
		request.setEmandateRegKey(1l);
		LmsBusinessDate businessDate = new LmsBusinessDate();
		businessDate.setLmsblockedflag(false);
		when(lmsBusinessDateRepository.findByIsactive(any())).thenReturn(businessDate);
		when(disbursementRespository.findByApplicationkeyAndIsactive(any(), any())).thenReturn(new Disbursement());
		when(lmsApiHelper.callLmsApi(any(), any())).thenThrow(RuntimeException.class);
		assertThrows(Exception.class, () -> lmsApiIntegrationServiceImpl.generateNach("123", request));
	}
	
	@Test
	void saveImdMakerDetailsTest_ReceiptNumber() {
		Disbursement disbursement = new Disbursement();
		disbursement.setProspectcode("3123");
		LmsBusinessDate lmsBusinessDate = new LmsBusinessDate();
		lmsBusinessDate.setLmsblockedflag(false);
		Gson gson = new Gson();
		String mongoResponse = "{\"_id\":\"67f3bfcd23bda57b2fa190c3\",\"applicationId\":\"1100000000044599\",\"providerName\":\"QUALTECH\",\"providerRefId\":\"VHF100000003427\",\"dateTime\":\"Apr 7, 2025, 5:36:37 PM\",\"apiName\":\"IMD MAKER API\",\"apiUrl\":\"https://atlasphase2.vridhihomefinance.in/miFinServices/api/saveImdMaker.do\",\"request\":{\"AUTHENTICATION\":{\"APP_NAME\":\"MIFIN\",\"APP_PASS\":\"PASS@123\",\"IPADDRESS\":\"10.1.6.219\",\"DEVICE_ID\":\"CRM360\",\"LONGITUDE\":\"73.9099397048745\",\"LATITUDE\":\"18.54508131725221\",\"UNIQUE_REQUEST_ID\":\"RYzxi2c2kk36sbDnuaEpg3q7g\",\"APP_VERSION\":\"\",\"USER_ID\":\"1000000023\"},\"BASICINFO\":{\"PROSPECT_CODE\":\"VHF100000003427\",\"MODE_OF_COLLECTION\":\"Branch Office Collection\",\"RECEIPT_NO\":\"1744026239609\",\"RECEIPT_AMOUNT\":\"100.0\",\"BANK\":\"\",\"IFSC_CODE\":\"\",\"MICR_CODE\":\"\",\"INSTR_TYPE\":\"1000000002\",\"INSTR_DATE\":\"08-Apr-2031\",\"INSTR_NO\":\"\",\"ALLOCATIONTYPE\":\"\",\"ACCOUNT_NUMBER\":\"\",\"DEPOSIT_BANK\":\"485\",\"DEPOSIT_BRANCH\":\"1000309589\",\"DEPOSIT_IFSC_CODE\":\"KKBK0003552\",\"DEPOSIT_MICR_CODE\":\"\",\"DEPOSIT_ACCOUNT\":\"8007555991\",\"PAYIN_SLIPNO\":\"\",\"MAKER_REMARKS\":\"test\",\"SENT_TO_AUTHOR\":\"Y\",\"CHARGE_ID\":\"1000002100\",\"CHARGE_AMOUNT\":\"100.0\",\"BRANCH\":\"\",\"RECEIPT_TYPE\":\"IMD\",\"LOS_RECEIPT_NO\":\"1744026239609\",\"RECEIPT_DATE\":\"08-Apr-2031\",\"ALLOCATE_TO_EMI_ONLY\":\"N\"}},\"response\":{\"STATUS\":\"S\",\"MESSAGE\":\"SUCCESS\",\"IMD_DETAILS\":[{\"PROSPECTCODE\":\"VHF100000003427\",\"PROSPECTID\":1.00000343E9,\"RECIEPTID\":\"OTCR008641\"}]},\"requestDatetime\":\"Apr 7, 2025, 5:36:36 PM\"}\n";
		List<ExternalApiMongodata> response= List.of(gson.fromJson(mongoResponse, ExternalApiMongodata.class));
		when(disbursementRespository.findByApplicationkeyAndIsactive(Mockito.any(), Mockito.any()))
				.thenReturn(disbursement);
		when(lmsBusinessDateRepository.findByIsactive(Mockito.any())).thenReturn(lmsBusinessDate);
		when(mongoDBRepository.fetchImdObjectByApplicationIdAndReceiptNo(any(), any(), any(), any())).thenReturn(response);
		ImdMakerRequestbean request = new ImdMakerRequestbean();
		assertThatThrownBy(()-> lmsApiIntegrationServiceImpl.saveImdMakerDetails(request, 1L, headers)).isInstanceOf(VridhiIntegrationServiceException.class);
	}
	
}
