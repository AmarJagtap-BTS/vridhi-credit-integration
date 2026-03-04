package com.skaleup.credit.vridhi.service.impl;

import static com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant.AGE_18;
import static com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant.ASSET;
import static com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant.AUTHORIZED;
import static com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant.CONSTRUCTION_TYPE_PUCCA;
import static com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant.DISBURSED_PAYMENT_DONE;
import static com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant.DL;
import static com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant.EMI_COVER;
import static com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant.END_DATE;
import static com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant.FAMILYFLOATER;
import static com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant.FEMALE;
import static com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant.FINANCIAL_HEALTH_API;
import static com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant.FINHAAT_INPUT_DOB_FORMAT;
import static com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant.INPUT_DOB_FORMAT;
import static com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant.ISACTIVE;
import static com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant.LIFE;
import static com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant.MALE;
import static com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant.MONTHS_IN_YEAR;
import static com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant.N;
import static com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant.NO;
import static com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant.OTH;
import static com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant.OTHER_STRING;
import static com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant.OUTPUT_DOB_FORMAT;
import static com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant.PAN;
import static com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant.PYAMENT_DATE;
import static com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant.SELF;
import static com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant.START_DATE;
import static com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant.VI;
import static com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant.Y;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import com.bajaj.markets.credit.bean.EventMessage;
import org.apache.commons.lang3.RandomStringUtils;
import org.hibernate.secure.spi.IntegrationException;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import com.bajaj.bfsd.security.beans.CustomDefaultHeaders;
import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.internal.LinkedTreeMap;
import com.skaleup.credit.vridhi.bean.*;
import com.skaleup.credit.vridhi.bean.finhaat.CreateCoiAssetRequest;
import com.skaleup.credit.vridhi.bean.finhaat.CreateCoiEmiProtectRequest;
import com.skaleup.credit.vridhi.bean.finhaat.CreateCoiLifeRequest;
import com.skaleup.credit.vridhi.bean.finhaat.CreateEmiProtectCoiResponse;
import com.skaleup.credit.vridhi.bean.finhaat.CreateLifeCoiResponse;
import com.skaleup.credit.vridhi.bean.finhaat.Insured;
import com.skaleup.credit.vridhi.bean.finhaat.Person;
import com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant;
import com.skaleup.credit.vridhi.exception.ExceptionHandler;
import com.skaleup.credit.vridhi.helper.LmsApiHelper;
import com.skaleup.credit.vridhi.helper.NachStatusEnum;
import com.skaleup.credit.vridhi.model.Beneficiary;
import com.skaleup.credit.vridhi.model.Disbursement;
import com.skaleup.credit.vridhi.model.DisbursementLog;
import com.skaleup.credit.vridhi.model.DisbursementStage;
import com.skaleup.credit.vridhi.model.EventDetail;
import com.skaleup.credit.vridhi.model.InsuranceDetails;
import com.skaleup.credit.vridhi.model.InsuranceNomineeDetails;
import com.skaleup.credit.vridhi.model.LmsBusinessDate;
import com.skaleup.credit.vridhi.model.QmAccountType;
import com.skaleup.credit.vridhi.model.QmAddressType;
import com.skaleup.credit.vridhi.model.QmApplicantType;
import com.skaleup.credit.vridhi.model.QmAssetCategory;
import com.skaleup.credit.vridhi.model.QmBank;
import com.skaleup.credit.vridhi.model.QmBankBranch;
import com.skaleup.credit.vridhi.model.QmBaseRateType;
import com.skaleup.credit.vridhi.model.QmCityMaster;
import com.skaleup.credit.vridhi.model.QmConstitution;
import com.skaleup.credit.vridhi.model.QmConstructionStatus;
import com.skaleup.credit.vridhi.model.QmCustEntityType;
import com.skaleup.credit.vridhi.model.QmGender;
import com.skaleup.credit.vridhi.model.QmGeo;
import com.skaleup.credit.vridhi.model.QmInstrumentType;
import com.skaleup.credit.vridhi.model.QmInsuranceCompany;
import com.skaleup.credit.vridhi.model.QmInsurancePaymentOption;
import com.skaleup.credit.vridhi.model.QmInsuranceType;
import com.skaleup.credit.vridhi.model.QmLoanCharge;
import com.skaleup.credit.vridhi.model.QmMaritalStatus;
import com.skaleup.credit.vridhi.model.QmParameterDtl;
import com.skaleup.credit.vridhi.model.QmProduct;
import com.skaleup.credit.vridhi.model.QmPropertyType;
import com.skaleup.credit.vridhi.model.QmPurposeOfLoan;
import com.skaleup.credit.vridhi.model.QmQualification;
import com.skaleup.credit.vridhi.model.QmRelation;
import com.skaleup.credit.vridhi.model.QmReligion;
import com.skaleup.credit.vridhi.model.QmRepaymentMode;
import com.skaleup.credit.vridhi.model.QmResiType;
import com.skaleup.credit.vridhi.model.QmStateMaster;
import com.skaleup.credit.vridhi.model.QmThirdPartyType;
import com.skaleup.credit.vridhi.model.RepaymentSummary;
import com.skaleup.credit.vridhi.model.SchemeType;
import com.skaleup.credit.vridhi.model.Tranche;
import com.skaleup.credit.vridhi.model.TrancheLog;
import com.skaleup.credit.vridhi.publisher.EventPublisher;
import com.skaleup.credit.vridhi.repository.BeneficiaryDetailsRepository;
import com.skaleup.credit.vridhi.repository.DisbursementLogRepository;
import com.skaleup.credit.vridhi.repository.DisbursementRepository;
import com.skaleup.credit.vridhi.repository.DisbursementStageRepository;
import com.skaleup.credit.vridhi.repository.EventDetailRepository;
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
import com.skaleup.credit.vridhi.service.FinhaatApiIntegrationService;
import com.skaleup.credit.vridhi.service.LmsApiIntegrationService;

@Service
public class LmsApiIntegrationServiceImpl implements LmsApiIntegrationService, ExceptionHandler {

	@Autowired
	private BFLLoggerUtilExt logger;

	@Autowired
	private LmsApiHelper lmsApiHelper;

	@Autowired
	@Qualifier("vridhiDisbursementMongoTemplate")
	private MongoOperations vridhiDisbursementMongoTemplate;

//	@Autowired
//	private DisbursementRespository disbursementRepository;

	@Autowired
	private MongoDBRepository mongoDBRepository;
	
	@Autowired
	LosApiServiceImpl losApiServiceImpl;
	
	@Autowired
	private EventDetailRepository eventDetailRepository;
	
	@Autowired
	InsuranceDetailsServiceImpl insuranceDetailsServiceImpl;

	@Autowired
	private DisbursementLogRepository disbursementLogRepository;

	@Autowired
	private DisbursementStageRepository disbursementStageRepository;
	
	@Autowired
	private RepaymentSummaryRepository repaymentSummaryRepository;
	
	@Autowired
	private DisbursementRepository disbursementRepository;
	
	@Autowired
	private LmsBusinessDateRepository lmsBusinessDateRepository;
	
	@Autowired
	private QmCustEntityTypeRepository qmCustEntityTypeRepository;
	
	@Autowired
	private	QmConstitutionRepository qmConstitutionRepository;
	
	@Autowired
	private	QmProductRepository qmProductRepository;
	
	@Autowired
	private	QmPurposeOfLoanRepository qmPurposeOfLoanRepository;
	
	@Autowired
	private	QmGeoRepository qmGeoRepository;
	
	@Autowired
	private	QmCityMasterRepository qmCityMasterRepository;
	
	@Autowired
	private QmStateMasterRepository qmStateMasterRepository;
	
	@Autowired
	private QmResiTypeRepository qmResiTypeRepository;
	
	@Autowired
	private QmGenderRepository qmGenderRepository;
	
	@Autowired
	private QmMaritalStatusRepository qmMaritalStatusRepository;
	
	@Autowired
	private QmDepositBankRepository qmDepositBankRepository;
	
	@Autowired
	private QmBankBranchRepository qmBankBranchRepository;
	
	@Autowired
	private QmAddressTypeRepository qmAddressTypeRepository;
	
	@Autowired
	private QmInstrumentTypeRepository qmInstrumentTypeRepository;

	@Autowired
	private QmRelationshipRepository qmRelationshipRepository;

	@Autowired
	private QmInsurancePaymentOptionRepository qmInsurancePaymentOptionRepository;
	
	@Autowired
	private QmInsuranceCompanyRepository qmInsuranceCompanyRepository;
	
	@Autowired
	private QmInsuranceTypeRepository qmInsuranceTypeRepository;
	
	@Autowired
	private QmLoanChargeRepository qmLoanChargeRepository;
	
	@Autowired
	private QmBankRepository qmBankRepository;

	@Autowired
	private QmAccountTypeRepository qmAccountTypeRepository;
	
	@Autowired
	private QmApplicantTypeRepository qmApplicantTypeRepository;
	
	@Autowired
	private QmAssetCategoryRepository qmAssetCategoryRepository;
	
	@Autowired
	private QmPropertyTypeRepository qmPropertyTypeRepository;
	
	@Autowired
	private QmConstructionStatusRepository qmConstructionStatusRepository;
	
	@Autowired
	private QmBaseRateTypeRepository qmBaseRateTypeRepository;
	
	@Autowired
	private QmRepaymentModeRepository qmRepaymentModeRepository;
	
	@Autowired
	private TrancheRepository trancheRepository;
	
	@Autowired
	private BeneficiaryDetailsRepository beneficiaryDetailsRepository;
	
	@Autowired
	private QmThirdPartyTypeRepository qmThirdPartyTypeRepository;
	
	@Autowired
	private QmRelationRepository qmRelationRepository;
	
	@Autowired
	private QmParameterDtlRepository qmParameterDtlRepository;
	
	@Autowired
	private TrancheLogRepository trancheLogRepository;
	
	@Autowired
	private QmQualificationRepository qmQualificationRepository;
	
	@Autowired
	private QmReligionRepository qmReligionRepository;
	
	@Autowired
	private DdeDetailsService ddeDetailsService;
	
	@Autowired
	private SchemeTypeRepository schemeTypeRepository;

	@Autowired
	private FinhaatApiIntegrationService finhaatApiIntegrationService;

	@Autowired
	private InsuranceDetailsRepository insuranceDetailsRepository;

	@Value("${vridhi.credit.integration.newLoan.POST.url}")
	private String newLoanAPIUrl;

	@Value("${vridhi.credit.integration.rpsCalculatorDetails.POST.url}")
	private String rpsCalculatorDetailsUrl;
	
	@Value("${vridhi.credit.integration.chargeCreation.POST.url}")
	private String chargeCreationUrl;

	@Value("${vridhi.credit.integration.imdMaker.POST.url}")
	private String imdMakerUrl;
	
	@Value("${vridhi.credit.integration.repaymentschedule.POST.url}")
	private String repaymentScheduleUrl;
	
	@Value("${vridhi.credit.integration.customerswap.POST.url}")
	private String customerSwapUrl;
	
	@Value("${vridhi.credit.integration.customerdetails.POST.url}")
	private String customerDetailsUrl;
	
	@Value("${vridhi.credit.integration.personalInsurance.POST.url}")
	private String personalInsuranceUrl;
	
	@Value("${vridhi.credit.integration.assetInsurance.POST.url}")
	private String assetInsuranceUrl;

	@Value("${vridhi.credit.integration.disbursal.POST.url}")
	private String disbursalUrl;
	
	@Value("${vridhi.credit.integration.document.POST.url}")
	private String documentDetailsUrl;
	
	@Value("${vridhi.credit.integration.predisbursal.POST.url}")
	private String preDisbursalUrl;

	@Value("${vridhi.credit.integration.authentication.appName}")
	private String appName;

	@Value("${vridhi.credit.integration.authentication.appPass}")
	private String appPass;

	@Value("${vridhi.credit.integration.authentication.deviceId}")
	private String deviceId;

	@Value("${vridhi.credit.integration.authentication.userId}")
	private String userId;

	@Value("${vridhi.credit.integration.salutation.MR.key}")
	private String keyMr;

	@Value("${vridhi.credit.integration.salutation.MRS.key}")
	private String keyMrs;

	@Value("${vridhi.credit.integration.salutation.MS.key}")
	private String keyMs;

	@Value("${aws.db.document.vridhidisbursement.collection.name}")
	private String vridhiDisbursementCollectionName;
	
	@Value("${vridhi.credit.integration.HL.schemeLmsKey}")
	private String hlSchemeLmsKey;
	
	@Value("${vridhi.credit.integration.financialhealth.POST.url}")
	private String financialHealthURL;

	@Value("${vridhi.credit.integration.LAP.schemeLmsKey}")
	private String lapSchemeLmsKey;
	
	@Value("${vridhi.credit.integration.imdDepositBank}")
	private String imdDepositBank;
	
	@Value("${vridhi.credit.integration.imdDepositBranch}")
	private String imdDepositBranch;
	
	@Value("${vridhi.credit.integration.imdDepositIfscCode}")
	private String imdDepositIfscCode;
	
	@Value("${vridhi.credit.integration.imdDepositAccount}")
	private String imdDepositAccount;

	@Value("${vridhi.credit.integration.colending.emiDepositBank}")
	private String imdColendingDepositBank;

	@Value("${vridhi.credit.integration.colending.emiDepositBranch}")
	private String imdColendingDepositBranch;

	@Value("${vridhi.credit.integration.colending.emiDepositIfscCode}")
	private String imdColendingDepositIfscCode;

	@Value("${vridhi.credit.integration.colending.emiDepositAccount}")
	private String imdColendingDepositAccount;
	
	@Value("${vridhi.credit.integration.colending.gfl.emiDepositBank}")
	private String imdGflColendingDepositBank;

	@Value("${vridhi.credit.integration.colending.gfl.emiDepositBranch}")
	private String imdGflColendingDepositBranch;

	@Value("${vridhi.credit.integration.colending.gfl.emiDepositIfscCode}")
	private String imdGflColendingDepositIfscCode;

	@Value("${vridhi.credit.integration.colending.gfl.emiDepositAccount}")
	private String imdGflColendingDepositAccount;
	
	@Value("${vridhi.credit.integration.emiDepositBank}")
	private String emiDepositBank;

	@Value("${vridhi.credit.integration.emiDepositBranch}")
	private String emiDepositBranch;

	@Value("${vridhi.credit.integration.emiDepositIfscCode}")
	private String emiDepositIfscCode;

	@Value("${vridhi.credit.integration.emiDepositAccount}")
	private String emiAccount;

	@Value("${vridhi.credit.integration.customerCreation.POST.url}")
	private String customerCreationUrl;

	@Value("${vridhi.credit.integration.repaymentFrequency.lmsKey}")
	private String repaymentFrequency;
	
	@Value("${vridhi.credit.integration.installmentType.lmsKey}")
	private String installmentType;
	
	@Value("${vridhi.credit.integration.imdChargeId.lmsKey}")
	private String imdChargeId;
	
	@Value("${vridhi.credit.integration.imdOnlineInstTypeId.lmsKey}")
	private String imdOnlineInstType;

	@Value("${vridhi.credit.integration.receiptCancellation.POST.url}")
	private String receiptCancellation;
	
	@Value("${vridhi.credit.integration.authentication.pde.appPass}")
	private String appPassPde;

	@Value("${vridhi.credit.integration.authentication.pde.deviceId}")
	private String deviceIdPde;
	
	@Value("${vridhi.credit.integration.pde.POST.url}")
	private String pdeURL;

	@Value("${vridhi.insurance.company.list}")
	private List<String> insuranceCompanyList;
	
	@Value("${vridhi.credit.integration.paymenthistory.POST.url}")
	private String paymentHistoryLmsUrl;
	
	@Value("${vridhi.credit.integration.getemiandothedues.POST.url}")
	private String getEmiAndOtheDuesLmsUrl;
	
	@Value("${vridhi.credit.integration.differenceInMinutes}")
	private int differenceInMinutes;
	
	@Value("${vridhi.credit.integration.nachgeneration.POST.url}")
	private String nachGenerationUrl;

	@Value("${emi.default.application.id}")
	private String oldLoanEmiApplicationId;
	
	@Value("${colending.godrej.gfl.schemes}")
	private List<String> gflSchemes;

	@Autowired
	private CustomDefaultHeaders customDefaultHeaders;
	
	@Autowired
	@Qualifier("verificationMongoTemplate")
	private MongoOperations verificationMongoTemplate;
	
	@Autowired
	private EventPublisher eventPublisher;
	
	private static final String CLASSNAME = LmsApiIntegrationServiceImpl.class.getCanonicalName();

	@Override
	public NewLoanResponse saveNewLoanDetails(ApplicationInformationBean applicationInformationBean,
			HttpHeaders httpHeaders) {
		Date requestDatetime = new Date();
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Inside saveNewLoanDetails with request - " + applicationInformationBean);
		NewLoanResponse newLoanResponse = null;
		Disbursement disbursement = null;
		Gson gson = new Gson();
		NewLoanAPIRequest newLoanAPIRequest = null;
		String newLoanReqJson = null;
		String newLoanResJson = null;
		NewLoanAPIresponse newLoanAPIresponse = null;
		NewLoanAPIResponseDetails newLoanAPIResponseDetails = null;

		try {
			LmsBusinessDate lmsBusinessDate = lmsBusinessDateRepository.findByIsactive(VridhiIntegrationConstant.ISACTIVE);
			if (!lmsBusinessDate.getLmsblockedflag()) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"saveNewLoanDetails() - Fetching existing disbursement details for applicayionId - "
								+ applicationInformationBean.getApplicationId());
				disbursement = disbursementRepository.findByApplicationkeyAndIsactive(
						Long.valueOf(applicationInformationBean.getApplicationId()),
						VridhiIntegrationConstant.ISACTIVE);
				if (null != disbursement && StringUtils.hasLength(disbursement.getProspectcode())
						&& !disbursement.getProspectcode().equalsIgnoreCase(VridhiIntegrationConstant.NULL)) {

					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							"saveNewLoanDetails() - Prospect code already exists for applicationId - "
									+ applicationInformationBean.getApplicationId());
					throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
							new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
									"saveNewLoanDetails() - Prospect code already exists for applicationId - "
											+ applicationInformationBean.getApplicationId()));
				}
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"saveNewLoanDetails() - Mapping started for NEW LOAN API.");
				newLoanAPIRequest = mapNewLoanAPIRequest(applicationInformationBean);
				newLoanReqJson = gson.toJson(newLoanAPIRequest);
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"saveNewLoanDetails() - Calling partner API - " + newLoanAPIUrl);
				newLoanResJson = lmsApiHelper.callLmsApi(newLoanReqJson, newLoanAPIUrl);
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"saveNewLoanDetails() - Response from NEW LOAN API - " + newLoanResJson);
				newLoanAPIresponse = gson.fromJson(newLoanResJson, NewLoanAPIresponse.class);
				newLoanAPIResponseDetails = newLoanAPIresponse.getRECEIVE();
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"saveNewLoanDetails() - Saving details in RDB, applicationID - "
								+ applicationInformationBean.getApplicationId());
				disbursement = saveDisbursement(applicationInformationBean, disbursement, newLoanAPIRequest,
						newLoanAPIResponseDetails);
				saveDisbursementStage_newLoan(disbursement, applicationInformationBean, newLoanAPIResponseDetails,
						newLoanAPIRequest);
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"saveNewLoanDetails() - Saving data in mongo, applicationId - "
								+ applicationInformationBean.getApplicationId());
				saveInMongo(applicationInformationBean.getApplicationId(), newLoanAPIRequest, newLoanAPIresponse, null,
						VridhiIntegrationConstant.NEW_LOAN_API,null, newLoanAPIUrl, requestDatetime);

				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "saveNewLoanDetails() - Mapping response");
				newLoanResponse = new NewLoanResponse();
				mapNewLoanResponse(applicationInformationBean, newLoanResponse, newLoanAPIResponseDetails,
						newLoanAPIRequest);
			}
			else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"EOD batch is InProgress, kindly try after sometime");
				throw new VridhiIntegrationServiceException(HttpStatus.PRECONDITION_FAILED,
						new ErrorBean(HttpStatus.PRECONDITION_FAILED.toString(),
								"EOD batch is InProgress, kindly try after sometime"));
			}

		} catch (VridhiIntegrationServiceException e) {
			throw e;
		} catch (Exception e) {
			if (null != newLoanAPIRequest && StringUtils.hasLength(newLoanResJson)) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"saveNewLoanDetails() - Saving error response in mongo, applicationId - "
								+ applicationInformationBean.getApplicationId() + ", errorResponse - "
								+ newLoanResJson);
				saveInMongo(applicationInformationBean.getApplicationId(), newLoanAPIRequest, newLoanAPIresponse,
						newLoanResJson, VridhiIntegrationConstant.NEW_LOAN_API,null, newLoanAPIUrl, requestDatetime);
			}
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"saveNewLoanDetails() - Technical exception occured, applicationId - "
							+ applicationInformationBean.getApplicationId() + ", exception - " + e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"saveNewLoanDetails() - Technical exception occured, applicationId - "
									+ applicationInformationBean.getApplicationId() + ", exception - "
									+ e.getMessage()));
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Exiting saveNewLoanDetails with response - " + newLoanResponse);
		return newLoanResponse;
	}

	private void saveInMongo(String applicationId, Object request, Object response, String errorResponse,
			String apiName, String losIdentifier, String url, Date requestDatetime) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside saveInMongo method.");
		ExternalApiMongodata externalApiMongodata = new ExternalApiMongodata();
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "saveInMongo() - Fetching prospect code for application ID : " + applicationId);
		Disbursement disbursement = disbursementRepository.findByApplicationkeyAndIsactive(Long.valueOf(applicationId),
				VridhiIntegrationConstant.ISACTIVE);
		Date date = new Date();
        externalApiMongodata.setApplicationId(applicationId);
		externalApiMongodata.setProviderName(VridhiIntegrationConstant.QUALTECH);
		if (null != disbursement) {
			externalApiMongodata.setProviderRefId(disbursement.getProspectcode());
		}
//		vridhiLmsApiMongodata.setDateTime(dateString);
		externalApiMongodata.setDateTime(date);
		externalApiMongodata.setApiName(apiName);
		externalApiMongodata.setLosIdentifier(losIdentifier);
		externalApiMongodata.setApiUrl(url);
		externalApiMongodata.setRequest(request);
		externalApiMongodata.setResponse(response);
		externalApiMongodata.setErrorResponse(errorResponse);
		externalApiMongodata.setRequestDatetime(requestDatetime);		
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"saveInMongo() - Inserting data in mongo for API - " + apiName + ", applicationId - " + applicationId);
		mongoDBRepository.insertMongoDB(vridhiDisbursementMongoTemplate, externalApiMongodata,
				vridhiDisbursementCollectionName);

	}

	private void saveInMongoOldApplication(String prospectCode, Object request, Object response, String errorResponse,
							 String apiName, String losIdentifier, String url, Date requestDateTime) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside saveInMongo method.");
		ExternalApiMongodata externalApiMongodata = new ExternalApiMongodata();
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "saveInMongo() - For prospect code : " + prospectCode);

		externalApiMongodata.setApplicationId(oldLoanEmiApplicationId);
		externalApiMongodata.setProviderName(VridhiIntegrationConstant.QUALTECH);
		externalApiMongodata.setProviderRefId(prospectCode);
//		vridhiLmsApiMongodata.setDateTime(dateString);
		externalApiMongodata.setRequestDatetime(requestDateTime);
		externalApiMongodata.setDateTime(new Date());
		externalApiMongodata.setApiName(apiName);
		externalApiMongodata.setLosIdentifier(losIdentifier);
		externalApiMongodata.setApiUrl(url);
		externalApiMongodata.setRequest(request);
		externalApiMongodata.setResponse(response);
		externalApiMongodata.setErrorResponse(errorResponse);
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"saveInMongo() - Inserting data in mongo for API - " + apiName + ", prospectCode - " + prospectCode);
		mongoDBRepository.insertMongoDB(vridhiDisbursementMongoTemplate, externalApiMongodata,
				vridhiDisbursementCollectionName);

	}
	
	private void saveInMongoFinancialHealth(String customerId, Object request, Object response, String errorResponse, String apiName, String url, Date requestDatetime) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside saveInMongoFinancialHealth method.");
		ExternalApiMongodata externalApiMongodata = new ExternalApiMongodata();
		Date date = new Date();
		externalApiMongodata.setProviderName(VridhiIntegrationConstant.QUALTECH);
		externalApiMongodata.setCustomerId(customerId);
		externalApiMongodata.setDateTime(date);
		externalApiMongodata.setApiName(apiName);
		externalApiMongodata.setApiUrl(url);
		externalApiMongodata.setRequest(request);
		externalApiMongodata.setResponse(response);
		externalApiMongodata.setErrorResponse(errorResponse);
		externalApiMongodata.setRequestDatetime(requestDatetime);		
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "saveInMongoFinancialHealth() - Inserting data in mongo for API - " + apiName + ", customerId - " + customerId);
		mongoDBRepository.insertMongoDB(vridhiDisbursementMongoTemplate, externalApiMongodata, vridhiDisbursementCollectionName);
	}

	private void mapNewLoanResponse(ApplicationInformationBean applicationInformationBean,
			NewLoanResponse newLoanResponse, NewLoanAPIResponseDetails newLoanAPIResponseDetails,
			NewLoanAPIRequest newLoanAPIRequest) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside mapNewLoanResponse method.");
		newLoanResponse.setApplicationId(applicationInformationBean.getApplicationId());
		newLoanResponse.setStatus(newLoanAPIResponseDetails.getSTATUS());
		newLoanResponse.setStatusMessage(newLoanAPIResponseDetails.getMESSAGE());
		newLoanResponse.setProspectCode(newLoanAPIResponseDetails.getPROSPECTCODE());
		newLoanResponse.setUniqueRequestId(newLoanAPIRequest.getAUTHENTICATION().getUNIQUE_REQUEST_ID());
	}

	private void saveDisbursementStage_newLoan(Disbursement disbursement,
			ApplicationInformationBean applicationInformationBean, NewLoanAPIResponseDetails newLoanAPIResponseDetails,
			NewLoanAPIRequest newLoanAPIRequest) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside saveDisbursementStage method.");
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"saveDisbursementStage() - Fetching existing data for disbursementKey - "
						+ disbursement.getDisbursementkey());
		List<DisbursementStage> existingDisbursementStageList = disbursementStageRepository
				.findByDisbursementkeyAndApinameAndIsactive(disbursement.getDisbursementkey(),
						VridhiIntegrationConstant.NEW_LOAN_API, VridhiIntegrationConstant.ISACTIVE);

		if (!CollectionUtils.isEmpty(existingDisbursementStageList)) {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"saveDisbursementStage() - Marking inactive existing record");
			existingDisbursementStageList.forEach(disbursementStage -> {
				disbursementStage.setIsactive(VridhiIntegrationConstant.INACTIVE);
				disbursementStage.setLstupdateby(VridhiIntegrationConstant.SYSTEM);
				disbursementStage.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
				disbursementStageRepository.save(disbursementStage);
			});
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "saveDisbursementStage() - Saving new record.");
		DisbursementStage disbursementStage = new DisbursementStage();
		disbursementStage.setDisbursementkey(disbursement.getDisbursementkey());
		disbursementStage.setStage(applicationInformationBean.getStage());
		disbursementStage.setStatus(newLoanAPIResponseDetails.getSTATUS());
		disbursementStage.setStatusmessage(newLoanAPIResponseDetails.getMESSAGE());
		disbursementStage.setApiname(VridhiIntegrationConstant.NEW_LOAN_API);
		disbursementStage.setReferenceid(newLoanAPIRequest.getAUTHENTICATION().getUNIQUE_REQUEST_ID());
		disbursementStage.setProspectid(newLoanAPIResponseDetails.getPROSPECTID());
		disbursementStage.setLmsapplicantid(newLoanAPIResponseDetails.getAPPLICANTID());
		disbursementStage.setLmsapplicantcode(newLoanAPIResponseDetails.getAPPLICANTCODE());
		disbursementStage.setResiaddressid(newLoanAPIResponseDetails.getRESIADDRESS_ID());
		disbursementStage.setPermaddressid(newLoanAPIResponseDetails.getPERMAADDRESS_ID());
		disbursementStage.setOffaddressid(newLoanAPIResponseDetails.getOFFADDRESS_ID());
		disbursementStage.setEmploymentdetailsid(newLoanAPIResponseDetails.getEMPLOYMENTDETAILS_ID());
		disbursementStage.setIsactive(VridhiIntegrationConstant.ISACTIVE);
		disbursementStage.setCreatedby(VridhiIntegrationConstant.SYSTEM);
		disbursementStage.setCreateddt(new Timestamp(System.currentTimeMillis()));
		disbursementStage.setLstupdateby(VridhiIntegrationConstant.SYSTEM);
		disbursementStage.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
		disbursementStageRepository.save(disbursementStage);
	}

	private Disbursement saveDisbursement(ApplicationInformationBean applicationInformationBean,
			Disbursement disbursement, NewLoanAPIRequest newLoanAPIRequest,
			NewLoanAPIResponseDetails newLoanAPIResponseDetails) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Inside saveDisbursement method, applicationId - " + applicationInformationBean.getApplicationId());
		if (null == disbursement) {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"saveDisbursement() - Saving new entry for applicationId - "
							+ applicationInformationBean.getApplicationId());
			disbursement = new Disbursement();
			disbursement.setCreatedby(VridhiIntegrationConstant.SYSTEM);
			disbursement.setCreateddt(new Timestamp(System.currentTimeMillis()));
			disbursement.setIsactive(VridhiIntegrationConstant.ISACTIVE);
		}
		disbursement.setApplicationkey(Long.valueOf(applicationInformationBean.getApplicationId()));
		disbursement.setLstupdateby(VridhiIntegrationConstant.SYSTEM);
		disbursement.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
		disbursement.setProspectcode(newLoanAPIResponseDetails.getPROSPECTCODE());
		insertDisbursementLog(disbursement);
		disbursement = disbursementRepository.save(disbursement);
		return disbursement;
	}

	private void insertDisbursementLog(Disbursement disbursement) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside insertDisbursementLog method.");
		DisbursementLog disbursementLog = new DisbursementLog();
		disbursementLog.setApplicationkey(disbursement.getApplicationkey());
		disbursementLog.setCreatedby(disbursement.getLstupdateby());
		disbursementLog.setCreateddt(disbursement.getLstupdatedt());
		disbursementLog.setDisbursementkey(disbursement.getDisbursementkey());
		disbursementLog.setEmion(disbursement.getEmion());
		disbursementLog.setEmitype(disbursement.getEmitype());
		disbursementLog.setGrossdisbursedamount(disbursement.getGrossdisbursedamount());
		disbursementLog.setGrossdisbursementamount(disbursement.getGrossdisbursementamount());
		disbursementLog.setInstallmentduedate(disbursement.getInstallmentduedate());
		disbursementLog.setIsactive(VridhiIntegrationConstant.ISACTIVE);
		disbursementLog.setNetdisbursementamount(disbursement.getNetdisbursementamount());
		disbursementLog.setProspectcode(disbursement.getProspectcode());
		disbursementLog.setTotalfees(disbursement.getTotalfees());
		disbursementLog.setTotalfeesadjusted(disbursement.getTotalfeesadjusted());
		disbursementLogRepository.save(disbursementLog);

	}

	private NewLoanAPIRequest mapNewLoanAPIRequest(ApplicationInformationBean applicationInformationBean) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside mapNewLoanAPIRequest method.");
		NewLoanAPIRequest newLoanAPIRequest = new NewLoanAPIRequest();
		AuthenticationBean authenticationBean = mapAuthentication(applicationInformationBean);
		newLoanAPIRequest.setAUTHENTICATION(authenticationBean);
		mapNewLoanBasicInfo(applicationInformationBean, newLoanAPIRequest);
		return newLoanAPIRequest;
	}

	private void mapNewLoanBasicInfo(ApplicationInformationBean applicationInformationBean,
			NewLoanAPIRequest newLoanAPIRequest) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside mapNewLoanBasicInfo method.");
		NewLoanBasicInfoBean basicInfoBean = new NewLoanBasicInfoBean();

		mapNewLoanBasicInfo_DemographicInfo(applicationInformationBean, basicInfoBean);

		mapNewLoanBasicInfo_AddressInfo(applicationInformationBean, basicInfoBean);

		mapNewLoanBasicInfo_LoanInfo(applicationInformationBean, basicInfoBean);

		basicInfoBean.setFORMNO(applicationInformationBean.getApplicationId());

		newLoanAPIRequest.setBASICINFO(basicInfoBean);
	}

	private void mapNewLoanBasicInfo_LoanInfo(ApplicationInformationBean applicationInformationBean,
			NewLoanBasicInfoBean basicInfoBean) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside mapNewLoanBasicInfo_LoanInfo method.");
		
//		QmProduct schemeProduct = productRepository.findByLoscodeAndIsactive(
//				applicationInformationBean.getSchemeType().getCode(), VridhiIntegrationConstant.ISACTIVE);

		if (null != applicationInformationBean.getProductInfo()
				&& StringUtils.hasLength(applicationInformationBean.getProductInfo().getCode())) {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapNewLoanBasicInfo_LoanInfo() - Fetching LMSKey for Product LOSCode - "
							+ applicationInformationBean.getProductInfo().getCode());
			// set from db mapping
			QmCustEntityType custEntityType = qmCustEntityTypeRepository.findByLoscodeAndIsactive(
					applicationInformationBean.getProductInfo().getCode(), VridhiIntegrationConstant.ISACTIVE);
			if(null != custEntityType) {
				basicInfoBean.setCUSTENTITYTYPE(custEntityType.getLmskey());
			}
			else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapNewLoanBasicInfo_LoanInfo() - custEntityType not found for product info code - "
								+applicationInformationBean.getProductInfo().getCode());
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
						new ErrorBean(HttpStatus.NOT_FOUND.toString(),
								"mapNewLoanBasicInfo_LoanInfo() - custEntityType not found for product info code - "
										+ applicationInformationBean.getProductInfo().getCode()));
			}
		} else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapNewLoanBasicInfo_LoanInfo() - Product Code is required for mapping, applicationId - "
							+ applicationInformationBean.getApplicationId());
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
					new ErrorBean(HttpStatus.BAD_REQUEST.toString(),
							"mapNewLoanBasicInfo_LoanInfo() - Product Code is required for mapping, applicationId - "
									+ applicationInformationBean.getApplicationId()));
		}

		if (null != applicationInformationBean.getBusinessInfo()
				&& StringUtils.hasLength(applicationInformationBean.getBusinessInfo().getCode())) {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapNewLoanBasicInfo_LoanInfo() - Fetching LMSKey for Business LOSCode - "
							+ applicationInformationBean.getBusinessInfo().getCode());
			// set from db mapping
			QmConstitution constitution = qmConstitutionRepository.findByLoscodeAndIsactive(applicationInformationBean.getBusinessInfo().getCode(),
					VridhiIntegrationConstant.ISACTIVE);
			if(null != constitution) {
				basicInfoBean.setCONSTITUTION(constitution.getLmskey());
			}
			else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapNewLoanBasicInfo_LoanInfo() - constitution not found for business info code - "
								+applicationInformationBean.getBusinessInfo().getCode());
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
						new ErrorBean(HttpStatus.NOT_FOUND.toString(),
								"mapNewLoanBasicInfo_LoanInfo() - constitution not found for business info code - "
										+ applicationInformationBean.getBusinessInfo().getCode()));
			}
		} else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapNewLoanBasicInfo_LoanInfo() - Business Code is required for mapping, applicationId - "
							+ applicationInformationBean.getApplicationId());
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
					new ErrorBean(HttpStatus.BAD_REQUEST.toString(),
							"mapNewLoanBasicInfo_LoanInfo() - Business Code is required for mapping, applicationId - "
									+ applicationInformationBean.getApplicationId()));
		}

		if (null != applicationInformationBean.getProductInfo()
				&& StringUtils.hasLength(applicationInformationBean.getProductInfo().getCode())) {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapNewLoanBasicInfo_LoanInfo() - Fetching generic LMSKey for Product Type LOSCode - "
							+ applicationInformationBean.getProductInfo().getCode());
			// set from db mapping
			if(StringUtils.hasLength(applicationInformationBean.getProductInfo().getCode())) {
				if (applicationInformationBean.getProductInfo().getCode().equalsIgnoreCase(VridhiIntegrationConstant.HL)) {
					basicInfoBean.setSCHEME(hlSchemeLmsKey);
				}
				else if (applicationInformationBean.getProductInfo().getCode().equalsIgnoreCase(VridhiIntegrationConstant.LAP)) {
					basicInfoBean.setSCHEME(lapSchemeLmsKey);
				}
			}
			else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapNewLoanBasicInfo_LoanInfo() - Generic scheme not found for product type info code - "
								+applicationInformationBean.getProductInfo().getCode());
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
						new ErrorBean(HttpStatus.NOT_FOUND.toString(),
								"mapNewLoanBasicInfo_LoanInfo() - Generic scheme not found for product type info code - "
										+ applicationInformationBean.getProductInfo().getCode()));
			}
		} else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapNewLoanBasicInfo_LoanInfo() - Product Type Code is required for mapping, applicationId - "
							+ applicationInformationBean.getApplicationId());
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
					HttpStatus.BAD_REQUEST.toString(),
					"mapNewLoanBasicInfo_LoanInfo() - Product Type Code is required for mapping, applicationId - "
							+ applicationInformationBean.getApplicationId()));
		}

		if (null != applicationInformationBean.getLoanInformation()
				&& StringUtils.hasLength(applicationInformationBean.getLoanInformation().getRequestedLoanAmount())) {
			basicInfoBean.setLOANAMOUNT(applicationInformationBean.getLoanInformation().getRequestedLoanAmount());
		} else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapNewLoanBasicInfo_LoanInfo() - Loan Amount is required for mapping, applicationId - "
							+ applicationInformationBean.getApplicationId());
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
					new ErrorBean(HttpStatus.BAD_REQUEST.toString(),
							"mapNewLoanBasicInfo_LoanInfo() - Loan Amount is required for mapping, applicationId - "
									+ applicationInformationBean.getApplicationId()));
		}

		if (null != applicationInformationBean.getProductSubTypeInfo()
				&& StringUtils.hasLength(applicationInformationBean.getProductSubTypeInfo().getCode())) {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapNewLoanBasicInfo_LoanInfo() - Fetching LMSKey for Product SubType LOSCode - "
							+ applicationInformationBean.getProductSubTypeInfo().getCode());
			// set from db mapping
			//basicInfoBean.setPURPOSEOFLOAN("1000002361");
			QmPurposeOfLoan purposeOfLoan = qmPurposeOfLoanRepository.findByLoscodeAndQmproductlmskeyAndIsactive(
					applicationInformationBean.getProductSubTypeInfo().getCode(),basicInfoBean.getSCHEME() ,VridhiIntegrationConstant.ISACTIVE);
			if (null != purposeOfLoan) {
				basicInfoBean.setPURPOSEOFLOAN(purposeOfLoan.getLmskey());
			}
			else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapNewLoanBasicInfo_LoanInfo() - purpose of loan not found for product type info code - "
								+ applicationInformationBean.getProductTypeInfo().getCode()
								+ "And product sub type info code - "
								+ applicationInformationBean.getProductSubTypeInfo().getCode());
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
						new ErrorBean(HttpStatus.NOT_FOUND.toString(),
								"mapNewLoanBasicInfo_LoanInfo() - purpose of loan not found for product type info code - "
										+ applicationInformationBean.getProductTypeInfo().getCode()
										+ "And product sub type info code - "
										+ applicationInformationBean.getProductSubTypeInfo().getCode()));
			}
		} else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapNewLoanBasicInfo_LoanInfo() - Product SubType Code is required for mapping, applicationId - "
							+ applicationInformationBean.getApplicationId());
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
					HttpStatus.BAD_REQUEST.toString(),
					"mapNewLoanBasicInfo_LoanInfo() - Product SubType Code is required for mapping, applicationId - "
							+ applicationInformationBean.getApplicationId()));
		}

		if (null != applicationInformationBean.getBranchInfo()
				&& StringUtils.hasLength(applicationInformationBean.getBranchInfo().getCode())) {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapNewLoanBasicInfo_LoanInfo() - Fetching LMSKey for Branch LOSCode - "
							+ applicationInformationBean.getBranchInfo().getCode());
			// set from db mapping
			QmGeo geo = qmGeoRepository.findByLoscodeAndIsactive(applicationInformationBean.getBranchInfo().getCode(),
					VridhiIntegrationConstant.ISACTIVE);
			if (null != geo) {
				basicInfoBean.setBRANCH(geo.getLmskey());
			}
			else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapNewLoanBasicInfo_LoanInfo() - Geo not found for branch info code - "
								+applicationInformationBean.getBranchInfo().getCode());
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
						new ErrorBean(HttpStatus.NOT_FOUND.toString(),
								"mapNewLoanBasicInfo_LoanInfo() - Geo not found for branch info code - "
										+ applicationInformationBean.getBranchInfo().getCode()));
			}
		} else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapNewLoanBasicInfo_LoanInfo() - Branch Code is required for mapping, applicationId - "
							+ applicationInformationBean.getApplicationId());
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
					new ErrorBean(HttpStatus.BAD_REQUEST.toString(),
							"mapNewLoanBasicInfo_LoanInfo() - Branch Code is required for mapping, applicationId - "
									+ applicationInformationBean.getApplicationId()));
		}
	}

	private void mapNewLoanBasicInfo_AddressInfo(ApplicationInformationBean applicationInformationBean,
			NewLoanBasicInfoBean basicInfoBean) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside mapNewLoanBasicInfo_AddressInfo method.");
		List<AddressInfo> addressInfoList = applicationInformationBean.getAddressInfo();
		List<AddressInfo> filtertedAddressInfoList = null;

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"mapNewLoanBasicInfo_AddressInfo() - Filtering address details for Current address and Journey, applicationId - "
						+ applicationInformationBean.getApplicationId());
		filtertedAddressInfoList = addressInfoList.stream().filter(addressInfo -> (null != addressInfo.getAddressType()
				&& StringUtils.hasLength(addressInfo.getAddressType().getCode())
				&& (VridhiIntegrationConstant.CURRENT.equalsIgnoreCase(addressInfo.getAddressType().getCode())
						|| VridhiIntegrationConstant.PERM.equalsIgnoreCase(addressInfo.getAddressType().getCode())
						|| VridhiIntegrationConstant.OFFICE.equalsIgnoreCase(addressInfo.getAddressType().getCode()))
				&& addressInfo.getAddressSource().equalsIgnoreCase(VridhiIntegrationConstant.JOURNEY)))
				.collect(Collectors.toList());
		if (CollectionUtils.isEmpty(filtertedAddressInfoList)) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapNewLoanBasicInfo_AddressInfo() - Journey's Current address required for mapping, applicationId - "
							+ applicationInformationBean.getApplicationId());
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
					HttpStatus.BAD_REQUEST.toString(),
					"mapNewLoanBasicInfo_AddressInfo() - Journey's Current address required for mapping, applicationId - "
							+ applicationInformationBean.getApplicationId()));
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"mapNewLoanBasicInfo_AddressInfo() - Mapping address with parther request.");
//		AddressInfo addressInfo = filtertedAddressInfoList.get(0);
		filtertedAddressInfoList.forEach(addressInfo -> {
			
			if (addressInfo.getAddressType().getCode().equalsIgnoreCase(VridhiIntegrationConstant.CURRENT)) {
				mapNewLoanBasicInfo_ResiAddress(applicationInformationBean, basicInfoBean, addressInfo);
			} else if (addressInfo.getAddressType().getCode().equalsIgnoreCase(VridhiIntegrationConstant.OFFICE)) {
				mapNewLoanBasicInfo_OfficeAddress(applicationInformationBean, basicInfoBean, addressInfo);
			} else if (addressInfo.getAddressType().getCode().equalsIgnoreCase(VridhiIntegrationConstant.PERM)) {
				mapNewLoanBasicInfo_PermAddress(applicationInformationBean, basicInfoBean, addressInfo);
			}
		});
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Exit from mapNewLoanBasicInfo_AddressInfo method.");
	}

	private void mapNewLoanBasicInfo_PermAddress(ApplicationInformationBean applicationInformationBean,
			NewLoanBasicInfoBean basicInfoBean, AddressInfo addressInfo) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Started mapNewLoanBasicInfo_PermAddress method, applicationId : "
						+ applicationInformationBean.getApplicationId());
		basicInfoBean.setPERMHOUSENO(addressInfo.getAddressLine1());
		basicInfoBean.setPERMSTREETNO(addressInfo.getAddressLine2());
		basicInfoBean.setPERMLANDMARK(addressInfo.getLandmark());

		if (null != addressInfo.getCity() && StringUtils.hasLength(addressInfo.getCity().getCode())) {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapNewLoanBasicInfo_PermAddress() - Fetching LMSKey for City LOSCode - "
							+ addressInfo.getCity().getCode());
			// set from db mapping
			QmCityMaster cityMaster = qmCityMasterRepository.findByLoscodeAndIsactive(addressInfo.getCity().getCode(),
					VridhiIntegrationConstant.ISACTIVE);
			if (null != cityMaster) {
				basicInfoBean.setPERMCITY(cityMaster.getLmskey());
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapNewLoanBasicInfo_PermAddress() - City master not found for address info city code - "
								+ addressInfo.getCity().getCode());
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND, new ErrorBean(
						HttpStatus.NOT_FOUND.toString(),
						"mapNewLoanBasicInfo_PermAddress() - City master not found for address info city code - "
								+ addressInfo.getCity().getCode()));

			}
		} else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapNewLoanBasicInfo_PermAddress() - City Code is required for mapping, applicationId - "
							+ applicationInformationBean.getApplicationId());
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
					new ErrorBean(HttpStatus.BAD_REQUEST.toString(),
							"mapNewLoanBasicInfo_PermAddress() - City Code is required for mapping, applicationId - "
									+ applicationInformationBean.getApplicationId()));
		}

		if (null != addressInfo.getState() && StringUtils.hasLength(addressInfo.getState().getCode())) {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapNewLoanBasicInfo_PermAddress() - Fetching LMSKey for State LOSCode - "
							+ addressInfo.getState().getCode());
			// set from db mapping
			QmStateMaster stateMaster = qmStateMasterRepository
					.findByLoscodeAndIsactive(addressInfo.getState().getCode(), VridhiIntegrationConstant.ISACTIVE);
			if (null != stateMaster) {
				basicInfoBean.setPERMSTATE(stateMaster.getLmskey());
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapNewLoanBasicInfo_PermAddress() - State master not found for address info city code - "
								+ addressInfo.getState().getCode());
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND, new ErrorBean(
						HttpStatus.NOT_FOUND.toString(),
						"mapNewLoanBasicInfo_PermAddress() - State master not found for address info city code - "
								+ addressInfo.getState().getCode()));
			}
		} else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapNewLoanBasicInfo_PermAddress() - State Code is required for mapping, applicationId - "
							+ applicationInformationBean.getApplicationId());
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
					new ErrorBean(HttpStatus.BAD_REQUEST.toString(),
							"mapNewLoanBasicInfo_PermAddress() - State Code is required for mapping, applicationId - "
									+ applicationInformationBean.getApplicationId()));
		}

		basicInfoBean.setPERMPINCODE(StringUtils.hasLength(addressInfo.getPincode()) ? addressInfo.getPincode() : "");
		basicInfoBean.setYEARSATPERM(StringUtils.hasLength(addressInfo.getYearsAtAdd()) ? addressInfo.getYearsAtAdd() : "");
		basicInfoBean.setMONTHSATPERM(StringUtils.hasLength(addressInfo.getMonthsAtAdd()) ? addressInfo.getMonthsAtAdd() : "");
//		if (null != addressInfo.getResidenceType()
//				&& StringUtils.hasLength(addressInfo.getResidenceType().getCode())) {
//			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
//					"mapNewLoanBasicInfo_AddressInfo() - Fetching LMSKey for Residence Type LOSCode - "
//							+ addressInfo.getResidenceType().getCode());
//			// set from db mapping
//			QmResiType residenceType = qmResiTypeRepository.findByLoscodeAndIsactive(
//					addressInfo.getResidenceType().getCode(), VridhiIntegrationConstant.ISACTIVE);
//			if (null != residenceType) {
//				basicInfoBean.setPERMACCOMODATIONTYPE(residenceType.getLmskey());
//			} else {
//				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
//						"mapNewLoanBasicInfo_AddressInfo() - Residence Type is not present for residence type code - "
//								+ addressInfo.getResidenceType().getCode());
//				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND, new ErrorBean(
//						HttpStatus.NOT_FOUND.toString(),
//						"mapNewLoanBasicInfo_AddressInfo() - Residence Type is not present for residence type code - "
//								+ addressInfo.getResidenceType().getCode()));
//			}
//		} else {
//			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
//					"mapNewLoanBasicInfo_AddressInfo() - Residence Type Code is required for mapping, applicationId - "
//							+ applicationInformationBean.getApplicationId());
//			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
//					HttpStatus.BAD_REQUEST.toString(),
//					"mapNewLoanBasicInfo_AddressInfo() - Residence Type Code is required for mapping, applicationId - "
//							+ applicationInformationBean.getApplicationId()));
//		}
		basicInfoBean.setPERMMOBILE(applicationInformationBean.getDemographicInformation().getPhoneNumber());
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Ended mapNewLoanBasicInfo_PermAddress method, applicationId : "
						+ applicationInformationBean.getApplicationId());
	}

	private void mapNewLoanBasicInfo_OfficeAddress(ApplicationInformationBean applicationInformationBean,
			NewLoanBasicInfoBean basicInfoBean, AddressInfo addressInfo) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Started mapNewLoanBasicInfo_OfficeAddress method, applicationId : " + applicationInformationBean.getApplicationId());
		basicInfoBean.setOFFHOUSENO(addressInfo.getAddressLine1());
		basicInfoBean.setOFFSTREETNO(addressInfo.getAddressLine2());
		basicInfoBean.setOFFLANDMARK(addressInfo.getLandmark());

		if (null != addressInfo.getCity() && StringUtils.hasLength(addressInfo.getCity().getCode())) {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapNewLoanBasicInfo_OfficeAddress() - Fetching LMSKey for City LOSCode - "
							+ addressInfo.getCity().getCode());
			// set from db mapping
			QmCityMaster cityMaster = qmCityMasterRepository.findByLoscodeAndIsactive(
					addressInfo.getCity().getCode(), VridhiIntegrationConstant.ISACTIVE);
			if (null != cityMaster) {
				basicInfoBean.setOFFCITY(cityMaster.getLmskey());
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapNewLoanBasicInfo_OfficeAddress() - City master not found for address info city code - "
								+ addressInfo.getCity().getCode());
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND, new ErrorBean(
						HttpStatus.NOT_FOUND.toString(),
						"mapNewLoanBasicInfo_OfficeAddress() - City master not found for address info city code - "
								+ addressInfo.getCity().getCode()));

			}
		} else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapNewLoanBasicInfo_OfficeAddress() - City Code is required for mapping, applicationId - "
							+ applicationInformationBean.getApplicationId());
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
					HttpStatus.BAD_REQUEST.toString(),
					"mapNewLoanBasicInfo_OfficeAddress() - City Code is required for mapping, applicationId - "
							+ applicationInformationBean.getApplicationId()));
		}

		if (null != addressInfo.getState() && StringUtils.hasLength(addressInfo.getState().getCode())) {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapNewLoanBasicInfo_OfficeAddress() - Fetching LMSKey for State LOSCode - "
							+ addressInfo.getState().getCode());
			// set from db mapping
			QmStateMaster stateMaster = qmStateMasterRepository.findByLoscodeAndIsactive(
					addressInfo.getState().getCode(), VridhiIntegrationConstant.ISACTIVE);
			if (null != stateMaster) {
				basicInfoBean.setOFFSTATE(stateMaster.getLmskey());
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapNewLoanBasicInfo_OfficeAddress() - State master not found for address info city code - "
								+ addressInfo.getState().getCode());
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND, new ErrorBean(
						HttpStatus.NOT_FOUND.toString(),
						"mapNewLoanBasicInfo_OfficeAddress() - State master not found for address info city code - "
								+ addressInfo.getState().getCode()));
			}
		} else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapNewLoanBasicInfo_OfficeAddress() - State Code is required for mapping, applicationId - "
							+ applicationInformationBean.getApplicationId());
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
					HttpStatus.BAD_REQUEST.toString(),
					"mapNewLoanBasicInfo_OfficeAddress() - State Code is required for mapping, applicationId - "
							+ applicationInformationBean.getApplicationId()));
		}

		basicInfoBean.setOFFPINCODE(StringUtils.hasLength(addressInfo.getPincode()) ? addressInfo.getPincode() : "");
		basicInfoBean.setYEARSATOFFICE(StringUtils.hasLength(addressInfo.getYearsAtAdd()) ? addressInfo.getYearsAtAdd() : "");
		basicInfoBean.setMONTHSATOFFICE(StringUtils.hasLength(addressInfo.getMonthsAtAdd()) ? addressInfo.getMonthsAtAdd() : "");
//		if (null != addressInfo.getResidenceType()
//				&& StringUtils.hasLength(addressInfo.getResidenceType().getCode())) {
//			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
//					"mapNewLoanBasicInfo_OfficeAddress() - Fetching LMSKey for Residence Type LOSCode - "
//							+ addressInfo.getResidenceType().getCode());
//			// set from db mapping
//			QmResiType residenceType = qmResiTypeRepository.findByLoscodeAndIsactive(
//					addressInfo.getResidenceType().getCode(), VridhiIntegrationConstant.ISACTIVE);
//			if (null != residenceType) {
//				basicInfoBean.setOFFACCOMODATIONTYPE(residenceType.getLmskey());
//			} else {
//				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
//						"mapNewLoanBasicInfo_OfficeAddress() - Residence Type is not present for residence type code - "
//								+ addressInfo.getResidenceType().getCode());
//				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND, new ErrorBean(
//						HttpStatus.NOT_FOUND.toString(),
//						"mapNewLoanBasicInfo_OfficeAddress() - Residence Type is not present for residence type code - "
//								+ addressInfo.getResidenceType().getCode()));
//			}
//		} else {
//			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
//					"mapNewLoanBasicInfo_AddressInfo() - Residence Type Code is required for mapping, applicationId - "
//							+ applicationInformationBean.getApplicationId());
//			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
//					HttpStatus.BAD_REQUEST.toString(),
//					"mapNewLoanBasicInfo_AddressInfo() - Residence Type Code is required for mapping, applicationId - "
//							+ applicationInformationBean.getApplicationId()));
//		}
		basicInfoBean.setOFFMOBILE(applicationInformationBean.getDemographicInformation().getPhoneNumber());
	}

	private void mapNewLoanBasicInfo_ResiAddress(ApplicationInformationBean applicationInformationBean,
			NewLoanBasicInfoBean basicInfoBean, AddressInfo addressInfo) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Started mapNewLoanBasicInfo_ResiAddress method, applicationId : "
						+ applicationInformationBean.getApplicationId());
		basicInfoBean.setRESIHOUSENO(addressInfo.getAddressLine1());
		basicInfoBean.setRESISTREETNO(addressInfo.getAddressLine2());
		basicInfoBean.setRESILANDMARK(addressInfo.getLandmark());

		if (null != addressInfo.getCity() && StringUtils.hasLength(addressInfo.getCity().getCode())) {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapNewLoanBasicInfo_ResiAddress() - Fetching LMSKey for City LOSCode - "
							+ addressInfo.getCity().getCode());
			// set from db mapping
			QmCityMaster cityMaster = qmCityMasterRepository.findByLoscodeAndIsactive(addressInfo.getCity().getCode(),
					VridhiIntegrationConstant.ISACTIVE);
			if (null != cityMaster) {
				basicInfoBean.setRESICITY(cityMaster.getLmskey());
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapNewLoanBasicInfo_ResiAddress() - City master not found for address info city code - "
								+ addressInfo.getCity().getCode());
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND, new ErrorBean(
						HttpStatus.NOT_FOUND.toString(),
						"mapNewLoanBasicInfo_ResiAddress() - City master not found for address info city code - "
								+ addressInfo.getCity().getCode()));

			}
		} else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapNewLoanBasicInfo_ResiAddress() - City Code is required for mapping, applicationId - "
							+ applicationInformationBean.getApplicationId());
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
					new ErrorBean(HttpStatus.BAD_REQUEST.toString(),
							"mapNewLoanBasicInfo_ResiAddress() - City Code is required for mapping, applicationId - "
									+ applicationInformationBean.getApplicationId()));
		}

		if (null != addressInfo.getState() && StringUtils.hasLength(addressInfo.getState().getCode())) {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapNewLoanBasicInfo_ResiAddress() - Fetching LMSKey for State LOSCode - "
							+ addressInfo.getState().getCode());
			// set from db mapping
			QmStateMaster stateMaster = qmStateMasterRepository
					.findByLoscodeAndIsactive(addressInfo.getState().getCode(), VridhiIntegrationConstant.ISACTIVE);
			if (null != stateMaster) {
				basicInfoBean.setRESISTATE(stateMaster.getLmskey());
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapNewLoanBasicInfo_ResiAddress() - State master not found for address info city code - "
								+ addressInfo.getState().getCode());
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND, new ErrorBean(
						HttpStatus.NOT_FOUND.toString(),
						"mapNewLoanBasicInfo_ResiAddress() - State master not found for address info city code - "
								+ addressInfo.getState().getCode()));
			}
		} else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapNewLoanBasicInfo_ResiAddress() - State Code is required for mapping, applicationId - "
							+ applicationInformationBean.getApplicationId());
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
					new ErrorBean(HttpStatus.BAD_REQUEST.toString(),
							"mapNewLoanBasicInfo_ResiAddress() - State Code is required for mapping, applicationId - "
									+ applicationInformationBean.getApplicationId()));
		}

		basicInfoBean.setRESIPINCODE(StringUtils.hasLength(addressInfo.getPincode()) ? addressInfo.getPincode() : "");
		basicInfoBean.setYEARSATRESI(StringUtils.hasLength(addressInfo.getYearsAtAdd()) ? addressInfo.getYearsAtAdd() : "");
		basicInfoBean.setMONTHSATRESI(StringUtils.hasLength(addressInfo.getMonthsAtAdd()) ? addressInfo.getMonthsAtAdd() : "");
		if (null != addressInfo.getResidenceType() && StringUtils.hasLength(addressInfo.getResidenceType().getCode())) {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapNewLoanBasicInfo_ResiAddress() - Fetching LMSKey for Residence Type LOSCode - "
							+ addressInfo.getResidenceType().getCode());
			// set from db mapping
			QmResiType residenceType = qmResiTypeRepository.findByLoscodeAndIsactive(
					addressInfo.getResidenceType().getCode(), VridhiIntegrationConstant.ISACTIVE);
			if (null != residenceType) {
				basicInfoBean.setRESIACCOMODATIONTYPE(residenceType.getLmskey());
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapNewLoanBasicInfo_ResiAddress() - Residence Type is not present for residence type code - "
								+ addressInfo.getResidenceType().getCode());
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND, new ErrorBean(
						HttpStatus.NOT_FOUND.toString(),
						"mapNewLoanBasicInfo_ResiAddress() - Residence Type is not present for residence type code - "
								+ addressInfo.getResidenceType().getCode()));
			}
		} else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapNewLoanBasicInfo_ResiAddress() - Residence Type Code is required for mapping, applicationId - "
							+ applicationInformationBean.getApplicationId());
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
					HttpStatus.BAD_REQUEST.toString(),
					"mapNewLoanBasicInfo_ResiAddress() - Residence Type Code is required for mapping, applicationId - "
							+ applicationInformationBean.getApplicationId()));
		}
		basicInfoBean.setRESIMOBILE(applicationInformationBean.getDemographicInformation().getPhoneNumber());
		basicInfoBean.setRESIMOBILE2(StringUtils.hasLength(applicationInformationBean.getDemographicInformation().getAlternatePhoneNumber())
				? applicationInformationBean.getDemographicInformation().getAlternatePhoneNumber() : "" );
		basicInfoBean.setRES_GST_APPLICABLE(VridhiIntegrationConstant.N);
		basicInfoBean.setMAILING_ADDRESS(VridhiIntegrationConstant.R);
		basicInfoBean.setDESTINATION_ADDRESS(VridhiIntegrationConstant.R);
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Ending mapNewLoanBasicInfo_ResiAddress method, applicationId : "
						+ applicationInformationBean.getApplicationId());
	}

	private void mapNewLoanBasicInfo_DemographicInfo(ApplicationInformationBean applicationInformationBean,
			NewLoanBasicInfoBean basicInfoBean) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside mapNewLoanBasicInfo_DemographicInfo method.");
		basicInfoBean.setAPPLICANT_CODE(applicationInformationBean.getCustId());

		if (null != applicationInformationBean.getProductInfo()
				&& StringUtils.hasLength(applicationInformationBean.getProductInfo().getCode())) {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapNewLoanBasicInfo_DemographicInfo() - Fetching LMSKey for Product Type LOSCode - "
							+ applicationInformationBean.getProductInfo().getCode());
			QmProduct product = qmProductRepository.findByLoscodeAndIsactive(
					applicationInformationBean.getProductInfo().getCode(), VridhiIntegrationConstant.ISACTIVE);
			if (null != product) {
				basicInfoBean.setPRODUCT(product.getLmskey());
			}
			else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapNewLoanBasicInfo_DemographicInfo() - Product Type is not present for product type info code - "
								+ applicationInformationBean.getProductInfo().getCode());
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND, new ErrorBean(
						HttpStatus.NOT_FOUND.toString(),
						"mapNewLoanBasicInfo_DemographicInfo() - Product Type is not present for product type info code - "
								+ applicationInformationBean.getProductInfo().getCode()));
			}
		} else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapNewLoanBasicInfo_DemographicInfo() - Product Type Code is required for mapping, applicationId - "
							+ applicationInformationBean.getApplicationId());
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
					HttpStatus.BAD_REQUEST.toString(),
					"mapNewLoanBasicInfo_DemographicInfo() - Product Type Code is required for mapping, applicationId - "
							+ applicationInformationBean.getApplicationId()));
		}

		DemographicInformation demographicInformation = applicationInformationBean.getDemographicInformation();
		if (null != demographicInformation) {
			Name name = demographicInformation.getName();
			if (null != name) {
				if (!StringUtils.hasLength(name.getFirstName()) || !StringUtils.hasLength(name.getLastName())) {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							"mapNewLoanBasicInfo_DemographicInfo() - First Name and Last Name is required for mapping, applicationId - "
									+ applicationInformationBean.getApplicationId());
					throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
							HttpStatus.BAD_REQUEST.toString(),
							"mapNewLoanBasicInfo_DemographicInfo() - First Name and Last Name is required for mapping, applicationId - "
									+ applicationInformationBean.getApplicationId()));
				}
				basicInfoBean.setFNAME(name.getFirstName());
				basicInfoBean.setMNAME(StringUtils.hasLength(name.getMiddleName()) ? name.getMiddleName() : "");
				basicInfoBean.setLNAME(name.getLastName());
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapNewLoanBasicInfo_DemographicInfo() - Name is required for mapping, applicationId - "
								+ applicationInformationBean.getApplicationId());
				throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
						new ErrorBean(HttpStatus.BAD_REQUEST.toString(),
								"mapNewLoanBasicInfo_DemographicInfo() - Name is required for mapping, applicationId - "
										+ applicationInformationBean.getApplicationId()));
			}

			basicInfoBean.setDATEOFBIRTH(covertDateFormat(INPUT_DOB_FORMAT,
					demographicInformation.getDateOfBirth(), OUTPUT_DOB_FORMAT));

			Reference gender = demographicInformation.getGender();
			if (null != gender && StringUtils.hasLength(gender.getCode())) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapNewLoanBasicInfo_DemographicInfo() - Fetching LMSKey Gender LOSCode - " + gender.getCode());
				// set from db mapping
				QmGender genderModelBean = qmGenderRepository.findByLoscodeAndIsactive(String.valueOf(gender.getCode()), VridhiIntegrationConstant.ISACTIVE);
				if (null != genderModelBean) {
					basicInfoBean.setGENDER(genderModelBean.getLmskey());
				} else {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							"mapNewLoanBasicInfo_DemographicInfo() - Gender is not present for gender code - "
									+ gender.getCode());
					throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND, new ErrorBean(
							HttpStatus.NOT_FOUND.toString(),
							"mapNewLoanBasicInfo_DemographicInfo() - Gender is not present for gender code - "
									+ gender.getCode()));
				}
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapNewLoanBasicInfo_DemographicInfo() - Gender Code is required for mapping, applicationId - "
								+ applicationInformationBean.getApplicationId());
				throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
						HttpStatus.BAD_REQUEST.toString(),
						"mapNewLoanBasicInfo_DemographicInfo() - Gender Code is required for mapping, applicationId - "
								+ applicationInformationBean.getApplicationId()));
			}

			if (null != demographicInformation.getMaritalStatus()
					&& StringUtils.hasLength(demographicInformation.getMaritalStatus().getCode())) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapNewLoanBasicInfo_DemographicInfo() - Fetching LMSKey Marital Status LOSCode - "
								+ gender.getCode());
				// set from db mapping
				QmMaritalStatus maritalStatus = qmMaritalStatusRepository.findByLoscodeAndIsactive(demographicInformation.getMaritalStatus().getCode(),
						VridhiIntegrationConstant.ISACTIVE);
				if(null !=maritalStatus) {
					basicInfoBean.setMARITAL_STATUS(maritalStatus.getLmskey());
				}
				else {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							"mapNewLoanBasicInfo_DemographicInfo() - Marital Status not found for code - "
									+ demographicInformation.getMaritalStatus().getCode());
					throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND, new ErrorBean(
							HttpStatus.NOT_FOUND.toString(),
							"mapNewLoanBasicInfo_DemographicInfo() - Marital Status not found for code - "
									+ demographicInformation.getMaritalStatus().getCode()));
				}
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapNewLoanBasicInfo_DemographicInfo() - Marital Status is required for mapping, applicationId - "
								+ applicationInformationBean.getApplicationId());
				throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
						HttpStatus.BAD_REQUEST.toString(),
						"mapNewLoanBasicInfo_DemographicInfo() - Marital Status is required for mapping, applicationId - "
								+ applicationInformationBean.getApplicationId()));
			}

			if (null != demographicInformation.getGender() && null != demographicInformation.getMaritalStatus()) {
				if (demographicInformation.getGender().getCode().equalsIgnoreCase(VridhiIntegrationConstant.M)) {
					basicInfoBean.setSALUATION(keyMr);
				} else if (demographicInformation.getGender().getCode().equalsIgnoreCase(VridhiIntegrationConstant.F)
						&& demographicInformation.getMaritalStatus().getCode()
								.equalsIgnoreCase(VridhiIntegrationConstant.M)) {
					basicInfoBean.setSALUATION(keyMrs);
				} else if (demographicInformation.getGender().getCode().equalsIgnoreCase(VridhiIntegrationConstant.F)
						&& demographicInformation.getMaritalStatus().getCode()
								.equalsIgnoreCase(VridhiIntegrationConstant.S)) {
					basicInfoBean.setSALUATION(keyMs);
				} else {
					basicInfoBean.setSALUATION(keyMr);
				}
			}

			basicInfoBean.setPANNO(demographicInformation.getPersonalPanNumber());
			basicInfoBean.setIS_PAN_AVAILABLE(VridhiIntegrationConstant.Y);
//			basicInfoBean
//					.setRELATIONSHIP_MANAGER(StringUtils.hasLength(applicationInformationBean.getRelationshipManager())
//							? applicationInformationBean.getRelationshipManager()
//							: "");
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Exit from mapNewLoanBasicInfo_DemographicInfo");
	}

	private AuthenticationBean mapAuthentication(ApplicationInformationBean applicationInformationBean) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside mapAuthentication methoed.");
		AuthenticationBean authenticationBean = new AuthenticationBean();
		LocationInfo locationInfo = applicationInformationBean.getLocationInfo();
		authenticationBean.setAPP_NAME(appName);
		authenticationBean.setAPP_PASS(appPass);
		authenticationBean.setDEVICE_ID(deviceId);
		if (null != locationInfo && StringUtils.hasLength(locationInfo.getIpAddress())
				&& StringUtils.hasLength(locationInfo.getLatitude())
				&& StringUtils.hasLength(locationInfo.getLongitude())) {
			authenticationBean.setIPADDRESS(locationInfo.getIpAddress());
			authenticationBean.setLATITUDE(locationInfo.getLatitude());
			authenticationBean.setLONGITUDE(locationInfo.getLongitude());
		} else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapAuthentication() - IP address, Latitude and Longitude is required for partner authentication, applicationId - "
							+ applicationInformationBean.getApplicationId());
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
					HttpStatus.BAD_REQUEST.toString(),
					"mapAuthentication() - IP address, Latitude and Longitude is required for partner authentication, applicationId - "
							+ applicationInformationBean.getApplicationId()));
		}
		authenticationBean.setUNIQUE_REQUEST_ID(RandomStringUtils.random(25, true, true));
		authenticationBean.setUSER_ID(userId);
		return authenticationBean;
	}

	public String covertDateFormat(String dateInputFormat, String dateString, String dateTargetFormat) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside covertDateFormat method with input format - "
				+ dateInputFormat + ", Date String - " + dateString + ", output format - " + dateTargetFormat);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(dateInputFormat);
		Date date = null;
		String outputDateString = null;
		try {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"covertDateFormat() - Creating Date object with format - " + dateInputFormat + ", for date - "
							+ dateString);
			date = simpleDateFormat.parse(dateString);
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"covertDateFormat() - Applying new format - " + dateTargetFormat + ", Date - " + date);
			simpleDateFormat.applyPattern(dateTargetFormat);
			outputDateString = simpleDateFormat.format(date);
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.UTILITY, "formatDateFromDateString() - Cannot parse date "
					+ dateString + " to format " + dateTargetFormat + ". " + e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"formatDateFromDateString() - Cannot parse date " + dateString + " to format "
									+ dateTargetFormat + ". " + e.getMessage()));
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Ending covertDateFormat method with date formated - " + outputDateString);
		return outputDateString;

	}

	@Override
	public ImdResponse saveImdMakerDetails(ImdMakerRequestbean imdMakerRequestbean, Long applicationkey,
			HttpHeaders headers) {
		Date requestDatetime = new Date();
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Inside saveImdMakerDetails with request - " + imdMakerRequestbean+" and Application id - "+applicationkey);
		ImdResponse imdResponse = new ImdResponse();
		ImdMakerResponse imdMakerResponse = new ImdMakerResponse();
		ImdMakerRequest imdMakerRequest = new ImdMakerRequest();
		String response = "";
		try {
			LmsBusinessDate lmsBusinessDate = lmsBusinessDateRepository.findByIsactive(VridhiIntegrationConstant.ISACTIVE);
			if (!lmsBusinessDate.getLmsblockedflag()) {
				Disbursement disbursement = disbursementRepository.findByApplicationkeyAndIsactive(applicationkey,
						VridhiIntegrationConstant.ISACTIVE);

				if (null == disbursement || !StringUtils.hasLength(disbursement.getProspectcode())
						|| disbursement.getProspectcode().equals(VridhiIntegrationConstant.NULL)) {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							"Disbursement record for given Application Id does not exist for applicationkey / Prospect Code is Empty :- "
									+ applicationkey);
					throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
							new ErrorBean(HttpStatus.NOT_FOUND.toString(),
									"Disbursement record for given Application Id does not exist for applicationkey / Prospect Code is Empty :- "
											+ applicationkey));
				}

				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"Disbursement record found for given application with disbursementkey :- "
								+ disbursement.getDisbursementkey());
				checkAlreadySuccessImdReceipt(applicationkey,imdMakerRequestbean.getReceiptNo());
				
				AuthenticationBean authenticationBean = mapAuthenticationBean();

				if (null != imdMakerRequestbean.getLocationInfo()) {
					authenticationBean.setIPADDRESS(imdMakerRequestbean.getLocationInfo().getIpAddress());
					authenticationBean.setLATITUDE(imdMakerRequestbean.getLocationInfo().getLatitude());
					authenticationBean.setLONGITUDE(imdMakerRequestbean.getLocationInfo().getLongitude());
				}

				imdMakerRequest.setAUTHENTICATION(authenticationBean);

				ImdMakerBasicInfoBean imdMakerBasicInfoBean = mapImdMakerBasicInfo(imdMakerRequestbean, disbursement, applicationkey);
				imdMakerRequest.setBASICINFO(imdMakerBasicInfoBean);

				Gson gson = new Gson();
				String requestJson = gson.toJson(imdMakerRequest);
				response = lmsApiHelper.callLmsApi(requestJson, imdMakerUrl);

				if (null != response) {
					imdMakerResponse = gson.fromJson(response, ImdMakerResponse.class);
					mapImdDetailsResponse(imdResponse, imdMakerResponse, applicationkey);
					saveInMongo(String.valueOf(applicationkey), imdMakerRequest, imdMakerResponse, null,
							VridhiIntegrationConstant.IMD_MAKER_API,null, imdMakerUrl, requestDatetime);

					saveImdMakerDetails(authenticationBean, disbursement, imdMakerResponse, imdMakerRequestbean);

					
					
//					if (null != imdMakerResponse
//							&& imdMakerResponse.getSTATUS().equalsIgnoreCase(VridhiIntegrationConstant.S)) {
//						logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
//								"saveImdMakerDetails() - Adding Login fees against IMD.");
//						ChargeCreationRequestBean chargeCreationRequestBean = new ChargeCreationRequestBean();
//						List<ChargeCreationRequestDetails> chargeCreationRequestDetailsList = new ArrayList<>();
//						ChargeCreationRequestDetails chargeCreationRequestDetails = new ChargeCreationRequestDetails();
//
//						chargeCreationRequestBean.setStage(imdMakerRequestbean.getStage());
//						chargeCreationRequestBean.setLocationInfo(imdMakerRequestbean.getLocationInfo());
//
//						Reference appFees = new Reference();
//						appFees.setCode("IMD");
//						chargeCreationRequestDetails
//								.setActualChargeAmount(imdMakerRequestbean.getReceiptAmountWithoutGst());
//						chargeCreationRequestDetails.setAdjustWithImd(imdMakerRequestbean.getReceiptAmount());
//						chargeCreationRequestDetails.setAmountTobeDeducted("0");
//						chargeCreationRequestDetails.setAmountTobeWaived("0");
//						chargeCreationRequestDetails.setAppfee(appFees);
//						chargeCreationRequestDetailsList.add(chargeCreationRequestDetails);
//
//						chargeCreationRequestBean.setChargeCreationRequestDetails(chargeCreationRequestDetailsList);
//						logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
//								"saveImdMakerDetails() - Calling Charge creation API for charge addition of Login Fees.");
//						ChargeCreationDetailsResponse chargeCreationDetailsResponse = saveChargeCreationDetails(
//								chargeCreationRequestBean, applicationkey, headers);
//						imdResponse.setChargeCreationResponse(chargeCreationDetailsResponse);
//					}

				}
			}
			else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"EOD batch is InProgress, kindly try after sometime");
				throw new VridhiIntegrationServiceException(HttpStatus.PRECONDITION_FAILED,
						new ErrorBean(HttpStatus.PRECONDITION_FAILED.toString(),
								"EOD batch is InProgress, kindly try after sometime"));
			}
		} catch (VridhiIntegrationServiceException e) {
			throw e;
		} catch (Exception e) {
			if (null != imdMakerRequest && StringUtils.hasLength(response)) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"saveImdMakerDetails() - Saving error response in mongo, applicationId - " + applicationkey
								+ ", errorResponse - " + response);
				saveInMongo(String.valueOf(applicationkey), imdMakerRequest, imdMakerResponse, response,
						VridhiIntegrationConstant.IMD_MAKER_API,null, imdMakerUrl, requestDatetime);
			}
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Failed during call to imd maker API for application Id - " + applicationkey + ", exception : " + e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(
					HttpStatus.INTERNAL_SERVER_ERROR.toString(), "Failed during call to imd maker API for application Id - "+applicationkey + ", exception : " + e.getMessage()));
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Exiting saveImdMakerDetails with response - " + imdResponse+" and Application id - "+applicationkey);
		return imdResponse;
	}

	private void mapImdDetailsResponse(ImdResponse imdResponse, ImdMakerResponse imdMakerResponse, Long applicationkey) {

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Entered - mapImdDetailsResponse() method for applicationkey - "+applicationkey);

		imdResponse.setStatus(imdMakerResponse.getSTATUS());
		imdResponse.setMessage(imdMakerResponse.getMESSAGE());
		List<ImdDetail>imdDetailList = new ArrayList<>();
		
		if (!imdMakerResponse.getSTATUS().equals(VridhiIntegrationConstant.F)) {
			@SuppressWarnings("unchecked")
			List<LinkedTreeMap<String, ?>> imdList = (List<LinkedTreeMap<String, ?>>) imdMakerResponse.getIMD_DETAILS();

			for (LinkedTreeMap<String, ?> imdDetails : imdList) {
				ImdDetail imdDetail = new ImdDetail();
				imdDetail.setRecieptId(String.valueOf(imdDetails.get(VridhiIntegrationConstant.RECIEPTID)));
				imdDetailList.add(imdDetail);
			}
		}
		
		imdResponse.setImdDetails(imdDetailList);
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Exiting - mapImdDetailsResponse() method for applicationkey - "+applicationkey);

	}

	private ImdMakerBasicInfoBean mapImdMakerBasicInfo(ImdMakerRequestbean imdMakerRequestbean,
			Disbursement disbursement , Long applicationId) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Entered - mapImdMakerBasicInfo() method for application key - " + disbursement.getApplicationkey());

		ImdMakerBasicInfoBean imdMakerBasicInfoBean = new ImdMakerBasicInfoBean();

		imdMakerBasicInfoBean.setPROSPECT_CODE(disbursement.getProspectcode());
		imdMakerBasicInfoBean.setMODE_OF_COLLECTION(imdMakerRequestbean.getModeOfCollection());
		imdMakerBasicInfoBean.setRECEIPT_AMOUNT(imdMakerRequestbean.getReceiptAmount());
		String instrDate = covertDateFormat(VridhiIntegrationConstant.INSTR_INPUT_DOB_FORMAT,
				imdMakerRequestbean.getInstrDate(), VridhiIntegrationConstant.OUTPUT_DOB_FORMAT);
		imdMakerBasicInfoBean.setINSTR_DATE(instrDate);
		imdMakerBasicInfoBean.setMAKER_REMARKS(imdMakerRequestbean.getRemarks());
		imdMakerBasicInfoBean.setSENT_TO_AUTHOR(VridhiIntegrationConstant.SENT_TO_AUTHOR);
		imdMakerBasicInfoBean.setRECEIPT_NO(imdMakerRequestbean.getReceiptNo());
		
		imdMakerBasicInfoBean.setRECEIPT_TYPE(imdMakerRequestbean.getReceiptType());
		String receiptDate = covertDateFormat(VridhiIntegrationConstant.INSTR_INPUT_DOB_FORMAT,
				imdMakerRequestbean.getReceiptDate(), VridhiIntegrationConstant.OUTPUT_DOB_FORMAT);
		imdMakerBasicInfoBean.setRECEIPT_DATE(receiptDate);
		imdMakerBasicInfoBean.setLOS_RECEIPT_NO(imdMakerRequestbean.getLosReceiptNo());
		imdMakerBasicInfoBean.setALLOCATE_TO_EMI_ONLY(imdMakerRequestbean.getAllocateToEmiOnly());
		
		if(VridhiIntegrationConstant.IMD.equalsIgnoreCase(imdMakerRequestbean.getFeeCategory())) {
			imdMakerBasicInfoBean.setDEPOSIT_ACCOUNT(imdDepositAccount);
			imdMakerBasicInfoBean.setDEPOSIT_BANK(imdDepositBank);
			imdMakerBasicInfoBean.setDEPOSIT_BRANCH(imdDepositBranch);
			imdMakerBasicInfoBean.setDEPOSIT_IFSC_CODE(imdDepositIfscCode);
		} else if (VridhiIntegrationConstant.EMITYPE.equalsIgnoreCase(imdMakerRequestbean.getFeeCategory())) {
			mapImdBankDetails(imdMakerRequestbean, imdMakerBasicInfoBean);
		} else {
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"mapImdMakerBasicInfo() - Invalid fee category - "
									+ imdMakerRequestbean.getFeeCategory() + " for application key - "
									+ disbursement.getApplicationkey()));
		}
		
//		imdMakerBasicInfoBean.setCHARGE_ID(imdChargeId);
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "mapImdMakerBasicInfo() - Fetching LMS key for charge code : "
				+ imdMakerRequestbean.getChargeInfo().getCode() + ", applicationID : " + applicationId);
		QmLoanCharge qmLoanCharge = qmLoanChargeRepository.findByLoscodeAndIsactive(imdMakerRequestbean.getChargeInfo().getCode(),
				VridhiIntegrationConstant.ISACTIVE);
		if (!"OTC".equals(imdMakerRequestbean.getReceiptType())) {			
			nullObjectCheck(qmLoanCharge, "mapImdMakerBasicInfo() - LMS charge not found for LOS Code : "
					+ imdMakerRequestbean.getChargeInfo().getCode() + ", applicationID : " + applicationId, HttpStatus.NOT_FOUND);
			imdMakerBasicInfoBean.setCHARGE_ID(qmLoanCharge.getLmskey());
		}
		
		imdMakerBasicInfoBean.setCHARGE_AMOUNT(imdMakerRequestbean.getReceiptAmount());
		imdMakerBasicInfoBean.setINSTR_NO(
				StringUtils.hasLength(imdMakerRequestbean.getUtrNo()) ? imdMakerRequestbean.getUtrNo() : "");

		QmParameterDtl qmParameterDtl = qmParameterDtlRepository.findByLoscodeAndIsactive(
				imdMakerRequestbean.getInstrType().getCode(), VridhiIntegrationConstant.ISACTIVE);
		if (null != qmParameterDtl) {
			imdMakerBasicInfoBean.setINSTR_TYPE(qmParameterDtl.getLmskey());
		} else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapImdMakerBasicInfo() - Mapping not found for instrument type code - "
							+ imdMakerRequestbean.getInstrType().getCode() + " for application key - "
							+ disbursement.getApplicationkey());
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"mapImdMakerBasicInfo() - Mapping not found for instrument type code - "
									+ imdMakerRequestbean.getInstrType().getCode() + " for application key - "
									+ disbursement.getApplicationkey()));
		}

		if (!imdMakerRequestbean.getInstrType().getCode().equalsIgnoreCase("CASH")
				&& !imdMakerRequestbean.getInstrType().getCode().equalsIgnoreCase("ONLINE")
				&& !imdMakerRequestbean.getInstrType().getCode().equalsIgnoreCase("NEFT")
				&& !imdMakerRequestbean.getInstrType().getCode().equalsIgnoreCase("LINK")
				&& !imdMakerRequestbean.getInstrType().getCode().equalsIgnoreCase("DYNAMICQR")
				&& !imdMakerRequestbean.getInstrType().getCode().equalsIgnoreCase("WORLDLINE")) {
			nullObjectCheck(imdMakerRequestbean.getBankDetails(),
					"mapImdMakerBasicInfo() - Bank Details object is required for mapping, aplicationId : "
							+ applicationId,
					HttpStatus.UNPROCESSABLE_ENTITY);
			nullObjectCheck(imdMakerRequestbean.getBankDetails().getBankName(),
					"mapImdMakerBasicInfo() - Bank Name is required for mapping, aplicationId : " + applicationId,
					HttpStatus.UNPROCESSABLE_ENTITY);
			nullObjectCheck(imdMakerRequestbean.getBankDetails().getBranchName(),
					"mapImdMakerBasicInfo() - Branch Name is required for mapping, aplicationId : " + applicationId,
					HttpStatus.UNPROCESSABLE_ENTITY);

			QmBank qmBank = qmBankRepository.findByLoscodeAndIsactive(
					imdMakerRequestbean.getBankDetails().getBankName().getCode(), VridhiIntegrationConstant.ISACTIVE);
			QmBankBranch bankBranch = qmBankBranchRepository.findByLoscodeAndIsactive(
					imdMakerRequestbean.getBankDetails().getBranchName().getCode(), VridhiIntegrationConstant.ISACTIVE);
			imdMakerBasicInfoBean.setIFSC_CODE(StringUtils.hasLength(imdMakerRequestbean.getBankDetails().getIfscCode())
					? imdMakerRequestbean.getBankDetails().getIfscCode()
					: "");
			imdMakerBasicInfoBean
					.setACCOUNT_NUMBER(StringUtils.hasLength(imdMakerRequestbean.getBankDetails().getAccountNumber())
							? imdMakerRequestbean.getBankDetails().getAccountNumber()
							: "");

			if (null != qmBank) {
				imdMakerBasicInfoBean.setBANK(qmBank.getLmskey());
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapImdMakerBasicInfo() - Mapping not found for bank los code - "
								+ imdMakerRequestbean.getBankDetails().getBankName().getCode()
								+ " for application key - " + disbursement.getApplicationkey());
				throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
						new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
								"mapImdMakerBasicInfo() - Mapping not found for bank los code - "
										+ imdMakerRequestbean.getBankDetails().getBankName().getCode()
										+ " for application key - " + disbursement.getApplicationkey()));
			}

			if (null != bankBranch) {
				imdMakerBasicInfoBean.setBRANCH(bankBranch.getLmskey());
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapImdMakerBasicInfo() - Mapping not found bank branch los code - "
								+ imdMakerRequestbean.getBankDetails().getBranchName().getCode()
								+ " for application key - " + disbursement.getApplicationkey());
				throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
						new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
								"mapImdMakerBasicInfo() - Mapping not found for bank branch los code - "
										+ imdMakerRequestbean.getBankDetails().getBranchName().getCode()
										+ " for application key - " + disbursement.getApplicationkey()));

			}

		}

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Exiting mapImdMakerBasicInfo() method for application key - " + disbursement.getApplicationkey());
		return imdMakerBasicInfoBean;
	}

	private void mapImdBankDetails(ImdMakerRequestbean imdMakerRequestbean,
			ImdMakerBasicInfoBean imdMakerBasicInfoBean) {
		if (imdMakerRequestbean.getIsColending() != null && imdMakerRequestbean.getIsColending()) {
			mapColendingBankDetails(imdMakerRequestbean, imdMakerBasicInfoBean);
		} else {
			imdMakerBasicInfoBean.setDEPOSIT_ACCOUNT(emiAccount);
			imdMakerBasicInfoBean.setDEPOSIT_BANK(emiDepositBank);
			imdMakerBasicInfoBean.setDEPOSIT_BRANCH(emiDepositBranch);
			imdMakerBasicInfoBean.setDEPOSIT_IFSC_CODE(emiDepositIfscCode);
		}
	}

	private void mapColendingBankDetails(ImdMakerRequestbean imdMakerRequestbean, ImdMakerBasicInfoBean imdMakerBasicInfoBean) {
		if (org.apache.commons.lang3.StringUtils.isNotBlank(imdMakerRequestbean.getScheme()) && gflSchemes.contains(imdMakerRequestbean.getScheme())) {
			imdMakerBasicInfoBean.setDEPOSIT_ACCOUNT(imdGflColendingDepositAccount);
			imdMakerBasicInfoBean.setDEPOSIT_BANK(imdGflColendingDepositBank);
			imdMakerBasicInfoBean.setDEPOSIT_BRANCH(imdGflColendingDepositBranch);
			imdMakerBasicInfoBean.setDEPOSIT_IFSC_CODE(imdGflColendingDepositIfscCode);
		} else {
			imdMakerBasicInfoBean.setDEPOSIT_ACCOUNT(imdColendingDepositAccount);
			imdMakerBasicInfoBean.setDEPOSIT_BANK(imdColendingDepositBank);
			imdMakerBasicInfoBean.setDEPOSIT_BRANCH(imdColendingDepositBranch);
			imdMakerBasicInfoBean.setDEPOSIT_IFSC_CODE(imdColendingDepositIfscCode);
		}
	}

	private void saveImdMakerDetails(AuthenticationBean authenticationBean, Disbursement disbursement,
			ImdMakerResponse imdMakerResponse, ImdMakerRequestbean imdMakerRequestbean) {

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Entered - saveImdMakerDetails() method for application key - "+ disbursement.getApplicationkey());

		try {
//			List<DisbursementStage> existingdisbursementStageList = disbursementStageRepository
//					.findByDisbursementkeyAndApinameAndIsactive(disbursement.getDisbursementkey(),
//							VridhiIntegrationConstant.IMD_MAKER_API, VridhiIntegrationConstant.ISACTIVE);
//
//			if (!CollectionUtils.isEmpty(existingdisbursementStageList)) {
//				for (DisbursementStage existingdisbursementStage : existingdisbursementStageList) {
//					existingdisbursementStage.setIsactive(VridhiIntegrationConstant.INACTIVE);
//					existingdisbursementStage.setLstupdateby(VridhiIntegrationConstant.SYSTEM);
//					existingdisbursementStage.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
//					disbursementStageRepository.saveAndFlush(existingdisbursementStage);
//				}
//				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
//						"Exisiting disbursement Stage details marked inactive for applicationkey :- " + disbursement.getApplicationkey());
//			}
			
			if(imdMakerResponse.getSTATUS().equalsIgnoreCase(VridhiIntegrationConstant.F)) {
				List<String>imdDetails = new ArrayList<>();
				imdMakerResponse.setIMD_DETAILS(imdDetails);			
				DisbursementStage disbursementStage = new DisbursementStage();
				disbursementStage.setDisbursementkey(disbursement.getDisbursementkey());
				disbursementStage.setReferenceid(authenticationBean.getUNIQUE_REQUEST_ID());
				disbursementStage.setStatusmessage(imdMakerResponse.getMESSAGE());
				disbursementStage.setStatus(imdMakerResponse.getSTATUS());
				disbursementStage.setApiname(VridhiIntegrationConstant.IMD_MAKER_API);
				disbursementStage.setCreatedby(VridhiIntegrationConstant.SYSTEM);
				disbursementStage.setCreateddt(new Timestamp(System.currentTimeMillis()));
				disbursementStage.setLstupdateby(VridhiIntegrationConstant.SYSTEM);
				disbursementStage.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
				disbursementStage.setIsactive(VridhiIntegrationConstant.ISACTIVE);
				disbursementStage.setStage(imdMakerRequestbean.getStage());
				disbursementStageRepository.save(disbursementStage);
			}
			else {
				@SuppressWarnings("unchecked")
				List<DisbursementStage> existingdisbursementStageList = disbursementStageRepository
						.findByDisbursementkeyAndApinameAndStatusAndIsactive(disbursement.getDisbursementkey(),
								VridhiIntegrationConstant.IMD_MAKER_API, VridhiIntegrationConstant.F, VridhiIntegrationConstant.ISACTIVE);

				if (!CollectionUtils.isEmpty(existingdisbursementStageList)) {
					for (DisbursementStage existingdisbursementStage : existingdisbursementStageList) {
						existingdisbursementStage.setIsactive(VridhiIntegrationConstant.INACTIVE);
						existingdisbursementStage.setLstupdateby(VridhiIntegrationConstant.SYSTEM);
						existingdisbursementStage.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
						disbursementStageRepository.saveAndFlush(existingdisbursementStage);
					}
					logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
							"Exisiting disbursement Stage details marked inactive for applicationkey :- " + disbursement.getApplicationkey());
				}
				List<LinkedTreeMap<String, ?>> imdList = (List<LinkedTreeMap<String, ?>>)imdMakerResponse.getIMD_DETAILS();
				for (LinkedTreeMap<String, ?> imdDetails : imdList) {
					DisbursementStage disbursementStage = new DisbursementStage();
					disbursementStage.setDisbursementkey(disbursement.getDisbursementkey());
					disbursementStage.setReferenceid(authenticationBean.getUNIQUE_REQUEST_ID());					
					disbursementStage.setReceiptid(String.valueOf(imdDetails.get(VridhiIntegrationConstant.RECIEPTID)));
					disbursementStage.setStatusmessage(imdMakerResponse.getMESSAGE());
					disbursementStage.setStatus(imdMakerResponse.getSTATUS());
					disbursementStage.setApiname(VridhiIntegrationConstant.IMD_MAKER_API);
					disbursementStage.setCreatedby(VridhiIntegrationConstant.SYSTEM);
					disbursementStage.setCreateddt(new Timestamp(System.currentTimeMillis()));
					disbursementStage.setLstupdateby(VridhiIntegrationConstant.SYSTEM);
					disbursementStage.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
					disbursementStage.setIsactive(VridhiIntegrationConstant.ISACTIVE);
					disbursementStage.setStage(imdMakerRequestbean.getStage());
					disbursementStageRepository.save(disbursementStage);
				}
			}
		
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Saved new disbursement Stage details for applicationkey :- " + disbursement.getApplicationkey());
		} catch (VridhiIntegrationServiceException e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Exception occured while saving Imd maker Details to disbursement_stage table for application key - "+ disbursement.getApplicationkey());
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"Exception occured while saving Imd maker Details to disbursement_stage table for application key - "+ disbursement.getApplicationkey()));
		}

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Ended - saveImdMakerDetails() method for applicationkey :- " + disbursement.getApplicationkey());
	}

	@Override
	public RpsDetailsResponse fetchRpsCalculatorDetails(RpsRequestBean rpsRequestBean, Long applicationkey,
			String module, HttpHeaders httpHeaders) {
		Date requestDatetime = new Date();
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Entered - fetchRpsCalculatorDetails() method for request - " + rpsRequestBean+" and application id - "+applicationkey);

		RpsDetailsRequest rpsDetailsRequest = new RpsDetailsRequest();
		RpsDetailsResponse rpsDetailsResponse = new RpsDetailsResponse();
		RpsCalculatorResponse rpsCalculatorResponse = null;
		RpsBasicInfoBean rpsBasicInfoBean = new RpsBasicInfoBean();
		String responseEntity = null;
//		DdeFieldsResponseBean ddeFieldsResponseBean = null;
		LoanParameter loanParameter = new LoanParameter();
		DdeFields ddeFields = new DdeFields();
		Gson gson = new Gson();
		try {
			Disbursement disbursement = disbursementRepository.findByApplicationkeyAndIsactive(applicationkey,
					VridhiIntegrationConstant.ISACTIVE);

			if (null == disbursement) {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"Disbursement record for given Application Id does not exist for applicationkey :- "
								+ applicationkey);
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
						new ErrorBean(HttpStatus.NOT_FOUND.toString(),
								"Disbursement record for given Application Id does not exist for applicationkey :- "
										+ applicationkey));
			}

			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Disbursement record found for given application with disbursementkey :- "
							+ disbursement.getDisbursementkey());

			
			if (module.equalsIgnoreCase(VridhiIntegrationConstant.ELIGIBILITY)) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Mapping rpsBasicInfoBean for eligibility request");
//				rpsRequestBean.setLoanAmount(VridhiIntegrationConstant.LOAN_AMOUNT);
				rpsRequestBean.setDueDay(rpsRequestBean.getDueDay());
				rpsRequestBean.setDisbursalDate(getLastDayOfCurrentMonth());
			}
//			ddeFieldsResponseBean = ddeDetailsService.fetchDdeDetails(String.valueOf(rpsRequestBean.getApplicantUserAttrbKey()), null);
			List<org.json.simple.JSONObject> fetchObjectByIsParentDDE = mongoDBRepository.fetchObjectByDDE(
					verificationMongoTemplate, "appattrbkey", String.valueOf(rpsRequestBean.getApplicantUserAttrbKey()),
					"dde");
			if (null != fetchObjectByIsParentDDE && !fetchObjectByIsParentDDE.isEmpty()
					&& null != fetchObjectByIsParentDDE.get(0)
					&& null != fetchObjectByIsParentDDE.get(0).get("ddeFields")) {
				org.json.simple.JSONObject ddeField = getJSONObject(fetchObjectByIsParentDDE.get(0).get("ddeFields"));
				ddeFields = gson.fromJson(ddeField.toString(), DdeFields.class);
			}
			AuthenticationBean authenticationBean = mapAuthenticationBean();
			mapLocationInfo(rpsRequestBean, authenticationBean);
			rpsDetailsRequest.setAUTHENTICATION(authenticationBean);
			HashMap<String, Object> params = new HashMap<>();
			params.put(VridhiIntegrationConstant.APPLICATION_ID, String.valueOf(applicationkey));
			List<LoanParameter> fetchObjectFromPdeByApplicationId = mongoDBRepository.fetchObjectFromPdeByApplicationId(vridhiDisbursementMongoTemplate, String.valueOf(applicationkey), "loan");
			if (!CollectionUtils.isEmpty(fetchObjectFromPdeByApplicationId)) {
				loanParameter = fetchObjectFromPdeByApplicationId.get(0);
			}
			mapRpsBasicInfo(rpsBasicInfoBean, rpsRequestBean, loanParameter, applicationkey,ddeFields);
			rpsDetailsRequest.setBASICINFO(rpsBasicInfoBean);
			String requestJson = gson.toJson(rpsDetailsRequest);
			responseEntity = lmsApiHelper.callLmsApi(requestJson, rpsCalculatorDetailsUrl);
			if (null != responseEntity) {
				rpsCalculatorResponse = gson.fromJson(responseEntity, RpsCalculatorResponse.class);
				rpsDetailsResponse.setMessage(rpsCalculatorResponse.getMESSAGE());
				rpsDetailsResponse.setStatus(rpsCalculatorResponse.getSTATUS());
				
				List<RpsCalculatorDetail> rpsCalculatorResponseList = new ArrayList<>();
			
				if (rpsCalculatorResponse.getSTATUS().equalsIgnoreCase(VridhiIntegrationConstant.S)) {
					List<LinkedTreeMap<String, String>> rpsDetailsList = (List<LinkedTreeMap<String, String>>)rpsCalculatorResponse.getRPS_DETAILS();

					for (LinkedTreeMap<String, String> rpsDetail : rpsDetailsList) {
						RpsCalculatorDetail rpsCalculatorDetail = new RpsCalculatorDetail();
						rpsCalculatorDetail.setClosingPrincipal(String.valueOf(rpsDetail.get(VridhiIntegrationConstant.CLOSING_PRINCIPAL)));
						rpsCalculatorDetail.setDueDate(rpsDetail.get(VridhiIntegrationConstant.DUE_DATE));
						rpsCalculatorDetail.setEmiAmount(String.valueOf(rpsDetail.get(VridhiIntegrationConstant.EMI_AMT)));
						rpsCalculatorDetail.setInstallmentNo(String.valueOf(rpsDetail.get(VridhiIntegrationConstant.INSTALMENT_NO)));
						rpsCalculatorDetail.setInterest(String.valueOf(rpsDetail.get(VridhiIntegrationConstant.INTEREST)));
						rpsCalculatorDetail.setOpeningPrincipal(String.valueOf(rpsDetail.get(VridhiIntegrationConstant.OPENING_PRINCIPAL)));
						rpsCalculatorDetail.setPrincipal(String.valueOf(rpsDetail.get(VridhiIntegrationConstant.PRINCIPAL)));
						rpsCalculatorResponseList.add(rpsCalculatorDetail);
					}
				}
				rpsDetailsResponse.setRpsDetails(rpsCalculatorResponseList);
				saveRpsCalculatorDetails(authenticationBean, disbursement, rpsDetailsResponse);
				saveInMongo(String.valueOf(applicationkey), rpsDetailsRequest, rpsCalculatorResponse, null,
						VridhiIntegrationConstant.RPS_CALCULATOR_API,null, rpsCalculatorDetailsUrl, requestDatetime);
			}

		} catch (VridhiIntegrationServiceException e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "Exception occured while fetching RPS Details");
			throw e;
		} catch (Exception e) {
			if (null != rpsDetailsRequest && StringUtils.hasLength(responseEntity)) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"saveImdMakerDetails() - Saving error response in mongo, applicationId - " + applicationkey
								+ ", errorResponse - " + responseEntity);
				saveInMongo(String.valueOf(applicationkey), rpsDetailsRequest, rpsCalculatorResponse, responseEntity,
						VridhiIntegrationConstant.RPS_CALCULATOR_API,null, rpsCalculatorDetailsUrl, requestDatetime);
			}
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Failed during call to rps calculator API for application Id - " + applicationkey);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(), "Failed during call to rps calculator API for application Id - " + applicationkey));
		}

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Exiting - fetchRpsCalculatorDetails() method response - "+rpsDetailsResponse+" and application id - "+applicationkey);
		return rpsDetailsResponse;
	}

	private void saveRpsCalculatorDetails(AuthenticationBean authenticationBean, Disbursement disbursement,
			RpsDetailsResponse rpsDetailsResponse) {

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Entered - saveRpsCalculatorDetails() method");

		try {
			Long disbursementKey = disbursement.getDisbursementkey();
			DisbursementStage disbursementStage = new DisbursementStage();
			List<DisbursementStage> existingdisbursementStageList = disbursementStageRepository
					.findByDisbursementkeyAndApinameAndIsactive(disbursementKey,
							VridhiIntegrationConstant.RPS_CALCULATOR_API, VridhiIntegrationConstant.ISACTIVE);
 
			if (!CollectionUtils.isEmpty(existingdisbursementStageList)) {
				for (DisbursementStage existingdisbursementStage : existingdisbursementStageList) {
					existingdisbursementStage.setIsactive(VridhiIntegrationConstant.INACTIVE);
					existingdisbursementStage.setLstupdateby(VridhiIntegrationConstant.SYSTEM);
					existingdisbursementStage.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
					disbursementStageRepository.saveAndFlush(existingdisbursementStage);
				}
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"Exisiting disbursement Stage details marked inactive for disbursementKey :- "
								+ disbursementKey);
			}
			disbursementStage.setDisbursementkey(disbursementKey);
			disbursementStage.setReferenceid(authenticationBean.getUNIQUE_REQUEST_ID());
			disbursementStage.setStatus(rpsDetailsResponse.getStatus());
			disbursementStage.setStatusmessage(rpsDetailsResponse.getMessage());
			disbursementStage.setApiname(VridhiIntegrationConstant.RPS_CALCULATOR_API);
			disbursementStage.setIsactive(VridhiIntegrationConstant.ISACTIVE);
			disbursementStage.setCreatedby(VridhiIntegrationConstant.SYSTEM);
			disbursementStage.setCreateddt(new Timestamp(System.currentTimeMillis()));
			disbursementStage.setLstupdateby(VridhiIntegrationConstant.SYSTEM);
			disbursementStage.setLstupdatedt(new Timestamp(System.currentTimeMillis()));		
			disbursementStageRepository.save(disbursementStage);
			
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Saved new disbursement Stage details for disbursementKey :- " + disbursementKey);
		} catch (VridhiIntegrationServiceException e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Exception occured while saving RPS Details to disbursement_stage table");
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"Exception occured while saving RPS Details to disbursement_stage table"));
		}

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Ended - saveRpsCalculatorDetails() method");
	}

	private void mapLocationInfo(RpsRequestBean rpsRequestBean, AuthenticationBean authenticationBean) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Entered - mapLocationInfo() method");

		if (null != rpsRequestBean.getLocationInfo()) {
			authenticationBean.setLATITUDE(rpsRequestBean.getLocationInfo().getLatitude());
			authenticationBean.setLONGITUDE(rpsRequestBean.getLocationInfo().getLongitude());
			authenticationBean.setIPADDRESS(rpsRequestBean.getLocationInfo().getIpAddress());
		}

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Exiting - mapLocationInfo() method");

	}

	private String getLastDayOfCurrentMonth() {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Entered - getLastDayOfCurrentMonth() method");

		int year;
		int month;
		int lastDay;
		DateTimeFormatter formatter;
		String lastday = "";
		try {
			LocalDate currentDate = LocalDate.now();
			year = currentDate.getYear();
			month = currentDate.getMonthValue();
			YearMonth yearMonth = YearMonth.of(year, month);
			lastDay = yearMonth.lengthOfMonth();
			formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
			lastday = LocalDate.of(year, month, lastDay).format(formatter);
		} catch (VridhiIntegrationServiceException e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Exception occured in method getLastDayOfCurrentMonth()");
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"Exception occured in method getLastDayOfCurrentMonth()"));
		}

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Exiting - getLastDayOfCurrentMonth() method");
		return lastday;
	}

	private AuthenticationBean mapAuthenticationBean() {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Entered - mapAuthenticationBean() method");
		AuthenticationBean authenticationBean = new AuthenticationBean();
		authenticationBean.setAPP_NAME(appName);
		authenticationBean.setAPP_PASS(appPass);
		authenticationBean.setDEVICE_ID(deviceId);
		authenticationBean.setUSER_ID(userId);
		authenticationBean.setUNIQUE_REQUEST_ID(RandomStringUtils.random(25, true, true));
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Exiting - mapAuthenticationBean() method");
		return authenticationBean;
	}

	private void mapRpsBasicInfo(RpsBasicInfoBean rpsBasicInfoBean, RpsRequestBean rpsRequestBean,
			LoanParameter loanParameter, Long applicationkey, DdeFields ddeFields) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Entered - mapRpsBasicInfo() method");
		
		SchemeType schemeType = null;
		QmProduct qmProduct = null;
		
		String disrbursalDate=covertDateFormat(VridhiIntegrationConstant.INSTR_INPUT_DOB_FORMAT,
				rpsRequestBean.getDisbursalDate(), VridhiIntegrationConstant.OUTPUT_DOB_FORMAT);
		rpsBasicInfoBean.setDISBURSAL_DATE(disrbursalDate);
		rpsBasicInfoBean.setDUE_DAY(rpsRequestBean.getDueDay());
		rpsBasicInfoBean.setLOAN_AMOUNT(rpsRequestBean.getLoanAmount());
		rpsBasicInfoBean.setROI(rpsRequestBean.getRoi());
		rpsBasicInfoBean.setTENOR_MONTHS(rpsRequestBean.getTenure());
		
		if (null == loanParameter.getSchemeType() && (null == loanParameter.getSchemeType()
				&& (null == ddeFields || null == ddeFields.getDdeApplicationBean()
						|| !StringUtils.hasLength(ddeFields.getDdeApplicationBean().getSchemeType())))) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapRpsBasicInfo() - Scheme not found for applicationId : " + applicationkey + ", appAttrbKey : "
							+ rpsRequestBean.getApplicantUserAttrbKey());
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"mapRpsBasicInfo() - Scheme not found for applicationId : " + applicationkey
									+ ", appAttrbKey : " + rpsRequestBean.getApplicantUserAttrbKey()));
		}

		String scheme = null != loanParameter.getSchemeType() ? loanParameter.getSchemeType()
				: ddeFields.getDdeApplicationBean().getSchemeType();
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"mapRpsBasicInfo() - Fetching Scheme master for schemeType : " + scheme + ", applicationId : "
						+ applicationkey);
		schemeType = schemeTypeRepository.findBySchemetypevalue(scheme);
		nullObjectCheck(schemeType, "mapRpsBasicInfo() - Scheme master not found for scheme : " + scheme
				+ ", applicationId : " + applicationkey, HttpStatus.INTERNAL_SERVER_ERROR);

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "mapRpsBasicInfo() - Fectching LMS key for scheme cd : "
				+ schemeType.getSchemetypecd() + ", applicationId : " + applicationkey);
		qmProduct = qmProductRepository.findByLoscodeAndIsactive(schemeType.getSchemetypecd(),
				VridhiIntegrationConstant.ISACTIVE);
		nullObjectCheck(qmProduct, "mapRpsBasicInfo() - Mapping not found for schemeType : "
				+ schemeType.getSchemetypecd() + ", applicationId : " + applicationkey,
				HttpStatus.INTERNAL_SERVER_ERROR);

		rpsBasicInfoBean.setSCHEME(qmProduct.getLmskey());

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Exiting - mapRpsBasicInfo() method");
	}
	
	@Override
	public ChargeCreationDetailsResponse saveChargeCreationDetails(ChargeCreationRequestBean chargeCreationRequestBean,
			Long applicationId, HttpHeaders httpHeaders) {
		Date requestDatetime = new Date();
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Entered - saveChargeCreationDetails() method for request - " + chargeCreationRequestBean+" and application id - "+applicationId);
		
		ChargeCreationResponse chargeCreationResponse=null;
		ChargeCreationDetailsResponse chargeCreationDetailsResponse = new ChargeCreationDetailsResponse();
		ChargeCreationRequest chargeCreationRequest = new ChargeCreationRequest();
		ChargeCreationBasicInfoBean chargeCreationBasicInfoBean = new ChargeCreationBasicInfoBean();
		List<DisbursementStage> disbursementStageList = null;
		String responseEntity = "";
		
		try {
			LmsBusinessDate lmsBusinessDate = lmsBusinessDateRepository.findByIsactive(VridhiIntegrationConstant.ISACTIVE);
			if (!lmsBusinessDate.getLmsblockedflag()) {
				Disbursement disbursement = disbursementRepository.findByApplicationkeyAndIsactive(applicationId,
						VridhiIntegrationConstant.ISACTIVE);

				if (null == disbursement || !StringUtils.hasLength(disbursement.getProspectcode())
						|| disbursement.getProspectcode().equals(VridhiIntegrationConstant.NULL)) {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							"Disbursement record for given Application Id does not exist for applicationkey / Prospec Code is Empty:- "
									+ applicationId);
					throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
							new ErrorBean(HttpStatus.NOT_FOUND.toString(),
									"Disbursement record for given Application Id does not exist for applicationkey / Prospect Code is Empty :- "
											+ applicationId));
				}

				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"Disbursement record found for given application with disbursementkey :- "
								+ disbursement.getDisbursementkey());
				
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"saveChargeCreationDetails() - Fetching Success CHARGE CREATION API disbursment stage for disbursmentkey : "
								+ disbursement.getDisbursementkey() + ", trancheKey : "
								+ chargeCreationRequestBean.getTrancheKey());
				disbursementStageList = disbursementStageRepository
						.findByDisbursementkeyAndTranchekeyAndApinameAndStatusAndIsactive(
								disbursement.getDisbursementkey(), chargeCreationRequestBean.getTrancheKey(),
								VridhiIntegrationConstant.CHARGE_CREATION_API, VridhiIntegrationConstant.S,
								VridhiIntegrationConstant.ISACTIVE);

				if (!CollectionUtils.isEmpty(disbursementStageList)) {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							"saveChargeCreationDetails() - CHARGE CREATION API already Success for applicationId : "
									+ applicationId + ", trancheKey : " + chargeCreationRequestBean.getTrancheKey());
					throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(
							HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"saveChargeCreationDetails() - CHARGE CREATION API already Success for applicationId : "
									+ applicationId + ", trancheKey : " + chargeCreationRequestBean.getTrancheKey()));
				}

				AuthenticationBean authenticationBean = mapAuthenticationBean();
				mapChargeCreationLocationInfo(chargeCreationRequestBean, authenticationBean);
				chargeCreationRequest.setAUTHENTICATION(authenticationBean);
				chargeCreationBasicInfoBean.setPROSPECT_CODE(disbursement.getProspectcode());
				chargeCreationRequest.setBASICINFO(chargeCreationBasicInfoBean);
				mapChargeDetails(chargeCreationRequestBean, chargeCreationRequest);

				Gson gson = new Gson();
				String requestJson = gson.toJson(chargeCreationRequest);
				responseEntity = lmsApiHelper.callLmsApi(requestJson, chargeCreationUrl);
				if (null != responseEntity) {
					chargeCreationResponse = gson.fromJson(responseEntity, ChargeCreationResponse.class);
					mapChargeCreationDetailResponse(chargeCreationResponse, chargeCreationDetailsResponse, applicationId);
					saveChargeCreation(authenticationBean, disbursement, chargeCreationResponse, chargeCreationRequestBean);
					saveInMongo(String.valueOf(applicationId), chargeCreationRequest, chargeCreationResponse, null,
							VridhiIntegrationConstant.CHARGE_CREATION_API,null, chargeCreationUrl,requestDatetime);
				}
			}
			else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "EOD batch is InProgress, kindly try after sometime");
				throw new VridhiIntegrationServiceException(HttpStatus.PRECONDITION_FAILED, new ErrorBean(
						HttpStatus.PRECONDITION_FAILED.toString(), "EOD batch is InProgress, kindly try after sometime"));
			}
		} catch (VridhiIntegrationServiceException e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "Exception occured while saving Charge creation Details for application key - "+applicationId);
			throw e;
		} catch (Exception e) {
			if (null != chargeCreationRequest && StringUtils.hasLength(responseEntity)) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"saveChargeCreationDetails() - Saving error response in mongo, applicationId - " + applicationId
								+ ", errorResponse - " + responseEntity);
				saveInMongo(String.valueOf(applicationId), chargeCreationRequest, chargeCreationResponse, responseEntity,
						VridhiIntegrationConstant.CHARGE_CREATION_API,null, chargeCreationUrl, requestDatetime);
			}
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Failed during call to charge creation API for application Id - " + applicationId + ", exception : " + e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"Failed during call to charge creation API for application Id - " + applicationId + ", exception : " + e.getMessage()));
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Exiting - saveChargeCreationDetails() method for request - " + chargeCreationDetailsResponse+" and application id - "+applicationId);
	
		return chargeCreationDetailsResponse;
	}

	private void mapChargeCreationDetailResponse(ChargeCreationResponse chargeCreationResponse,
			ChargeCreationDetailsResponse chargeCreationDetailsResponse, Long applicationId) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Entered - mapChargeCreationDetailResponse() method for application key - "+applicationId);

		chargeCreationDetailsResponse.setMessage(chargeCreationResponse.getMESSAGE());
		chargeCreationDetailsResponse.setStatus(chargeCreationResponse.getSTATUS());
		
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Exiting - mapChargeCreationDetailResponse() method for application key - "+ applicationId);

	}

	private void mapChargeDetails(ChargeCreationRequestBean chargeCreationRequestBean,
			ChargeCreationRequest chargeCreationRequest) {

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Entered - mapChargeDetails() method");

		List<ChargeCreationRequestDetails> chargeCreationRequestDetailsList = chargeCreationRequestBean.getChargeCreationRequestDetails();
		List<ChargeDetails> chargeDetailsList = new ArrayList<>();
		for (ChargeCreationRequestDetails chargeCreationRequestDetails : chargeCreationRequestDetailsList) {
			ChargeDetails chargeDetails = new ChargeDetails();
			chargeDetails.setACTUAL_CHARGE_AMOUNT(chargeCreationRequestDetails.getActualChargeAmount());
			chargeDetails
					.setADJUST_WITH_IMD(chargeCreationRequestDetails.getAdjustWithImd());
			chargeDetails.setAMOUNT_TO_BE_DEDUCTED(chargeCreationRequestDetails.getAmountTobeDeducted());
			chargeDetails.setAMOUNT_TO_BE_WAIVED(chargeCreationRequestDetails.getAmountTobeWaived());
//			chargeDetails
//					.setCHARGE_ID(chargeCreationRequestDetails.getAppfee().getCode());
			if (null != chargeCreationRequestDetails.getAppfee()
					&& StringUtils.hasLength(chargeCreationRequestDetails.getAppfee().getCode())) {
				QmLoanCharge qmLoanCharge = qmLoanChargeRepository.findByLoscodeAndIsactive(
						chargeCreationRequestDetails.getAppfee().getCode(), VridhiIntegrationConstant.ISACTIVE);
				if (null != qmLoanCharge) {
					chargeDetails.setCHARGE_ID(qmLoanCharge.getLmskey());
				} else {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							"mapChargeDetails() - Mapping for Loan charge not available for appFees code : "
									+ chargeCreationRequestDetails.getAppfee().getCode());
					throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
							new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
									"mapChargeDetails() - Mapping for Loan charge not available for appFees code : "
											+ chargeCreationRequestDetails.getAppfee().getCode()));
				}
			}
			chargeDetailsList.add(chargeDetails);
		}
		chargeCreationRequest.setCHARGE_DETAILS(chargeDetailsList);
		
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Entered - mapChargeDetails() method");

	}

	private void saveChargeCreation(AuthenticationBean authenticationBean, Disbursement disbursement,
			ChargeCreationResponse chargeCreationResponse, ChargeCreationRequestBean chargeCreationRequestBean) {


		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Entered - saveChargeCreation() method for application key - "+disbursement.getApplicationkey());

		try {
			Long disbursementKey = disbursement.getDisbursementkey();
			DisbursementStage disbursementStage = new DisbursementStage();
			List<DisbursementStage> existingdisbursementStageList = disbursementStageRepository
					.findByDisbursementkeyAndTranchekeyAndApinameAndIsactive(disbursementKey, chargeCreationRequestBean.getTrancheKey(),
							VridhiIntegrationConstant.CHARGE_CREATION_API, VridhiIntegrationConstant.ISACTIVE);
 
			if (!CollectionUtils.isEmpty(existingdisbursementStageList)) {
				for (DisbursementStage existingdisbursementStage : existingdisbursementStageList) {
					existingdisbursementStage.setIsactive(VridhiIntegrationConstant.INACTIVE);
					existingdisbursementStage.setLstupdateby(VridhiIntegrationConstant.SYSTEM);
					existingdisbursementStage.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
					disbursementStageRepository.saveAndFlush(existingdisbursementStage);
				}
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"Exisiting disbursement Stage details marked inactive for disbursementKey :- "
								+ disbursementKey);
			}
			disbursementStage.setDisbursementkey(disbursementKey);
			disbursementStage.setTranchekey(chargeCreationRequestBean.getTrancheKey());
			disbursementStage.setReferenceid(authenticationBean.getUNIQUE_REQUEST_ID());
			disbursementStage.setStatus(chargeCreationResponse.getSTATUS());
			disbursementStage.setStatusmessage(chargeCreationResponse.getMESSAGE());
			disbursementStage.setApiname(VridhiIntegrationConstant.CHARGE_CREATION_API);
			disbursementStage.setIsactive(VridhiIntegrationConstant.ISACTIVE);
			disbursementStage.setCreatedby(VridhiIntegrationConstant.SYSTEM);
			disbursementStage.setCreateddt(new Timestamp(System.currentTimeMillis()));
			disbursementStage.setLstupdateby(VridhiIntegrationConstant.SYSTEM);
			disbursementStage.setLstupdatedt(new Timestamp(System.currentTimeMillis()));		
			disbursementStage.setStage(chargeCreationRequestBean.getStage());
			disbursementStageRepository.save(disbursementStage);
			
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Saved new disbursement Stage details for disbursementKey :- " + disbursementKey);
		} catch (VridhiIntegrationServiceException e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Exception occured while saving charge creation Details to disbursement_stage table for application key - "+disbursement.getApplicationkey());
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"Exception occured while saving charge creation Details to disbursement_stage table for application key - "+disbursement.getApplicationkey()));
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Ended - saveChargeCreation() method for application key - "+disbursement.getApplicationkey());
	
	}

	private void mapChargeCreationLocationInfo(ChargeCreationRequestBean chargeCreationRequestBean,
			AuthenticationBean authenticationBean) {
		
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Entered - mapChargeCreationLocationInfo() method");

		if (null != chargeCreationRequestBean.getLocationInfo()) {
			authenticationBean.setLATITUDE(chargeCreationRequestBean.getLocationInfo().getLatitude());
			authenticationBean.setLONGITUDE(chargeCreationRequestBean.getLocationInfo().getLongitude());
			authenticationBean.setIPADDRESS(chargeCreationRequestBean.getLocationInfo().getIpAddress());
		}

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Exiting - mapChargeCreationLocationInfo() method");

	
	}

	public RepaymentScheduleResponseBean fetchRepaymentSchedule(RepaymentScheduleRequestBean repaymentScheduleRequestBean,
			HttpHeaders httpHeaders) {
		Date requestDatetime = new Date();
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Inside fetchRepaymentSchedule with request - " + repaymentScheduleRequestBean);
		Disbursement disbursement = null;
		Gson gson = new Gson();
		RepaymentScheduleResponseBean repaymentScheduleResponseBean = null;
		RepaymentScheduleAPIRequest repaymentScheduleAPIRequest = new RepaymentScheduleAPIRequest();
		RepaymentScheduleAPIResponse repaymentScheduleAPIResponse = null;
		String repaymentResponseJson = null;
		String repaymentRequestJson = null;

		try {
			LmsBusinessDate lmsBusinessDate = lmsBusinessDateRepository.findByIsactive(VridhiIntegrationConstant.ISACTIVE);
			if (!lmsBusinessDate.getLmsblockedflag()) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"fetchRepaymentSchedule() - Fetching existing disbursement details for applicationId - "
								+ repaymentScheduleRequestBean.getApplicationId());
				disbursement = disbursementRepository.findByApplicationkeyAndIsactive(
						Long.valueOf(repaymentScheduleRequestBean.getApplicationId()),
						VridhiIntegrationConstant.ISACTIVE);

				if (null == disbursement || !StringUtils.hasLength(disbursement.getProspectcode())
						|| disbursement.getProspectcode().equalsIgnoreCase(VridhiIntegrationConstant.NULL)) {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							"Disbursement record for given Application Id does not exist for applicationkey / Prospect Code is Empty :- "
									+ repaymentScheduleRequestBean.getApplicationId());
					throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
							new ErrorBean(HttpStatus.NOT_FOUND.toString(),
									"Disbursement record for given Application Id does not exist for applicationkey / Prospect Code is Empty :- "
											+ repaymentScheduleRequestBean.getApplicationId()));
				}
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"Disbursement record found for given application with disbursementkey :- "
								+ disbursement.getDisbursementkey());

				AuthenticationBean authenticationBean = mapRepaymentScheduleAPIRequest(repaymentScheduleRequestBean,
						disbursement, repaymentScheduleAPIRequest);

				repaymentRequestJson = gson.toJson(repaymentScheduleAPIRequest);
				repaymentResponseJson = lmsApiHelper.callLmsApi(repaymentRequestJson, repaymentScheduleUrl);
				repaymentScheduleAPIResponse = gson.fromJson(repaymentResponseJson, RepaymentScheduleAPIResponse.class);

				saveInMongo(repaymentScheduleRequestBean.getApplicationId(), repaymentScheduleAPIRequest,
						repaymentScheduleAPIResponse, null, VridhiIntegrationConstant.REPAYMENT_SCHEDULE_API,null,
						repaymentScheduleUrl, requestDatetime);

				String repaymentStatus = repaymentScheduleAPIResponse.getSTATUS();
				String repaymentMessage = repaymentScheduleAPIResponse.getMESSAGE();
				Long disbursementKey = disbursement.getDisbursementkey();
				String unqiqueRequestId = authenticationBean.getUNIQUE_REQUEST_ID();

				disableExistingDisbursementStages(disbursementKey);
				saveDisbursementStages(repaymentScheduleAPIResponse, repaymentStatus, repaymentMessage, disbursementKey,
						unqiqueRequestId);
				disableExistingRepaymentSummary(disbursementKey);
				saveRepaymentSummary(repaymentScheduleAPIResponse, repaymentStatus, repaymentMessage, disbursementKey);

				repaymentScheduleResponseBean = mapRepaymentScheduleResponse(repaymentScheduleAPIResponse);
			}else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "EOD batch is InProgress, kindly try after sometime");
				throw new VridhiIntegrationServiceException(HttpStatus.PRECONDITION_FAILED, new ErrorBean(
						HttpStatus.PRECONDITION_FAILED.toString(), "EOD batch is InProgress, kindly try after sometime"));
			
			}
			
		} catch (VridhiIntegrationServiceException e) {
			throw e;
		} catch (Exception e) {
			if (StringUtils.hasLength(repaymentResponseJson)) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"fetchRepaymentSchedule() - Saving error response in mongo, applicationId - "
								+ repaymentScheduleRequestBean.getApplicationId() + ", errorResponse - "
								+ repaymentResponseJson);
				saveInMongo(repaymentScheduleRequestBean.getApplicationId(), repaymentScheduleAPIRequest,
						repaymentScheduleAPIResponse, repaymentResponseJson,
						VridhiIntegrationConstant.REPAYMENT_SCHEDULE_API,null, repaymentScheduleUrl, requestDatetime);
			}
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Technical exception occured, applicationId - "
							+ repaymentScheduleRequestBean.getApplicationId() + ", exception - " + e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"Technical exception occured, applicationId - "
									+ repaymentScheduleRequestBean.getApplicationId() + ", exception - "
									+ e.getMessage()));
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Exiting fetchRepaymentSchedule with response - " + repaymentScheduleResponseBean);
		return repaymentScheduleResponseBean;
	}

	private RepaymentScheduleResponseBean mapRepaymentScheduleResponse(
			RepaymentScheduleAPIResponse repaymentScheduleAPIResponse) {
		RepaymentScheduleResponseBean repaymentScheduleResponseBean;
		repaymentScheduleResponseBean = new RepaymentScheduleResponseBean();
		repaymentScheduleResponseBean.setMessage(repaymentScheduleAPIResponse.getMESSAGE());
		
		List<RepaymentScheduleResponse> repaymentScheduleResponseList = mapRepaymentScheduleResponseBean(
				repaymentScheduleAPIResponse);
		List<RepaymentSummaryResponse> repaymentSummaryResponseList = mapRepaymentSummaryResponseBean(
				repaymentScheduleAPIResponse);
	
		repaymentScheduleResponseBean.setRepaymentSchedule(repaymentScheduleResponseList);
		repaymentScheduleResponseBean.setRepaymentSummary(repaymentSummaryResponseList);
		repaymentScheduleResponseBean.setStatus(repaymentScheduleAPIResponse.getSTATUS());
		return repaymentScheduleResponseBean;
	}

	private List<RepaymentSummaryResponse> mapRepaymentSummaryResponseBean(
			RepaymentScheduleAPIResponse repaymentScheduleAPIResponse) {
		List<RepaymentSummaryResponse> repaymentSummaryResponseList = new ArrayList<>();
		repaymentScheduleAPIResponse.getREPAYMENT_SUMMARY().forEach(repaymentSummary -> {
			RepaymentSummaryResponse repaymentSummaryResponse = new RepaymentSummaryResponse();
			repaymentSummaryResponse.setClosingPrincipal(repaymentSummary.getCL_PRINCIPAL());
			repaymentSummaryResponse.setDueDate(repaymentSummary.getDUE_DATE());
			repaymentSummaryResponse.setDueType(repaymentSummary.getDUE_TYPE());
			repaymentSummaryResponse.setInstallmentAmount(repaymentSummary.getINSTL_AMT());
			repaymentSummaryResponse.setInstallmentNumber(repaymentSummary.getINSTL_NUM());
			repaymentSummaryResponse.setInterest(repaymentSummary.getINTEREST());
			repaymentSummaryResponse.setOpeningPrincipal(repaymentSummary.getOP_PRINCIPAL());
			repaymentSummaryResponse.setPrincipal(repaymentSummary.getPRINCIPAL());
			repaymentSummaryResponse.setProspectCode(repaymentSummary.getPROSPECTCODE());
			repaymentSummaryResponse.setRatePercent(repaymentSummary.getRATE_PER());
			repaymentSummaryResponseList.add(repaymentSummaryResponse);
		});
		return repaymentSummaryResponseList;
	}

	private List<RepaymentScheduleResponse> mapRepaymentScheduleResponseBean(
			RepaymentScheduleAPIResponse repaymentScheduleAPIResponse) {
		List<RepaymentScheduleResponse> repaymentScheduleResponseList = new ArrayList<>();
		repaymentScheduleAPIResponse.getREPAYMENT_SCHEDULE().forEach(repaymentSchedule -> {
			RepaymentScheduleResponse repaymentScheduleResponse = new RepaymentScheduleResponse();
			repaymentScheduleResponse.setAdvanceEmi(repaymentSchedule.getADVANCE_EMI());
			repaymentScheduleResponse.setAgreementDate(repaymentSchedule.getAGREEMENT_DATE());
			repaymentScheduleResponse.setAgreementNumber(repaymentSchedule.getAGREEMENT_NO());
			repaymentScheduleResponse.setAmountFinanced(repaymentSchedule.getAMOUNT_FINANCED());
			repaymentScheduleResponse.setAssetValue(repaymentSchedule.getASSET_VALUE());
			repaymentScheduleResponse.setBranch(repaymentSchedule.getBRANCH());
			repaymentScheduleResponse.setCity(repaymentSchedule.getCITY());
			repaymentScheduleResponse.setCurrency(repaymentSchedule.getCURRENCY());
			repaymentScheduleResponse.setCustomerName(repaymentSchedule.getCUSTOMER_NAME());
			repaymentScheduleResponse.setFrequency(repaymentSchedule.getFREQUENCY());
			repaymentScheduleResponse.setInterestRate(repaymentSchedule.getINTEREST_RATE());
			repaymentScheduleResponse.setLoanType(repaymentSchedule.getLOAN_TYPE());
			repaymentScheduleResponse.setNetDisbursedAmount(repaymentSchedule.getNET_DISBURSED_AMOUNT());
			repaymentScheduleResponse.setState(repaymentSchedule.getSTATE());
			repaymentScheduleResponse.setTenure(repaymentSchedule.getTENURE());
			repaymentScheduleResponse.setTotalInstallment(repaymentSchedule.getTOTAL_INSTALLMENT());
			repaymentScheduleResponseList.add(repaymentScheduleResponse);
		});
		return repaymentScheduleResponseList;
	}

	private AuthenticationBean mapRepaymentScheduleAPIRequest(RepaymentScheduleRequestBean repaymentScheduleRequestBean,
			Disbursement disbursement, RepaymentScheduleAPIRequest repaymentScheduleAPIRequest) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Start mapRepaymentScheduleAPIRequest");

		RepaymentScheduleBasicInfoBean repaymentScheduleBasicInfoBean;
		AuthenticationBean authenticationBean = mapAuthenticationBean();

		if (null != repaymentScheduleRequestBean.getLocationInfo()) {
			authenticationBean.setIPADDRESS(repaymentScheduleRequestBean.getLocationInfo().getIpAddress());
			authenticationBean.setLATITUDE(repaymentScheduleRequestBean.getLocationInfo().getLatitude());
			authenticationBean.setLONGITUDE(repaymentScheduleRequestBean.getLocationInfo().getLongitude());
		}

		repaymentScheduleAPIRequest.setAUTHENTICATION(authenticationBean);

		repaymentScheduleBasicInfoBean = new RepaymentScheduleBasicInfoBean();
		repaymentScheduleBasicInfoBean.setPROSPECTID(disbursement.getProspectcode());

		repaymentScheduleAPIRequest.setBASICINFO(repaymentScheduleBasicInfoBean);
		
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Exiting mapRepaymentScheduleAPIRequest");
		return authenticationBean;
	}

	private void saveRepaymentSummary(RepaymentScheduleAPIResponse repaymentScheduleAPIResponse, String repaymentStatus,
			String repaymentMessage, Long disbursementKey) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Entered saveRepaymentSummary");

		repaymentScheduleAPIResponse.getREPAYMENT_SUMMARY().forEach(repaymentSummaryBean -> {
			RepaymentSummary repaymentSummary = new RepaymentSummary();
			repaymentSummary.setClosingprincipal(repaymentSummaryBean.getCL_PRINCIPAL());
			repaymentSummary.setDisbursementkey(disbursementKey);
			repaymentSummary.setDuedate(repaymentSummaryBean.getDUE_DATE());
			repaymentSummary.setDuetype(repaymentSummaryBean.getDUE_TYPE());
			repaymentSummary.setInstlamt(repaymentSummaryBean.getINSTL_AMT());
			repaymentSummary.setInstlnum(
					null != repaymentSummaryBean.getINSTL_NUM() ? repaymentSummaryBean.getINSTL_NUM().toString()
							: null);
			repaymentSummary.setInterest(repaymentSummaryBean.getINTEREST());
			repaymentSummary.setOpeningprincipal(repaymentSummaryBean.getOP_PRINCIPAL());
			repaymentSummary.setPrincipal(repaymentSummaryBean.getPRINCIPAL());
			repaymentSummary.setRateper(
					null != repaymentSummaryBean.getRATE_PER() ? repaymentSummaryBean.getRATE_PER().toString()
							: null);

			repaymentSummary.setStatus(repaymentStatus);
			repaymentSummary.setStatusmessage(repaymentMessage);

			repaymentSummary.setIsactive(VridhiIntegrationConstant.ISACTIVE);
			repaymentSummary.setCreatedby(VridhiIntegrationConstant.SYSTEM);
			repaymentSummary.setCreateddt(new Timestamp(System.currentTimeMillis()));
			repaymentSummary.setLstupdateby(VridhiIntegrationConstant.SYSTEM);
			repaymentSummary.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
			repaymentSummaryRepository.save(repaymentSummary);
		});
		
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Exiting saveRepaymentSummary");
	}

	private void disableExistingRepaymentSummary(Long disbursementKey) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Entered disableExistingRepaymentSummary");

		List<RepaymentSummary> repaymentSummaryList = repaymentSummaryRepository
				.findByDisbursementkeyAndIsactive(disbursementKey, VridhiIntegrationConstant.ISACTIVE);

		repaymentSummaryList.forEach(repaymentSummary -> {
			repaymentSummary.setIsactive(VridhiIntegrationConstant.INACTIVE);
			repaymentSummary.setLstupdateby(VridhiIntegrationConstant.SYSTEM);
			repaymentSummary.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
		});
		
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Exiting disableExistingRepaymentSummary");
	}

	private void saveDisbursementStages(RepaymentScheduleAPIResponse repaymentScheduleAPIResponse,
			String repaymentStatus, String repaymentMessage, Long disbursementKey, String unqiqueRequestId) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Entered saveDisbursementStages");

		repaymentScheduleAPIResponse.getREPAYMENT_SCHEDULE().forEach(repaymentSchedule -> {
			DisbursementStage disbursementStage = new DisbursementStage();
			disbursementStage.setApiname(VridhiIntegrationConstant.REPAYMENT_SCHEDULE_API);
			disbursementStage.setDisbursementkey(disbursementKey);
			disbursementStage.setStatus(repaymentStatus);
			disbursementStage.setStatusmessage(repaymentMessage);
			disbursementStage.setReferenceid(unqiqueRequestId);
			disbursementStage.setRepayagreementdate(repaymentSchedule.getAGREEMENT_DATE());
			disbursementStage.setRepayagreementno(repaymentSchedule.getAGREEMENT_NO());
			disbursementStage.setRepayamountfinanced(
					null != repaymentSchedule.getAMOUNT_FINANCED() ? repaymentSchedule.getAMOUNT_FINANCED().toString()
							: null);
			disbursementStage.setRepaybranch(repaymentSchedule.getBRANCH());
			disbursementStage.setRepaydisbursementamount(null != repaymentSchedule.getNET_DISBURSED_AMOUNT()
					? repaymentSchedule.getNET_DISBURSED_AMOUNT().toString()
					: null);
			disbursementStage.setRepayfrequency(repaymentSchedule.getFREQUENCY());
			disbursementStage.setRepayinterestrate(
					null != repaymentSchedule.getINTEREST_RATE() ? repaymentSchedule.getINTEREST_RATE().toString()
							: null);
			disbursementStage.setRepayloantype(repaymentSchedule.getLOAN_TYPE());
			disbursementStage.setRepaytenor(
					null != repaymentSchedule.getTENURE() ? repaymentSchedule.getTENURE().toString() : null);
			disbursementStage.setRepaytotalinstallment(repaymentSchedule.getTOTAL_INSTALLMENT());

			disbursementStage.setIsactive(VridhiIntegrationConstant.ISACTIVE);
			disbursementStage.setCreatedby(VridhiIntegrationConstant.SYSTEM);
			disbursementStage.setCreateddt(new Timestamp(System.currentTimeMillis()));
			disbursementStage.setLstupdateby(VridhiIntegrationConstant.SYSTEM);
			disbursementStage.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
			disbursementStageRepository.save(disbursementStage);
		});

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Exiting saveDisbursementStages");
	}

	private void disableExistingDisbursementStages(Long disbursementKey) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Entered disableExistingDisbursementStages");

		List<DisbursementStage> disbursementStageList = disbursementStageRepository
				.findByDisbursementkeyAndApinameAndIsactive(disbursementKey,
						VridhiIntegrationConstant.REPAYMENT_SCHEDULE_API, VridhiIntegrationConstant.ISACTIVE);

		disbursementStageList.forEach(disbursementStage -> {
			disbursementStage.setIsactive(VridhiIntegrationConstant.INACTIVE);
			disbursementStage.setLstupdateby(VridhiIntegrationConstant.SYSTEM);
			disbursementStage.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
		});

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Exiting disableExistingDisbursementStages");
	}
	
//	@Override
//	public PersonalInsuranceResponseBean savePersonalInsuranceInfo(PersonalInsuranceRequestBean personalInsuranceRequestBean,String applicationId,HttpHeaders httpheaders) {
//		PersonalInsuranceResponseBean personalInsuranceResponseBean = new PersonalInsuranceResponseBean();
//		AuthenticationBean authenticationBean = new AuthenticationBean();
//		PersonalInsuranceAPIRequest personalInsuranceAPIRequest = new PersonalInsuranceAPIRequest();
//		PersonalInsuranceAPIResponse personalInsuranceAPIResponse = new PersonalInsuranceAPIResponse();
//		String response = "";
//		try {
//			LmsBusinessDate lmsBusinessDate = lmsBusinessDateRepository.findByIsactive(VridhiIntegrationConstant.ISACTIVE);
//			if (!lmsBusinessDate.getLmsblockedflag()) {
//				Disbursement disbursement = disbursementRespository.findByApplicationkeyAndIsactive(
//						Long.valueOf(applicationId), VridhiIntegrationConstant.ISACTIVE);
//
//				if (null == disbursement) {
//					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
//							"Disbursement record for given Application Id does not exist for applicationkey :- "
//									+ applicationId);
//					throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
//							new ErrorBean(HttpStatus.NOT_FOUND.toString(),
//									"Disbursement record for given Application Id does not exist for applicationkey :- "
//											+ applicationId));
//				}
//
//				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
//						"Disbursement record found for given application with disbursementkey :- "
//								+ disbursement.getDisbursementkey());
//				mapAuthenticationBean(authenticationBean);
//				if (null != personalInsuranceRequestBean.getLocationInfo()) {
//					authenticationBean.setIPADDRESS(personalInsuranceRequestBean.getLocationInfo().getIpAddress());
//					authenticationBean.setLATITUDE(personalInsuranceRequestBean.getLocationInfo().getLatitude());
//					authenticationBean.setLONGITUDE(personalInsuranceRequestBean.getLocationInfo().getLongitude());
//				}
//				personalInsuranceAPIRequest.setAUTHENTICATION(authenticationBean);
//
//				mapPersonalInsuranceBasicInfo(personalInsuranceRequestBean, personalInsuranceAPIRequest, disbursement);
//
//				Gson gson = new Gson();
//				String requestJson = gson.toJson(personalInsuranceAPIRequest);
//				response = lmsApiHelper.callLmsApi(requestJson, personalInsuranceUrl);
//
//				if (null != response) {
//					personalInsuranceAPIResponse = gson.fromJson(response, PersonalInsuranceAPIResponse.class);
//					mapPersonalInsuranceResponse(personalInsuranceResponseBean, personalInsuranceAPIResponse, personalInsuranceRequestBean);
//					saveInMongo(applicationId, personalInsuranceAPIRequest, personalInsuranceAPIResponse, null,
//							VridhiIntegrationConstant.PERSONAL_INSURANCE_API, personalInsuranceUrl);
//					savePersonalInsuranceDetails(authenticationBean, disbursement, personalInsuranceAPIResponse);
//				}
//			}
//			else {
//				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
//						"EOD batch is InProgress, kindly try after sometime");
//				throw new VridhiIntegrationServiceException(HttpStatus.PRECONDITION_FAILED,
//						new ErrorBean(HttpStatus.PRECONDITION_FAILED.toString(),
//								"EOD batch is InProgress, kindly try after sometime"));
//			}
//		}
//	catch (VridhiIntegrationServiceException ex) {
//		throw ex;
//	} catch (Exception e) {
//		if (null != personalInsuranceAPIRequest && StringUtils.hasLength(response)) {
//			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
//					"savePersonalInsuranceInfo() - Saving error response in mongo, applicationId - " + applicationId
//							+ ", errorResponse - " + response);
//			saveInMongo(applicationId, personalInsuranceAPIRequest, personalInsuranceAPIResponse, response,
//					VridhiIntegrationConstant.PERSONAL_INSURANCE_API, personalInsuranceUrl);
//		}
//		logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
//				"Failed during call to personal insurance API for application Id - " + applicationId);
//		throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(
//				HttpStatus.INTERNAL_SERVER_ERROR.toString(), "Failed during call to personal insurance API for application Id - "+applicationId));
//	}
//		return personalInsuranceResponseBean;
//	}

	private void savePersonalInsuranceDetails(AuthenticationBean authenticationBean, Disbursement disbursement,
			PersonalInsuranceAPIResponse personalInsuranceAPIResponse,PersonalInsuranceRequestBean personalInsuranceRequestBean) {
		
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Entered - savePersonalInsuranceDetails() method for application key - "+disbursement.getApplicationkey());
		try {
			DisbursementStage disbursementStage = new DisbursementStage();
			disbursementStage.setDisbursementkey(disbursement.getDisbursementkey());
			disbursementStage.setReferenceid(authenticationBean.getUNIQUE_REQUEST_ID());					
			disbursementStage.setStatusmessage(personalInsuranceAPIResponse.getMESSAGE());
			disbursementStage.setStatus(personalInsuranceAPIResponse.getSTATUS());
			disbursementStage.setApiname(VridhiIntegrationConstant.PERSONAL_INSURANCE_API);
			disbursementStage.setCreatedby(VridhiIntegrationConstant.SYSTEM);
			disbursementStage.setCreateddt(new Timestamp(System.currentTimeMillis()));
			disbursementStage.setLstupdateby(VridhiIntegrationConstant.SYSTEM);
			disbursementStage.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
			disbursementStage.setIsactive(VridhiIntegrationConstant.ISACTIVE);
			disbursementStage.setStage(personalInsuranceRequestBean.getStage());
			disbursementStageRepository.save(disbursementStage);
			
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Saved new disbursement Stage details for applicationkey :- " + disbursement.getApplicationkey());
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Exception occured while saving Personal insurance Details to disbursement_stage table for application key - "+disbursement.getApplicationkey());
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"Exception occured while saving Personal insurance Details to disbursement_stage table for application key - "+disbursement.getApplicationkey()));
		}
	}

	private void mapPersonalInsuranceResponse(List<PersonalInsuranceResponseDetails> personalInsuranceResponseDetailsList,
			PersonalInsuranceAPIResponse personalInsuranceAPIResponse, PersonalInsuranceRequestBean personalInsuranceRequestBean, Long applicationKey) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Inside mapPersonalInsuranceResponse() method with application Id - " + applicationKey);
		List<PersonalInsuranceDetails> personalInsuranceDetailsList = personalInsuranceAPIResponse.getINSURANCE_DETAILS();
		
		for(PersonalInsuranceDetails personalInsuranceDetails : personalInsuranceDetailsList) {
			PersonalInsuranceResponseDetails personalInsuranceResponseDetails = new PersonalInsuranceResponseDetails();
			personalInsuranceResponseDetails.setApplicantCode(personalInsuranceDetails.getAPPLICATIONCODE());
			personalInsuranceResponseDetails.setPersonalInsuranceId(personalInsuranceDetails.getPROSPECTID());
			personalInsuranceResponseDetails.setProspectCode(personalInsuranceDetails.getPROSPECTCODE());
			personalInsuranceResponseDetails.setProspectId(personalInsuranceDetails.getPROSPECTID());
			personalInsuranceResponseDetailsList.add(personalInsuranceResponseDetails);
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Exiting mapPersonalInsuranceResponse() method with application Id - " + applicationKey);
	}

	private void mapPersonalInsuranceBasicInfo(PersonalInsuranceRequestBean personalInsuranceRequestBean,
			PersonalInsuranceAPIRequest personalInsuranceAPIRequest, Disbursement disbursement, InsuranceDetails insuranceDetails) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Inside mapPersonalInsuranceBasicInfo() method with application Id - " + disbursement.getApplicationkey());
		PersonalInsuranceBasicInfo personalInsuranceBasicInfo = new PersonalInsuranceBasicInfo();
		personalInsuranceBasicInfo.setAPPLICANT_CODE(StringUtils.hasLength(personalInsuranceRequestBean.getCustomerId()) ? personalInsuranceRequestBean.getCustomerId() : "");
		personalInsuranceBasicInfo.setDELETE_FLAG((null != insuranceDetails && insuranceDetails.getIsactive().equals(0)) ? "D" : "");
		personalInsuranceBasicInfo.setINSURANCE_TENOR(StringUtils.hasLength(personalInsuranceRequestBean.getInsuranceTenor()) ? personalInsuranceRequestBean.getInsuranceTenor() : "");
		personalInsuranceBasicInfo.setINSURED_AMOUNT(StringUtils.hasLength(personalInsuranceRequestBean.getInsuredAmount()) ? personalInsuranceRequestBean.getInsuredAmount() : "");
		if(StringUtils.hasLength(personalInsuranceRequestBean.getNomineeName())) {
			personalInsuranceBasicInfo.setNOMINEE_NAME(StringUtils.hasLength(personalInsuranceRequestBean.getNomineeName()) ? personalInsuranceRequestBean.getNomineeName() : "");
		}else if(!CollectionUtils.isEmpty(insuranceDetails.getInsuranceNomineeDetails())
				&& null != insuranceDetails.getInsuranceNomineeDetails().get(0)
				&& null != insuranceDetails.getInsuranceNomineeDetails().get(0).getNomineename()){
			personalInsuranceBasicInfo.setNOMINEE_NAME((insuranceDetails.getInsuranceNomineeDetails().get(0).getNomineename()));
		}else{
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean("400","Nominee name cannot be null or empty"));
		}
		personalInsuranceBasicInfo.setPERSONAL_INSURANCE_ID((null != insuranceDetails && StringUtils.hasLength(insuranceDetails.getLmsreceiptnumber())) ? insuranceDetails.getLmsreceiptnumber() : "");
		personalInsuranceBasicInfo.setPOLICY_ENDDATE(StringUtils.hasLength(personalInsuranceRequestBean.getPolicyEndDate()) ? personalInsuranceRequestBean.getPolicyEndDate() : "");
		personalInsuranceBasicInfo.setPOLICY_NAME(StringUtils.hasLength(personalInsuranceRequestBean.getPolicyName()) ? personalInsuranceRequestBean.getPolicyName() : "");
		personalInsuranceBasicInfo.setPOLICY_NUMBER(StringUtils.hasLength(personalInsuranceRequestBean.getPolicyNo()) ? personalInsuranceRequestBean.getPolicyNo() : "");
		personalInsuranceBasicInfo.setPOLICY_STARTDATE(StringUtils.hasLength(personalInsuranceRequestBean.getPolicyStartDate()) ? personalInsuranceRequestBean.getPolicyStartDate() : "");
		personalInsuranceBasicInfo.setPREMIUM_AMOUNT(StringUtils.hasLength(personalInsuranceRequestBean.getPremiumAmount()) ? personalInsuranceRequestBean.getPremiumAmount() : "");
		personalInsuranceBasicInfo.setPROSPECT_CODE(StringUtils.hasLength(disbursement.getProspectcode()) ? disbursement.getProspectcode() : "");
		personalInsuranceBasicInfo.setST_ON_PREMIUM_AMOUNT(StringUtils.hasLength(personalInsuranceRequestBean.getPremiumAmountServiceTax()) ? personalInsuranceRequestBean.getPremiumAmountServiceTax() : "");
		personalInsuranceBasicInfo.setBAL_PREMIUM_AMT(StringUtils.hasLength(personalInsuranceRequestBean.getBalPremiumAmount()) ? personalInsuranceRequestBean.getBalPremiumAmount() : "");

		QmRelation qmRelation = null;
		if (null != personalInsuranceRequestBean.getNomineeRelationship()
				&& null != personalInsuranceRequestBean.getNomineeRelationship().getCode()){
			qmRelation = qmRelationRepository.findByLoscodeAndIsactive(personalInsuranceRequestBean.getNomineeRelationship().getCode(), VridhiIntegrationConstant.ISACTIVE);
			nullObjectCheck(qmRelation,
					"Mapping not found for nominee relationship code - " + personalInsuranceRequestBean.getNomineeRelationship().getCode(),
					HttpStatus.INTERNAL_SERVER_ERROR);
	}else if(!CollectionUtils.isEmpty(insuranceDetails.getInsuranceNomineeDetails())
				&& null != insuranceDetails.getInsuranceNomineeDetails().get(0)
				&& null != insuranceDetails.getInsuranceNomineeDetails().get(0).getNomineerelationship()){
			qmRelation = qmRelationRepository.findByLoscodeAndIsactive(insuranceDetails.getInsuranceNomineeDetails().get(0).getNomineerelationship(), VridhiIntegrationConstant.ISACTIVE);
			nullObjectCheck(qmRelation,
					"Mapping not found for nominee relationship code - " + insuranceDetails.getInsuranceNomineeDetails().get(0).getNomineerelationship(),
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
		personalInsuranceBasicInfo.setNOMINEE_RELATIONSHIP(qmRelation.getLmskey());
		
		QmInsurancePaymentOption qmInsurancePaymentOption = qmInsurancePaymentOptionRepository.findByLoscodeAndIsactive(personalInsuranceRequestBean.getPaymentOption().getCode(), VridhiIntegrationConstant.ISACTIVE);
		nullObjectCheck(qmInsurancePaymentOption,
				"Mapping not found for payment option code - " + personalInsuranceRequestBean.getPaymentOption().getCode(),
				HttpStatus.INTERNAL_SERVER_ERROR);
		personalInsuranceBasicInfo.setPAYMENT_OPTION(qmInsurancePaymentOption.getLmskey());
		
		QmInsuranceCompany qmInsuranceCompany  = qmInsuranceCompanyRepository.findByLoscodeAndIsactive(personalInsuranceRequestBean.getCompanyName().getCode(), VridhiIntegrationConstant.ISACTIVE);
		nullObjectCheck(qmInsuranceCompany,
				"Mapping not found for company name code - " + personalInsuranceRequestBean.getCompanyName().getCode(),
				HttpStatus.INTERNAL_SERVER_ERROR);
		personalInsuranceBasicInfo.setCOMPANY_NAME(qmInsuranceCompany.getLmskey());
		
		QmInsuranceType qmInsuranceType = qmInsuranceTypeRepository.findByLoscodeAndIsactive(personalInsuranceRequestBean.getInsuranceType().getCode(), VridhiIntegrationConstant.ISACTIVE);
		nullObjectCheck(qmInsuranceType,
				"Mapping not found for insurance type code - " + personalInsuranceRequestBean.getInsuranceType().getCode(),
				HttpStatus.INTERNAL_SERVER_ERROR);
		
		personalInsuranceBasicInfo.setINSURANCE_TYPE(qmInsuranceType.getLmskey());
		
		personalInsuranceAPIRequest.setBASICINFO(personalInsuranceBasicInfo);
		
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Exiting mapPersonalInsuranceBasicInfo() method with application Id - " + disbursement.getApplicationkey());
	}

	@Override
	public CustomerSwapResponseBean customerSwap(String applicationId, CustomerSwapRequestBean customerSwapRequestBean,
			HttpHeaders httpHeaders) {
		Date requestDatetime = new Date();
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Entered - customerSwap() method for request - " + customerSwapRequestBean+" and application id - "+applicationId);

		Disbursement disbursement = null;
		Gson gson = new Gson();
		CustomerSwapApiRequestBean customerSwapApiRequestBean = new CustomerSwapApiRequestBean();
		CustomerSwapBasicInfoBean customerSwapBasicInfoBean = new CustomerSwapBasicInfoBean();
		CustomerSwapApiResponseBean customerSwapApiResponseBean = null;
		String customerSwapRequestJson = null;
		String customerSwapResponseJson = null;
		CustomerSwapResponseBean customerSwapResponseBean = new CustomerSwapResponseBean();

		try {

			disbursement = disbursementRepository.findByApplicationkeyAndIsactive(Long.valueOf(applicationId),
					VridhiIntegrationConstant.ISACTIVE);

			if (null == disbursement || !StringUtils.hasLength(disbursement.getProspectcode())
					|| disbursement.getProspectcode().equalsIgnoreCase(VridhiIntegrationConstant.NULL)) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"Disbursement record for given Application Id does not exist for applicationkey / Prospect Code is Empty:- "
								+ applicationId);

				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
						new ErrorBean(HttpStatus.NOT_FOUND.toString(),
								"Disbursement record for given Application Id does not exist for applicationkey / Prospect Code is Empty :- "
										+ applicationId));
			}

			mapCustomerSwapApiRequestBean(customerSwapRequestBean, disbursement, customerSwapApiRequestBean, customerSwapBasicInfoBean);

			customerSwapRequestJson = gson.toJson(customerSwapApiRequestBean);
			customerSwapResponseJson = lmsApiHelper.callLmsApi(customerSwapRequestJson, customerSwapUrl);
			customerSwapApiResponseBean = gson.fromJson(customerSwapResponseJson, CustomerSwapApiResponseBean.class);

			saveInMongo(applicationId, customerSwapApiRequestBean, customerSwapApiResponseBean, null,
					VridhiIntegrationConstant.CUSTOMER_SWAP_API,null, customerSwapUrl, requestDatetime);

			saveCustomerSwapDisbursementStage(disbursement, customerSwapApiRequestBean, customerSwapApiResponseBean,
					customerSwapRequestBean);

			mapCustomerSwapResponseBean(customerSwapApiResponseBean, customerSwapResponseBean);
		} catch (VridhiIntegrationServiceException e) {
			throw e;
		} catch (Exception e) {
			if (StringUtils.hasLength(customerSwapResponseJson)) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"customerSwap() - Saving error response in mongo, applicationId - " + applicationId
								+ ", errorResponse - " + customerSwapResponseJson);
				saveInMongo(applicationId, customerSwapApiRequestBean, customerSwapApiResponseBean,
						customerSwapResponseJson, VridhiIntegrationConstant.CUSTOMER_SWAP_API,null, customerSwapUrl, requestDatetime);
			}
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Failed to Swap customer for application Id - " + applicationId + ", exception : " + e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"Failed to Swap customer for application Id - " + applicationId + ", exception : " + e.getMessage()));

		}

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Exiting - customerSwap() method for response - " + customerSwapResponseBean+" and application id - "+applicationId);
		return customerSwapResponseBean;
	}

	private void mapCustomerSwapResponseBean(CustomerSwapApiResponseBean customerSwapApiResponseBean,
			CustomerSwapResponseBean customerSwapResponseBean) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside mapCustomerSwapResponseBean()");

		customerSwapResponseBean.setMessage(customerSwapApiResponseBean.getMESSAGE());
		customerSwapResponseBean.setNewApplicantCode(customerSwapApiResponseBean.getNEW_APPLICANT_CODE());
		customerSwapResponseBean.setOldApplicantCode(customerSwapApiResponseBean.getOLD_APPLICANT_CODE());
		customerSwapResponseBean.setProspectCode(customerSwapApiResponseBean.getPROSPECT_CODE());
		customerSwapResponseBean.setStatus(customerSwapApiResponseBean.getSTATUS());

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Exiting mapCustomerSwapResponseBean()");
	}

	private void saveCustomerSwapDisbursementStage(Disbursement disbursement,
												   CustomerSwapApiRequestBean customerSwapApiRequestBean,
												   CustomerSwapApiResponseBean customerSwapApiResponseBean, CustomerSwapRequestBean customerSwapRequestBean) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside saveCustomerSwapDisbursementStage()");

		List<DisbursementStage> existingdisbursementStageList = disbursementStageRepository
				.findByDisbursementkeyAndApinameAndIsactive(disbursement.getDisbursementkey(),
						VridhiIntegrationConstant.CUSTOMER_SWAP_API, VridhiIntegrationConstant.ISACTIVE);

		if (!CollectionUtils.isEmpty(existingdisbursementStageList)) {
			for (DisbursementStage existingdisbursementStage : existingdisbursementStageList) {
				existingdisbursementStage.setIsactive(VridhiIntegrationConstant.INACTIVE);
				existingdisbursementStage.setLstupdateby(VridhiIntegrationConstant.SYSTEM);
				existingdisbursementStage.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
				disbursementStageRepository.saveAndFlush(existingdisbursementStage);
			}
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Exisiting disbursement Stage details marked inactive for disbursementKey :- "
							+ disbursement.getDisbursementkey());
		}

		DisbursementStage disbursementStage = new DisbursementStage();
		disbursementStage.setApiname(VridhiIntegrationConstant.CUSTOMER_SWAP_API);
		disbursementStage.setDisbursementkey(disbursement.getDisbursementkey());
		disbursementStage.setStatus(customerSwapApiResponseBean.getSTATUS());
		disbursementStage.setStatusmessage(customerSwapApiResponseBean.getMESSAGE());
		disbursementStage.setReferenceid(customerSwapApiRequestBean.getAUTHENTICATION().getUNIQUE_REQUEST_ID());
		disbursementStage.setProspectid(customerSwapApiResponseBean.getPROSPECT_CODE());
		disbursementStage.setStage(customerSwapRequestBean.getStage());

		disbursementStage.setIsactive(VridhiIntegrationConstant.ISACTIVE);
		disbursementStage.setCreatedby(VridhiIntegrationConstant.SYSTEM);
		disbursementStage.setCreateddt(new Timestamp(System.currentTimeMillis()));
		disbursementStage.setLstupdateby(VridhiIntegrationConstant.SYSTEM);
		disbursementStage.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
		disbursementStageRepository.save(disbursementStage);

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Exiting saveCustomerSwapDisbursementStage()");
	}

	private void mapCustomerSwapApiRequestBean(CustomerSwapRequestBean customerSwapRequestBean,
											   Disbursement disbursement, CustomerSwapApiRequestBean customerSwapApiRequestBean,
											   CustomerSwapBasicInfoBean customerSwapBasicInfoBean) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside mapCustomerSwapApiRequestBean()");

		AuthenticationBean authenticationBean = mapAuthenticationBean();
		if (null != customerSwapRequestBean.getLocationInfo()) {
			mapLocationInfo(authenticationBean, customerSwapRequestBean.getLocationInfo());
		}
		customerSwapApiRequestBean.setAUTHENTICATION(authenticationBean);

		customerSwapBasicInfoBean.setNEW_APPLICANT_CODE(customerSwapRequestBean.getNewCustomerId());
		customerSwapBasicInfoBean.setOLD_APPLICANT_CODE(customerSwapRequestBean.getOldCustomerId());
		customerSwapBasicInfoBean.setPROSPECT_CODE(disbursement.getProspectcode());

		customerSwapApiRequestBean.setBASICINFO(customerSwapBasicInfoBean);

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Exiting mapCustomerSwapApiRequestBean()");
	}

	private void mapLocationInfo(AuthenticationBean authenticationBean, LocationInfo locationInfo) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside mapLocationInfo() authenticationBean : "+authenticationBean+" locationInfo : "+locationInfo);
		authenticationBean.setIPADDRESS(locationInfo.getIpAddress());
		authenticationBean.setLATITUDE(locationInfo.getLatitude());
		authenticationBean.setLONGITUDE(locationInfo.getLongitude());
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Exiting mapLocationInfo() authenticationBean : "+authenticationBean);
	}

	@Override
	public CustomerDetailsResponseBean getCustomerDetails(String applicationId,CustomerDetailsRequestBean customerDetailsRequestBean, HttpHeaders httpHeaders) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Entered - getCustomerDetails() method for request - " + customerDetailsRequestBean+" and application id - "+applicationId);
		Date requestDatetime = new Date();
		CustomerDetailsResponseBean customerDetailsResponseBean = new CustomerDetailsResponseBean();
		Gson gson = new Gson();
		Disbursement disbursement = null;
		String customerDetailsRequestJson = null;
		String customerDetailsResponseJson = null;
		CustomerDetailsApiResponse customerDetailsApiResponse = new CustomerDetailsApiResponse();
		CustomerDetailsApiRequest customerDetailsApiRequest = new CustomerDetailsApiRequest();

		try {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Fetching disbursement record for applicationId : " + applicationId);
			disbursement = disbursementRepository.findByApplicationkeyAndIsactive(Long.valueOf(applicationId),
					VridhiIntegrationConstant.ISACTIVE);

			if (null == disbursement || !StringUtils.hasLength(disbursement.getProspectcode())
					|| disbursement.getProspectcode().equalsIgnoreCase(VridhiIntegrationConstant.NULL)) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"Disbursement record for given Application Id does not exist for applicationkey / Prospect Code is Empty:- "
								+ applicationId);

				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
						new ErrorBean(HttpStatus.NOT_FOUND.toString(),
								"Disbursement record for given Application Id does not exist for applicationkey / Prospect Code is Empty :- "
										+ applicationId));
			}
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Disbursement record fetched for applicationId : " + applicationId);

			mapCustomerDetailsApiRequest(customerDetailsRequestBean, customerDetailsApiRequest);

			customerDetailsRequestJson = gson.toJson(customerDetailsApiRequest);
			customerDetailsResponseJson = lmsApiHelper.callLmsApi(customerDetailsRequestJson, customerDetailsUrl);
			customerDetailsApiResponse = gson.fromJson(customerDetailsResponseJson, CustomerDetailsApiResponse.class);

			saveInMongo(applicationId, customerDetailsApiRequest, customerDetailsApiResponse, null,
					VridhiIntegrationConstant.CUSTOMER_DETAILS_API,null, customerDetailsUrl, requestDatetime);

			saveCustomerDetailsDisbursementStage(customerDetailsRequestBean, disbursement, customerDetailsApiResponse,
					customerDetailsApiRequest);

			mapCustomerDetailsResponseBean(customerDetailsResponseBean, customerDetailsApiResponse);

		} catch (VridhiIntegrationServiceException e) {
			throw e;
		} catch (Exception e) {
			if (StringUtils.hasLength(customerDetailsResponseJson)) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"getCustomerDetails() - Saving error response in mongo, applicationId - " + applicationId
								+ ", errorResponse - " + customerDetailsResponseJson);
				saveInMongo(applicationId, customerDetailsApiRequest, customerDetailsApiResponse,
						customerDetailsResponseJson, VridhiIntegrationConstant.CUSTOMER_SWAP_API,null, customerSwapUrl, requestDatetime);
			}
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Failed to fetch customer details for application Id - " + applicationId + ", exception : " + e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"Failed to fetch customer details for application Id - " + applicationId + ", exception : " + e.getMessage()));

		}

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Exiting - getCustomerDetails() method for response - " + customerDetailsResponseBean+" and application id - "+applicationId);

		return customerDetailsResponseBean;
	}

	private void saveCustomerDetailsDisbursementStage(CustomerDetailsRequestBean customerDetailsRequestBean,
			Disbursement disbursement, CustomerDetailsApiResponse customerDetailsApiResponse,
			CustomerDetailsApiRequest customerDetailsApiRequest) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside saveCustomerDetailsDisbursementStage()");

		DisbursementStage disbursementStage = new DisbursementStage();
		disbursementStage.setApiname(VridhiIntegrationConstant.CUSTOMER_DETAILS_API);
		disbursementStage.setDisbursementkey(disbursement.getDisbursementkey());
		disbursementStage.setStatus(customerDetailsApiResponse.getSTATUS());
		disbursementStage.setStatusmessage(customerDetailsApiResponse.getMESSAGE());
		disbursementStage.setReferenceid(customerDetailsApiRequest.getAUTHENTICATION().getUNIQUE_REQUEST_ID());
		disbursementStage.setStage(customerDetailsRequestBean.getStage());

		disbursementStage.setIsactive(VridhiIntegrationConstant.ISACTIVE);
		disbursementStage.setCreatedby(VridhiIntegrationConstant.SYSTEM);
		disbursementStage.setCreateddt(new Timestamp(System.currentTimeMillis()));
		disbursementStage.setLstupdateby(VridhiIntegrationConstant.SYSTEM);
		disbursementStage.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
		disbursementStageRepository.save(disbursementStage);

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Exiting saveCustomerDetailsDisbursementStage()");
	}

	private void mapCustomerDetailsResponseBean(CustomerDetailsResponseBean customerDetailsResponseBean,
												CustomerDetailsApiResponse customerDetailsApiResponse) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside mapCustomerDetailsResponseBean()");

		customerDetailsResponseBean.setMessage(customerDetailsApiResponse.getMESSAGE());

		List<CustomerPersonalInfo> customerPersonalInfoList = mapCustomerPersonalInfo(customerDetailsApiResponse);
		customerDetailsResponseBean.setPersonalInfo(customerPersonalInfoList);

		List<CustomerDetailsApiAddress> offAddressListResp = customerDetailsApiResponse.getOFF_ADDRESS();
		if (null != offAddressListResp) {
			List<CustomerAddress> customerOfficeAddressList = new ArrayList<>();
			mapCustomerAddress(offAddressListResp, customerOfficeAddressList);
			customerDetailsResponseBean.setOffAddress(customerOfficeAddressList);
		}

		List<CustomerDetailsApiAddress> perAddressListResp = customerDetailsApiResponse.getPER_ADDRESS();
		if (null != perAddressListResp) {
			List<CustomerAddress> customerPermanentAddressList = new ArrayList<>();
			mapCustomerAddress(perAddressListResp, customerPermanentAddressList);
			customerDetailsResponseBean.setPerAddress(customerPermanentAddressList);
		}

		List<CustomerDetailsApiAddress> resAddressListResp = customerDetailsApiResponse.getRES_ADDRESS();
		if (null != resAddressListResp) {
			List<CustomerAddress> customerResAddressList = new ArrayList<>();
			mapCustomerAddress(resAddressListResp, customerResAddressList);
			customerDetailsResponseBean.setResAddress(customerResAddressList);

		}

		customerDetailsResponseBean.setStatus(customerDetailsApiResponse.getSTATUS());

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Exiting mapCustomerDetailsResponseBean()");
	}

	private void mapCustomerAddress(List<CustomerDetailsApiAddress> offAddressListResp,
									List<CustomerAddress> customerAddressList) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside mapCustomerAddress()");

		if (!CollectionUtils.isEmpty(offAddressListResp)) {
			offAddressListResp.forEach(customerDetailsApiAddress -> {
				CustomerAddress customerAddress = new CustomerAddress();

				customerAddress.setActive(customerDetailsApiAddress.getACTIVE());
				customerAddress.setAddressId(customerDetailsApiAddress.getADDRESSID());
				customerAddress.setAddressType(customerDetailsApiAddress.getADDRESSTYPE());
				customerAddress.setApplicantId(customerDetailsApiAddress.getAPPLICANTID());
				customerAddress.setApplicantType(customerDetailsApiAddress.getAPPLICANTTYPE());
				customerAddress.setBuildingName(customerDetailsApiAddress.getBUILDINGNAME());
				customerAddress.setCity(customerDetailsApiAddress.getCITY());
				customerAddress.setCityName(customerDetailsApiAddress.getCITYNAME());
				customerAddress.setCreateDate(customerDetailsApiAddress.getCREATE_DATE());
				customerAddress.setCreatedBy(customerDetailsApiAddress.getCREATEDBY());
				customerAddress.setCreatedDateTime(customerDetailsApiAddress.getCREATED_DATETIME());
				customerAddress.setDestinationAddress(customerDetailsApiAddress.getDESTINATION_ADDRESS());
				customerAddress.setEmail(customerDetailsApiAddress.getEMAIL());
				customerAddress.setFlatNo(customerDetailsApiAddress.getFLATNO());
				customerAddress.setFloorNo(customerDetailsApiAddress.getFLOORNO());
				customerAddress.setLandmark(customerDetailsApiAddress.getLANDMARK());
				customerAddress.setLocality(customerDetailsApiAddress.getLOCALITY());
				customerAddress.setMailingAddress(customerDetailsApiAddress.getMAILINGADDRESS());
				customerAddress.setMobile(customerDetailsApiAddress.getMOBILE());
				customerAddress.setNoOfMonths(customerDetailsApiAddress.getNOOFMONTHS());
				customerAddress.setNoOfYears(customerDetailsApiAddress.getNOOFYEARS());
				customerAddress.setOwnership(customerDetailsApiAddress.getOWNERSHIP());
				customerAddress.setPincode(customerDetailsApiAddress.getPINCODE());
				customerAddress.setState(customerDetailsApiAddress.getSTATE());
				customerAddress.setStateName(customerDetailsApiAddress.getSTATENAME());
				customerAddress.setUpdateDate(customerDetailsApiAddress.getUPDATE_DATE());
				customerAddress.setZipcode(customerDetailsApiAddress.getZIPCODE());

				customerAddressList.add(customerAddress);
			});
		}
		
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Exiting mapCustomerAddress()");
	}

	private List<CustomerPersonalInfo> mapCustomerPersonalInfo(CustomerDetailsApiResponse customerDetailsApiResponse) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside mapCustomerPersonalInfo()");

		List<CustomerPersonalInfo> customerPersonalInfoList = new ArrayList<>();
		List<CustomerDetailsApiPersonalInfo> customerDetailsApiPersonalInfoList = customerDetailsApiResponse
				.getPERSONALINFO();

		if (!CollectionUtils.isEmpty(customerDetailsApiPersonalInfoList)) {
			customerDetailsApiPersonalInfoList.forEach(customerDetailsApiPersonalInfo -> {
				CustomerPersonalInfo customerPersonalInfo = new CustomerPersonalInfo();
				customerPersonalInfo.setAadhaarAsKyc(customerDetailsApiPersonalInfo.getAADHAAR_AS_KYC());
				customerPersonalInfo.setActive(customerDetailsApiPersonalInfo.getACTIVE());
				customerPersonalInfo.setAppAgeMonth(customerDetailsApiPersonalInfo.getAPP_AGE_MONTH());
				customerPersonalInfo.setApplicantAge(customerDetailsApiPersonalInfo.getAPPLICANT_AGE());
				customerPersonalInfo.setApplicantCode(customerDetailsApiPersonalInfo.getAPPLICANTCODE());
				customerPersonalInfo.setApplicantId(customerDetailsApiPersonalInfo.getAPPLICANTID());
				customerPersonalInfo.setApplicantType(customerDetailsApiPersonalInfo.getAPPLICANTTYPE());
				customerPersonalInfo.setClusterVal(customerDetailsApiPersonalInfo.getCLUSTER_VAL());
				customerPersonalInfo.setConstitution(customerDetailsApiPersonalInfo.getCONSTITUTION());
				customerPersonalInfo.setCreateDate(customerDetailsApiPersonalInfo.getCREATE_DATE());
				customerPersonalInfo.setCreatedBy(customerDetailsApiPersonalInfo.getCREATEDBY());
				customerPersonalInfo.setCreatedDateTime(customerDetailsApiPersonalInfo.getCREATED_DATETIME());
				customerPersonalInfo.setCustomerEntityType(customerDetailsApiPersonalInfo.getCUSTOMER_ENTITYTYPE());
				customerPersonalInfo.setDob(customerDetailsApiPersonalInfo.getDOB());
				customerPersonalInfo.setDrivingLicenseNo(customerDetailsApiPersonalInfo.getDRIVINGLICENSENO());
				customerPersonalInfo.setEduQualification(customerDetailsApiPersonalInfo.getEDUQUALIFICATION());
				customerPersonalInfo.setFatherFirstName(customerDetailsApiPersonalInfo.getFATHERFNAME());
				customerPersonalInfo.setFatherLastName(customerDetailsApiPersonalInfo.getFATHERLNAME());
				customerPersonalInfo.setFirstName(customerDetailsApiPersonalInfo.getFNAME());
				customerPersonalInfo.setGender(customerDetailsApiPersonalInfo.getGENDER());
				customerPersonalInfo.setHighestQualification(customerDetailsApiPersonalInfo.getHIGHESTQUALIFICATION());
				customerPersonalInfo.setIndustry(customerDetailsApiPersonalInfo.getINDUSTRY());
				customerPersonalInfo.setIndustryName(customerDetailsApiPersonalInfo.getINDUSTRY_NAME());
				customerPersonalInfo.setLastName(customerDetailsApiPersonalInfo.getLNAME());
				customerPersonalInfo.setLegalFormType(customerDetailsApiPersonalInfo.getLEGAL_FORM_TYPE());
				customerPersonalInfo.setLocationCategory(customerDetailsApiPersonalInfo.getLOCATIONCATEGORY());
				customerPersonalInfo.setMartialStatus(customerDetailsApiPersonalInfo.getMARTIALSTATUS());
				customerPersonalInfo.setMiddleName(customerDetailsApiPersonalInfo.getMNAME());
				customerPersonalInfo.setNoOfDependants(customerDetailsApiPersonalInfo.getNOOFDEPENDENTS());
				customerPersonalInfo.setPanNo(customerDetailsApiPersonalInfo.getPANNO());
				customerPersonalInfo.setPassportNo(customerDetailsApiPersonalInfo.getPASSPORTNO());
				customerPersonalInfo.setRelation(customerDetailsApiPersonalInfo.getRELATION());
				customerPersonalInfo.setTitle(customerDetailsApiPersonalInfo.getTITLE());
				customerPersonalInfo.setTypeOfBus(customerDetailsApiPersonalInfo.getTYPE_OF_BUS());
				customerPersonalInfo.setUpdateDate(customerDetailsApiPersonalInfo.getUPDATE_DATE());
				customerPersonalInfoList.add(customerPersonalInfo);
			});
		}
		
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Exiting mapCustomerPersonalInfo()");
		return customerPersonalInfoList;
	}

	private void mapCustomerDetailsApiRequest(CustomerDetailsRequestBean customerDetailsRequestBean,
											  CustomerDetailsApiRequest customerDetailsApiRequest) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside mapCustomerDetailsApiRequest()");

		AuthenticationBean authenticationBean = mapAuthenticationBean();
		if (null != customerDetailsRequestBean.getLocationInfo()) {
			mapLocationInfo(authenticationBean, customerDetailsRequestBean.getLocationInfo());
		}
		customerDetailsApiRequest.setAUTHENTICATION(authenticationBean);
		CustomerDetailsBasicInfo customerDetailsBasicInfo = new CustomerDetailsBasicInfo();
		customerDetailsBasicInfo.setAPPLICANTCODE(customerDetailsRequestBean.getCustomerId());
		customerDetailsBasicInfo.setPROSPECT_ID("");
		customerDetailsApiRequest.setBASICINFO(customerDetailsBasicInfo);

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Exiting mapCustomerDetailsApiRequest()");
	}

	@Override
	public PersonalInsuranceResponseBean savePersonalInsuranceInfo(PersonalInsuranceRequestBean personalInsuranceRequestBean, String applicationId,
																   HttpHeaders httpheaders) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Started savePersonalInsuranceInfo method, applicationId : "
				+ applicationId + ", request : " + personalInsuranceRequestBean);
		Date requestDatetime = new Date();
		List<PersonalInsuranceResponseBean> personalInsuranceResponseBeanList = new ArrayList<>();
		PersonalInsuranceAPIRequest personalInsuranceAPIRequest = new PersonalInsuranceAPIRequest();
		PersonalInsuranceAPIResponse personalInsuranceAPIResponse = new PersonalInsuranceAPIResponse();
		List<PersonalInsuranceResponseDetails> personalInsuranceResponseDetailsList = new ArrayList<>();
		PersonalInsuranceResponseBean personalInsuranceResponseBean = new PersonalInsuranceResponseBean();
		String personalInsuranceResponse = "";
		List<DisbursementStage> disbursementStageList = null;
		List<ExternalApiMongodata> insuranceMongoDataList = null;
		InsuranceDetails insuranceDetails = null;
		boolean existingSuccessPIFlag =false;
		Gson gson = new Gson();
		
		try {
			LmsBusinessDate lmsBusinessDate = lmsBusinessDateRepository
					.findByIsactive(VridhiIntegrationConstant.ISACTIVE);
			if (!lmsBusinessDate.getLmsblockedflag()) {
				Disbursement disbursement = disbursementRepository.findByApplicationkeyAndIsactive(
						Long.valueOf(applicationId), VridhiIntegrationConstant.ISACTIVE);

				if (null == disbursement || !StringUtils.hasLength(disbursement.getProspectcode())
						|| disbursement.getProspectcode().equals(VridhiIntegrationConstant.NULL)) {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							"Disbursement record for given Application Id does not exist for applicationkey / Prospect Code is Empty:- "
									+ applicationId);
					throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
							new ErrorBean(HttpStatus.NOT_FOUND.toString(),
									"Disbursement record for given Application Id does not exist for applicationkey / Prospect Code is Empty :- "
											+ applicationId));
				}
				
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"savePersonalInsuranceInfo() - Fetching existing record for Pre-Disbursal for disbursementkey : "
								+ disbursement.getDisbursementkey());
				disbursementStageList = disbursementStageRepository.findByDisbursementkeyAndApinameAndStatusAndIsactive(
						disbursement.getDisbursementkey(), VridhiIntegrationConstant.PRE_DISBURSAL_API, VridhiIntegrationConstant.S,
						VridhiIntegrationConstant.ISACTIVE);

				insuranceDetails = insuranceDetailsRepository.findByInsurancedetkey(Long.valueOf(personalInsuranceRequestBean.getLosInsuranceId()));
				
				if (CollectionUtils.isEmpty(disbursementStageList)) {
					logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
							"savePersonalInsuranceInfo() - Fetching Personal insurance API from mongo, applicationId : "
									+ applicationId + ", insurance ID : "
									+ personalInsuranceRequestBean.getLosInsuranceId());
					insuranceMongoDataList = mongoDBRepository.fetchObjectByApplicationIdAndLosIdentifierAndLmsApiName(
							vridhiDisbursementMongoTemplate, applicationId,
							VridhiIntegrationConstant.PERSONAL_INSURANCE_API,
							personalInsuranceRequestBean.getLosInsuranceId(), vridhiDisbursementCollectionName);
					if (!CollectionUtils.isEmpty(insuranceMongoDataList)) {
						logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
								"savePersonalInsuranceInfo() - Filtering Personal insurance API response mongo, applicationId : "
										+ applicationId + ", insurance ID : "
										+ personalInsuranceRequestBean.getLosInsuranceId());
						List<Object> insuranceLmsResponseList = insuranceMongoDataList.stream()
								.filter(insuranceMongoData -> null != insuranceMongoData
										&& null != insuranceMongoData.getResponse())
								.map(insuranceMongoData -> insuranceMongoData.getResponse())
								.collect(Collectors.toList());

						logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
								"savePersonalInsuranceInfo() - Mapping Personal insurance API response mongo, applicationId : "
										+ applicationId + ", insurance ID : "
										+ personalInsuranceRequestBean.getLosInsuranceId());
						List<PersonalInsuranceAPIResponse> responeList = Arrays
								.asList(gson.fromJson(gson.toJson(insuranceLmsResponseList).toString(),
										PersonalInsuranceAPIResponse[].class));

						logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
								"savePersonalInsuranceInfo() - Checking Success Personal insurance API response mongo, applicationId : "
										+ applicationId + ", insurance ID : "
										+ personalInsuranceRequestBean.getLosInsuranceId());
						existingSuccessPIFlag = responeList.stream().anyMatch(response -> {
							String status = null;
							if (response != null && StringUtils.hasLength(response.getSTATUS())) {
								status = response.getSTATUS();
							} else if (null != response && null != response.getErrorResponse() && StringUtils.hasLength(response.getErrorResponse().getMESSAGE())) {
								status = response.getErrorResponse().getMESSAGE();
							}
							logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "savePersonalInsuranceInfo() - Checking Success Personal insurance API Status : " + status);
							return StringUtils.hasLength(status) && status.equalsIgnoreCase(VridhiIntegrationConstant.S);
						});

					}

					if (!existingSuccessPIFlag || (null != insuranceDetails && !insuranceDetails.getSendtolms())) {

						logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
								"Disbursement record found for given application with disbursementkey :- "
										+ disbursement.getDisbursementkey());

						AuthenticationBean authenticationBean = mapAuthenticationBean();

						if (null != personalInsuranceRequestBean.getLocationInfo()) {
							authenticationBean
									.setIPADDRESS(personalInsuranceRequestBean.getLocationInfo().getIpAddress());
							authenticationBean
									.setLATITUDE(personalInsuranceRequestBean.getLocationInfo().getLatitude());
							authenticationBean
									.setLONGITUDE(personalInsuranceRequestBean.getLocationInfo().getLongitude());
						}

						personalInsuranceAPIRequest.setAUTHENTICATION(authenticationBean);

						mapPersonalInsuranceBasicInfo(personalInsuranceRequestBean, personalInsuranceAPIRequest,
								disbursement, insuranceDetails);

						String requestJson = gson.toJson(personalInsuranceAPIRequest);
						personalInsuranceResponse = lmsApiHelper.callLmsApi(requestJson, personalInsuranceUrl);
//						String personalInsurance = personalInsuranceResponse.replace("\"\"", "[]");
						if (StringUtils.hasLength(personalInsuranceResponse)) {
							personalInsuranceAPIResponse = gson.fromJson(personalInsuranceResponse,
									PersonalInsuranceAPIResponse.class);
							personalInsuranceResponseBean.setStatus(personalInsuranceAPIResponse.getSTATUS());
							personalInsuranceResponseBean.setMessage(personalInsuranceAPIResponse.getMESSAGE());
							mapPersonalInsuranceResponse(personalInsuranceResponseDetailsList,
									personalInsuranceAPIResponse, personalInsuranceRequestBean,
									Long.valueOf(applicationId));
							personalInsuranceResponseBean
									.setPersonalInsuranceDetails(personalInsuranceResponseDetailsList);
							personalInsuranceResponseBeanList.add(personalInsuranceResponseBean);
							if (null != insuranceDetails && personalInsuranceAPIResponse.getSTATUS().equalsIgnoreCase(VridhiIntegrationConstant.S)) {
								if (!CollectionUtils.isEmpty(personalInsuranceAPIResponse.getINSURANCE_DETAILS())  && insuranceDetails.getIsactive().equals(1) && !StringUtils.hasLength(insuranceDetails.getLmsreceiptnumber())) {
									int size = personalInsuranceAPIResponse.getINSURANCE_DETAILS().size();
									insuranceDetails.setLmsreceiptnumber(String.valueOf(personalInsuranceAPIResponse.getINSURANCE_DETAILS().get(size-1).getPERSONAL_INS_ID()));
								}
								insuranceDetails.setSendtolms(true);
								insuranceDetails.setLstupdateby(customDefaultHeaders.getUserKey());
								insuranceDetails.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
								insuranceDetailsRepository.save(insuranceDetails);
							}
							saveInMongo(applicationId, personalInsuranceAPIRequest, personalInsuranceAPIResponse, null,
									VridhiIntegrationConstant.PERSONAL_INSURANCE_API,
									personalInsuranceRequestBean.getLosInsuranceId(), personalInsuranceUrl, requestDatetime);
							savePersonalInsuranceDetails(authenticationBean, disbursement, personalInsuranceAPIResponse,
									personalInsuranceRequestBean);
						}
					}
				}

			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"EOD batch is InProgress, kindly try after sometime for application id - "+applicationId);
				throw new VridhiIntegrationServiceException(HttpStatus.PRECONDITION_FAILED,
						new ErrorBean(HttpStatus.PRECONDITION_FAILED.toString(),
								"EOD batch is InProgress, kindly try after sometime for application id - "+applicationId));
			}
		} catch (VridhiIntegrationServiceException ex) {
			throw ex;
		} catch (Exception e) {
			if (null != personalInsuranceAPIRequest && StringUtils.hasLength(personalInsuranceResponse)) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"savePersonalInsuranceInfo() - Saving error response in mongo, applicationId - " + applicationId
								+ ", errorResponse - " + personalInsuranceResponse);
				saveInMongo(applicationId, personalInsuranceAPIRequest, personalInsuranceAPIResponse,
						personalInsuranceResponse, VridhiIntegrationConstant.PERSONAL_INSURANCE_API, personalInsuranceRequestBean.getLosInsuranceId(),
						personalInsuranceUrl, requestDatetime);
			}
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Failed during call to personal insurance API for application Id - " + applicationId + ", exception : " + e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"Failed during call to personal insurance API for application Id - " + applicationId + ", exception : " + e.getMessage()));
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Ending savePersonalInsuranceInfo method, applicationId : "
				+ ", Response : " + personalInsuranceResponseBean);
		return personalInsuranceResponseBean;
	}

	@Override
	public AssetInsuranceResponseBean saveAssetInsuranceInfo(AssetInsuranceRequestBean assetInsuranceRequestBean, String applicationId,
															 HttpHeaders httpheaders) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Started saveAssetInsuranceInfo method, applicationID : "
				+ applicationId + ", Request : " + assetInsuranceRequestBean);
		Date requestDatetime = new Date();
		AssetInsuranceAPIRequest assetInsuranceAPIRequest = new AssetInsuranceAPIRequest();
		List<AssetInsuranceResponseBean> assetInsuranceResponseBeanList = new ArrayList<>();
		AssetInsuranceAPIResponse assetInsuranceAPIResponse = new AssetInsuranceAPIResponse();
		AssetInsuranceResponseBean assetInsuranceResponseBean = new AssetInsuranceResponseBean();
		String assetInsuranceResponse = "";
		List<DisbursementStage> disbursementStageList = null;
		List<ExternalApiMongodata> insuranceMongoDataList = null;
		InsuranceDetails insuranceDetails = null;
		boolean existingSuccessPIFlag =false;
		Gson gson = new Gson();
		try {
			LmsBusinessDate lmsBusinessDate = lmsBusinessDateRepository
					.findByIsactive(VridhiIntegrationConstant.ISACTIVE);
			if (!lmsBusinessDate.getLmsblockedflag()) {
				Disbursement disbursement = disbursementRepository.findByApplicationkeyAndIsactive(
						Long.valueOf(applicationId), VridhiIntegrationConstant.ISACTIVE);

				if (null == disbursement || !StringUtils.hasLength(disbursement.getProspectcode())
						|| disbursement.getProspectcode().equals(VridhiIntegrationConstant.NULL)) {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							"Disbursement record for given Application Id does not exist for applicationkey / Prospect Code is Empty :- "
									+ applicationId);
					throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
							new ErrorBean(HttpStatus.NOT_FOUND.toString(),
									"Disbursement record for given Application Id does not exist for applicationkey / Prospect Code is Empty:- "
											+ applicationId));
				}

				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"Disbursement record found for given application with disbursementkey :- "
								+ disbursement.getDisbursementkey());
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"saveAssetInsuranceInfo() - Fetching existing record for Pre-Disbursal for disbursementkey : "
								+ disbursement.getDisbursementkey());
				disbursementStageList = disbursementStageRepository.findByDisbursementkeyAndApinameAndStatusAndIsactive(
						disbursement.getDisbursementkey(), VridhiIntegrationConstant.PRE_DISBURSAL_API, VridhiIntegrationConstant.S,
						VridhiIntegrationConstant.ISACTIVE);
				insuranceDetails = insuranceDetailsRepository.findByInsurancedetkey(Long.valueOf(assetInsuranceRequestBean.getLosInsuranceId()));
				if (CollectionUtils.isEmpty(disbursementStageList)) {
					logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
							"saveAssetInsuranceInfo() - Fetching Personal insurance API from mongo, applicationId : "
									+ applicationId + ", insurance ID : "
									+ assetInsuranceRequestBean.getLosInsuranceId());
					insuranceMongoDataList = mongoDBRepository.fetchObjectByApplicationIdAndLosIdentifierAndLmsApiName(
							vridhiDisbursementMongoTemplate, applicationId,
							VridhiIntegrationConstant.ASSET_INSURANCE_API,
							assetInsuranceRequestBean.getLosInsuranceId(), vridhiDisbursementCollectionName);
					if (!CollectionUtils.isEmpty(insuranceMongoDataList)) {
						logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
								"saveAssetInsuranceInfo() - Filtering Personal insurance API response mongo, applicationId : "
										+ applicationId + ", insurance ID : "
										+ assetInsuranceRequestBean.getLosInsuranceId());
						List<Object> insuranceLmsResponseList = insuranceMongoDataList.stream()
								.filter(insuranceMongoData -> null != insuranceMongoData
										&& null != insuranceMongoData.getResponse())
								.map(insuranceMongoData -> insuranceMongoData.getResponse())
								.collect(Collectors.toList());

						logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
								"saveAssetInsuranceInfo() - Mapping Personal insurance API response mongo, applicationId : "
										+ applicationId + ", insurance ID : "
										+ assetInsuranceRequestBean.getLosInsuranceId());
						List<AssetInsuranceAPIResponse> responeList = Arrays.asList(gson.fromJson(
								gson.toJson(insuranceLmsResponseList).toString(), AssetInsuranceAPIResponse[].class));

						logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
								"saveAssetInsuranceInfo() - Checking Success Personal insurance API response mongo, applicationId : "
										+ applicationId + ", insurance ID : "
										+ assetInsuranceRequestBean.getLosInsuranceId());

						existingSuccessPIFlag = responeList.stream().anyMatch(response -> {
							String status = null;
							if (response != null && StringUtils.hasLength(response.getSTATUS())) {
								status = response.getSTATUS();
							} else if (null != response && null != response.getErrorResponse() && StringUtils.hasLength(response.getErrorResponse().getMESSAGE())) {
								status = response.getErrorResponse().getMESSAGE();
							}
							logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "saveAssetInsuranceInfo() - Checking Success Personal insurance API Status : " + status);
							return StringUtils.hasLength(status) && status.equalsIgnoreCase(VridhiIntegrationConstant.S);
						});
					}

					if (!existingSuccessPIFlag || (null != insuranceDetails && !insuranceDetails.getSendtolms())) {

						AuthenticationBean authenticationBean = mapAuthenticationBean();

						if (null != assetInsuranceRequestBean.getLocationInfo()) {
							authenticationBean.setIPADDRESS(assetInsuranceRequestBean.getLocationInfo().getIpAddress());
							authenticationBean.setLATITUDE(assetInsuranceRequestBean.getLocationInfo().getLatitude());
							authenticationBean.setLONGITUDE(assetInsuranceRequestBean.getLocationInfo().getLongitude());
						}
						assetInsuranceAPIRequest.setAUTHENTICATION(authenticationBean);

						mapAssetInsuranceBasicInfo(assetInsuranceRequestBean, assetInsuranceAPIRequest, disbursement, insuranceDetails);

						String requestJson = gson.toJson(assetInsuranceAPIRequest);
						assetInsuranceResponse = lmsApiHelper.callLmsApi(requestJson, assetInsuranceUrl);
//						String assetInsurance = assetInsuranceResponse.replace("\"\"", "[]");
						if (StringUtils.hasLength(assetInsuranceResponse)) {
							assetInsuranceAPIResponse = gson.fromJson(assetInsuranceResponse, AssetInsuranceAPIResponse.class);
							mapAssetInsuranceResponse(assetInsuranceResponseBean, assetInsuranceAPIResponse,
									applicationId);
							assetInsuranceResponseBeanList.add(assetInsuranceResponseBean);
							if (null != insuranceDetails && assetInsuranceAPIResponse.getSTATUS().equalsIgnoreCase(VridhiIntegrationConstant.S)) {
								if (!CollectionUtils.isEmpty(assetInsuranceAPIResponse.getASSET_INSURANCE_INFO())  && insuranceDetails.getIsactive().equals(1) && !StringUtils.hasLength(insuranceDetails.getLmsreceiptnumber())) {
									int size = assetInsuranceAPIResponse.getASSET_INSURANCE_INFO().size();
									insuranceDetails.setLmsreceiptnumber(String.valueOf(assetInsuranceAPIResponse.getASSET_INSURANCE_INFO().get(size-1).getINSURANCEID()));
								}
								insuranceDetails.setSendtolms(true);
								insuranceDetails.setLstupdateby(customDefaultHeaders.getUserKey());
								insuranceDetails.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
								insuranceDetailsRepository.save(insuranceDetails);
							}
							saveInMongo(applicationId, assetInsuranceAPIRequest, assetInsuranceAPIResponse, null,
									VridhiIntegrationConstant.ASSET_INSURANCE_API,
									assetInsuranceRequestBean.getLosInsuranceId(), assetInsuranceUrl, requestDatetime);
							saveAssetInsuranceDetails(authenticationBean, disbursement, assetInsuranceAPIResponse,
									assetInsuranceRequestBean);
						}
					}
				}

			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"EOD batch is InProgress, kindly try after sometime for application key - "+applicationId);
				throw new VridhiIntegrationServiceException(HttpStatus.PRECONDITION_FAILED,
						new ErrorBean(HttpStatus.PRECONDITION_FAILED.toString(),
								"EOD batch is InProgress, kindly try after sometime"));
			}
		} catch (VridhiIntegrationServiceException ex) {
			throw ex;
		} catch (Exception e) {
			if (null != assetInsuranceAPIRequest && StringUtils.hasLength(assetInsuranceResponse)) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"saveAssetInsuranceInfo() - Saving error response in mongo, applicationId - " + applicationId
								+ ", errorResponse - " + assetInsuranceResponse);
				saveInMongo(applicationId, assetInsuranceAPIRequest, assetInsuranceAPIResponse, assetInsuranceResponse,
						VridhiIntegrationConstant.ASSET_INSURANCE_API,assetInsuranceRequestBean.getLosInsuranceId(), assetInsuranceUrl, requestDatetime);
			}
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Failed during call to asset insurance API for application Id - " + applicationId+ ", exception : " + e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"Failed during call to asset insurance API for application Id - " + applicationId+ ", exception : " + e.getMessage()));
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Ending saveAssetInsuranceInfo method, applicationID : "
				+ applicationId + ", Response : " + assetInsuranceResponseBean);
		return assetInsuranceResponseBean;
	}
	
	private void mapAssetInsuranceBasicInfo(AssetInsuranceRequestBean assetInsuranceRequestBean,
			AssetInsuranceAPIRequest assetInsuranceAPIRequest, Disbursement disbursement, InsuranceDetails insuranceDetails) {

		AssetInsuranceBasicInfo assetInsuranceBasicInfo = new AssetInsuranceBasicInfo();
		assetInsuranceBasicInfo.setASSET_INSURANCE_ID((null != insuranceDetails && StringUtils.hasLength(insuranceDetails.getLmsreceiptnumber())) ? insuranceDetails.getLmsreceiptnumber() : "");
		assetInsuranceBasicInfo.setASSET_CODE(StringUtils.hasLength(assetInsuranceRequestBean.getAssetCode()) ? assetInsuranceRequestBean.getAssetCode() : "");
		assetInsuranceBasicInfo.setDELETE_FLAG((null != insuranceDetails && insuranceDetails.getIsactive().equals(0)) ? "D" : "");
		assetInsuranceBasicInfo.setINSURANCE_TENOR(StringUtils.hasLength(assetInsuranceRequestBean.getInsuranceTenor()) ? assetInsuranceRequestBean.getInsuranceTenor(): "");
		assetInsuranceBasicInfo.setINSURED_AMOUNT(StringUtils.hasLength(assetInsuranceRequestBean.getInsuredAmount()) ? assetInsuranceRequestBean.getInsuredAmount() : "");
		assetInsuranceBasicInfo.setNOMINEE_NAME(StringUtils.hasLength(assetInsuranceRequestBean.getNomineeName()) ? assetInsuranceRequestBean.getNomineeName() : "");
		assetInsuranceBasicInfo.setPOLICY_ENDDATE(StringUtils.hasLength(assetInsuranceRequestBean.getPolicyEndDate()) ? assetInsuranceRequestBean.getPolicyEndDate() : "");
		assetInsuranceBasicInfo.setPOLICY_NAME(StringUtils.hasLength(assetInsuranceRequestBean.getPolicyName()) ? assetInsuranceRequestBean.getPolicyName() : "");
		assetInsuranceBasicInfo.setPOLICY_NUMBER(StringUtils.hasLength(assetInsuranceRequestBean.getPolicyNo()) ? assetInsuranceRequestBean.getPolicyNo() : "");
		assetInsuranceBasicInfo.setPOLICY_STARTDATE(StringUtils.hasLength(assetInsuranceRequestBean.getPolicyStartDate()) ? assetInsuranceRequestBean.getPolicyStartDate() : "");
		assetInsuranceBasicInfo.setPREMIUM_AMOUNT(StringUtils.hasLength(assetInsuranceRequestBean.getPremiumAmount()) ? assetInsuranceRequestBean.getPremiumAmount() : "");
		assetInsuranceBasicInfo.setPROSPECT_CODE(StringUtils.hasLength(disbursement.getProspectcode()) ? disbursement.getProspectcode() : "");
		assetInsuranceBasicInfo.setST_ON_PREMIUM_AMOUNT(StringUtils.hasLength(assetInsuranceRequestBean.getPremiumAmountServiceTax()) ? assetInsuranceRequestBean.getPremiumAmountServiceTax() : "");
		assetInsuranceBasicInfo.setBAL_PREMIUM_AMT(StringUtils.hasLength(assetInsuranceRequestBean.getBalPremiumAmount()) ? assetInsuranceRequestBean.getBalPremiumAmount() : "");
		
		QmRelation qmRelation = qmRelationRepository.findByLoscodeAndIsactive(assetInsuranceRequestBean.getNomineeRelationship().getCode(), VridhiIntegrationConstant.ISACTIVE);
		nullObjectCheck(qmRelation,
				"Mapping not found for nominee relationship code - " + assetInsuranceRequestBean.getNomineeRelationship().getCode(),
				HttpStatus.INTERNAL_SERVER_ERROR);
		assetInsuranceBasicInfo.setNOMINEE_RELATIONSHIP(qmRelation.getLmskey());
		
		QmInsurancePaymentOption qmInsurancePaymentOption = qmInsurancePaymentOptionRepository.findByLoscodeAndIsactive(assetInsuranceRequestBean.getPaymentOption().getCode(), VridhiIntegrationConstant.ISACTIVE);
		nullObjectCheck(qmInsurancePaymentOption,
				"Mapping not found for payment option code - " + assetInsuranceRequestBean.getPaymentOption().getCode(),
				HttpStatus.INTERNAL_SERVER_ERROR);
		assetInsuranceBasicInfo.setPAYMENT_OPTION(qmInsurancePaymentOption.getLmskey());
		
		QmInsuranceCompany qmInsuranceCompany  = qmInsuranceCompanyRepository.findByLoscodeAndIsactive(assetInsuranceRequestBean.getCompanyName().getCode(), VridhiIntegrationConstant.ISACTIVE);
		nullObjectCheck(qmInsuranceCompany,
				"Mapping not found for company name code - " + assetInsuranceRequestBean.getCompanyName().getCode(),
				HttpStatus.INTERNAL_SERVER_ERROR);
		assetInsuranceBasicInfo.setCOMPANY_NAME(qmInsuranceCompany.getLmskey());
		
		QmInsuranceType qmInsuranceType = qmInsuranceTypeRepository.findByLoscodeAndIsactive(assetInsuranceRequestBean.getInsuranceType().getCode(), VridhiIntegrationConstant.ISACTIVE);
		nullObjectCheck(qmInsuranceType,
				"Mapping not found for insurance type code - " + assetInsuranceRequestBean.getInsuranceType().getCode(),
				HttpStatus.INTERNAL_SERVER_ERROR);
		assetInsuranceBasicInfo.setINSURANCE_TYPE(qmInsuranceType.getLmskey());

		assetInsuranceAPIRequest.setBASICINFO(assetInsuranceBasicInfo);
	
	}

	private void mapAssetInsuranceResponse(AssetInsuranceResponseBean assetInsuranceResponseBean,
										   AssetInsuranceAPIResponse assetInsuranceAPIResponse, String applicationId) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Entered - mapAssetInsuranceResponse() method for application key - " + applicationId);

		assetInsuranceResponseBean.setStatus(assetInsuranceAPIResponse.getSTATUS());
		assetInsuranceResponseBean.setMessage(assetInsuranceAPIResponse.getMESSAGE());
		List<AssetInsuranceDetails> assetInsuranceDetailsList = assetInsuranceAPIResponse.getASSET_INSURANCE_INFO();
		List<AssetInsuranceInfo> assetInsuranceInfoList  = new ArrayList<>();
		
		for(AssetInsuranceDetails assetInsuranceDetails : assetInsuranceDetailsList) {
			AssetInsuranceInfo assetInsuranceInfo = new AssetInsuranceInfo();
			assetInsuranceInfo.setInsuranceId(assetInsuranceDetails.getINSURANCEID());
			assetInsuranceInfo.setProspectId(assetInsuranceDetails.getPROSPECTID());
			assetInsuranceInfoList.add(assetInsuranceInfo);
		}
		
		assetInsuranceResponseBean.setAssetInsuranceInfo(assetInsuranceInfoList);
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Exiting - mapAssetInsuranceResponse() method for application key - "+applicationId);

	}
	
	private void saveAssetInsuranceDetails(AuthenticationBean authenticationBean, Disbursement disbursement,
			AssetInsuranceAPIResponse assetInsuranceAPIResponse, AssetInsuranceRequestBean assetInsuranceRequestBean) {

		
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Entered - saveAssetInsuranceDetails() method for application key - "+disbursement.getApplicationkey());
		try {
			DisbursementStage disbursementStage = new DisbursementStage();
			disbursementStage.setDisbursementkey(disbursement.getDisbursementkey());
			disbursementStage.setReferenceid(authenticationBean.getUNIQUE_REQUEST_ID());					
			disbursementStage.setStatusmessage(assetInsuranceAPIResponse.getMESSAGE());
			disbursementStage.setStatus(assetInsuranceAPIResponse.getSTATUS());
			disbursementStage.setApiname(VridhiIntegrationConstant.ASSET_INSURANCE_API);
			disbursementStage.setCreatedby(VridhiIntegrationConstant.SYSTEM);
			disbursementStage.setCreateddt(new Timestamp(System.currentTimeMillis()));
			disbursementStage.setLstupdateby(VridhiIntegrationConstant.SYSTEM);
			disbursementStage.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
			disbursementStage.setIsactive(VridhiIntegrationConstant.ISACTIVE);
			disbursementStage.setStage(assetInsuranceRequestBean.getStage());
			disbursementStageRepository.save(disbursementStage);
			
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Saved new disbursement Stage details for applicationkey :- " + disbursement.getApplicationkey());
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Exception occured while saving asset insurance Details to disbursement_stage table for application key - " + disbursement.getApplicationkey() );
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"Exception occured while saving asset insurance Details to disbursement_stage table for application key - " + disbursement.getApplicationkey()));
		}
	
	}
		
	@Override
	public CreateCustomerResponse saveCreateCustomerDetails(ApplicationInformationBean applicationInformationBean,
			HttpHeaders httpHeaders) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Inside saveCreateCustomerDetails with request - " + applicationInformationBean+" and application id - "+applicationInformationBean.getApplicationId());
		Date requestDatetime = new Date();
		CreateCustomerResponse createCustomerResponse = new CreateCustomerResponse();
		Disbursement disbursement = new Disbursement();
		Gson gson = new Gson();
		CreateCustomerAPIRequest createCustomerAPIRequest = new CreateCustomerAPIRequest();
		String createCustomerReqJson = null;
		String createCustomerResJson = null;
		CreateCustomerAPIResponse createCustomerAPIResponse = new CreateCustomerAPIResponse();

		try {
			LmsBusinessDate lmsBusinessDate = lmsBusinessDateRepository.findByIsactive(VridhiIntegrationConstant.ISACTIVE);
			if (!lmsBusinessDate.getLmsblockedflag()) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"Checking for Customer Details for custId - " + applicationInformationBean.getCustId());
				
				CustomerDetailsRequestBean customerDetailsRequestBean = new CustomerDetailsRequestBean();
				customerDetailsRequestBean.setCustomerId(applicationInformationBean.getCustId());
				customerDetailsRequestBean.setLocationInfo(applicationInformationBean.getLocationInfo());
				customerDetailsRequestBean.setStage(applicationInformationBean.getStage());
				
				CustomerDetailsResponseBean customerdetails = getCustomerDetails(applicationInformationBean.getApplicationId(),
						customerDetailsRequestBean,  httpHeaders);
				
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"Fetched for Customer Details for custId - " + applicationInformationBean.getCustId());
				if(customerdetails.getStatus().equalsIgnoreCase(VridhiIntegrationConstant.F)) {
					logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
							"Saving the customer Details for custId - " + applicationInformationBean.getCustId() + " and Applicationkey :- " + applicationInformationBean.getApplicationId());
					
					disbursement = disbursementRepository.findByApplicationkeyAndIsactive(Long.valueOf(applicationInformationBean.getApplicationId()),
							VridhiIntegrationConstant.ISACTIVE);

					if (null == disbursement || !StringUtils.hasLength(disbursement.getProspectcode())
							|| disbursement.getProspectcode().equals(VridhiIntegrationConstant.NULL)) {
						logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
								"Disbursement record for given Application Id does not exist for applicationkey / Prospect code is empty:- "
										+ applicationInformationBean.getApplicationId());
						throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
								new ErrorBean(HttpStatus.NOT_FOUND.toString(),
										"Disbursement record for given Application Id does not exist for applicationkey / Prospect Code is Empty:- "
												+ applicationInformationBean.getApplicationId()));
					}
					
					
					logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
							"Disbursement record found for given application with disbursementkey :- "
									+ disbursement.getDisbursementkey());

					AuthenticationBean authenticationBean = mapAuthenticationBean();
					createCustomerAPIRequest = mapCreateCustomerAPIRequest(applicationInformationBean);
					createCustomerReqJson = gson.toJson(createCustomerAPIRequest);
					createCustomerResJson = lmsApiHelper.callLmsApi(createCustomerReqJson, customerCreationUrl);
					
					logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
							"Fetched the response from LMS Api - " + createCustomerResJson + "  , applicationId : " + applicationInformationBean.getApplicationId());
					
					if (null != createCustomerResJson) {
						createCustomerAPIResponse = gson.fromJson(createCustomerResJson, CreateCustomerAPIResponse.class);
						mapCreateCustomerDetailResponse(createCustomerAPIResponse, createCustomerResponse);
						saveCreateCustomerDetails(applicationInformationBean, authenticationBean, disbursement, createCustomerAPIResponse);
						saveInMongo(applicationInformationBean.getApplicationId(), createCustomerAPIRequest, createCustomerAPIResponse, null,
								VridhiIntegrationConstant.CUSTOMER_CREATION_API,null, customerCreationUrl, requestDatetime);
					}
				} else {
					
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							"Customer has already been created for customer Id : " + applicationInformationBean.getCustId());
					throw new VridhiIntegrationServiceException(HttpStatus.PRECONDITION_FAILED,
							new ErrorBean(HttpStatus.PRECONDITION_FAILED.toString(),
									"Customer has already been created for customer Id : " + applicationInformationBean.getCustId()));		
				}	
			} else {

				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"EOD batch is InProgress, kindly try after sometime");
				throw new VridhiIntegrationServiceException(HttpStatus.PRECONDITION_FAILED,
						new ErrorBean(HttpStatus.PRECONDITION_FAILED.toString(),
								"EOD batch is InProgress, kindly try after sometime")); 
			}
		} catch (VridhiIntegrationServiceException ex) {
			throw ex;
		} catch (Exception e) {

			if (null != createCustomerAPIRequest && StringUtils.hasLength(createCustomerResJson)) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"saveCreateCustomerDetails() - Saving error response in mongo, applicationId - " + applicationInformationBean.getApplicationId()
								+ ", errorResponse - " + createCustomerResJson);
				saveInMongo(String.valueOf(applicationInformationBean.getApplicationId()), createCustomerAPIRequest, createCustomerAPIResponse, createCustomerResJson,
						VridhiIntegrationConstant.CUSTOMER_CREATION_API,null, customerCreationUrl, requestDatetime);
			}
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Failed during call to create customer API for application Id - " + applicationInformationBean.getApplicationId() + ", exception : " + e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"Failed during call to create customer API for application Id - " + applicationInformationBean.getApplicationId() + ", exception : " + e.getMessage()));
		
		}
		
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Exit saveCreateCustomerDetails for response :- " + createCustomerResponse +" for application id - "+applicationInformationBean.getApplicationId());
		return createCustomerResponse;
	}
	
	private CreateCustomerAPIRequest mapCreateCustomerAPIRequest(
			ApplicationInformationBean applicationInformationBean) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Inside mapCreateCustomerAPIRequest with request - " + applicationInformationBean);
		
		CreateCustomerAPIRequest createCustomerAPIRequest = new CreateCustomerAPIRequest();
		AuthenticationBean authenticationBean = mapAuthentication(applicationInformationBean);
		createCustomerAPIRequest.setAUTHENTICATION(authenticationBean);
		mapCreateCustomerApplicantDetails(createCustomerAPIRequest, applicationInformationBean);
		
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Exiting mapCreateCustomerAPIRequest for applicationId - " + applicationInformationBean.getApplicationId());
		return createCustomerAPIRequest;
	}

	private void mapCreateCustomerApplicantDetails(CreateCustomerAPIRequest createCustomerAPIRequest,
			ApplicationInformationBean applicationInformationBean) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Inside mapCreateCustomerApplicantDetails with request - " + applicationInformationBean);
		
		CreateCustomerAPIApplicantDetails createCustomerAPIApplicantDetails = new CreateCustomerAPIApplicantDetails();
		CreateCustomerAPIAuthorizedSign createCustomerAPIAuthorizedSign = new CreateCustomerAPIAuthorizedSign();
		
		createCustomerAPIApplicantDetails.setAPPLICANT_CODE(applicationInformationBean.getCustId());
		createCustomerAPIAuthorizedSign.setAPPLICANT_CODE(applicationInformationBean.getCustId());	
		
		nullObjectCheck(applicationInformationBean.getBusinessInfo(),
				"mapCreateCustomerApplicantDetails() - Business Info is required for mapping, applicationId - "
						+ applicationInformationBean.getApplicationId(),
				HttpStatus.BAD_REQUEST);
		
		nullObjectCheck(applicationInformationBean.getProductInfo(),
				"mapCreateCustomerApplicantDetails() - Product Info is required for mapping, applicationId - "
						+ applicationInformationBean.getApplicationId(),
				HttpStatus.BAD_REQUEST);
		
			QmConstitution qmConstitution = qmConstitutionRepository.findByLoscodeAndIsactive(
					applicationInformationBean.getBusinessInfo().getCode(), VridhiIntegrationConstant.ISACTIVE);
			if (null != qmConstitution) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"Fetched QmConstitution details for LosCode - " + applicationInformationBean.getBusinessInfo().getCode());
				
				createCustomerAPIApplicantDetails.setCONSTITUTION(qmConstitution.getLmskey());
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapCreateCustomerApplicantDetails() - QmConstitution mapping not present for LosCode - "
								+ applicationInformationBean.getBusinessInfo().getCode());
				throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(
						HttpStatus.NOT_FOUND.toString(),
						"mapCreateCustomerApplicantDetails() - QmConstitution mapping not present for LosCode - "
								+ applicationInformationBean.getBusinessInfo().getCode()));
			}
						
			QmCustEntityType custEntityType = qmCustEntityTypeRepository.findByLoscodeAndIsactive(
					applicationInformationBean.getProductInfo().getCode(), VridhiIntegrationConstant.ISACTIVE);
			if (null != custEntityType) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"Fetched QmCustEntityType details for LosCode - " + applicationInformationBean.getProductInfo().getCode());
				
				createCustomerAPIApplicantDetails.setCUSTENTITYTYPE(custEntityType.getLmskey());
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapCreateCustomerApplicantDetails() - custEntityType not found for product info code - "
								+ applicationInformationBean.getProductInfo().getCode());
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
						new ErrorBean(HttpStatus.NOT_FOUND.toString(),
								"mapCreateCustomerApplicantDetails() - custEntityType not found for product info code - "
										+ applicationInformationBean.getProductInfo().getCode()));
			}
		
		
		DemographicInformation demographicInformation = applicationInformationBean.getDemographicInformation();
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Mapping Demographic Information Details with request - " + demographicInformation);
		
		mapCreateCustomerApplicantDetails_DemographicInfo(createCustomerAPIRequest, applicationInformationBean, createCustomerAPIApplicantDetails,
				createCustomerAPIAuthorizedSign, demographicInformation);
		
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Successfully mapped Demographic Information Details for applicationId - " + applicationInformationBean.getApplicationId());
		
		List<CreateCustomerAPIAddressDetail> ADDRESS_DETAILS = new ArrayList<>();
		List<AddressInfo> addressInfoList = applicationInformationBean.getAddressInfo();
		
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Mapping Address Details... ");
		
		mapCreateCustomerApplicantDetails_AddressInfo(applicationInformationBean, demographicInformation,
				ADDRESS_DETAILS, addressInfoList);
		
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Successfully mapped Address Details... ");
		createCustomerAPIApplicantDetails.setADDRESS_DETAILS(ADDRESS_DETAILS);
	}

	private void mapCreateCustomerApplicantDetails_AddressInfo(ApplicationInformationBean applicationInformationBean,
															   DemographicInformation demographicInformation, List<CreateCustomerAPIAddressDetail> ADDRESS_DETAILS,
															   List<AddressInfo> addressInfoList) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Inside mapCreateCustomerApplicantDetails_AddressInfo");
		
		for (AddressInfo addressInfo : addressInfoList) {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Inside AddressInfo with request - " + addressInfo);
			
			CreateCustomerAPIAddressDetail createCustomerAPIAddressDetail = new CreateCustomerAPIAddressDetail();
			createCustomerAPIAddressDetail.setAPPLICANT_CODE(applicationInformationBean.getCustId());
			createCustomerAPIAddressDetail.setADDRESS1(addressInfo.getAddressLine1());

			nullObjectCheck(addressInfo.getAddressType(),
					"mapCreateCustomerApplicantDetails_AddressInfo() - Address Type  is required for mapping, applicationId - "
							+ applicationInformationBean.getApplicationId(),
					HttpStatus.BAD_REQUEST);
			nullObjectCheck(addressInfo.getCity(),
					"mapCreateCustomerApplicantDetails_AddressInfo() - City Code is required for mapping, applicationId - "
							+ applicationInformationBean.getApplicationId(),
					HttpStatus.BAD_REQUEST);
			nullObjectCheck(addressInfo.getState(),
					"mapCreateCustomerApplicantDetails_AddressInfo() - State Code is required for mapping, applicationId - "
							+ applicationInformationBean.getApplicationId(),
					HttpStatus.BAD_REQUEST);

			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapCreateCustomerApplicantDetails_AddressInfo() - Fetching LMSKey Address Type LOSCode - "
							+ addressInfo.getAddressType().getCode());

			QmAddressType addressType = qmAddressTypeRepository.findByLoscodeAndIsactive(
					addressInfo.getAddressType().getCode(), VridhiIntegrationConstant.ISACTIVE);
			if (null != addressType) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"Fetched QmAddressType details for LosCode - " + addressInfo.getAddressType().getCode());

				createCustomerAPIAddressDetail.setADDRESSTYPE(addressType.getLmskey());
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapCreateCustomerApplicantDetails_AddressInfo() - Address Type  not found for code - "
								+ addressInfo.getAddressType().getCode());
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
						new ErrorBean(HttpStatus.NOT_FOUND.toString(),
								"mapCreateCustomerApplicantDetails_AddressInfo() - Address Type  not found for code - "
										+ addressInfo.getAddressType().getCode()));
			}

			QmCityMaster cityMaster = qmCityMasterRepository.findByLoscodeAndIsactive(addressInfo.getCity().getCode(),
					VridhiIntegrationConstant.ISACTIVE);
			if (null != cityMaster) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"Fetched QmCityMaster details for LosCode - " + addressInfo.getCity().getCode());
				
				createCustomerAPIAddressDetail.setCITY(cityMaster.getLmskey());
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapCreateCustomerApplicantDetails_AddressInfo() - City master not found for address info city code - "
								+ addressInfo.getCity().getCode());
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND, new ErrorBean(
						HttpStatus.NOT_FOUND.toString(),
						"mapCreateCustomerApplicantDetails_AddressInfo() - City master not found for address info city code - "
								+ addressInfo.getCity().getCode()));

			}

			QmStateMaster stateMaster = qmStateMasterRepository
					.findByLoscodeAndIsactive(addressInfo.getState().getCode(), VridhiIntegrationConstant.ISACTIVE);
			if (null != stateMaster) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"Fetched QmStateMaster details for LosCode - " + addressInfo.getState().getCode());
				
				createCustomerAPIAddressDetail.setSTATE(stateMaster.getLmskey());
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapCreateCustomerApplicantDetails_AddressInfo() - State master not found for address info city code - "
								+ addressInfo.getState().getCode());
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND, new ErrorBean(
						HttpStatus.NOT_FOUND.toString(),
						"mapCreateCustomerApplicantDetails_AddressInfo() - State master not found for address info city code - "
								+ addressInfo.getState().getCode()));
			}

			if (!StringUtils.hasLength(demographicInformation.getPhoneNumber())) {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapCreateCustomerApplicantDetails_AddressInfo() - Mobile Number is required for mapping, applicationId - "
								+ applicationInformationBean.getApplicationId());
				throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
						HttpStatus.BAD_REQUEST.toString(),
						"mapCreateCustomerApplicantDetails_AddressInfo() - Mobile Number is required for mapping, applicationId - "
								+ applicationInformationBean.getApplicationId()));
			}
			createCustomerAPIAddressDetail.setMOBILE1(demographicInformation.getPhoneNumber());
			
			if (!StringUtils.hasLength(addressInfo.getPincode())) {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapCreateCustomerApplicantDetails_AddressInfo() - Pincode is required for mapping, applicationId - "
								+ applicationInformationBean.getApplicationId());
				throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
						HttpStatus.BAD_REQUEST.toString(),
						"mapCreateCustomerApplicantDetails_AddressInfo() - Pincode is required for mapping, applicationId - "
								+ applicationInformationBean.getApplicationId()));
			}
			
			createCustomerAPIAddressDetail.setPINCODE(addressInfo.getPincode());
			
			if (!StringUtils.hasLength(addressInfo.getYearsAtAdd())) {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapCreateCustomerApplicantDetails_AddressInfo() - Years of Stay in Current Area is required for mapping, applicationId - "
								+ applicationInformationBean.getApplicationId());
				throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
						HttpStatus.BAD_REQUEST.toString(),
						"mapCreateCustomerApplicantDetails_AddressInfo() - Years of Stay in Current Area is required for mapping, applicationId - "
								+ applicationInformationBean.getApplicationId()));
			}
			
			createCustomerAPIAddressDetail.setYEAR_OF_STAY_CURRENT_AREA(addressInfo.getYearsAtAdd());
			createCustomerAPIAddressDetail.setGST_APPLICABLE(VridhiIntegrationConstant.N);
			
			if (!StringUtils.hasLength(addressInfo.getMonthsAtAdd())) {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapCreateCustomerApplicantDetails_AddressInfo() - Months of Stay in Current Area is required for mapping, applicationId - "
								+ applicationInformationBean.getApplicationId());
				throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
						HttpStatus.BAD_REQUEST.toString(),
						"mapCreateCustomerApplicantDetails_AddressInfo() - Months of Stay in Current Area is required for mapping, applicationId - "
								+ applicationInformationBean.getApplicationId()));
			}
			
			
			createCustomerAPIAddressDetail.setMONTHS_OF_STAY_CURRENT_AREA(addressInfo.getMonthsAtAdd());
			createCustomerAPIAddressDetail.setDESTINATION_ADDRESS(VridhiIntegrationConstant.Y);
			createCustomerAPIAddressDetail.setMAILING_ADDRESS(VridhiIntegrationConstant.Y);
			createCustomerAPIAddressDetail.setCREATED_BY(userId);
			ADDRESS_DETAILS.add(createCustomerAPIAddressDetail);
		}
		
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Exiting mapCreateCustomerApplicantDetails_AddressInfo after mapping Address Info Successfully");
		
	}

	private void mapCreateCustomerApplicantDetails_DemographicInfo(CreateCustomerAPIRequest createCustomerAPIRequest,
			ApplicationInformationBean applicationInformationBean,
			CreateCustomerAPIApplicantDetails createCustomerAPIApplicantDetails,
			CreateCustomerAPIAuthorizedSign createCustomerAPIAuthorizedSign,
			DemographicInformation demographicInformation) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Inside mapCreateCustomerApplicantDetails_DemographicInfo for mapping the request - " + demographicInformation);
		
		Reference gender = demographicInformation.getGender();
		Name name = demographicInformation.getName();
		Name fathername = demographicInformation.getFatherName();
		nullObjectCheck(gender,
				"mapCreateCustomerApplicantDetails_DemographicInfo() - Gender Code is required for mapping, applicationId - "
						+ applicationInformationBean.getApplicationId(),
				HttpStatus.BAD_REQUEST);
		nullObjectCheck(demographicInformation.getMaritalStatus(),
				"mapCreateCustomerApplicantDetails_DemographicInfo() - Marital Status is required for mapping, applicationId - "
						+ applicationInformationBean.getApplicationId(),
				HttpStatus.BAD_REQUEST);

		nullObjectCheck(name,
				"mapCreateCustomerApplicantDetails_DemographicInfo() - Name is required for mapping, applicationId - "
						+ applicationInformationBean.getApplicationId(),
				HttpStatus.BAD_REQUEST);
		
		nullObjectCheck(fathername,
				"mapCreateCustomerApplicantDetails_DemographicInfo() - Father Name is required for mapping, applicationId - "
						+ applicationInformationBean.getApplicationId(),
				HttpStatus.BAD_REQUEST);

		QmGender qmGender = qmGenderRepository.findByLoscodeAndIsactive(String.valueOf(gender.getCode()),
				VridhiIntegrationConstant.ISACTIVE);
		if (null != qmGender) {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Fetched genderModelBean details for LosCode - " + gender.getCode());
			
			createCustomerAPIApplicantDetails.setGENDER(qmGender.getLmskey());
		} else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapCreateCustomerApplicantDetails_DemographicInfo() - Gender is not present for gender code - "
							+ gender.getCode());
			throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND, new ErrorBean(
					HttpStatus.NOT_FOUND.toString(),
					"mapCreateCustomerApplicantDetails_DemographicInfo() - Gender is not present for gender code - "
							+ gender.getCode()));
		}

		QmMaritalStatus maritalStatus = qmMaritalStatusRepository.findByLoscodeAndIsactive(
				demographicInformation.getMaritalStatus().getCode(), VridhiIntegrationConstant.ISACTIVE);
		if (null != maritalStatus) {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Fetched maritalStatus details for LosCode - " + gender.getCode());
			
			createCustomerAPIApplicantDetails.setMARITAL_STATUS(maritalStatus.getLmskey());
		} else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapCreateCustomerApplicantDetails_DemographicInfo() - Marital Status not found for code - "
							+ demographicInformation.getMaritalStatus().getCode());
			throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
					new ErrorBean(HttpStatus.NOT_FOUND.toString(),
							"mapCreateCustomerApplicantDetails_DemographicInfo() - Marital Status not found for code - "
									+ demographicInformation.getMaritalStatus().getCode()));
		}

		if (!StringUtils.hasLength(name.getFirstName()) || !StringUtils.hasLength(name.getLastName())) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapCreateCustomerApplicantDetails_DemographicInfo() - First Name and Last Name is required for mapping, applicationId - "
							+ applicationInformationBean.getApplicationId());
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
					HttpStatus.BAD_REQUEST.toString(),
					"mapCreateCustomerApplicantDetails_DemographicInfo() - First Name and Last Name is required for mapping, applicationId - "
							+ applicationInformationBean.getApplicationId()));
		}
		
		if (!StringUtils.hasLength(fathername.getFirstName()) || !StringUtils.hasLength(fathername.getLastName())) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapCreateCustomerApplicantDetails_DemographicInfo() - Father's First Name and Father's Last Name is required for mapping, applicationId - "
							+ applicationInformationBean.getApplicationId());
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
					HttpStatus.BAD_REQUEST.toString(),
					"mapCreateCustomerApplicantDetails_DemographicInfo() - Father's First Name and Father's Last Name is required for mapping, applicationId - "
							+ applicationInformationBean.getApplicationId()));
		}
		createCustomerAPIApplicantDetails.setFNAME(name.getFirstName());
		createCustomerAPIApplicantDetails
				.setMNAME(StringUtils.hasLength(name.getMiddleName()) ? name.getMiddleName() : "");
		createCustomerAPIApplicantDetails.setLNAME(name.getLastName());

		createCustomerAPIApplicantDetails.setDOB(covertDateFormat(INPUT_DOB_FORMAT,
				demographicInformation.getDateOfBirth(), OUTPUT_DOB_FORMAT));
		createCustomerAPIApplicantDetails.setFATHER_FNAME(fathername.getFirstName());
		createCustomerAPIApplicantDetails.setFATHER_MNAME(StringUtils.hasLength(fathername.getMiddleName()) ? fathername.getMiddleName() : "");
		createCustomerAPIApplicantDetails.setFATHER_LNAME(fathername.getLastName());
		
		if (!StringUtils.hasLength(demographicInformation.getPersonalPanNumber())) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapCreateCustomerApplicantDetails_DemographicInfo() - PAN Number is required for mapping, applicationId - "
							+ applicationInformationBean.getApplicationId());
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
					HttpStatus.BAD_REQUEST.toString(),
					"mapCreateCustomerApplicantDetails_DemographicInfo() - PAN Number is required for mapping, applicationId - "
							+ applicationInformationBean.getApplicationId()));
		}
		
		createCustomerAPIApplicantDetails.setPAN_NO(demographicInformation.getPersonalPanNumber());
		createCustomerAPIApplicantDetails.setIS_PAN_AVAILABLE(VridhiIntegrationConstant.Y);
		createCustomerAPIApplicantDetails.setVOTER_ID(StringUtils.hasLength(demographicInformation.getVoterId()) ? demographicInformation.getVoterId() : "");
		createCustomerAPIApplicantDetails.setDRIVING_LICENCE_NO(StringUtils.hasLength(demographicInformation.getDrivingLicense()) ? demographicInformation.getDrivingLicense() : "");
		createCustomerAPIApplicantDetails.setPASSPORTNO(StringUtils.hasLength(demographicInformation.getPassportNumber()) ? demographicInformation.getPassportNumber() : "");
		createCustomerAPIApplicantDetails.setAUTHORISED_SIGN(createCustomerAPIAuthorizedSign);
		createCustomerAPIRequest.setAPPLICANT_DETAILS(createCustomerAPIApplicantDetails);
		if (null != demographicInformation.getGender() && null != demographicInformation.getMaritalStatus()) {
			if (demographicInformation.getGender().getCode().equalsIgnoreCase(VridhiIntegrationConstant.M)) {
				createCustomerAPIApplicantDetails.setSALUTATION(keyMr);
			} else if (demographicInformation.getGender().getCode().equalsIgnoreCase(VridhiIntegrationConstant.F)
					&& demographicInformation.getMaritalStatus().getCode()
							.equalsIgnoreCase(VridhiIntegrationConstant.M)) {
				createCustomerAPIApplicantDetails.setSALUTATION(keyMrs);
			} else if (demographicInformation.getGender().getCode().equalsIgnoreCase(VridhiIntegrationConstant.F)
					&& demographicInformation.getMaritalStatus().getCode()
							.equalsIgnoreCase(VridhiIntegrationConstant.S)) {
				createCustomerAPIApplicantDetails.setSALUTATION(keyMs);
			} else {
				createCustomerAPIApplicantDetails.setSALUTATION(keyMr);
			}
		}
		
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Exiting mapCreateCustomerApplicantDetails_DemographicInfo after mapping Demographic Details Info Successfully");
	}
	
	private void mapCreateCustomerDetailResponse(CreateCustomerAPIResponse createCustomerAPIResponse,
												 CreateCustomerResponse createCustomerResponse) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Inside mapCreateCustomerDetailResponse for mapping the response - " + createCustomerAPIResponse);
		
		createCustomerResponse.setCustomerId(createCustomerAPIResponse.getAPPLICANTCODE());
		createCustomerResponse.setStatus(createCustomerAPIResponse.getSTATUS());
		createCustomerResponse.setMessage(createCustomerAPIResponse.getMESSAGE());
		
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Exit mapCreateCustomerDetailResponse after successfully mapping the response");
	}
	
	private void saveCreateCustomerDetails(ApplicationInformationBean applicationInformationBean, AuthenticationBean authenticationBean, Disbursement disbursement,
										   CreateCustomerAPIResponse createCustomerAPIResponse) {

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Entered - saveCreateCustomerDetails() method");

		try {
			Long disbursementKey = disbursement.getDisbursementkey();
			DisbursementStage disbursementStage = new DisbursementStage();
			
			List<CreateCustomerAPIDetails> customerDetailsList = new ArrayList<>();	
			
			
			if (createCustomerAPIResponse.getSTATUS().equalsIgnoreCase(VridhiIntegrationConstant.S) && null != createCustomerAPIResponse.getCUSTOMER_DETAILS()) {
				
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Mapping response of customer details");
				@SuppressWarnings("unchecked")
				List<LinkedTreeMap<String, ?>> customerList = (List<LinkedTreeMap<String, ?>>)createCustomerAPIResponse.getCUSTOMER_DETAILS();
				for (LinkedTreeMap<String, ?> customerDetailsLists : customerList) {
					CreateCustomerAPIDetails customerDetail = new CreateCustomerAPIDetails();
					customerDetail.setADDRESSTYPE(String.valueOf(customerDetailsLists.get(VridhiIntegrationConstant.ADDRESSTYPE)));
					customerDetail.setADDRESSID(String.valueOf(customerDetailsLists.get(VridhiIntegrationConstant.ADDRESSID)));
					customerDetailsList.add(customerDetail);
				}
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Successfully mapped response of customer details");
			}
				
			if (null != customerDetailsList) {
				for(CreateCustomerAPIDetails createCustomerAPIDetails : customerDetailsList) {
					if(createCustomerAPIDetails.getADDRESSTYPE().equals(VridhiIntegrationConstant.RESIDENCE_ADDRESS)) {
						logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Saving customer details for Address Type : " + createCustomerAPIDetails.getADDRESSTYPE());
						
						disbursementStage.setDisbursementkey(disbursementKey);
						disbursementStage.setStage(applicationInformationBean.getStage());
						disbursementStage.setReferenceid(authenticationBean.getUNIQUE_REQUEST_ID());
						disbursementStage.setStatus(createCustomerAPIResponse.getSTATUS());
						disbursementStage.setStatusmessage(createCustomerAPIResponse.getMESSAGE());
						disbursementStage.setApiname(VridhiIntegrationConstant.CUSTOMER_CREATION_API);
						disbursementStage.setIsactive(VridhiIntegrationConstant.ISACTIVE);
						disbursementStage.setCreatedby(VridhiIntegrationConstant.SYSTEM);
						disbursementStage.setCreateddt(new Timestamp(System.currentTimeMillis()));
						disbursementStage.setLstupdateby(VridhiIntegrationConstant.SYSTEM);
						disbursementStage.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
						disbursementStage.setResiaddressid(createCustomerAPIDetails.getADDRESSID());
						disbursementStageRepository.save(disbursementStage);
						
						logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Saved customer details for Address Type : " + createCustomerAPIDetails.getADDRESSTYPE());
					}
					else if(createCustomerAPIDetails.getADDRESSTYPE().equals(VridhiIntegrationConstant.OFFICE_ADDRESS)) {
						logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Saving customer details for Address Type : " + createCustomerAPIDetails.getADDRESSTYPE());
						
						disbursementStage.setDisbursementkey(disbursementKey);
						disbursementStage.setStage(applicationInformationBean.getStage());
						disbursementStage.setReferenceid(authenticationBean.getUNIQUE_REQUEST_ID());
						disbursementStage.setStatus(createCustomerAPIResponse.getSTATUS());
						disbursementStage.setStatusmessage(createCustomerAPIResponse.getMESSAGE());
						disbursementStage.setApiname(VridhiIntegrationConstant.CUSTOMER_CREATION_API);
						disbursementStage.setIsactive(VridhiIntegrationConstant.ISACTIVE);
						disbursementStage.setCreatedby(VridhiIntegrationConstant.SYSTEM);
						disbursementStage.setCreateddt(new Timestamp(System.currentTimeMillis()));
						disbursementStage.setLstupdateby(VridhiIntegrationConstant.SYSTEM);
						disbursementStage.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
						disbursementStage.setOffaddressid(createCustomerAPIDetails.getADDRESSID());
						disbursementStageRepository.save(disbursementStage);	
						
						logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Saved customer details for Address Type : " + createCustomerAPIDetails.getADDRESSTYPE());
					}
					else if(createCustomerAPIDetails.getADDRESSTYPE().equals(VridhiIntegrationConstant.PERMANENT_ADDRESS)) {
						logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Saving customer details for Address Type : " + createCustomerAPIDetails.getADDRESSTYPE());
						
						disbursementStage.setDisbursementkey(disbursementKey);
						disbursementStage.setStage(applicationInformationBean.getStage());
						disbursementStage.setReferenceid(authenticationBean.getUNIQUE_REQUEST_ID());
						disbursementStage.setStatus(createCustomerAPIResponse.getSTATUS());
						disbursementStage.setStatusmessage(createCustomerAPIResponse.getMESSAGE());
						disbursementStage.setApiname(VridhiIntegrationConstant.CUSTOMER_CREATION_API);
						disbursementStage.setIsactive(VridhiIntegrationConstant.ISACTIVE);
						disbursementStage.setCreatedby(VridhiIntegrationConstant.SYSTEM);
						disbursementStage.setCreateddt(new Timestamp(System.currentTimeMillis()));
						disbursementStage.setLstupdateby(VridhiIntegrationConstant.SYSTEM);
						disbursementStage.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
						disbursementStage.setPermaddressid(createCustomerAPIDetails.getADDRESSID());
						disbursementStageRepository.save(disbursementStage);	
						
						logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Saved customer details for Address Type : " + createCustomerAPIDetails.getADDRESSTYPE());
					}
				}
			}
			
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Saved new disbursement Stage details for disbursementKey :- " + disbursementKey);
		} catch (VridhiIntegrationServiceException e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Exception occured while saving customer creation Details to disbursement_stage table");
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"Exception occured while saving customer creation Details to disbursement_stage table"));
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Ended - saveCreateCustomerDetails() method");
		
	}


	@Override
	public void initiateVridhiDisbursement(JSONObject jsonPayload, String authToken) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Inside initiateVridhiDisbursement method with request : " + jsonPayload);
		Gson gson = new Gson();
		Disbursement disbursement = null;
		List<DisbursementStage> disbursementStageList = null;
		DisbursementStage disbursementStage = null;
		DisbursalAPIResponse disbursalAPIResponse = null;
		List<DisbursementStage> preDisbursalStageList = null;
		try {
			LmsBusinessDate lmsBusinessDate = lmsBusinessDateRepository.findByIsactive(VridhiIntegrationConstant.ISACTIVE);
			if (!lmsBusinessDate.getLmsblockedflag()) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"initiateVridhiDisbursement() - Converting Json object to Disbursement Bean.");
				DisbursementBean disbursementBean = gson.fromJson(jsonPayload.toString(), DisbursementBean.class);

				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"initiateVridhiDisbursement() - Fetching existing disbursement details for applicationId - "
								+ disbursementBean.getApplicationId());
				disbursement = disbursementRepository.findByApplicationkeyAndIsactive(
						Long.valueOf(disbursementBean.getApplicationId()), VridhiIntegrationConstant.ISACTIVE);
				if (null == disbursement || !StringUtils.hasLength(disbursement.getProspectcode())
						|| disbursement.getProspectcode().equals(VridhiIntegrationConstant.NULL)) {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							"initiateVridhiDisbursement() - Prospect code not found for applicationID : "
									+ disbursementBean.getApplicationId());
					throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
							new ErrorBean(HttpStatus.NOT_FOUND.toString(),
									"initiateVridhiDisbursement() - Prospect code not found for applicationID : "
											+ disbursementBean.getApplicationId()));
				}

				
				Status checkForInitiated = checkForInitiated(disbursementBean,
						disbursementBean.getTrancheInfo().getTranchKey(), disbursement);
				
				if ((null != checkForInitiated.getPreDisbursal()
						&& checkForInitiated.getPreDisbursal().equals(VridhiIntegrationConstant.I))
						|| (null != checkForInitiated.getDisbursal()
								&& checkForInitiated.getDisbursal().equals(VridhiIntegrationConstant.I))) {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							checkForInitiated.getPreDisbursal().equals(VridhiIntegrationConstant.I)
									? "PRE-DISBURSAL is already in INITIATED stage"
									: "DISBURSAL is already in INITIATED stage");
					return;
				}
				if ((null == checkForInitiated.getPreDisbursal()
						|| checkForInitiated.getPreDisbursal().equals(VridhiIntegrationConstant.F))
						&& null == checkForInitiated.getDisbursal()) {
					logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
							"initiateVridhiDisbursement() - Fetching existing record for Pre-Disbursal for disbursementkey : "
									+ disbursement.getDisbursementkey());
					disbursementStageList = disbursementStageRepository.findByDisbursementkeyAndApinameAndIsactive(
							disbursement.getDisbursementkey(), VridhiIntegrationConstant.PRE_DISBURSAL_API,
							VridhiIntegrationConstant.ISACTIVE);

					if (CollectionUtils.isEmpty(disbursementStageList)) {
						logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
								"initiateVridhiDisbursement() - Pre-Disbursal details not available for applicationId : "
										+ disbursementBean.getApplicationId());

						// Call Customer Swap API
//					callCustomerCreateAndSwapAPI(disbursementBean, gson);

						savePreDisbursalDetails(disbursementBean, disbursement);
					} else {
						logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
								"initiateVridhiDisbursement() - Existing Pre-Disbursal details exists, checking for success response, applicationId : "
										+ disbursementBean.getApplicationId());
						disbursementStage = disbursementStageList.get(0);
						if (null == disbursementStage
								|| !disbursementStage.getStatus().equalsIgnoreCase(VridhiIntegrationConstant.S)) {
							logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
									"initiateVridhiDisbursement() - Existing Pre-Disbursal details exists, failure response, applicationId : "
											+ disbursementBean.getApplicationId());
							savePreDisbursalDetails(disbursementBean, disbursement);
						}
					}
				}
				if (null == checkForInitiated.getDisbursal()
						|| VridhiIntegrationConstant.F.equals(checkForInitiated.getDisbursal())) {
					logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
							"initiateVridhiDisbursement() - Calling Disbursal API for, applicationId : "
									+ disbursementBean.getApplicationId());

					logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
							"initiateVridhiDisbursement() - Fetching success record for Pre-Disbursal for disbursementkey : "
									+ disbursement.getDisbursementkey());
					preDisbursalStageList = disbursementStageRepository
							.findByDisbursementkeyAndApinameAndStatusAndIsactive(disbursement.getDisbursementkey(),
									VridhiIntegrationConstant.PRE_DISBURSAL_API, VridhiIntegrationConstant.S,
									VridhiIntegrationConstant.ISACTIVE);
					if (!CollectionUtils.isEmpty(preDisbursalStageList)) {
						logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
								"initiateVridhiDisbursement() - Hitting Disbursal API for disbursementkey : "
										+ disbursement.getDisbursementkey());
						disbursalAPIResponse = saveDisbursementDetails(disbursementBean, disbursement);
						updateTrancheStatus(disbursement, disbursalAPIResponse, lmsBusinessDate);

						List<Tranche> trancheListPaymentDone = trancheRepository.findByDisbursementKeyAndStatusAndIsActive(
								disbursement.getDisbursementkey(), DISBURSED_PAYMENT_DONE, ISACTIVE);
						logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Tranche details for create COI trancheListPaymentDone : " + trancheListPaymentDone);

						if (CollectionUtils.isEmpty(trancheListPaymentDone)) {
							List<Tranche> trancheListAuthorised = trancheRepository.findByDisbursementKeyAndStatusAndIsActive(
									disbursement.getDisbursementkey(), AUTHORIZED, ISACTIVE);
							logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Tranche details for create COI trancheListAuthorised : " + trancheListAuthorised);
							if ((!CollectionUtils.isEmpty(trancheListAuthorised)
									|| (Objects.nonNull(disbursalAPIResponse) && VridhiIntegrationConstant.S.equalsIgnoreCase(disbursalAPIResponse.getSTATUS())))) {
								publishCustomerUpdateEvent(disbursementBean, authToken);
								createInsuranceCOI(disbursementBean, disbursement);
							}
						}
					}
				}
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"EOD batch is InProgress, kindly try after sometime");
				throw new VridhiIntegrationServiceException(HttpStatus.PRECONDITION_FAILED,
						new ErrorBean(HttpStatus.PRECONDITION_FAILED.toString(),
								"EOD batch is InProgress, kindly try after sometime"));
			}
		} catch (VridhiIntegrationServiceException e) {
			throw e;
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"initiateVridhiDisbursement() - Technical exception occured, exception : " + e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(
					HttpStatus.INTERNAL_SERVER_ERROR.toString(),
					"initiateVridhiDisbursement() - Technical exception occured, exception : " + e.getMessage()));
		}

	}

	private void publishCustomerUpdateEvent(DisbursementBean disbursementBean, String authToken) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Start publishCustomerUpdateEvent() applicationId"+disbursementBean.getApplicationId());
		Map<String, String> applicantKeyAppAttrMap = disbursementBean.getCustomerBasicInfos().stream()
				.collect(Collectors.toMap(
						custInfo -> custInfo.getDemographicInformation().getApplicantKey(),
						custInfo -> String.valueOf(custInfo.getDemographicInformation().getAppAttrbKey())
				));
		CustomerUpdateRequest customerUpdateRequest = new CustomerUpdateRequest();
		customerUpdateRequest.setApplicationKey(disbursementBean.getApplicationId());
		customerUpdateRequest.setApplicantKeyAppAttrKeys(List.of(applicantKeyAppAttrMap));
		EventMessage eventMessage = new EventMessage();
		eventMessage.setPayload(customerUpdateRequest);
		eventMessage.setEventName("applicant-customer-sync-queue");
		eventMessage.setEventType("customerUpdate");
		eventMessage.setHeaders(Map.of("authtoken",authToken));
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Calling eventPublisher to publish customer update message -> " + eventMessage);
		eventPublisher.publishCustomerUpdateEvent(eventMessage);
	}

	private static void setAssetAddressDetails(CustomerBasicInfo customerBasicInfo, CreateCoiAssetRequest createCoiAssetRequest) {
		if (!customerBasicInfo.getAddressInfo().isEmpty()) {
			AddressInfo addressInfo = customerBasicInfo.getAddressInfo().stream().filter(e -> e.getAddressType().getKey().equals(50L)).findFirst().orElse(new AddressInfo());
			createCoiAssetRequest.setCountry(null != addressInfo.getCountry() && null != addressInfo.getCountry().getValue() ? addressInfo.getCountry().getValue() : null);
			createCoiAssetRequest.setState(null != addressInfo.getState() && null != addressInfo.getState().getValue() ? addressInfo.getState().getValue() : null);
			createCoiAssetRequest.setCity(null != addressInfo.getCity() && null != addressInfo.getCity().getValue() ? addressInfo.getCity().getValue() : null);
			createCoiAssetRequest.setAddress1(null != addressInfo.getAddressLine1() ? addressInfo.getAddressLine1() : null);
			createCoiAssetRequest.setAddress2(null != addressInfo.getAddressLine2() ? addressInfo.getAddressLine2() : null);
			createCoiAssetRequest.setPincode(null != addressInfo.getPincode() ? addressInfo.getPincode() : null);
		}
	}

	private static void setNomineeDetails(InsuranceDetails insurance, Person person) {

		Nominee nominee = new Nominee();
		if (null != insurance.getInsuranceNomineeDetails() && !insurance.getInsuranceNomineeDetails().isEmpty()) {
			InsuranceNomineeDetails insuranceNomineeDetails = insurance.getInsuranceNomineeDetails().get(0);

			Date dob = insuranceNomineeDetails.getNomineedob();
			long age = calculateAge(dob);
			String formatedDate = getFormatedDate(dob);

			nominee.setAge(String.valueOf(age));
			nominee.setDob(formatedDate);

			if ("22".equalsIgnoreCase(insuranceNomineeDetails.getNomineegender())){
				nominee.setGender(MALE);
			}else if ("21".equalsIgnoreCase(insuranceNomineeDetails.getNomineegender())){
				nominee.setGender(FEMALE);
			}else{
				nominee.setGender(OTHER_STRING);
			}
			nominee.setName(insuranceNomineeDetails.getNomineename());
			nominee.setRelation(insuranceNomineeDetails.getNomineerelationship());

			if (null != insuranceNomineeDetails.getGuardiandob() && age < AGE_18) {
				Date dobGuardian = insuranceNomineeDetails.getGuardiandob();
				long guardianAge = calculateAge(dobGuardian);
				nominee.setGuardianAge(String.valueOf(guardianAge));
				nominee.setGuardianName(insuranceNomineeDetails.getGuardianname());
				nominee.setGuardianRelationshipWithNominee(insuranceNomineeDetails.getGuardianrelationship());
				nominee.setMinor(Y);
			} else {
				nominee.setMinor(N);
			}
			person.setNominee(nominee);
		}
	}

	private static String getFormatedDate(Date dob) {
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(FINHAAT_INPUT_DOB_FORMAT);
		String formatedDate = simpleDateFormat.format(dob);
		return formatedDate;
	}

	private static long calculateAge(Date dob) {
		LocalDate start = LocalDate.of(dob.getYear()+1900, dob.getMonth()+1, dob.getDate());
		LocalDate end = LocalDate.now(); // use for age-calculation: LocalDate.now()
		return ChronoUnit.YEARS.between(start, end);
	}

	private static void setLifeAddressDetails(CustomerBasicInfo customerBasicInfo, CreateCoiLifeRequest createCoiLifeRequest) {
		if(!customerBasicInfo.getAddressInfo().isEmpty()) {
			AddressInfo addressInfo = customerBasicInfo.getAddressInfo().stream().filter(e -> e.getAddressType().getKey().equals(50L)).findFirst().orElse(new AddressInfo());
			createCoiLifeRequest.setCountry(null != addressInfo.getCountry() && null != addressInfo.getCountry().getValue() ? addressInfo.getCountry().getValue() : null);
			createCoiLifeRequest.setState(null != addressInfo.getState() && null != addressInfo.getState().getValue() ? addressInfo.getState().getValue() : null);
			createCoiLifeRequest.setCity(null != addressInfo.getCity() && null != addressInfo.getCity().getValue() ? addressInfo.getCity().getValue() : null);
			createCoiLifeRequest.setAddress1(null != addressInfo.getAddressLine1() ? addressInfo.getAddressLine1() : null);
			createCoiLifeRequest.setAddress2(null != addressInfo.getAddressLine2() ? addressInfo.getAddressLine2() : null);
			createCoiLifeRequest.setPincode(null != addressInfo.getPincode() ? addressInfo.getPincode() : null);
		}
	}

	private static void setEmiProtectAddressDetails(CustomerBasicInfo customerBasicInfo, CreateCoiEmiProtectRequest createCoiEmiProtectRequest) {
		if(!customerBasicInfo.getAddressInfo().isEmpty()) {
			AddressInfo addressInfo = customerBasicInfo.getAddressInfo().stream().filter(e -> e.getAddressType().getKey().equals(50L)).findFirst().orElse(new AddressInfo());
			createCoiEmiProtectRequest.setCountry(addressInfo.getCountry().getValue());
			createCoiEmiProtectRequest.setState(addressInfo.getState().getValue());
			createCoiEmiProtectRequest.setCity(addressInfo.getCity().getValue());
			createCoiEmiProtectRequest.setAddress1(addressInfo.getAddressLine1());
			createCoiEmiProtectRequest.setAddress2(addressInfo.getAddressLine2());
			createCoiEmiProtectRequest.setPincode(addressInfo.getPincode());
		}
	}

	private void createInsuranceCOI(DisbursementBean disbursementBean, Disbursement disbursement) {

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, " Started createInsuranceCOI() " + "disbursementBean : " + disbursementBean + " disbursement : " + disbursement);
		List<InsuranceDetails> insuranceDetailsList = insuranceDetailsRepository.findByApplicationkeyAndIsactive(Long.valueOf(disbursementBean.getApplicationId()),1);
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, " Started createInsuranceCOI() insuranceDetailsList : " + insuranceDetailsList);

		try {
			if (!CollectionUtils.isEmpty(insuranceDetailsList)) {
				List<CustomerBasicInfo> customerBasicInfoList = disbursementBean.getCustomerBasicInfos();

				for (InsuranceDetails insurance : insuranceDetailsList) {
					try {
						if (Objects.isNull(insurance.getPartnerrefnumber())) {
							if (!insuranceCompanyList.contains(insurance.getInsurancecompanyname())) {
								customerBasicInfoList.forEach(customerBasicInfo -> {
									DemographicInformation demographicInformation = customerBasicInfo.getDemographicInformation();
									boolean applicantKeyMatch = demographicInformation.getApplicantKey().equals(String.valueOf(insurance.getInsuranceApplicants().get(0).getApplicantkey()));

									if (applicantKeyMatch) {
										logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "applicantKeyMatch : " + applicantKeyMatch + " demographicInformation for match applicant : " + demographicInformation);

										switch (insurance.getInsurancetype().toUpperCase()) {
											case LIFE:
												createCoiLifeRequest(disbursementBean, disbursement, insurance, customerBasicInfo, demographicInformation);
												break;
											case ASSET:
												createCoiAssetRequest(disbursementBean, disbursement, insurance, customerBasicInfo, demographicInformation);
												break;
											case EMI_COVER:
												createCoiEmiProtectRequest(disbursementBean, disbursement, insurance, customerBasicInfo, demographicInformation);
												break;
											default:
												logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Unknown insurance type: " + insurance.getInsurancetype());
										}
									}
								});
							} else {
								logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside createInsuranceCOI() no insurance data available");
							}
						} else {
							logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside createInsuranceCOI() partner ref number is Partnerrefnumber : " + insurance.getPartnerrefnumber());
						}
					}catch (Exception e) {
						logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "Error while creating COI for insurance : " + insurance.getInsurancedetkey(), e);
					}
				}
			}
		} catch (IntegrationException e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "Error Message : ", e);
			throw e;
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "Error Message : ", e);
			throw e;
		}
	}

	private void createCoiLifeRequest(DisbursementBean disbursementBean, Disbursement disbursement, InsuranceDetails insurance, CustomerBasicInfo customerBasicInfo, DemographicInformation demographicInformation) {
		logger.debug(CLASSNAME,BFLLoggerComponent.SERVICE,"Started createCoiLifeRequest()" + "insurance : " + insurance + "customerBasicInfo : " + customerBasicInfo + "demographicInformation : " + demographicInformation);
		try {
			CreateCoiLifeRequest createCoiLifeRequest = new CreateCoiLifeRequest();
			createCoiLifeRequest.setApplicationId(disbursementBean.getApplicationId());
			createCoiLifeRequest.setInsuranceRefId(String.valueOf(insurance.getInsurancedetkey()));
			if(Objects.nonNull(disbursementBean.getBranchInfo()) && StringUtils.hasLength(disbursementBean.getBranchInfo().getCode())) {
				createCoiLifeRequest.setBranchCode(disbursementBean.getBranchInfo().getCode());
			}else {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Branch code is not available in disbursementBean insuranceDetKey" + insurance.getInsurancedetkey());
				throw new IntegrationException("Branch code is not available in disbursementBean");
			}

			setLifeAddressDetails(customerBasicInfo, createCoiLifeRequest);

			createCoiLifeRequest.setConstruct(SELF);

			Map<String, String> startEndPaymentDateMap = fetchStartEndDatePaymentDate(disbursementBean, insurance);

			createCoiLifeRequest.setStartDate(startEndPaymentDateMap.get(START_DATE));
			createCoiLifeRequest.setEndDate(startEndPaymentDateMap.get(END_DATE));
			createCoiLifeRequest.setPaymentDate(startEndPaymentDateMap.get(PYAMENT_DATE));
			createCoiLifeRequest.setLoanTerm(String.valueOf(Integer.parseInt(disbursementBean.getLoanInformation().getTenure()) / MONTHS_IN_YEAR));
			createCoiLifeRequest.setDateOfDisbursement(startEndPaymentDateMap.get(START_DATE));

			createCoiLifeRequest.setLoanAccountNumber(disbursement.getProspectcode());
			createCoiLifeRequest.setLoanAmount(String.valueOf(disbursementBean.getLoanInformation().getSanctionLoanAmount()));
			createCoiLifeRequest.setLoanInterestRate(disbursementBean.getLoanInformation().getRoi());
			createCoiLifeRequest.setLoanType(disbursementBean.getL3ProductCode());
			createCoiLifeRequest.setProposerName(String.valueOf(formatName(demographicInformation.getName())));
			if (null != demographicInformation.getEmail() && !demographicInformation.getEmail().isEmpty()) {
				createCoiLifeRequest.setProposerEmail(demographicInformation.getEmail().stream().findFirst().get().getEmail());
			}
			SimpleDateFormat originalFormat = new SimpleDateFormat(INPUT_DOB_FORMAT);
			Date proposerDOB = null;
			try {
				proposerDOB = originalFormat.parse(demographicInformation.getDateOfBirth());
			} catch (Exception e) {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "createCoiLifeRequest() Error Occurs While Date Parsing", e);
				throw new IntegrationException("Error Occurs While Date Parsing" + "Error Message : " + e);
			}
			createCoiLifeRequest.setProposerDob(getFormatedDate(proposerDOB));

			//Need to null check
			if (null != demographicInformation.getPersonalPanNumber()) {
				createCoiLifeRequest.setProposerDocumentNumber(demographicInformation.getPersonalPanNumber());
				createCoiLifeRequest.setProposerDocumentType("PAN");
			}

			createCoiLifeRequest.setProposerGender(demographicInformation.getGender().getValue());
			createCoiLifeRequest.setProposerMobile(demographicInformation.getPhoneNumber());
			createCoiLifeRequest.setProposerOcccupation(demographicInformation.getOccupationDetails());

			createCoiLifeRequest.setSumInsured(insurance.getSumassured());
			createCoiLifeRequest.setTenure(String.valueOf(insurance.getTenor() / MONTHS_IN_YEAR));
			createCoiLifeRequest.setPremium(insurance.getPremiumammount());

			List<Person> personList = new ArrayList<>();
			Person person = new Person();

			setInsuredDetails(insurance, demographicInformation, person, customerBasicInfo, disbursementBean);
			setNomineeDetails(insurance, person);
			pedquestionlist(person, personList);

			personList.add(person);
			createCoiLifeRequest.setPersons(personList);

			CreateLifeCoiResponse createLifeCoiResponse = finhaatApiIntegrationService.createCoiLifeInsurance(createCoiLifeRequest, new HttpHeaders());
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "End createCoiLifeRequest() createLifeCoiResponse : " + createLifeCoiResponse);
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "createCoiLifeRequest() Error Message : ", e);
			throw new RuntimeException(e);
		}
	}

	private void createCoiEmiProtectRequest(DisbursementBean disbursementBean, Disbursement disbursement, InsuranceDetails insurance, CustomerBasicInfo customerBasicInfo, DemographicInformation demographicInformation) {
		logger.debug(CLASSNAME,BFLLoggerComponent.SERVICE,"Started createCoiEmiProtectRequest()" + "insurance : " + insurance + "customerBasicInfo : " + customerBasicInfo + "demographicInformation : " + demographicInformation);
		try {
			CreateCoiEmiProtectRequest createCoiEmiProtectRequest = new CreateCoiEmiProtectRequest();
			createCoiEmiProtectRequest.setApplicationId(disbursementBean.getApplicationId());
			createCoiEmiProtectRequest.setInsuranceRefId(String.valueOf(insurance.getInsurancedetkey()));
			if(Objects.nonNull(disbursementBean.getBranchInfo()) && StringUtils.hasLength(disbursementBean.getBranchInfo().getCode())) {
				createCoiEmiProtectRequest.setBranchCode(disbursementBean.getBranchInfo().getCode());
			}else {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Branch code is not available in disbursementBean insuranceDetKey" + insurance.getInsurancedetkey());
				throw new IntegrationException("Branch code is not available in disbursementBean");
			}

			setEmiProtectAddressDetails(customerBasicInfo, createCoiEmiProtectRequest);
			Map<String, String> startEndPaymentDateMap = fetchStartEndDatePaymentDate(disbursementBean, insurance);

			createCoiEmiProtectRequest.setConstruct(FAMILYFLOATER);
			createCoiEmiProtectRequest.setStartDate(startEndPaymentDateMap.get(START_DATE));
			createCoiEmiProtectRequest.setEndDate(startEndPaymentDateMap.get(END_DATE));
			createCoiEmiProtectRequest.setPaymentDate(startEndPaymentDateMap.get(PYAMENT_DATE));
			int emiAmount = (int) Double.parseDouble(disbursementBean.getEmiAmount());
			createCoiEmiProtectRequest.setEmiAmount(String.valueOf(emiAmount));
			createCoiEmiProtectRequest.setLoanAccountNumber(disbursement.getProspectcode());
			createCoiEmiProtectRequest.setLoanAmount(String.valueOf(disbursementBean.getLoanInformation().getSanctionLoanAmount()));
			createCoiEmiProtectRequest.setLoanInterestRate(disbursementBean.getLoanInformation().getRoi());
			createCoiEmiProtectRequest.setLoanType(disbursementBean.getL3ProductCode());
			createCoiEmiProtectRequest.setSumInsured(insurance.getSumassured());
			createCoiEmiProtectRequest.setTenure(String.valueOf(insurance.getTenor() / MONTHS_IN_YEAR));
			createCoiEmiProtectRequest.setPremium(insurance.getPremiumammount());

			List<Person> personList = new ArrayList<>();
			Person person = new Person();

			setInsuredDetails(insurance, demographicInformation, person, customerBasicInfo, disbursementBean);
			person.setPersonInGoodHealth(true);

			personList.add(person);
			createCoiEmiProtectRequest.setPersons(personList);

			CreateEmiProtectCoiResponse createEmiProtectCoiResponse = finhaatApiIntegrationService.createCoiEmiProtect(createCoiEmiProtectRequest, new HttpHeaders());
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "End createCoiEmiProtectRequest() createEmiProtectCoiResponse : " + createEmiProtectCoiResponse);
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "createCoiEmiProtectRequest() Error Message : ", e);
			throw new RuntimeException(e);
		}
	}

	private static void pedquestionlist(Person person, List<Person> personList) {
		PedQuestionList pedquestionlist = new PedQuestionList();
		List<Question> questions= new ArrayList<>();
		Question question = new Question();
		questions.add(question);
		pedquestionlist.setSome(questions);
		person.setPedquestionlist(pedquestionlist);
	}

	private void createCoiAssetRequest(DisbursementBean disbursementBean, Disbursement disbursement, InsuranceDetails insurance, CustomerBasicInfo customerBasicInfo, DemographicInformation demographicInformation) {
		logger.debug(CLASSNAME,BFLLoggerComponent.SERVICE,"Started createCoiAssetRequest()" + "insurance : " + insurance + "customerBasicInfo : " + customerBasicInfo + "demographicInformation : " + demographicInformation);
		try {
			CreateCoiAssetRequest createCoiAssetRequest = new CreateCoiAssetRequest();

			createCoiAssetRequest.setApplicationId(disbursementBean.getApplicationId());
			createCoiAssetRequest.setInsuranceRefId(String.valueOf(insurance.getInsurancedetkey()));
			if(Objects.nonNull(disbursementBean.getBranchInfo()) && StringUtils.hasLength(disbursementBean.getBranchInfo().getCode())) {
				createCoiAssetRequest.setBranchCode(disbursementBean.getBranchInfo().getCode());
			}else {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Branch code is not available in disbursementBean insuranceDetKey" + insurance.getInsurancedetkey());
				throw new IntegrationException("Branch code is not available in disbursementBean");
			}

			setAssetAddressDetails(customerBasicInfo, createCoiAssetRequest);

			Map<String, String> startEndPaymentDateMap = fetchStartEndDatePaymentDate(disbursementBean, insurance);

			createCoiAssetRequest.setStartDate(startEndPaymentDateMap.get(START_DATE));
			createCoiAssetRequest.setEndDate(startEndPaymentDateMap.get(END_DATE));
			createCoiAssetRequest.setPaymentDate(startEndPaymentDateMap.get(PYAMENT_DATE));
			createCoiAssetRequest.setLoanTerm(String.valueOf(Integer.parseInt(disbursementBean.getLoanInformation().getTenure()) / MONTHS_IN_YEAR));
			createCoiAssetRequest.setDateOfDisbursement(startEndPaymentDateMap.get(START_DATE));
			createCoiAssetRequest.setLoanAccountNumber(disbursement.getProspectcode());
			createCoiAssetRequest.setLoanAmount(String.valueOf(disbursementBean.getLoanInformation().getSanctionLoanAmount()));
			createCoiAssetRequest.setLoanType(disbursementBean.getL3ProductCode());
			createCoiAssetRequest.setOwnedOrrented(disbursementBean.getAssetDetials().get(0).getPropertyUsage().getValue());
			createCoiAssetRequest.setProposerName(String.valueOf(formatName(demographicInformation.getName())));
			if (null != demographicInformation.getEmail() && !demographicInformation.getEmail().isEmpty()) {
				createCoiAssetRequest.setProposerEmail(demographicInformation.getEmail().stream().findFirst().get().getEmail());
			}
			createCoiAssetRequest.setProposerGender(demographicInformation.getGender().getValue());
			createCoiAssetRequest.setProposerMobile(demographicInformation.getPhoneNumber());
			createCoiAssetRequest.setMemberGuardianName(formatName(demographicInformation.getFatherName()).toString());
			if (null != demographicInformation.getRelation() && null != demographicInformation.getRelation().getValue()) {
				createCoiAssetRequest.setMemberRelationshipWithPrimaryInsured(demographicInformation.getRelation().getValue());
			} else {
				createCoiAssetRequest.setMemberRelationshipWithPrimaryInsured(SELF);
			}

			createCoiAssetRequest.setTenure(String.valueOf(insurance.getTenor() / MONTHS_IN_YEAR));
			createCoiAssetRequest.setNetPremium(insurance.getPremiumammount());

			SimpleDateFormat originalFormat = new SimpleDateFormat(INPUT_DOB_FORMAT);
			Date proposerDOB = null;
			try {
				proposerDOB = originalFormat.parse(demographicInformation.getDateOfBirth());
			} catch (Exception e) {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "createCoiAssetRequest() Error Occurs While Date Parsing", e);
				throw new IntegrationException("Error Occurs While Date Parsing" + "Error Message : " + e);
			}
			createCoiAssetRequest.setProposerDob(getFormatedDate(proposerDOB));

			setNomineeDetails(insurance, createCoiAssetRequest);
			setAssetDetails(disbursementBean, demographicInformation, createCoiAssetRequest, insurance);

			CreateAssetCoiResponse createAssetCoiResponse = finhaatApiIntegrationService.createCoiAssetInsurance(createCoiAssetRequest, new HttpHeaders());
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "End createCoiAssetRequest() createAssetCoiResponse : " + createAssetCoiResponse);
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "createCoiAssetRequest() Error Message : ", e);
			throw new RuntimeException(e);
		}
	}

	private static void setNomineeDetails(InsuranceDetails insurance, CreateCoiAssetRequest createCoiAssetRequest) {
		if(null != insurance.getInsuranceNomineeDetails() && !insurance.getInsuranceNomineeDetails().isEmpty()) {
			Nominee nominee = new Nominee();
			List<InsuranceNomineeDetails> insuranceNomineeDetailsList = insurance.getInsuranceNomineeDetails();

			for (InsuranceNomineeDetails insuranceNomineeDetails : insuranceNomineeDetailsList) {
				Date dob = insuranceNomineeDetails.getNomineedob();
				nominee.setDob(getFormatedDate(dob));
				nominee.setName(insuranceNomineeDetails.getNomineename());
				nominee.setRelation(insuranceNomineeDetails.getNomineerelationship());

				if ("22".equalsIgnoreCase(insuranceNomineeDetails.getNomineegender())) {
					nominee.setGender(MALE);
				} else if ("21".equalsIgnoreCase(insuranceNomineeDetails.getNomineegender())) {
					nominee.setGender(FEMALE);
				} else {
					nominee.setGender(OTHER_STRING);
				}
				long age = calculateAge(dob);
				if (null != insuranceNomineeDetails.getGuardianname() && age < AGE_18) {
					Date dobGuardian = insuranceNomineeDetails.getGuardiandob();
					long guardianAge = calculateAge(dobGuardian);
					nominee.setGuardianAge(String.valueOf(guardianAge));
					nominee.setMinor(Y);
					nominee.setNomineeGuardianName(insuranceNomineeDetails.getGuardianname());
					nominee.setNomineeGuardianRelationshipWithNominee(insuranceNomineeDetails.getGuardianrelationship());
				} else {
					nominee.setMinor(N);
				}
				createCoiAssetRequest.setNominee(nominee);
				break;
			}
		}
	}

	private static void setAssetDetails(DisbursementBean disbursementBean, DemographicInformation demographicInformation, CreateCoiAssetRequest createCoiAssetRequest,InsuranceDetails insuranceDetails) {
		List<AssetDetail> assetDetailList = new ArrayList<>();

		for (AssetDetails assetDetails : disbursementBean.getAssetDetials()) {
			AssetDetail assetDetail = new AssetDetail();
			assetDetail.setPartnerRefNo(assetDetails.getPropertyId());
			assetDetail.setBuildingAge(assetDetails.getBuildingAge());
			assetDetail.setConstructionType(CONSTRUCTION_TYPE_PUCCA);
			assetDetail.setBasementRisk(NO);
			assetDetail.setFloor(assetDetails.getFloor());
			assetDetail.setMobile(demographicInformation.getPhoneNumber());
			if (null != assetDetails.getAssetAddress()) {
				AddressInfo assetAddress = assetDetails.getAssetAddress();
				assetDetail.setCountry(assetAddress.getCountry().getValue());
				assetDetail.setState(assetAddress.getState().getValue());
				assetDetail.setCity(assetAddress.getCity().getValue());
				assetDetail.setAddress1(assetAddress.getAddressLine1());
				assetDetail.setAddress2(assetAddress.getAddressLine2());
				assetDetail.setPincode(assetAddress.getPincode());
			}
			assetDetail.setBasisforsumInsured(Integer.parseInt(insuranceDetails.getSumassured()));
			createCoiAssetRequest.setOwnedOrrented(assetDetails.getPropertyUsage().getValue());
			createCoiAssetRequest.setValueOfCollateral(String.valueOf(assetDetails.getMarketValue()));
			assetDetailList.add(assetDetail);
		}
		createCoiAssetRequest.setAssetDetails(assetDetailList);
	}

	private Map<String,String> fetchStartEndDatePaymentDate (DisbursementBean disbursementBean, InsuranceDetails insurance) {

		Map<String, String> statEndPaymentDateMap = new HashMap<>();

		SimpleDateFormat originalFormat = new SimpleDateFormat(INPUT_DOB_FORMAT);
		Date startDate = null;
		try {
			startDate = originalFormat.parse(disbursementBean.getTrancheInfo().getDisbursalDate());
		}catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "fetchStartEndDatePaymentDate() Error Message : ", e);
			throw new IntegrationException("Error Occurs While Date Parsing"+"Error Message : " +e);
		}
		String startDatePaymentDate = getFormatedDate(startDate);

		Calendar calendar = Calendar.getInstance();
		calendar.setTime(startDate);
		calendar.add(Calendar.MONTH, insurance.getTenor().intValue()); // Add 36 months
		Date endDate = calendar.getTime();

		statEndPaymentDateMap.put(START_DATE,startDatePaymentDate);
		statEndPaymentDateMap.put(PYAMENT_DATE,startDatePaymentDate);
		statEndPaymentDateMap.put(END_DATE,getFormatedDate(endDate));

		return statEndPaymentDateMap;
	}

	private void setInsuredDetails(InsuranceDetails insurance, DemographicInformation demographicInformation, Person person, CustomerBasicInfo customerBasicInfo, DisbursementBean disbursementBean) {
		Insured insured = new Insured();
		insured.setPartnerPersonRefNumber(demographicInformation.getCustId());
		insured.setFirstName(demographicInformation.getName().getFirstName());
		insured.setLastName(demographicInformation.getName().getLastName());

		insured.setDob(covertDateFormat(INPUT_DOB_FORMAT,
				demographicInformation.getDateOfBirth(), FINHAAT_INPUT_DOB_FORMAT));

		insured.setGender(demographicInformation.getGender().getValue());
		insured.setMobile(demographicInformation.getPhoneNumber());
		insured.setMaritalStatus(demographicInformation.getMaritalStatus().getValue());
		//Need to pass qualification
		insured.setQualification(demographicInformation.getEducationQualification().getValue());
//		insured.setQualification(demographicInformation.getOccupationDetails());
		if(null != demographicInformation.getEmail() && !demographicInformation.getEmail().isEmpty()) {
			insured.setEmail(demographicInformation.getEmail().stream().findFirst().get().getEmail());
		}

		if(!customerBasicInfo.getAddressInfo().isEmpty()) {
			AddressInfo addressInfo = customerBasicInfo.getAddressInfo().stream().filter(e -> e.getAddressType().getKey().equals(50L)).findFirst().orElse(new AddressInfo());
			insured.setPincode(addressInfo.getPincode());
		}

		if(!EMI_COVER.equalsIgnoreCase(insurance.getInsurancetype())) {
			if(!CollectionUtils.isEmpty(insurance.getInsuranceApplicants()) && Objects.nonNull(insurance.getInsuranceApplicants()) && Objects.nonNull(insurance.getInsuranceApplicants().get(0))) {
				insured.setWeight(null != insurance.getInsuranceApplicants().get(0).getWeight() ? String.valueOf(insurance.getInsuranceApplicants().get(0).getWeight()) : null);
				insured.setHeight(null != insurance.getInsuranceApplicants().get(0).getHeight() ? convertCmToFeetInches(insurance.getInsuranceApplicants().get(0).getHeight()) : null);
			}else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "Insurance applicant details not found");
			}
		}
		insured.setGuardianName(formatName(demographicInformation.getFatherName()).toString());

		//need to check pan null
		if (Objects.nonNull(demographicInformation.getPersonalPanNumber())) {
			insured.setDocumentNumber(demographicInformation.getPersonalPanNumber());
			insured.setDocumentType(PAN);
		} else if (Objects.nonNull(demographicInformation.getVoterId())) {
			insured.setDocumentNumber(demographicInformation.getVoterId());
			insured.setDocumentType(VI);
		} else if (Objects.nonNull(demographicInformation.getDrivingLicense())) {
			insured.setDocumentNumber(demographicInformation.getDrivingLicense());
			insured.setDocumentType(DL);
		} else if (Objects.nonNull(demographicInformation.getPassportNumber())) {
			insured.setDocumentNumber(demographicInformation.getPassportNumber());
			insured.setDocumentType(OTH);
		}

		if(null != insurance.getInsuranceNomineeDetails() && !CollectionUtils.isEmpty(insurance.getInsuranceNomineeDetails()) && null != insurance.getInsuranceNomineeDetails().get(0).getNomineedob()) {
			Date dob = insurance.getInsuranceNomineeDetails().get(0).getNomineedob();
			long age = calculateAge(dob);
			if (age < AGE_18 && !CollectionUtils.isEmpty(insurance.getInsuranceNomineeDetails()) && null != insurance.getInsuranceNomineeDetails().get(0).getGuardianname()) {
				insured.setGuardianName(insurance.getInsuranceNomineeDetails().get(0).getGuardianname());
			}
		}

		insured.setAnnualIncome(demographicInformation.getAnnualIncome());
		insured.setExpectedPremium(insurance.getPremiumammount());
//		Not required
//      insured.setNatureOfWork(demographicInformation.get);
		insured.setOccupation(demographicInformation.getOccupationDetails());

		//need to padd from business
		insured.setRelationFromPrimary(SELF);
//		insured.setRelationFromPrimary(demographicInformation.getRelation().getValue());
		person.setInsured(insured);
	}

	public StringBuilder formatName(Name name) {
		StringBuilder formattedName = new StringBuilder();
		if (null != name) {

			if (null != name.getFirstName()) {
				formattedName.append(name.getFirstName());
			}
			if (null != name.getMiddleName()) {
				formattedName.append(" " + name.getMiddleName());
			}
			if (null != name.getLastName()) {
				formattedName.append(" " + name.getLastName());
			}
		}
		return formattedName;
	}

	private String convertCmToFeetInches(double cm) {
		double inches = cm / 2.54;
		int feet = (int) (inches / 12);
		double remainingInches = inches % 12;
		return feet + "." + String.format("%.0f", remainingInches);
	}

	@Override
	public CustomerCreateSwapResponse callCustomerCreateAndSwapAPI(ApplicationInformationBean applicationInformationBean, Long applicationkey, HttpHeaders headers) {

			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Started callCustomerCreateAndSwapAPI applicationkey : " + applicationkey);
			CustomerCreateSwapResponse customerCreateSwapResponse = new CustomerCreateSwapResponse();
			CustomerSwapResponseBean customerSwapResponseBean = null;

			try {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "saveCreateCustomerDetails Request : " + applicationInformationBean);
				CreateCustomerResponse createCustomerResponse = saveCreateCustomerDetails(applicationInformationBean, new HttpHeaders());
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "saveCreateCustomerDetails Response : " + createCustomerResponse);
				if (null != createCustomerResponse && createCustomerResponse.getStatus().equals("S")) {

					CustomerSwapRequestBean customerSwapRequestBean = new CustomerSwapRequestBean();
					customerSwapRequestBean.setNewCustomerId(applicationInformationBean.getCustId());
					customerSwapRequestBean.setOldCustomerId(applicationInformationBean.getOldCustId());
					customerSwapRequestBean.setLocationInfo(applicationInformationBean.getLocationInfo());
					customerSwapRequestBean.setStage(applicationInformationBean.getStage());

					logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "saveCreateCustomerDetails Request : " + customerSwapRequestBean);
					customerSwapResponseBean = customerSwap(applicationInformationBean.getApplicationId(),customerSwapRequestBean,new HttpHeaders());
					logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "New customer id passing to LMS " + createCustomerResponse.getCustomerId());

					customerCreateSwapResponse.setNewCustId(createCustomerResponse.getCustomerId());
					customerCreateSwapResponse.setOldCustId(applicationInformationBean.getOldCustId());
					customerCreateSwapResponse.setCreateCustomerResponse(createCustomerResponse);
					customerCreateSwapResponse.setCustomerSwapResponseBean(customerSwapResponseBean);
				}else {
					customerCreateSwapResponse.setCreateCustomerResponse(createCustomerResponse);
					customerCreateSwapResponse.setCustomerSwapResponseBean(customerSwapResponseBean);
					logger.error(CLASSNAME,BFLLoggerComponent.SERVICE,"Customer creation fail createCustomerResponse : " + createCustomerResponse);
				}

				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "End callCustomerCreateAndSwapAPI Response : " + customerCreateSwapResponse);
				return customerCreateSwapResponse;
			} catch (VridhiIntegrationServiceException e) {
				logger.error(CLASSNAME,BFLLoggerComponent.SERVICE,"Customer creation fail error : ", e);
					throw e;
			}catch (Exception e){
				logger.error(CLASSNAME,BFLLoggerComponent.SERVICE,"Customer creation fail error : ", e);
				throw e;
		}
    }

	private void updateTrancheStatus(Disbursement disbursement, DisbursalAPIResponse disbursalAPIResponse, LmsBusinessDate lmsBusinessDate) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Started updateTrancheStatus method, disbursementkey : " + disbursement.getDisbursementkey());
		List<Tranche> trancheList = null;
		try {
			if (null != disbursalAPIResponse
					&& disbursalAPIResponse.getSTATUS().equalsIgnoreCase(VridhiIntegrationConstant.S)) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"updateTrancheStatus() - Fetching Ready for Disbursement tranche for disbursementkey : "
								+ disbursement.getDisbursementkey());
				trancheList = trancheRepository.findByDisbursementKeyAndStatusAndIsActive(
						disbursement.getDisbursementkey(), VridhiIntegrationConstant.READY_FOR_DISBURSEMENT,
						VridhiIntegrationConstant.ISACTIVE);
				nullObjectCheck(trancheList,
						"updateTrancheStatus() - Ready for Disbursement tranche not fount for disbursement key : "
								+ disbursement.getDisbursementkey(),
						HttpStatus.INTERNAL_SERVER_ERROR);
				trancheList.forEach(tranche -> {
					logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
							"updateTrancheStatus() - Marking tarnche as AUTHORIZED for tranchekey : "
									+ tranche.getTrancheDetKey());
					tranche.setStatus(VridhiIntegrationConstant.AUTHORIZED);
					tranche.setLstUpdateDt(new Timestamp(System.currentTimeMillis()));
					tranche.setBusinessDate(lmsBusinessDate.getBusinessdate());
					trancheRepository.saveAndFlush(tranche);
					savingTrancheLogs(tranche);
					publishUserTaskEvent(tranche,disbursement.getApplicationkey());
				});
			}
		} catch (VridhiIntegrationServiceException e) {
			throw e;
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"updateTrancheStatus() - Technical exception occured while updating tranche status, disbursementkey : "
							+ disbursement.getDisbursementkey() + ", exception : " + e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(
					HttpStatus.INTERNAL_SERVER_ERROR.toString(),
					"updateTrancheStatus() - Technical exception occured while updating tranche status, disbursementkey : "
							+ disbursement.getDisbursementkey()+ ", exception : " + e.getMessage()));
		}

	}
	
	private void publishUserTaskEvent(Tranche tranche, Long applicationkey) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Start publishUserTaskEvent for applicationKey : " + applicationkey);
		QueueMgmtCompltTaskReqBean completeTask = new QueueMgmtCompltTaskReqBean();
		completeTask.setApplicationkey(String.valueOf(applicationkey));
		completeTask.setActionBy(tranche.getLstUpdateBy());
		completeTask.setReferenceId(String.valueOf(tranche.getTrancheDetKey()));
		completeTask.setTaskCode("TRANCHE");
		eventPublisher.publishEventToUserTaskQueue(List.of(completeTask),"COMPLETED", applicationkey);		
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"End publishUserTaskEvent for applicationKey : " + applicationkey);

	}

	private void savingTrancheLogs(Tranche tranche) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Inside savingTrancheLogs method, trancheDetKey : " + tranche.getTrancheDetKey());
		TrancheLog trancheLog = new TrancheLog();
		trancheLog.setBusinessDate(tranche.getBusinessDate());
		trancheLog.setCreatedBy(tranche.getCreatedBy());
		trancheLog.setCreatedDt(new Timestamp(System.currentTimeMillis()));
		trancheLog.setCurrentOwner(tranche.getCurrentOwner());
		trancheLog.setDisbursalAmt(tranche.getDisbursalAmt());
		trancheLog.setDisbursalDate(tranche.getDisbursalDate());
		trancheLog.setDisbursementDocId(tranche.getDisbursementDocId());
		trancheLog.setFeeAdjustedAmt(tranche.getFeeAdjustedAmt());
		trancheLog.setIsActive(tranche.getIsActive());
		trancheLog.setLoginDocId(tranche.getLoginDocId());
		trancheLog.setPreviousOwner(tranche.getPreviousOwner());
		trancheLog.setRemarks(tranche.getRemarks());
		trancheLog.setStatus(tranche.getStatus());
		trancheLog.setTrancheDetKey(tranche.getTrancheDetKey());
		trancheLog.setEmi(tranche.getEmi());
		trancheLog.setRequestedAmt(tranche.getRequestedAmt());	
		trancheLogRepository.save(trancheLog);
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Exiting savingTrancheLogs method, trancheDetKey : " + tranche.getTrancheDetKey());

	}

	
	private Status checkForInitiated(DisbursementBean disbursementBean, Long trancheKey, Disbursement disbursement) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Inside checkForInitiated method, trancheKey : " + trancheKey);
		Status status = new Status();
		try {
			List<DisbursementStage> existingPreDisbursalStageList = disbursementStageRepository
					.findByDisbursementkeyAndApinameAndIsactive(disbursement.getDisbursementkey(),
							VridhiIntegrationConstant.PRE_DISBURSAL_API, VridhiIntegrationConstant.ISACTIVE);
			if (!CollectionUtils.isEmpty(existingPreDisbursalStageList)) {
				if (VridhiIntegrationConstant.I.equals(existingPreDisbursalStageList.get(0).getStatus())) {
					checkTimeDiffPreDisbursal(disbursementBean, disbursement, status, existingPreDisbursalStageList);
				} else {
					status.setPreDisbursal(existingPreDisbursalStageList.get(0).getStatus());
				}
			}
			List<DisbursementStage> existingDisbursalStageList = disbursementStageRepository
					.findByTranchekeyAndApinameAndIsactiveOrderByCreateddtDesc(trancheKey,
							VridhiIntegrationConstant.DISBURSAL_API, VridhiIntegrationConstant.ISACTIVE);
			if (!CollectionUtils.isEmpty(existingDisbursalStageList)) {
				if (VridhiIntegrationConstant.I.equals(existingDisbursalStageList.get(0).getStatus())) {
					checkTimeDiffDisbursal(disbursementBean, disbursement, status, existingDisbursalStageList);
				} else {
					status.setDisbursal(existingDisbursalStageList.get(0).getStatus());
				}
			}
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"End checkForInitiated method, trancheKey : " + trancheKey);
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"checkForInitiated() - Technical Exception occured, exception : " + e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"checkForInitiated() - Technical Exception occured, exception : " + e.getMessage()));
		}
		return status;
	}

	private void checkTimeDiffDisbursal(DisbursementBean disbursementBean, Disbursement disbursement, Status status,
			List<DisbursementStage> existingDisbursalStageList) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Start checkTimeDiffDisbursal method");
		try {
			Timestamp disbursalTimeStamp = existingDisbursalStageList.get(0).getLstupdatedt();
			Timestamp currentTimeStamp = Timestamp.valueOf(LocalDateTime.now());
			long minutesDifference = Duration
					.between(disbursalTimeStamp.toLocalDateTime(), currentTimeStamp.toLocalDateTime()).toMinutes();
			if (minutesDifference >= differenceInMinutes) {
				DisbursalAPIResponse disbursalInitiatedResponse = new DisbursalAPIResponse();
				disbursalInitiatedResponse.setSTATUS(VridhiIntegrationConstant.F);
				disbursalInitiatedResponse.setMESSAGE("NO RESPONSE FROM LMS");
				saveDisbursalDetailsInDB(disbursementBean, disbursement, new DisbursalAPIRequest(),
						disbursalInitiatedResponse);
				status.setDisbursal(VridhiIntegrationConstant.F);
			} else {
				status.setDisbursal(existingDisbursalStageList.get(0).getStatus());
			}
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"checkTimeDiffDisbursal() - Technical Exception occured, exception : " + e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"checkTimeDiffDisbursal() - Technical Exception occured, exception : " + e));
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "End checkTimeDiffDisbursal method");
	}

	private void checkTimeDiffPreDisbursal(DisbursementBean disbursementBean, Disbursement disbursement, Status status,
			List<DisbursementStage> existingPreDisbursalStageList) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Start checkTimeDiffPreDisbursal method");
		try {
			Timestamp preDisbursalTimeStamp = existingPreDisbursalStageList.get(0).getLstupdatedt();
			Timestamp currentTimeStamp = Timestamp.valueOf(LocalDateTime.now());
			long minutesDifference = Duration
					.between(preDisbursalTimeStamp.toLocalDateTime(), currentTimeStamp.toLocalDateTime()).toMinutes();
			if (minutesDifference >= differenceInMinutes) {
				PreDisbursalAPIResponse preDisbursalAPIResponseInitiate = new PreDisbursalAPIResponse();
				preDisbursalAPIResponseInitiate.setMESSAGE("NO RESPONSE FROM LMS");
				preDisbursalAPIResponseInitiate.setSTATUS(VridhiIntegrationConstant.F);
				savePreDisbursalDetailsInDB(disbursementBean, disbursement, new PreDisbursalAPIRequest(),
						preDisbursalAPIResponseInitiate);
				status.setPreDisbursal(VridhiIntegrationConstant.F);
			} else {
				status.setPreDisbursal(existingPreDisbursalStageList.get(0).getStatus());
			}
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"checkTimeDiffPreDisbursal() - Technical Exception occured, exception : " + e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"checkTimeDiffPreDisbursal() - Technical Exception occured, exception : " + e));
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "End checkTimeDiffPreDisbursal method");
	}
	
	
	private void savePreDisbursalDetails(DisbursementBean disbursementBean, Disbursement disbursement) {
		Date requestDatetime = new Date();
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Inside savePreDisbursalDetails method, applicationId : " + disbursementBean.getApplicationId());
		PreDisbursalAPIRequest preDisbursalAPIRequest = null;
		Gson gson = new Gson();
		String preDisbursalAPIRequestJson = null;
		String preDisbursalAPIResponseJson = null;
		PreDisbursalAPIResponse preDisbursalAPIResponse = null;
		try {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"savePreDisbursalDetails() - Mapping Pre-Disbursal API request, applicationId : "
							+ disbursementBean.getApplicationId());
			preDisbursalAPIRequest = mapPreDisbursalAPIRequest(disbursementBean);
			preDisbursalAPIRequestJson = gson.toJson(preDisbursalAPIRequest);
			saveInMongo(disbursementBean.getApplicationId(), preDisbursalAPIRequest, null, null,
					VridhiIntegrationConstant.PRE_DISBURSAL_API,null, preDisbursalUrl, requestDatetime);
			PreDisbursalAPIResponse preDisbursalAPIResponseInitiate = new PreDisbursalAPIResponse();
			preDisbursalAPIResponseInitiate.setMESSAGE("PRE-DISBURSAL INITIATED SUCCESSFULLY");
			preDisbursalAPIResponseInitiate.setSTATUS(VridhiIntegrationConstant.I);
			savePreDisbursalDetailsInDB(disbursementBean, disbursement, preDisbursalAPIRequest,
					preDisbursalAPIResponseInitiate);
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"savePreDisbursalDetails() - Calling Pre-Disbursal API with request : "
							+ preDisbursalAPIRequestJson);
			preDisbursalAPIResponseJson = lmsApiHelper.callLmsApi(preDisbursalAPIRequestJson, preDisbursalUrl);
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"savePreDisbursalDetails() - Response from Pre-Disbursal API : " + preDisbursalAPIResponseJson);
			preDisbursalAPIResponse = gson.fromJson(preDisbursalAPIResponseJson, PreDisbursalAPIResponse.class);
			List<ExternalApiMongodata> disbursalRecords = mongoDBRepository.fetchObjectByApplicationIdAndLosIdentifierAndLmsApiName(
					vridhiDisbursementMongoTemplate, disbursementBean.getApplicationId(),
					VridhiIntegrationConstant.PRE_DISBURSAL_API,
					null, vridhiDisbursementCollectionName);
			ExternalApiMongodata externalApiMongodata = disbursalRecords.get(disbursalRecords.size()-1);
			updateInMongo(disbursementBean.getApplicationId(), preDisbursalAPIRequest, preDisbursalAPIResponse, null,
					VridhiIntegrationConstant.PRE_DISBURSAL_API,null, preDisbursalUrl,externalApiMongodata.get_id(), requestDatetime);
			savePreDisbursalDetailsInDB(disbursementBean, disbursement, preDisbursalAPIRequest,
					preDisbursalAPIResponse);
		} catch (VridhiIntegrationServiceException e) {
			throw e;
		} catch (Exception e) {
			if (null != preDisbursalAPIRequest && StringUtils.hasLength(preDisbursalAPIResponseJson)) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"saveNewLoanDetails() - Saving error response in mongo, applicationId - "
								+ disbursementBean.getApplicationId() + ", errorResponse - "
								+ preDisbursalAPIRequestJson);
				List<ExternalApiMongodata> disbursalRecords = mongoDBRepository
						.fetchObjectByApplicationIdAndLosIdentifierAndLmsApiName(vridhiDisbursementMongoTemplate,
								disbursementBean.getApplicationId(), VridhiIntegrationConstant.PRE_DISBURSAL_API, null,
								vridhiDisbursementCollectionName);
				ExternalApiMongodata externalApiMongodata = disbursalRecords.get(disbursalRecords.size() - 1);
				updateInMongo(disbursementBean.getApplicationId(), preDisbursalAPIRequest, preDisbursalAPIResponse,
						preDisbursalAPIResponseJson, VridhiIntegrationConstant.PRE_DISBURSAL_API, null, preDisbursalUrl,
						externalApiMongodata.get_id(), requestDatetime);
			}
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"savePreDisbursalDetails() - Technical Exception occured, exception : " + e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"savePreDisbursalDetails() - Technical Exception occured, exception : " + e.getMessage()));
		}

	}

	private void savePreDisbursalDetailsInDB(DisbursementBean disbursementBean, Disbursement disbursement,
			PreDisbursalAPIRequest preDisbursalAPIRequest, PreDisbursalAPIResponse preDisbursalAPIResponse) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Inside savePreDisbursalDetailsInDB method, applicationId : " + disbursementBean.getApplicationId());

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"savePreDisbursalDetailsInDB() - Fetching existing Pre-Disbursal details in disbursal stage, disbursementKey : "
						+ disbursement.getDisbursementkey());
		List<DisbursementStage> existingdisbursementStageList = disbursementStageRepository
				.findByDisbursementkeyAndApinameAndIsactive(disbursement.getDisbursementkey(),
						VridhiIntegrationConstant.PRE_DISBURSAL_API, VridhiIntegrationConstant.ISACTIVE);

		if (!CollectionUtils.isEmpty(existingdisbursementStageList)) {
			for (DisbursementStage existingdisbursementStage : existingdisbursementStageList) {
				existingdisbursementStage.setIsactive(VridhiIntegrationConstant.INACTIVE);
				existingdisbursementStage.setLstupdateby(VridhiIntegrationConstant.SYSTEM);
				existingdisbursementStage.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
				disbursementStageRepository.saveAndFlush(existingdisbursementStage);
			}
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"savePreDisbursalDetailsInDB() - Exisiting disbursement Stage details marked inactive for disbursementKey :- "
							+ disbursement.getDisbursementkey());
		}

		DisbursementStage disbursementStage = new DisbursementStage();
		disbursementStage.setDisbursementkey(disbursement.getDisbursementkey());
		disbursementStage.setStage(disbursementBean.getStage());
		disbursementStage.setStatus(preDisbursalAPIResponse.getSTATUS());
		disbursementStage.setStatusmessage(preDisbursalAPIResponse.getMESSAGE());
		disbursementStage.setApiname(VridhiIntegrationConstant.PRE_DISBURSAL_API);
		disbursementStage.setReferenceid(preDisbursalAPIRequest.getAUTHENTICATION().getUNIQUE_REQUEST_ID());
		disbursementStage.setIsactive(VridhiIntegrationConstant.ISACTIVE);
		disbursementStage.setCreatedby(VridhiIntegrationConstant.SYSTEM);
		disbursementStage.setCreateddt(new Timestamp(System.currentTimeMillis()));
		disbursementStage.setLstupdateby(VridhiIntegrationConstant.SYSTEM);
		disbursementStage.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
		disbursementStageRepository.saveAndFlush(disbursementStage);
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"savePreDisbursalDetailsInDB() - Saved data in disbursment stage for applicationId - "
						+ disbursementBean.getApplicationId());

	}

	private PreDisbursalAPIRequest mapPreDisbursalAPIRequest(DisbursementBean disbursementBean) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Inside mapPreDisbursalAPIRequest method, request : " + disbursementBean);
		PreDisbursalAPIRequest preDisbursalAPIRequest = new PreDisbursalAPIRequest();
		AuthenticationBean authenticationBean = mapAuthentication(disbursementBean.getLocationInfo(),
				disbursementBean.getApplicationId());
		preDisbursalAPIRequest.setAUTHENTICATION(authenticationBean);
		mapPreDisbursalBasicInfo(disbursementBean, preDisbursalAPIRequest);
		mapPreDisbursalApplicantDetails(disbursementBean, preDisbursalAPIRequest);
		mapPreDisbursalAssetDetails(disbursementBean, preDisbursalAPIRequest);
//		mapPreDisbursalInsuranceDetails(disbursementBean, preDisbursalAPIRequest);
		mapPreDisbursalLoanDetails(disbursementBean, preDisbursalAPIRequest);
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Ending mapPreDisbursalAPIRequest method.");
		return preDisbursalAPIRequest;
	}
	
	private AuthenticationBean mapAuthentication(LocationInfo locationInfo, String applicationId) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside mapAuthentication method.");
		AuthenticationBean authenticationBean = new AuthenticationBean();
		authenticationBean.setAPP_NAME(appName);
		authenticationBean.setAPP_PASS(appPass);
		authenticationBean.setDEVICE_ID(deviceId);
		if (null != locationInfo && StringUtils.hasLength(locationInfo.getIpAddress())
				&& StringUtils.hasLength(locationInfo.getLatitude())
				&& StringUtils.hasLength(locationInfo.getLongitude())) {
			authenticationBean.setIPADDRESS(locationInfo.getIpAddress());
			authenticationBean.setLATITUDE(locationInfo.getLatitude());
			authenticationBean.setLONGITUDE(locationInfo.getLongitude());
		} else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapAuthentication() - IP address, Latitude and Longitude is required for partner authentication, applicationId - "
							+ applicationId);
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
					HttpStatus.BAD_REQUEST.toString(),
					"mapAuthentication() - IP address, Latitude and Longitude is required for partner authentication, applicationId - "
							+ applicationId));
		}
		authenticationBean.setUNIQUE_REQUEST_ID(RandomStringUtils.random(25, true, true));
		authenticationBean.setUSER_ID(userId);
		return authenticationBean;
	}

	private void mapPreDisbursalLoanDetails(DisbursementBean disbursementBean,
			PreDisbursalAPIRequest preDisbursalAPIRequest) {

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Inside mapPreDisbursalLoanDetails method, applicationId : " + disbursementBean.getApplicationId());
		QmProduct qmProductScheme = null;
		LoanInformation loanInformation = disbursementBean.getLoanInformation();
		if (null == loanInformation) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapPreDisbursalLoanDetails() - Loan details be null or empty, applicationId : "
							+ disbursementBean.getApplicationId());
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
					new ErrorBean(HttpStatus.BAD_REQUEST.toString(),
							"mapPreDisbursalLoanDetails() - Loan details be null or empty, applicationId : "
									+ disbursementBean.getApplicationId()));
		}

		PreDisbursalLoanDetails preDisbursalLoanDetails = new PreDisbursalLoanDetails();

		if (null != disbursementBean.getSchemeType()
				&& StringUtils.hasLength(disbursementBean.getSchemeType().getCode())) {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapPreDisbursalLoanDetails() - Fetching LMSKey for scheme Type LOSCode - "
							+ disbursementBean.getSchemeType().getCode());
			qmProductScheme = qmProductRepository.findByLoscodeAndIsactive(disbursementBean.getSchemeType().getCode(),
					VridhiIntegrationConstant.ISACTIVE);
			if (null != qmProductScheme) {
				preDisbursalLoanDetails.setSCHEME(qmProductScheme.getLmskey());
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapPreDisbursalLoanDetails() - Mapping of Scheme Type code : "
								+ disbursementBean.getProductTypeInfo().getCode() + ", applicationId : "
								+ disbursementBean.getApplicationId());
				throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
						new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
								"mapPreDisbursalLoanDetails() - Mapping of Scheme Type code : "
										+ disbursementBean.getProductTypeInfo().getCode() + ", applicationId : "
										+ disbursementBean.getApplicationId()));
			}
		} else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapPreDisbursalLoanDetails() - Scheme Type Code is required for mapping, applicationId - "
							+ disbursementBean.getApplicationId());
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
					new ErrorBean(HttpStatus.BAD_REQUEST.toString(),
							"mapPreDisbursalLoanDetails() - Scheme Type Code is required for mapping, applicationId - "
									+ disbursementBean.getApplicationId()));
		}

		preDisbursalLoanDetails.setAPP_FORM_NUMBER(disbursementBean.getApplicationId());

		if (null != disbursementBean.getProductSubTypeInfo()
				&& StringUtils.hasLength(disbursementBean.getProductSubTypeInfo().getCode())) {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapNewLoanBasicInfo_LoanInfo() - Fetching LMSKey for Product SubType LOSCode - "
							+ disbursementBean.getProductSubTypeInfo().getCode());
			QmPurposeOfLoan purposeOfLoan = qmPurposeOfLoanRepository.findByLoscodeAndQmproductlmskeyAndIsactive(
					disbursementBean.getProductSubTypeInfo().getCode(), qmProductScheme.getLmskey(),
					VridhiIntegrationConstant.ISACTIVE);
			if (null != purposeOfLoan) {
				preDisbursalLoanDetails.setPURPOSE(purposeOfLoan.getLmskey());
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapPreDisbursalLoanDetails() - Mapping not found of Product SubType code : "
								+ disbursementBean.getProductSubTypeInfo().getCode() + ", applicationId : "
								+ disbursementBean.getApplicationId());
				throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
						new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
								"mapPreDisbursalLoanDetails() - Mapping not found of Product SubType code : "
										+ disbursementBean.getProductSubTypeInfo().getCode() + ", applicationId : "
										+ disbursementBean.getApplicationId()));
			}
		} else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapNewLoanBasicInfo_LoanInfo() - Product SubType Code is required for mapping, applicationId - "
							+ disbursementBean.getApplicationId());
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
					HttpStatus.BAD_REQUEST.toString(),
					"mapNewLoanBasicInfo_LoanInfo() - Product SubType Code is required for mapping, applicationId - "
							+ disbursementBean.getApplicationId()));
		}

		if (null != loanInformation.getBaseRateType()
				&& StringUtils.hasLength(loanInformation.getBaseRateType().getCode())) {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapPreDisbursalLoanDetails() - Fetching LMSKey for Base Rate Type LOSCode - "
							+ loanInformation.getBaseRateType().getCode());
			QmBaseRateType qmBaseRateType = qmBaseRateTypeRepository.findByLoscodeAndIsactive(
					loanInformation.getBaseRateType().getCode(), VridhiIntegrationConstant.ISACTIVE);
			if (null != qmBaseRateType) {
				preDisbursalLoanDetails.setBASE_RATE_TYPE(qmBaseRateType.getLmscode());
			}
//			else {
//				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
//						"mapPreDisbursalLoanDetails() - Mapping of Base rate type code : "
//								+ disbursementBean.getProductSubTypeInfo().getCode() + ", applicationId : "
//								+ disbursementBean.getApplicationId());
//				throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
//						new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
//								"mapPreDisbursalLoanDetails() - Mapping of Base rate type code : "
//										+ disbursementBean.getProductSubTypeInfo().getCode() + ", applicationId : "
//										+ disbursementBean.getApplicationId()));
//			}
		}
//		else {
//			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
//					"mapPreDisbursalLoanDetails() - Base Rate Type Code is required for mapping, applicationId - "
//							+ disbursementBean.getApplicationId());
//			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
//					HttpStatus.BAD_REQUEST.toString(),
//					"mapPreDisbursalLoanDetails() - Base Rtae Type Code is required for mapping, applicationId - "
//							+ disbursementBean.getApplicationId()));
//		}

		preDisbursalLoanDetails
				.setSPREAD(StringUtils.hasLength(loanInformation.getSpread()) ? loanInformation.getSpread() : "");
		preDisbursalLoanDetails
				.setINS_RATE(StringUtils.hasLength(loanInformation.getRoi()) ? loanInformation.getRoi() : "");
		preDisbursalLoanDetails.setREPAYMENT_FREQUENCY(repaymentFrequency);
		preDisbursalLoanDetails.setINSTL_TYPE(installmentType);
		preDisbursalLoanDetails.setDUE_DAY(loanInformation.getDueDay());
		preDisbursalLoanDetails.setINSTL_NUMBER(loanInformation.getTenure());

		if (null != loanInformation.getRepaymentMode()
				&& StringUtils.hasLength(loanInformation.getRepaymentMode().getCode())) {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapPreDisbursalLoanDetails() - Fetching LMSKey for Repayment Mode LOSCode - "
							+ loanInformation.getRepaymentMode().getCode());
			QmRepaymentMode qmRepaymentMode = qmRepaymentModeRepository.findByLoscodeAndIsactive(
					loanInformation.getRepaymentMode().getCode(), VridhiIntegrationConstant.ISACTIVE);
			if (null != qmRepaymentMode) {
				preDisbursalLoanDetails.setREPAYMENT_MODE(qmRepaymentMode.getLmskey());
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapPreDisbursalLoanDetails() - Mapping not found of Repayment mode code : "
								+ disbursementBean.getProductSubTypeInfo().getCode() + ", applicationId : "
								+ disbursementBean.getApplicationId());
				throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
						new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
								"mapPreDisbursalLoanDetails() - Mapping not found of Base Repayment mode code : "
										+ disbursementBean.getProductSubTypeInfo().getCode() + ", applicationId : "
										+ disbursementBean.getApplicationId()));
			}
		} else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapPreDisbursalLoanDetails() - Repayment Mode Code is required for mapping, applicationId - "
							+ disbursementBean.getApplicationId());
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
					HttpStatus.BAD_REQUEST.toString(),
					"mapPreDisbursalLoanDetails() - Repayment Mode Code is required for mapping, applicationId - "
							+ disbursementBean.getApplicationId()));
		}

		preDisbursalLoanDetails.setSANCTION_AMOUNT(loanInformation.getSanctionLoanAmount());
		preDisbursalLoanDetails.setLOAN_AMOUNT(loanInformation.getRequestedLoanAmount());
//		preDisbursalLoanDetails.setRELATIONSHIP_MANAGER(StringUtils.hasLength(disbursementBean.getRelationshipManager()) ? disbursementBean.getRelationshipManager() : "");
		preDisbursalLoanDetails.setADD_TO_LOAN_AMT(VridhiIntegrationConstant.Y);

		preDisbursalAPIRequest.setLOAN_DETAILS(preDisbursalLoanDetails);
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Exit mapPreDisbursalLoanDetails Method.");

	}

	private void mapPreDisbursalAssetDetails(DisbursementBean disbursementBean,
			PreDisbursalAPIRequest preDisbursalAPIRequest) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Inside mapPreDisbursalAssetDetails method, applicationId : " + disbursementBean.getApplicationId());
		List<PreDisbursalAsset> preDisbursalAssetList = new ArrayList<>();
		List<AssetDetails> assetDetailList = disbursementBean.getAssetDetials();

		if (!CollectionUtils.isEmpty(assetDetailList)) {
			assetDetailList.forEach(assetDetails -> {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapPreDisbursalAssetDetails() - Mapping Asset details, applicationId : "
								+ disbursementBean.getApplicationId() + ", assetID : " + assetDetails.getPropertyId());
				PreDisbursalAsset preDisbursalAsset = new PreDisbursalAsset();

				mapPreDisbursal_AssetDetails(disbursementBean, assetDetails, preDisbursalAsset);

				mapPreDisbursal_LegalTechinicalValuation(assetDetails, preDisbursalAsset);

				preDisbursalAssetList.add(preDisbursalAsset);
			});
		}

		preDisbursalAPIRequest.setASSET(preDisbursalAssetList);
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Ending mapPreDisbursalAssetDetails method, applicationId : " + disbursementBean.getApplicationId());
	}

	private void mapPreDisbursal_LegalTechinicalValuation(AssetDetails assetDetails,
			PreDisbursalAsset preDisbursalAsset) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Inside mapPreDisbursal_LegalTechinicalValuation with assetId : " + assetDetails.getPropertyId());
		List<PreDisbursalLegalValuation> legalValuationList = new ArrayList<>();
		PreDisbursalLegalValuation preDisbursalLegalValuation = new PreDisbursalLegalValuation();
		preDisbursalLegalValuation.setPROPERTY_CODE(assetDetails.getPropertyId());
		legalValuationList.add(preDisbursalLegalValuation);

		preDisbursalAsset.setLEGAL_VALUATION(legalValuationList);

		List<PreDisbursalTechnicalValuation> technicalValuationList = new ArrayList<>();
		PreDisbursalTechnicalValuation preDisbursalTechnicalValuation = new PreDisbursalTechnicalValuation();
		preDisbursalTechnicalValuation.setPROPERTY_CODE(assetDetails.getPropertyId());
		preDisbursalTechnicalValuation.setCURRENT_MARKETVALUE(null != assetDetails.getMarketValue() ?  String.valueOf(assetDetails.getMarketValue()) : null);
		technicalValuationList.add(preDisbursalTechnicalValuation);

		preDisbursalAsset.setTECHNICAL_VALUATION(technicalValuationList);
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Ending mapPreDisbursal_LegalTechinicalValuation method, assetId : " + assetDetails.getPropertyId());
	}

	private void mapPreDisbursal_AssetDetails(DisbursementBean disbursementBean, AssetDetails assetDetails,
			PreDisbursalAsset preDisbursalAsset) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Starting mapPreDisbursal_AssetDetails method, applicationId : " + disbursementBean.getApplicationId()
						+ ", assetId : " + assetDetails.getPropertyId());
		PreDisbursalAssetDetails preDisbursalAssetDetails = new PreDisbursalAssetDetails();

		preDisbursalAssetDetails.setPROPERTY_CODE(assetDetails.getPropertyId());

		if (null != assetDetails.getAssetCategory()
				&& StringUtils.hasLength(assetDetails.getAssetCategory().getCode())) {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapPreDisbursal_AssetDetails() - Fetching LMSKey for Business LOSCode - "
							+ assetDetails.getAssetCategory().getCode());
			QmAssetCategory qmAssetCategory = qmAssetCategoryRepository.findByLoscodeAndIsactive(
					assetDetails.getAssetCategory().getCode(), VridhiIntegrationConstant.ISACTIVE);
			if (null != qmAssetCategory) {
				preDisbursalAssetDetails.setASSET_CATEGORY(qmAssetCategory.getLmskey());
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapPreDisbursal_AssetDetails() - Mapping not found for Asset Category code : "
								+ assetDetails.getAssetCategory().getCode() + ", applicationId : "
								+ disbursementBean.getApplicationId());
				throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
						new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
								"mapPreDisbursal_AssetDetails() - Mapping not found for Asset Category code : "
										+ assetDetails.getAssetCategory().getCode() + ", applicationId : "
										+ disbursementBean.getApplicationId()));
			}
		} else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapPreDisbursal_AssetDetails() - Asset category Code is required for mapping, applicationId - "
							+ disbursementBean.getApplicationId());
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
					new ErrorBean(HttpStatus.BAD_REQUEST.toString(),
							"mapPreDisbursal_AssetDetails() - Asset Category Code is required for mapping, applicationId - "
									+ disbursementBean.getApplicationId()));
		}

		if (null != assetDetails.getPropertyType() && StringUtils.hasLength(assetDetails.getPropertyType().getCode())) {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapPreDisbursal_AssetDetails() - Fetching LMSKey for Business LOSCode - "
							+ assetDetails.getPropertyType().getCode());
			QmPropertyType qmPropertyType = qmPropertyTypeRepository.findByLoscodeAndIsactive(
					assetDetails.getPropertyType().getCode(), VridhiIntegrationConstant.ISACTIVE);
			if (null != qmPropertyType) {
				preDisbursalAssetDetails.setPROPERTY_TYPE(qmPropertyType.getLmskey());
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapPreDisbursal_AssetDetails() - Mapping not found for Property Type code : "
								+ assetDetails.getPropertyType().getCode() + ", applicationId : "
								+ disbursementBean.getApplicationId());
				throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
						new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
								"mapPreDisbursal_AssetDetails() - Mapping not found for Property Type code : "
										+ assetDetails.getPropertyType().getCode() + ", applicationId : "
										+ disbursementBean.getApplicationId()));
			}
		} else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapPreDisbursal_AssetDetails() - Property Type Code is required for mapping, applicationId - "
							+ disbursementBean.getApplicationId());
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
					new ErrorBean(HttpStatus.BAD_REQUEST.toString(),
							"mapPreDisbursal_AssetDetails() - Property Type Code is required for mapping, applicationId - "
									+ disbursementBean.getApplicationId()));
		}

		if (null != assetDetails.getPropertyUsage()
				&& StringUtils.hasLength(assetDetails.getPropertyUsage().getCode())) {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapPreDisbursal_AssetDetails() - Fetching LMSKey for Business LOSCode - "
							+ assetDetails.getPropertyUsage().getCode());
			QmConstructionStatus qmConstructionStatus = qmConstructionStatusRepository.findByLoscodeAndIsactive(
					assetDetails.getPropertyUsage().getCode(), VridhiIntegrationConstant.ISACTIVE);
			if (null != qmConstructionStatus) {
				preDisbursalAssetDetails.setCONSTRUCTION_STATUS(qmConstructionStatus.getLmskey());
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapPreDisbursal_AssetDetails() - Mapping not found for Property Usage code : "
								+ assetDetails.getPropertyUsage().getCode() + ", applicationId : "
								+ disbursementBean.getApplicationId());
				throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
						new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
								"mapPreDisbursal_AssetDetails() - Mapping not found for Property Usage code : "
										+ assetDetails.getPropertyUsage().getCode() + ", applicationId : "
										+ disbursementBean.getApplicationId()));
			}
		} else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapPreDisbursal_AssetDetails() - Property usage Code is required for mapping, applicationId - "
							+ disbursementBean.getApplicationId());
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
					new ErrorBean(HttpStatus.BAD_REQUEST.toString(),
							"mapPreDisbursal_AssetDetails() - Property usage Code is required for mapping, applicationId - "
									+ disbursementBean.getApplicationId()));
		}

		if (null != assetDetails.getMarketValue()) {
			preDisbursalAssetDetails.setEST_VALUATION_AMT(String.valueOf(assetDetails.getMarketValue()));
		} else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapPreDisbursal_AssetDetails() - Asset Estimate value amount is required for mapping, applicationId - "
							+ disbursementBean.getApplicationId());
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
					HttpStatus.BAD_REQUEST.toString(),
					"mapPreDisbursal_AssetDetails() - Asset Estimate value amount is required for mapping, applicationId - "
							+ disbursementBean.getApplicationId()));
		}

		AddressInfo assetAddress = assetDetails.getAssetAddress();
		if (null != assetAddress) {
			preDisbursalAssetDetails.setADDRESS_1(assetAddress.getAddressLine1());
			preDisbursalAssetDetails.setADDRESS_2(assetAddress.getAddressLine2());
			preDisbursalAssetDetails.setLANDMARK(assetAddress.getLandmark());
			if (null != assetAddress.getCity() && StringUtils.hasLength(assetAddress.getCity().getCode())) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapPreDisbursal_AssetDetails() - Fetching LMSKey for City LOSCode - "
								+ assetAddress.getCity().getCode());
				QmCityMaster qmCityMaster = qmCityMasterRepository
						.findByLoscodeAndIsactive(assetAddress.getCity().getCode(), VridhiIntegrationConstant.ISACTIVE);
				if (null != qmCityMaster) {
					preDisbursalAssetDetails.setCITY(qmCityMaster.getLmskey());
				} else {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							"mapPreDisbursal_AssetDetails() - Mapping not found for city code : "
									+ assetAddress.getCity().getCode() + ", applicationId : "
									+ disbursementBean.getApplicationId());
					throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
							new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
									"mapPreDisbursal_AssetDetails() - Mapping not found for City code : "
											+ assetAddress.getCity().getCode() + ", applicationId : "
											+ disbursementBean.getApplicationId()));
				}
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapPreDisbursal_AssetDetails() - City Code is required for mapping, applicationId - "
								+ disbursementBean.getApplicationId());
				throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
						new ErrorBean(HttpStatus.BAD_REQUEST.toString(),
								"mapPreDisbursal_AssetDetails() - City Code is required for mapping, applicationId - "
										+ disbursementBean.getApplicationId()));
			}

			if (null != assetAddress.getState() && StringUtils.hasLength(assetAddress.getState().getCode())) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapPreDisbursal_AssetDetails() - Fetching LMSKey for State LOSCode - "
								+ assetAddress.getState().getCode());
				QmStateMaster qmStateMaster = qmStateMasterRepository.findByLoscodeAndIsactive(
						assetAddress.getState().getCode(), VridhiIntegrationConstant.ISACTIVE);
				if (null != qmStateMaster) {
					preDisbursalAssetDetails.setSTATE(qmStateMaster.getLmskey());
				} else {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							"mapPreDisbursal_AssetDetails() - Mapping not found for State code : "
									+ assetAddress.getState().getCode() + ", applicationId : "
									+ disbursementBean.getApplicationId());
					throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
							new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
									"mapPreDisbursal_AssetDetails() - Mapping not found for City code : "
											+ assetAddress.getState().getCode() + ", applicationId : "
											+ disbursementBean.getApplicationId()));
				}
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapPreDisbursal_AssetDetails() - State Code is required for mapping, applicationId - "
								+ disbursementBean.getApplicationId());
				throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
						new ErrorBean(HttpStatus.BAD_REQUEST.toString(),
								"mapPreDisbursal_AssetDetails() - State Code is required for mapping, applicationId - "
										+ disbursementBean.getApplicationId()));
			}
			preDisbursalAssetDetails
					.setPIN_CODE(StringUtils.hasLength(assetAddress.getPincode()) ? assetAddress.getPincode() : "");
		} else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapPreDisbursal_AssetDetails() - Asset address is required for mapping, applicationId - "
							+ disbursementBean.getApplicationId());
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
					new ErrorBean(HttpStatus.BAD_REQUEST.toString(),
							"mapPreDisbursal_AssetDetails() - Asset address is required for mapping, applicationId - "
									+ disbursementBean.getApplicationId()));
		}

		List<PreDisbursalAssetDetailsCostEstimation> costEstimationList = new ArrayList<>();
		PreDisbursalAssetDetailsCostEstimation costEstimation = new PreDisbursalAssetDetailsCostEstimation();
		costEstimation.setPROPERTY_CODE(assetDetails.getPropertyId());
		costEstimation.setCOST(null != assetDetails.getMarketValue() ?  String.valueOf(assetDetails.getMarketValue()) : null);
		costEstimationList.add(costEstimation);
		preDisbursalAssetDetails.setCOST_ESTIMATION(costEstimationList);

		List<PreDisbursalAssetDetailsValuation> legalValList = new ArrayList<>();
		PreDisbursalAssetDetailsValuation legalVal = new PreDisbursalAssetDetailsValuation();
		legalVal.setPROPERTY_CODE(assetDetails.getPropertyId());
		legalValList.add(legalVal);
		preDisbursalAssetDetails.setLEGAL_VAL(legalValList);

		List<PreDisbursalAssetDetailsValuation> techValList = new ArrayList<>();
		PreDisbursalAssetDetailsValuation techVal = new PreDisbursalAssetDetailsValuation();
		techVal.setPROPERTY_CODE(assetDetails.getPropertyId());
		techValList.add(techVal);
		preDisbursalAssetDetails.setTECH_VAL(techValList);

		preDisbursalAsset.setASSET_DETAILS(preDisbursalAssetDetails);
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Ending mapPreDisbursal_AssetDetails method, applicationID : " + disbursementBean.getApplicationId()
						+ ", assetId : " + assetDetails.getPropertyId());
	}

	private void mapPreDisbursalApplicantDetails(DisbursementBean disbursementBean,
			PreDisbursalAPIRequest preDisbursalAPIRequest) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Started mapPreDisbursalApplicantDetails method, applicationId : "
						+ disbursementBean.getApplicationId());
		List<PreDisbursalApplicantDetailsBean> preDisbursalApplicantDetailsBeanList = new ArrayList<>();

		List<CustomerBasicInfo> customerBasicInfoList = disbursementBean.getCustomerBasicInfos();

		customerBasicInfoList.forEach(customerBasicInfo -> {

			PreDisbursalApplicantDetailsBean preDisbursalApplicantDetailsBean = new PreDisbursalApplicantDetailsBean();

			DemographicInformation demographicInformation = customerBasicInfo.getDemographicInformation();

			preDisbursalApplicantDetailsBean.setAPPLICANT_CODE(demographicInformation.getCustId());

			mapPreDisbursal_DemographicInformation(demographicInformation, preDisbursalApplicantDetailsBean,
					disbursementBean.getApplicationId());

			if (null != disbursementBean.getBusinessInfo()
					&& StringUtils.hasLength(disbursementBean.getBusinessInfo().getCode())) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapPreDisbursalApplicantDetails() - Fetching LMSKey for Business LOSCode - "
								+ disbursementBean.getBusinessInfo().getCode());
				QmConstitution qmConstitution = qmConstitutionRepository.findByLoscodeAndIsactive(
						disbursementBean.getBusinessInfo().getCode(), VridhiIntegrationConstant.ISACTIVE);
				if (null != qmConstitution) {
					preDisbursalApplicantDetailsBean.setCONSTITUTION(qmConstitution.getLmskey());
				} else {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							"mapPreDisbursalApplicantDetails() - Mapping not found for BusinessInfo code : "
									+ disbursementBean.getBusinessInfo().getCode() + ", applicationId : "
									+ disbursementBean.getApplicationId());
					throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
							new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
									"mapPreDisbursalApplicantDetails() - Mapping not found for BusinessInfo code : "
											+ disbursementBean.getBusinessInfo().getCode() + ", applicationId : "
											+ disbursementBean.getApplicationId()));
				}

			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapPreDisbursalApplicantDetails() - Business Code is required for mapping, applicationId - "
								+ disbursementBean.getApplicationId());
				throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
						HttpStatus.BAD_REQUEST.toString(),
						"mapPreDisbursalApplicantDetails() - Business Code is required for mapping, applicationId - "
								+ disbursementBean.getApplicationId()));
			}

			if (null != disbursementBean.getProductInfo()
					&& StringUtils.hasLength(disbursementBean.getProductInfo().getCode())) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapPreDisbursalApplicantDetails() - Fetching LMSKey for Product LOSCode - "
								+ disbursementBean.getProductInfo().getCode());
				QmCustEntityType qmCustEntityType = qmCustEntityTypeRepository.findByLoscodeAndIsactive(
						disbursementBean.getProductInfo().getCode(), VridhiIntegrationConstant.ISACTIVE);
				if (null != qmCustEntityType) {
					preDisbursalApplicantDetailsBean.setCUSTENTITYTYPE(qmCustEntityType.getLmskey());
				} else {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							"mapPreDisbursalApplicantDetails() - Mapping not found for ProductInfo code : "
									+ disbursementBean.getProductInfo().getCode() + ", applicationId : "
									+ disbursementBean.getApplicationId());
					throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
							new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
									"mapPreDisbursalApplicantDetails() - Mapping not found for ProductInfo code : "
											+ disbursementBean.getProductInfo().getCode() + ", applicationId : "
											+ disbursementBean.getApplicationId()));
				}
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapPreDisbursalApplicantDetails() - Product Code is required for mapping, applicationId - "
								+ disbursementBean.getApplicationId());
				throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
						HttpStatus.BAD_REQUEST.toString(),
						"mapPreDisbursalApplicantDetails() - Product Code is required for mapping, applicationId - "
								+ disbursementBean.getApplicationId()));
			}

			PreDisbursalAuthorisedSign preDisbursalAuthorisedSign = new PreDisbursalAuthorisedSign();
			preDisbursalAuthorisedSign.setAPPLICANT_CODE(disbursementBean.getCustId());
			preDisbursalApplicantDetailsBean.setAUTHORISED_SIGN(preDisbursalAuthorisedSign);

			CustomerDetailsRequestBean customerDetailsRequestBean = new CustomerDetailsRequestBean();
			customerDetailsRequestBean.setLocationInfo(disbursementBean.getLocationInfo());
			customerDetailsRequestBean.setCustomerId(demographicInformation.getCustId());
			customerDetailsRequestBean.setStage(disbursementBean.getStage());

			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapPreDisbursalApplicantDetails() - Fetching LMS Customer details for applicationID : "
							+ disbursementBean.getApplicationId() + ", custId : " + demographicInformation.getCustId());
			CustomerDetailsResponseBean customerDetailsResponseBean = getCustomerDetails(
					disbursementBean.getApplicationId(), customerDetailsRequestBean, null);

			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapPreDisbursalApplicantDetails() - Mapping Address details for applicationID : "
							+ disbursementBean.getApplicationId());
			mapPreDisbursal_AddressDetails(disbursementBean, preDisbursalApplicantDetailsBean, demographicInformation,
					customerBasicInfo.getAddressInfo(), customerDetailsResponseBean);

			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapPreDisbursalApplicantDetails() - Mapping Bank details for applicationID : "
							+ disbursementBean.getApplicationId());
			mapPreDisbursal_FinancialDetails(disbursementBean, preDisbursalApplicantDetailsBean,
					demographicInformation);

			preDisbursalApplicantDetailsBeanList.add(preDisbursalApplicantDetailsBean);
		});
		preDisbursalAPIRequest.setAPPLICANT_DETAILS(preDisbursalApplicantDetailsBeanList);
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Ending mapPreDisbursalApplicantDetails method, applicationID : "
						+ disbursementBean.getApplicationId());
	}

	private void mapPreDisbursal_FinancialDetails(DisbursementBean disbursementBean,
			PreDisbursalApplicantDetailsBean preDisbursalApplicantDetailsBean,
			DemographicInformation demographicInformation) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Starting mapPreDisbursal_FinancialDetails method, applicationId : "
						+ disbursementBean.getApplicationId());
		List<PreDisbursalFinancialDetails> preDisbursalFinancialDetailList = new ArrayList<>();

		List<BankDetail> bankDetailList = disbursementBean.getBankDetails();
		List<BankDetail> filtertedBankDetailList = null;

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"mapPreDisbursal_FinancialDetails() - Filtering bank details for applicationId : "
						+ disbursementBean.getApplicationId() + ", appAttrbKey + "
						+ demographicInformation.getAppAttrbKey());
		filtertedBankDetailList = bankDetailList.stream().filter(bankDetail -> (null != bankDetail
				&& null != bankDetail.getAccountType() //&& null != bankDetail.getAccountCategory()
//				&& StringUtils.hasLength(bankDetail.getAccountCategory().getCode())
				&& StringUtils.hasLength(bankDetail.getAccountType().getCode())
//				&& (VridhiIntegrationConstant.DISBURSEMENT.equalsIgnoreCase(bankDetail.getAccountCategory().getCode())
//						|| VridhiIntegrationConstant.REPAYMENT
//								.equalsIgnoreCase(bankDetail.getAccountCategory().getCode()))
				&& bankDetail.getAppAttrbKey().equals(demographicInformation.getAppAttrbKey())))
				.collect(Collectors.toList());

		filtertedBankDetailList.forEach(bankDetail -> {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapPreDisbursal_FinancialDetails() - Mapping bank details for applicationId : "
							+ disbursementBean.getApplicationId() + ", appAttrbKey + "
							+ demographicInformation.getAppAttrbKey());
			PreDisbursalFinancialDetails preDisbursalFinancialDetail = new PreDisbursalFinancialDetails();
			preDisbursalFinancialDetail.setAPPLICANT_CODE(demographicInformation.getCustId());
			if (null != bankDetail.getAccountType() && StringUtils.hasLength(bankDetail.getAccountType().getCode())) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapPreDisbursal_FinancialDetails() - Fetching LMSKey Gender LOSCode - "
								+ bankDetail.getAccountType().getCode());
				QmAccountType qmAccountType = qmAccountTypeRepository.findByLoscodeAndIsactive(
						bankDetail.getAccountType().getCode(), VridhiIntegrationConstant.ISACTIVE);
				if (null != qmAccountType) {
					preDisbursalFinancialDetail.setACCOUNT_TYPE(qmAccountType.getLmskey());
				} else {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							"mapPreDisbursal_FinancialDetails() - Mapping not found for Account type code : "
									+ bankDetail.getAccountType().getCode() + ", applicationId : "
									+ disbursementBean.getApplicationId() + ", appAttrbKey : "
									+ demographicInformation.getAppAttrbKey());
					throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
							new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
									"mapPreDisbursal_FinancialDetails() - Mapping not found for Account type code : "
											+ bankDetail.getAccountType().getCode() + ", applicationId : "
											+ disbursementBean.getApplicationId() + ", appAttrbKey : "
											+ demographicInformation.getAppAttrbKey()));
				}
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapPreDisbursal_FinancialDetails() - Account type Code is required for mapping, applicationId - "
								+ disbursementBean.getApplicationId() + ", appAttrbKey : "
								+ demographicInformation.getAppAttrbKey());
				throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
						HttpStatus.BAD_REQUEST.toString(),
						"mapPreDisbursal_FinancialDetails() - Account type Code is required for mapping, applicationId - "
								+ disbursementBean.getApplicationId() + ", appAttrbKey : "
								+ demographicInformation.getAppAttrbKey()));
			}
			preDisbursalFinancialDetail.setBENEFICIARY_NAME(
					StringUtils.hasLength(bankDetail.getBeneficiaryName()) ? bankDetail.getBeneficiaryName() : "");
			preDisbursalFinancialDetail.setACCOUNT_NUMBER(
					StringUtils.hasLength(bankDetail.getBankAccountNumber()) ? bankDetail.getBankAccountNumber() : "");
			preDisbursalFinancialDetail
					.setIFSC_CODE(StringUtils.hasLength(bankDetail.getIfscCode()) ? bankDetail.getIfscCode() : "");
			preDisbursalFinancialDetailList.add(preDisbursalFinancialDetail);
		});

		preDisbursalApplicantDetailsBean.setFINANCIAL_DETAILS(preDisbursalFinancialDetailList);
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"mapPreDisbursal_FinancialDetails() - Ending, applicationId : " + disbursementBean.getApplicationId());
	}

	private void mapPreDisbursal_AddressDetails(DisbursementBean disbursementBean,
			PreDisbursalApplicantDetailsBean preDisbursalApplicantDetailsBean,
			DemographicInformation demographicInformation, List<AddressInfo> addressInfoList,
			CustomerDetailsResponseBean customerDetailsResponseBean) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Started mapPreDisbursal_AddressDetails method, applicationID : " + disbursementBean.getApplicationId()
						+ ", appAtrbKey : " + demographicInformation.getAppAttrbKey());
		List<PreDisbursalAddressDetails> preDisbursalAddressDetailList = new ArrayList<>();
		List<AddressInfo> filtertedAddressInfoList = null;
		List<Email> emailList = demographicInformation.getEmail();
		List<Email> filtertedEmailList = null;

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"mapPreDisbursal_AddressDetails() - Filtering address details for Current, office and permanent address and Journey, applicationId - "
						+ disbursementBean.getApplicationId() + ", appAttrbKey : "
						+ demographicInformation.getAppAttrbKey());
		filtertedAddressInfoList = addressInfoList.stream().filter(addressInfo -> (null != addressInfo.getAddressType()
				&& StringUtils.hasLength(addressInfo.getAddressType().getCode())
				&& (VridhiIntegrationConstant.CURRENT.equalsIgnoreCase(addressInfo.getAddressType().getCode())
						|| VridhiIntegrationConstant.PERM.equalsIgnoreCase(addressInfo.getAddressType().getCode())
						|| VridhiIntegrationConstant.OFFICE.equalsIgnoreCase(addressInfo.getAddressType().getCode()))
				&& addressInfo.getAddressSource().equalsIgnoreCase(VridhiIntegrationConstant.JOURNEY)))
				.collect(Collectors.toList());
		if (CollectionUtils.isEmpty(filtertedAddressInfoList)) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapPreDisbursal_AddressDetails() - Journey's Current address required for mapping, applicationId - "
							+ disbursementBean.getApplicationId() + ", appAttrbKey : "
							+ demographicInformation.getAppAttrbKey());
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
					HttpStatus.BAD_REQUEST.toString(),
					"mapPreDisbursal_AddressDetails() - Journey's Current address required for mapping, applicationId - "
							+ disbursementBean.getApplicationId() + ", appAttrbKey : "
							+ demographicInformation.getAppAttrbKey()));
		}

		for (AddressInfo addressInfo : filtertedAddressInfoList) {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapPreDisbursal_AddressDetails() - Mapping Address details for ApplicationId : "
							+ disbursementBean.getApplicationId() + ", addresskey : " + addressInfo.getAddressKey());
			PreDisbursalAddressDetails preDisbursalAddressDetail = new PreDisbursalAddressDetails();
			if (null != customerDetailsResponseBean
					&& customerDetailsResponseBean.getStatus().equalsIgnoreCase(VridhiIntegrationConstant.S)) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapPreDisbursal_AddressDetails() - Mapping existing address ID of LMS, applicationID : "
								+ disbursementBean.getApplicationId() + ", appAttrbkey : "
								+ demographicInformation.getAppAttrbKey());
				if (VridhiIntegrationConstant.CURRENT.equalsIgnoreCase(addressInfo.getAddressType().getCode())
						&& !CollectionUtils.isEmpty(customerDetailsResponseBean.getResAddress())) {
					preDisbursalAddressDetail
							.setAPPLICANT_ADDRESS_ID(customerDetailsResponseBean.getResAddress().get(0).getAddressId());
				} else if (VridhiIntegrationConstant.PERM.equalsIgnoreCase(addressInfo.getAddressType().getCode())
						&& !CollectionUtils.isEmpty(customerDetailsResponseBean.getPerAddress())) {
					preDisbursalAddressDetail
							.setAPPLICANT_ADDRESS_ID(customerDetailsResponseBean.getPerAddress().get(0).getAddressId());
				} else if (VridhiIntegrationConstant.OFFICE.equalsIgnoreCase(addressInfo.getAddressType().getCode())
						&& !CollectionUtils.isEmpty(customerDetailsResponseBean.getOffAddress())) {
					preDisbursalAddressDetail
							.setAPPLICANT_ADDRESS_ID(customerDetailsResponseBean.getOffAddress().get(0).getAddressId());
				}
			}
			preDisbursalAddressDetail.setAPPLICANT_CODE(demographicInformation.getCustId());
			preDisbursalAddressDetail.setADDRESS1(
					StringUtils.hasLength(addressInfo.getAddressLine1()) ? addressInfo.getAddressLine1() : "");
			preDisbursalAddressDetail.setADDRESS2(
					StringUtils.hasLength(addressInfo.getAddressLine2()) ? addressInfo.getAddressLine2() : "");
			preDisbursalAddressDetail
					.setLANDMARK(StringUtils.hasLength(addressInfo.getLandmark()) ? addressInfo.getLandmark() : "");

			if (null != addressInfo.getCity() && StringUtils.hasLength(addressInfo.getCity().getCode())) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapPreDisbursal_AddressDetails() - Fetching LMSKey for City LOSCode - "
								+ addressInfo.getCity().getCode());
				QmCityMaster qmCityMaster = qmCityMasterRepository
						.findByLoscodeAndIsactive(addressInfo.getCity().getCode(), VridhiIntegrationConstant.ISACTIVE);
				if (null != qmCityMaster) {
					preDisbursalAddressDetail.setCITY(qmCityMaster.getLmskey());
				} else {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							"mapPreDisbursal_AddressDetails() - Mapping not found for City code : "
									+ addressInfo.getCity().getCode() + ", applicationId : "
									+ disbursementBean.getApplicationId() + ", addresskey : "
									+ addressInfo.getAddressKey());
					throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
							new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
									"mapPreDisbursal_AddressDetails() - Mapping not found for City code : "
											+ addressInfo.getCity().getCode() + ", applicationId : "
											+ disbursementBean.getApplicationId() + ", addresskey : "
											+ addressInfo.getAddressKey()));
				}
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapPreDisbursal_AddressDetails() - City Code is required for mapping, applicationId - "
								+ disbursementBean.getApplicationId() + ", addresskey : "
								+ addressInfo.getAddressKey());
				throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
						new ErrorBean(HttpStatus.BAD_REQUEST.toString(),
								"mapPreDisbursal_AddressDetails() - City Code is required for mapping, applicationId - "
										+ disbursementBean.getApplicationId() + ", addresskey : "
										+ addressInfo.getAddressKey()));
			}

			if (null != addressInfo.getState() && StringUtils.hasLength(addressInfo.getState().getCode())) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapPreDisbursal_AddressDetails() - Fetching LMSKey for State LOSCode - "
								+ addressInfo.getState().getCode());
				QmStateMaster qmStateMaster = qmStateMasterRepository
						.findByLoscodeAndIsactive(addressInfo.getState().getCode(), VridhiIntegrationConstant.ISACTIVE);
				if (null != qmStateMaster) {
					preDisbursalAddressDetail.setSTATE(qmStateMaster.getLmskey());
				} else {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							"mapPreDisbursal_AddressDetails() - Mapping not found for State code : "
									+ addressInfo.getState().getCode() + ", applicationId : "
									+ disbursementBean.getApplicationId() + ", addresskey : "
									+ addressInfo.getAddressKey());
					throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
							new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
									"mapPreDisbursal_AddressDetails() - Mapping not found for State code : "
											+ addressInfo.getState().getCode() + ", applicationId : "
											+ disbursementBean.getApplicationId() + ", addresskey : "
											+ addressInfo.getAddressKey()));
				}
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapPreDisbursal_AddressDetails() - State Code is required for mapping, applicationId - "
								+ disbursementBean.getApplicationId() + ", addresskey : "
								+ addressInfo.getAddressKey());
				throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
						HttpStatus.BAD_REQUEST.toString(),
						"mapPreDisbursal_AddressDetails() - State Code is required for mapping, applicationId - "
								+ disbursementBean.getApplicationId() + ", addresskey : "
								+ addressInfo.getAddressKey()));
			}

			preDisbursalAddressDetail
					.setPINCODE(StringUtils.hasLength(addressInfo.getPincode()) ? addressInfo.getPincode() : "");
			preDisbursalAddressDetail.setYEAR_OF_STAY_CURRENT_AREA(
					StringUtils.hasLength(addressInfo.getYearsAtAdd()) ? addressInfo.getYearsAtAdd() : "");
			preDisbursalAddressDetail.setMONTHS_OF_STAY_CURRENT_AREA(
					StringUtils.hasLength(addressInfo.getMonthsAtAdd()) ? addressInfo.getMonthsAtAdd() : "");
			if (null != addressInfo.getAddressType() && StringUtils.hasLength(addressInfo.getAddressType().getCode())) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapPreDisbursal_AddressDetails() - Fetching LMSKey for Address Type LOSCode - "
								+ addressInfo.getAddressType().getCode());
				QmAddressType qmAddressType = qmAddressTypeRepository.findByLoscodeAndIsactive(
						addressInfo.getAddressType().getCode(), VridhiIntegrationConstant.ISACTIVE);
				if (null != qmAddressType) {
					preDisbursalAddressDetail.setADDRESSTYPE(qmAddressType.getLmskey());
				} else {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							"mapPreDisbursal_AddressDetails() - Mapping not found for Address Type code : "
									+ addressInfo.getAddressType().getCode() + ", applicationId : "
									+ disbursementBean.getApplicationId() + ", addresskey : "
									+ addressInfo.getAddressKey());
					throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
							new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
									"mapPreDisbursal_AddressDetails() - Mapping not found for Address Type code : "
											+ addressInfo.getAddressType().getCode() + ", applicationId : "
											+ disbursementBean.getApplicationId() + ", addresskey : "
											+ addressInfo.getAddressKey()));
				}
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapPreDisbursal_AddressDetails() - Residence Type Code is required for mapping, applicationId - "
								+ disbursementBean.getApplicationId() + ", addresskey : "
								+ addressInfo.getAddressKey());
				throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
						HttpStatus.BAD_REQUEST.toString(),
						"mapPreDisbursal_AddressDetails() - Residence Type Code is required for mapping, applicationId - "
								+ disbursementBean.getApplicationId() + ", addresskey : "
								+ addressInfo.getAddressKey()));
			}
			
			if (VridhiIntegrationConstant.CURRENT.equalsIgnoreCase(addressInfo.getAddressType().getCode())) {
				preDisbursalAddressDetail.setMAILING_ADDRESS(VridhiIntegrationConstant.Y);
				preDisbursalAddressDetail.setDESTINATION_ADDRESS(VridhiIntegrationConstant.Y);
			}else {
				preDisbursalAddressDetail.setMAILING_ADDRESS(VridhiIntegrationConstant.N);
				preDisbursalAddressDetail.setDESTINATION_ADDRESS(VridhiIntegrationConstant.N);
			}
			preDisbursalAddressDetail.setCOMPANY_NAME(StringUtils.hasLength(addressInfo.getCompanyname()) ? addressInfo.getCompanyname() : "");
			preDisbursalAddressDetail.setGST_APPLICABLE(VridhiIntegrationConstant.N);
			preDisbursalAddressDetail.setCREATED_BY(userId);
			preDisbursalAddressDetail.setMOBILE1(demographicInformation.getPhoneNumber());
			preDisbursalAddressDetail.setMOBILE2(StringUtils.hasLength(demographicInformation.getAlternatePhoneNumber()) ?
					demographicInformation.getAlternatePhoneNumber() : "");


			if (!CollectionUtils.isEmpty(emailList)) {
				filtertedEmailList = emailList.stream()
						.filter(email -> (null != email && StringUtils.hasLength(email.getEmailTypeCd()))
								&& "PERSON1".equalsIgnoreCase(email.getEmailTypeCd()))
						.collect(Collectors.toList());
			}

			if (!CollectionUtils.isEmpty(filtertedEmailList)) {
				Email custEmail = filtertedEmailList.get(0);
				preDisbursalAddressDetail.setEMAIL(custEmail.getEmail());
			}
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapPreDisbursal_AddressDetails() - Adding address details to LMS request, applicationId : "
							+ disbursementBean.getApplicationId() + ", addresskey : " + addressInfo.getAddressKey());
			preDisbursalAddressDetailList.add(preDisbursalAddressDetail);
		}

		preDisbursalApplicantDetailsBean.setADDRESS_DETAILS(preDisbursalAddressDetailList);
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"mapPreDisbursal_AddressDetails() - Ending, applicationID : " + disbursementBean.getApplicationId());
	}

	private void mapPreDisbursal_DemographicInformation(DemographicInformation demographicInformation,
			PreDisbursalApplicantDetailsBean preDisbursalApplicantDetailsBean, String applicationId) {

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Started mapPreDisbursal_DemographicInformation, applicationID : " + applicationId);
		if (null != demographicInformation) {
			Name name = demographicInformation.getName();
			if (null != name) {
				if (!StringUtils.hasLength(name.getFirstName()) || !StringUtils.hasLength(name.getLastName())) {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							"mapPreDisbursal_DemographicInformation() - First Name and Last Name is required for mapping, applicationId - "
									+ applicationId);
					throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
							HttpStatus.BAD_REQUEST.toString(),
							"mapPreDisbursal_DemographicInformation() - First Name and Last Name is required for mapping, applicationId - "
									+ applicationId));
				}
				preDisbursalApplicantDetailsBean.setFNAME(name.getFirstName());
				preDisbursalApplicantDetailsBean
						.setMNAME(StringUtils.hasLength(name.getMiddleName()) ? name.getMiddleName() : "");
				preDisbursalApplicantDetailsBean.setLNAME(name.getLastName());
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapPreDisbursal_DemographicInformation() - Name is required for mapping, applicationId - "
								+ applicationId);
				throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
						HttpStatus.BAD_REQUEST.toString(),
						"mapPreDisbursal_DemographicInformation() - Name is required for mapping, applicationId - "
								+ applicationId));
			}

			Name fatherName = demographicInformation.getFatherName();
			if (null != fatherName) {
				if (!StringUtils.hasLength(fatherName.getFirstName())
						|| !StringUtils.hasLength(fatherName.getLastName())) {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							"mapPreDisbursal_DemographicInformation() - First Name and Last Name is required for mapping, applicationId - "
									+ applicationId);
					throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
							HttpStatus.BAD_REQUEST.toString(),
							"mapPreDisbursal_DemographicInformation() - First Name and Last Name is required for mapping, applicationId - "
									+ applicationId));
				}
				preDisbursalApplicantDetailsBean.setFATHER_FNAME(fatherName.getFirstName());
				preDisbursalApplicantDetailsBean.setFATHER_MNAME(
						StringUtils.hasLength(fatherName.getMiddleName()) ? fatherName.getMiddleName() : "");
				preDisbursalApplicantDetailsBean.setFATHER_LNAME(fatherName.getLastName());
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapPreDisbursal_DemographicInformation() - Father Name is required for mapping, applicationId - "
								+ applicationId);
				throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
						HttpStatus.BAD_REQUEST.toString(),
						"mapPreDisbursal_DemographicInformation() - Father Name is required for mapping, applicationId - "
								+ applicationId));
			}
			Name spouseName = demographicInformation.getSpouseName();

			if (null != spouseName) {
				preDisbursalApplicantDetailsBean.setSPOUSE_FNAME(
						StringUtils.hasLength(spouseName.getFirstName()) ? spouseName.getFirstName() : "");
				preDisbursalApplicantDetailsBean.setSPOUSE_MNAME(
						StringUtils.hasLength(spouseName.getMiddleName()) ? spouseName.getMiddleName() : "");
				preDisbursalApplicantDetailsBean.setSPOUSE_LNAME(
						StringUtils.hasLength(spouseName.getLastName()) ? spouseName.getLastName() : "");
			}
			preDisbursalApplicantDetailsBean
					.setNO_OF_DEPENDENTS(StringUtils.hasLength(demographicInformation.getNumberOfDependents())
							? demographicInformation.getNumberOfDependents()
							: "");
			
			preDisbursalApplicantDetailsBean.setTAN_NO(StringUtils.hasLength(demographicInformation.getTanNumber())
							? demographicInformation.getTanNumber()
							: "");
			
			preDisbursalApplicantDetailsBean
					.setCOMPANY_NAME(StringUtils.hasLength(demographicInformation.getCompanyName())
							? demographicInformation.getCompanyName()
							: "");
			
			if (null != demographicInformation.getRelation()
					&& StringUtils.hasLength(demographicInformation.getRelation().getCode())) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapNewLoanBasicInfo_LoanInfo() - Fetching LMSKey for Relation LOSCode - "
								+ demographicInformation.getRelation().getCode());
				QmRelation qmRelation = qmRelationRepository.findByLoscodeAndIsactive(
						demographicInformation.getRelation().getCode(), VridhiIntegrationConstant.ISACTIVE);
				if (null != qmRelation) {
					preDisbursalApplicantDetailsBean.setRELATION(qmRelation.getLmskey());
				}
			}
			
			if (null != demographicInformation.getEducationQualification()
					&& StringUtils.hasLength(demographicInformation.getEducationQualification().getCode())) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapNewLoanBasicInfo_LoanInfo() - Fetching LMSKey for Qualification LOSCode - "
								+ demographicInformation.getEducationQualification().getCode());
				QmQualification qmQualification = qmQualificationRepository.findByLoscodeAndIsactive(
						demographicInformation.getEducationQualification().getCode(),
						VridhiIntegrationConstant.ISACTIVE);
				if (null != qmQualification) {
					preDisbursalApplicantDetailsBean.setEDUCATIONAL_QUALIFICATION(qmQualification.getLmskey());
				}
			}
			
			if (null != demographicInformation.getReligion()
					&& StringUtils.hasLength(demographicInformation.getReligion().getCode())) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapNewLoanBasicInfo_LoanInfo() - Fetching LMSKey for Religion LOSCode - "
								+ demographicInformation.getReligion().getCode());
				QmReligion qmReligion = qmReligionRepository.findByLoscodeAndIsactive(
						demographicInformation.getReligion().getCode(),
						VridhiIntegrationConstant.ISACTIVE);
				if (null != qmReligion) {
					preDisbursalApplicantDetailsBean.setRELIGION(qmReligion.getLmskey());
				}
			}
			
			preDisbursalApplicantDetailsBean.setPSL(
					StringUtils.hasLength(demographicInformation.getPsl()) ? demographicInformation.getPsl() : "");
			
			if (null != demographicInformation.getApplicantType()
					&& StringUtils.hasLength(demographicInformation.getApplicantType().getCode())) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapNewLoanBasicInfo_LoanInfo() - Fetching LMSKey for Product LOSCode - "
								+ demographicInformation.getApplicantType().getCode());
				QmApplicantType qmApplicantType = qmApplicantTypeRepository.findByLoscodeAndIsactive(
						demographicInformation.getApplicantType().getCode(), VridhiIntegrationConstant.ISACTIVE);
				if (null != qmApplicantType) {
					preDisbursalApplicantDetailsBean.setAPPLICANT_TYPE(qmApplicantType.getLmskey());
				} else {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							"mapPreDisbursal_DemographicInformation() - Mapping for Applicant type code not found : "
									+ demographicInformation.getApplicantType().getCode() + ", applicationKey : "
									+ applicationId);
					throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(
							HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"mapPreDisbursal_DemographicInformation() - Mapping for Applicant type code not found : "
									+ demographicInformation.getApplicantType().getCode() + ", applicationKey : "
									+ applicationId));
				}
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapPreDisbursal_DemographicInformation() - Applicant Type Code is required for mapping, applicationId - "
								+ applicationId);
				throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
						HttpStatus.BAD_REQUEST.toString(),
						"mapPreDisbursal_DemographicInformation() - Applicant Type Code is required for mapping, applicationId - "
								+ applicationId));
			}
			preDisbursalApplicantDetailsBean.setVOTER_ID(StringUtils.hasLength(demographicInformation.getVoterId()) ? demographicInformation.getVoterId() : "");
			preDisbursalApplicantDetailsBean.setPASSPORTNO(StringUtils.hasLength(demographicInformation.getPassportNumber()) ? demographicInformation.getPassportNumber() : "");
			preDisbursalApplicantDetailsBean.setDRIVING_LICENCE_NO(StringUtils.hasLength(demographicInformation.getDrivingLicense()) ? demographicInformation.getDrivingLicense() : "");
			Reference gender = demographicInformation.getGender();
			if (null != gender && StringUtils.hasLength(gender.getCode())) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapPreDisbursal_DemographicInformation() - Fetching LMSKey Gender LOSCode - "
								+ gender.getCode());
				QmGender qmGender = qmGenderRepository.findByLoscodeAndIsactive(gender.getCode(),
						VridhiIntegrationConstant.ISACTIVE);
				if (null != qmGender) {
					preDisbursalApplicantDetailsBean.setGENDER(qmGender.getLmskey());
				} else {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							"mapPreDisbursal_DemographicInformation() - Mapping not found for gender code : "
									+ gender.getCode() + ", applicationKey : " + applicationId);
					throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
							new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
									"mapPreDisbursal_DemographicInformation() - Mapping not found for gender code : "
											+ gender.getCode() + ", applicationKey : " + applicationId));
				}
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapPreDisbursal_DemographicInformation() - Gender Code is required for mapping, applicationId - "
								+ applicationId);
				throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
						HttpStatus.BAD_REQUEST.toString(),
						"mapPreDisbursal_DemographicInformation() - Gender Code is required for mapping, applicationId - "
								+ applicationId));
			}

			if (null != demographicInformation.getMaritalStatus()
					&& StringUtils.hasLength(demographicInformation.getMaritalStatus().getCode())) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapPreDisbursal_DemographicInformation() - Fetching LMSKey Marital Status LOSCode - "
								+ gender.getCode());
				QmMaritalStatus qmMaritalStatus = qmMaritalStatusRepository.findByLoscodeAndIsactive(
						demographicInformation.getMaritalStatus().getCode(), VridhiIntegrationConstant.ISACTIVE);
				if (null != qmMaritalStatus) {
					preDisbursalApplicantDetailsBean.setMARITAL_STATUS(qmMaritalStatus.getLmskey());
				} else {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							"mapPreDisbursal_DemographicInformation() - Mapping not found for marital code : "
									+ demographicInformation.getMaritalStatus().getCode() + ", applicationKey : "
									+ applicationId);
					throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
							new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
									"mapPreDisbursal_DemographicInformation() - Mapping not found for marital code : "
											+ demographicInformation.getMaritalStatus().getCode()
											+ ", applicationKey : " + applicationId));
				}
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapPreDisbursal_DemographicInformation() - Marital Status is required for mapping, applicationId - "
								+ applicationId);
				throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
						HttpStatus.BAD_REQUEST.toString(),
						"mapPreDisbursal_DemographicInformation() - Marital Status is required for mapping, applicationId - "
								+ applicationId));
			}

			if (null != demographicInformation.getGender() && null != demographicInformation.getMaritalStatus()) {
				if (demographicInformation.getGender().getCode().equalsIgnoreCase(VridhiIntegrationConstant.M)) {
					preDisbursalApplicantDetailsBean.setSALUTATION(keyMr);
				} else if (demographicInformation.getGender().getCode().equalsIgnoreCase(VridhiIntegrationConstant.F)
						&& demographicInformation.getMaritalStatus().getCode()
								.equalsIgnoreCase(VridhiIntegrationConstant.M)) {
					preDisbursalApplicantDetailsBean.setSALUTATION(keyMrs);
				} else if (demographicInformation.getGender().getCode().equalsIgnoreCase(VridhiIntegrationConstant.F)
						&& demographicInformation.getMaritalStatus().getCode()
								.equalsIgnoreCase(VridhiIntegrationConstant.S)) {
					preDisbursalApplicantDetailsBean.setSALUTATION(keyMs);
				} else {
					preDisbursalApplicantDetailsBean.setSALUTATION(keyMr);
				}
			}

			preDisbursalApplicantDetailsBean.setDOB(covertDateFormat(INPUT_DOB_FORMAT,
					demographicInformation.getDateOfBirth(), OUTPUT_DOB_FORMAT));

			if (StringUtils.hasLength(demographicInformation.getPersonalPanNumber())) {
				preDisbursalApplicantDetailsBean.setPAN_NO(demographicInformation.getPersonalPanNumber());
				preDisbursalApplicantDetailsBean.setIS_PAN_AVAILABLE(VridhiIntegrationConstant.Y);
			} else {
				preDisbursalApplicantDetailsBean.setIS_PAN_AVAILABLE(VridhiIntegrationConstant.N);
			}
//			else {
//				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
//						"mapPreDisbursal_DemographicInformation() - PAN is mandatory for mapping, applicationId : "
//								+ applicationId);
//				throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
//						"mapPreDisbursal_DemographicInformation() - PAN is mandatory for mapping, applicationId : "
//								+ applicationId);
//			}

		} else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapPreDisbursal_DemographicInformation() - Demographic Information cannot be null, applicationId : "
							+ applicationId);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					"mapPreDisbursal_DemographicInformation() - Demographic Information cannot be null, applicationId : "
							+ applicationId);

		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"mapPreDisbursal_DemographicInformation() - Ending, applicationId : " + applicationId);
	}

	private void mapPreDisbursalBasicInfo(DisbursementBean disbursementBean,
			PreDisbursalAPIRequest preDisbursalAPIRequest) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside mapPreDisbursalBasicInfo method, applicationId");
		PreDisbursalBasicInfo preDisbursalBasicInfo = new PreDisbursalBasicInfo();
		Disbursement disbursement = null;
		try {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapPreDisbursalBasicInfo() - Fetching Disbursement details for applicationID : "
							+ disbursementBean.getApplicationId());
			disbursement = disbursementRepository.findByApplicationkeyAndIsactive(
					Long.valueOf(disbursementBean.getApplicationId()), VridhiIntegrationConstant.ISACTIVE);
			if (null == disbursement || !StringUtils.hasLength(disbursement.getProspectcode())
					|| disbursement.getProspectcode().equals(VridhiIntegrationConstant.NULL)) {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapPreDisbursalBasicInfo() - Disbursement record for given Application Id does not exist for applicationkey / Prospect Code is empty :- "
								+ disbursementBean.getApplicationId());
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND, new ErrorBean(
						HttpStatus.NOT_FOUND.toString(),
						"mapPreDisbursalBasicInfo() - Disbursement record for given Application Id does not exist for applicationkey / Prospect Code is Empty :- "
								+ disbursementBean.getApplicationId()));
			}
			preDisbursalBasicInfo.setPROSPECT_CODE(disbursement.getProspectcode());
			preDisbursalAPIRequest.setBASICINFO(preDisbursalBasicInfo);
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapPreDisbursalBasicInfo() - Technical exception occured while mapping PreDisbursal Request, applicatiopnId : "
							+ disbursement.getApplicationkey() + ", exception : " + e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(
					HttpStatus.INTERNAL_SERVER_ERROR.toString(),
					"mapPreDisbursalBasicInfo() - Technical exception occured while mapping PreDisbursal Request, applicatiopnId : "
							+ disbursement.getApplicationkey() + ", exception : " + e.getMessage()));
		}
	}

	public DisbursalAPIResponse saveDisbursementDetails(DisbursementBean disbursementBean, Disbursement disbursement) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Entered saveDisbursementDetails, applicationId : " + disbursementBean.getApplicationId());
		Date requestDatetime = new Date();
		DisbursalAPIRequest disbursalAPIRequest = null;
		String disbursalAPIRequestJson = null;
		String disbursalAPIResponseJson = null;
		DisbursalAPIResponse disbursalAPIResponse = null;
		Gson gson = new Gson();

		try {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"saveDisbursementDetails() - Mapping LMS Disbursal request, applicationId : "
							+ disbursementBean.getApplicationId());
			disbursalAPIRequest = createDisbursalAPIRequest(disbursementBean, disbursement);
			disbursalAPIRequestJson = gson.toJson(disbursalAPIRequest);
			saveInMongo(disbursementBean.getApplicationId(), disbursalAPIRequest, null, null,
					VridhiIntegrationConstant.DISBURSAL_API,null, disbursalUrl, requestDatetime);
			DisbursalAPIResponse disbursalInitiatedResponse = new DisbursalAPIResponse();
			disbursalInitiatedResponse.setSTATUS(VridhiIntegrationConstant.I);
			disbursalInitiatedResponse.setMESSAGE("DISBURSAL INITIATED SUCCESSFULLY");
			saveDisbursalDetailsInDB(disbursementBean, disbursement, disbursalAPIRequest, disbursalInitiatedResponse);
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"saveDisbursementDetails() - Calling LMS Disbursal API, applicationId : "
							+ disbursementBean.getApplicationId());
			disbursalAPIResponseJson = lmsApiHelper.callLmsApi(disbursalAPIRequestJson, disbursalUrl);
			disbursalAPIResponse = gson.fromJson(disbursalAPIResponseJson, DisbursalAPIResponse.class);
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"saveDisbursementDetails() - Saving LMS Disbursal request and response in Mongo, applicationId : "
							+ disbursementBean.getApplicationId());
			List<ExternalApiMongodata> disbursalRecords = mongoDBRepository.fetchObjectByApplicationIdAndLosIdentifierAndLmsApiName(
					vridhiDisbursementMongoTemplate, disbursementBean.getApplicationId(),
					VridhiIntegrationConstant.DISBURSAL_API,
					null, vridhiDisbursementCollectionName);
			ExternalApiMongodata externalApiMongodata = disbursalRecords.get(disbursalRecords.size()-1);
			updateInMongo(disbursementBean.getApplicationId(), disbursalAPIRequest, disbursalAPIResponse, null,
					VridhiIntegrationConstant.DISBURSAL_API,null, disbursalUrl,externalApiMongodata.get_id(), requestDatetime);
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"saveDisbursementDetails() - Saving LMS Disbursal response in DB, applicationId : "
							+ disbursementBean.getApplicationId());
			saveDisbursalDetailsInDB(disbursementBean, disbursement, disbursalAPIRequest, disbursalAPIResponse);
		} catch (VridhiIntegrationServiceException e) {
			throw e;
		} catch (Exception e) {
			if (null != disbursalAPIRequest && StringUtils.hasLength(disbursalAPIResponseJson)) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"saveDisbursementDetails() - Saving error response in mongo, applicationId - "
								+ disbursementBean.getApplicationId() + ", errorResponse - "
								+ disbursalAPIResponseJson);
				List<ExternalApiMongodata> disbursalRecords = mongoDBRepository
						.fetchObjectByApplicationIdAndLosIdentifierAndLmsApiName(vridhiDisbursementMongoTemplate,
								disbursementBean.getApplicationId(), VridhiIntegrationConstant.DISBURSAL_API, null,
								vridhiDisbursementCollectionName);
				ExternalApiMongodata externalApiMongodata = disbursalRecords.get(disbursalRecords.size()-1);
				updateInMongo(disbursementBean.getApplicationId(), disbursalAPIRequest, disbursalAPIResponse,
						disbursalAPIResponseJson, VridhiIntegrationConstant.DISBURSAL_API,null, disbursalUrl,externalApiMongodata.get_id(), requestDatetime);
			}
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"saveDisbursementDetails() - Technical exception occured while saving disbursal API details, applicationID : "
							+ disbursement.getApplicationkey() + ", exception : " + e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(
					HttpStatus.INTERNAL_SERVER_ERROR.toString(),
					"saveDisbursementDetails() - Technical exception occured while saving disbursal API details, applicationID : "
							+ disbursement.getApplicationkey() + ", exception : " + e.getMessage()));
		}

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Exiting saveDisbursementDetails, applicationID : " + disbursementBean.getApplicationId());
		return disbursalAPIResponse;
	}
	
	private void updateInMongo(String applicationId, Object request, Object response, String errorResponse,
			String apiName, String losIdentifier, String url,String id, Date requestDatetime) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside updateInMongo method.");
		ExternalApiMongodata externalApiMongodata = new ExternalApiMongodata();
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "updateInMongo() - Fetching prospect code for application ID : " + applicationId);
		Disbursement disbursement = disbursementRepository.findByApplicationkeyAndIsactive(Long.valueOf(applicationId),
				VridhiIntegrationConstant.ISACTIVE);
		Date date = new Date();
        externalApiMongodata.setApplicationId(applicationId);
		externalApiMongodata.setProviderName(VridhiIntegrationConstant.QUALTECH);
		if (null != disbursement) {
			externalApiMongodata.setProviderRefId(disbursement.getProspectcode());
		}
//		vridhiLmsApiMongodata.setDateTime(dateString);
		externalApiMongodata.setDateTime(date);
		externalApiMongodata.setApiName(apiName);
		externalApiMongodata.setLosIdentifier(losIdentifier);
		externalApiMongodata.setApiUrl(url);
		externalApiMongodata.setRequest(request);
		externalApiMongodata.setResponse(response);
		externalApiMongodata.setErrorResponse(errorResponse);
		externalApiMongodata.setRequestDatetime(requestDatetime);
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"updateInMongo() - Inserting data in mongo for API - " + apiName + ", applicationId - " + applicationId);
		mongoDBRepository.updateDocumentDB(vridhiDisbursementMongoTemplate, externalApiMongodata,
				vridhiDisbursementCollectionName,id);

	}

	private void saveDisbursalDetailsInDB(DisbursementBean disbursementBean, Disbursement disbursement,
			DisbursalAPIRequest disbursalAPIRequest, DisbursalAPIResponse disbursalAPIResponse) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Inside saveDisbursalDetailsInDB method, applicationId : " + disbursementBean.getApplicationId());

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"saveDisbursalDetailsInDB() - Fetching existing Pre-Disbursal details in disbursal stage, disbursementKey : "
						+ disbursement.getDisbursementkey());
//		List<DisbursementStage> existingdisbursementStageList = disbursementStageRepository
//				.findByDisbursementkeyAndApinameAndIsactive(disbursement.getDisbursementkey(),
//						VridhiIntegrationConstant.DISBURSAL_API, VridhiIntegrationConstant.ISACTIVE);

//		if (!CollectionUtils.isEmpty(existingdisbursementStageList)) {
//			for (DisbursementStage existingdisbursementStage : existingdisbursementStageList) {
//				existingdisbursementStage.setIsactive(VridhiIntegrationConstant.INACTIVE);
//				existingdisbursementStage.setLstupdateby(VridhiIntegrationConstant.SYSTEM);
//				existingdisbursementStage.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
//				disbursementStageRepository.saveAndFlush(existingdisbursementStage);
//			}
//			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
//					"savePreDisbursalDetailsInDB() - Exisiting disbursement Stage details marked inactive for disbursementKey :- "
//							+ disbursement.getDisbursementkey());
//		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"saveDisbursalDetailsInDB() - Fetching tranche detils for disbursement key : "
						+ disbursement.getDisbursementkey() + ", applicationId : "
						+ disbursementBean.getApplicationId());
		List<Tranche> trancheList = trancheRepository.findByDisbursementKeyAndStatusAndIsActive(
				disbursement.getDisbursementkey(), VridhiIntegrationConstant.READY_FOR_DISBURSEMENT,
				VridhiIntegrationConstant.ISACTIVE);

		DisbursementStage disbursementStage = new DisbursementStage();
		disbursementStage.setDisbursementkey(disbursement.getDisbursementkey());
		disbursementStage.setStage(disbursementBean.getStage());
		disbursementStage.setStatus(disbursalAPIResponse.getSTATUS());
		disbursementStage.setStatusmessage(disbursalAPIResponse.getMESSAGE());
		disbursementStage.setApiname(VridhiIntegrationConstant.DISBURSAL_API);
		disbursementStage.setReferenceid(disbursalAPIRequest.getAUTHENTICATION().getUNIQUE_REQUEST_ID());
		disbursementStage.setIsactive(VridhiIntegrationConstant.ISACTIVE);
		disbursementStage.setCreatedby(VridhiIntegrationConstant.SYSTEM);
		disbursementStage.setCreateddt(new Timestamp(System.currentTimeMillis()));
		disbursementStage.setLstupdateby(VridhiIntegrationConstant.SYSTEM);
		disbursementStage.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
		if (disbursalAPIResponse.getSTATUS().equalsIgnoreCase(VridhiIntegrationConstant.S) && null != disbursalAPIResponse.getDISBURAL_DETAILS()) {
			@SuppressWarnings("unchecked")
			List<LinkedTreeMap<String, ?>> disbursalList = (List<LinkedTreeMap<String, ?>>)disbursalAPIResponse.getDISBURAL_DETAILS();
			disbursementStage.setDisbursalid(String.valueOf(disbursalList.get(0).get(VridhiIntegrationConstant.DISBURSAL_ID)));
		}
		if (!CollectionUtils.isEmpty(trancheList)) {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"saveDisbursalDetailsInDB() - Saving tranche key, applicationId : "
							+ disbursementBean.getApplicationId());
			disbursementStage.setTranchekey(trancheList.get(0).getTrancheDetKey());
		}
		disbursementStageRepository.saveAndFlush(disbursementStage);
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"saveDisbursalDetailsInDB() - Saved data in disbursment stage for applicationId - "
						+ disbursementBean.getApplicationId());

	}

	private DisbursalAPIRequest createDisbursalAPIRequest(DisbursementBean disbursementBean,
			Disbursement disbursement) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Entered createDisbursalAPIRequest");

		DisbursalAPIRequest disbursalAPIRequest = new DisbursalAPIRequest();
		AuthenticationBean authenticationBean = null;

		try {

			if (!StringUtils.hasLength(disbursementBean.getApplicationId())) {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"createDisbursalAPIRequest() - Application Id cannot be empty");
				throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
						new ErrorBean(HttpStatus.BAD_REQUEST.toString(),
								"createDisbursalAPIRequest() - Application Id cannot be empty"));
			}

			authenticationBean = mapAuthentication(disbursementBean.getLocationInfo(),
					disbursementBean.getApplicationId());

			disbursalAPIRequest.setAUTHENTICATION(authenticationBean);

			PreDisbursalBasicInfo basicInfoBean = new PreDisbursalBasicInfo();
			basicInfoBean.setPROSPECT_CODE(disbursement.getProspectcode());
			disbursalAPIRequest.setBASICINFO(basicInfoBean);

			mapDisbursalNonMandatoryFields(disbursalAPIRequest, disbursementBean.getApplicationId());

			TrancheInfo trancheInfo = disbursementBean.getTrancheInfo();
			if (null == trancheInfo) {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"createDisbursalAPIRequest() - TranchInfo object is required for disbursal, applicationId : "
								+ disbursement.getApplicationkey());
				throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(
						HttpStatus.INTERNAL_SERVER_ERROR.toString(),
						"createDisbursalAPIRequest() - TranchInfo object is required for disbursal, applicationId : "
								+ disbursement.getApplicationkey()));
			}

			mapDisbursal_DisbursalDecisionInfo(disbursementBean, disbursalAPIRequest, disbursement, trancheInfo);

			mapDisbursal_DisbursalDetails(disbursalAPIRequest, trancheInfo, disbursementBean.getApplicationId());

			mapDisbursal_TrancheDisbursalSchedule(disbursalAPIRequest, trancheInfo, disbursementBean.getApplicationId());
		} catch (VridhiIntegrationServiceException e) {
			throw e;
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"createDisbursalAPIRequest() - Failed to map disbursalAPIRequest" + e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"createDisbursalAPIRequest() - Failed to map disbursalAPIRequest" + e.getMessage()));
		}

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Exiting createDisbursalAPIRequest, applicationId : " + disbursementBean.getApplicationId());
		return disbursalAPIRequest;
	}

	private void mapDisbursal_TrancheDisbursalSchedule(DisbursalAPIRequest disbursalAPIRequest,
			TrancheInfo trancheInfo, String applicationId) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Started mapDisbursal_TrancheDisbursalSchedule method, applicationId : " + applicationId);
		TranchDisbursalSchedule trancheDisbursalSchedule = new TranchDisbursalSchedule();
		trancheDisbursalSchedule.setPRE_EMI_ASCHARGE(
				trancheInfo.getPreEmiAsCharge() ? VridhiIntegrationConstant.Y : VridhiIntegrationConstant.N);
		trancheDisbursalSchedule
				.setDISBURSAL_DATE(covertDateFormat(VridhiIntegrationConstant.DISBURSAL_DATE_INPUT_FORMAT,
						trancheInfo.getDisbursalDate(), VridhiIntegrationConstant.OUTPUT_DOB_FORMAT));
		trancheDisbursalSchedule.setDISBURSAL_AMOUNT(trancheInfo.getGrossTrancheDisbursalAmount());
		disbursalAPIRequest.setTRANCHE_DISBURSAL_SCHEDULE(trancheDisbursalSchedule);
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Ending mapDisbursal_TrancheDisbursalSchedule method, applicationId : " + applicationId);
	}

	private void mapDisbursal_DisbursalDetails(DisbursalAPIRequest disbursalAPIRequest, TrancheInfo trancheInfo,
			String applicationId) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Starting mapDisbursal_DisbursalDetails method, applicationId : " + applicationId);
		DisbursalDetails disbursalDetails = new DisbursalDetails();
		disbursalDetails.setSEND_TO_AUTHOR(VridhiIntegrationConstant.Y);

		disbursalDetails.setFINAL_DISBURSAL(
				trancheInfo.getFinalDisbursal() ? VridhiIntegrationConstant.Y : VridhiIntegrationConstant.N);
		disbursalDetails.setPRINC_RECOVERY_FLAG(
				trancheInfo.getPrincipleRecoveryFlag() ? VridhiIntegrationConstant.Y : VridhiIntegrationConstant.N);

		disbursalAPIRequest.setDISBURSAL_DTL(disbursalDetails);
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Ending mapDisbursal_DisbursalDetails method, applicationId : " + applicationId);
	}

	private void mapDisbursalNonMandatoryFields(DisbursalAPIRequest disbursalAPIRequest, String applicationId) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Starting mapDisbursalNonMandatoryFields method, applicationId : " + applicationId);
		// Non-mandatory
		List<DisbursalCharges> disbursalChargeList = new ArrayList<>();
		disbursalChargeList.add(new DisbursalCharges());
		disbursalAPIRequest.setCHARGES(disbursalChargeList);

		// Non-mandatory
		List<DisbursalSchedule> disbursalScheduleList = new ArrayList<>();
		disbursalScheduleList.add(new DisbursalSchedule());
		disbursalAPIRequest.setDISBURSAL_SCHEDULE(disbursalScheduleList);

		// Non-mandatory
		List<DisbursalInterestRateSchedule> disbursalInterestRateScheduleList = new ArrayList<>();
		disbursalInterestRateScheduleList.add(new DisbursalInterestRateSchedule());
		disbursalAPIRequest.setINTEREST_RATE_SCHEDULE(disbursalInterestRateScheduleList);
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Ending mapDisbursal_DisbursalDetails method, applicationId : " + applicationId);
	}

	private void mapDisbursal_DisbursalDecisionInfo(DisbursementBean disbursementBean,
			DisbursalAPIRequest disbursalAPIRequest, Disbursement disbursement, TrancheInfo trancheInfo) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Starting mapDisbursal_DisbursalDecisionInfo method, applicationId"
						+ disbursementBean.getApplicationId());
		List<Tranche> trancheList = null;
		List<Beneficiary> beneficiaryList = null;
		List<DisbursalDecisionInfo> disbursalDecisionInfoList = new ArrayList<>();
		try {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapDisbursal_DisbursalDecisionInfo() - Fetching tranche detils for disbursement key : "
							+ disbursement.getDisbursementkey() + ", applicationId : "
							+ disbursementBean.getApplicationId());
			trancheList = trancheRepository.findByDisbursementKeyAndStatusAndIsActive(disbursement.getDisbursementkey(),
					VridhiIntegrationConstant.READY_FOR_DISBURSEMENT, VridhiIntegrationConstant.ISACTIVE);
			if (!CollectionUtils.isEmpty(trancheList)) {
				Tranche tranche = trancheList.get(0);
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapDisbursal_DisbursalDecisionInfo() - Fetching beneficiary detils for tranche key : "
								+ tranche.getTrancheDetKey() + ", applicationId : "
								+ disbursementBean.getApplicationId());
				beneficiaryList = beneficiaryDetailsRepository
						.findByTrancheDetKeyAndIsActive(tranche.getTrancheDetKey(), VridhiIntegrationConstant.ISACTIVE);
				if (!CollectionUtils.isEmpty(beneficiaryList)) {
					beneficiaryList.forEach(beneficiary -> {
						logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
								"mapDisbursal_DisbursalDecisionInfo() - Mapping beneficiary detils for beneficiary key : "
										+ beneficiary.getBeneficiaryDetKey() + ", applicationId : "
										+ disbursementBean.getApplicationId());
						DisbursalDecisionInfo disbursalDecisionInfo = new DisbursalDecisionInfo();
						List<CustomerBasicInfo> customerBasicInfoList = disbursementBean.getCustomerBasicInfos();
						List<CustomerBasicInfo> filtertedCustomerBasicInfoList = null;
						List<BankDetail> bankDetailList = disbursementBean.getBankDetails();
						List<BankDetail> filterBankDetailList = null;

						logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
								"mapDisbursal_DisbursalDecisionInfo() - Filtering customer detils on apptrbkey for identifying custId beneficiary key : "
										+ beneficiary.getBeneficiaryDetKey() + ", applicationId : "
										+ disbursementBean.getApplicationId());
						filtertedCustomerBasicInfoList = customerBasicInfoList.stream()
								.filter(customerBasicInfo -> (null != customerBasicInfo
										&& null != customerBasicInfo.getDemographicInformation()
										&& StringUtils
												.hasLength(customerBasicInfo.getDemographicInformation().getCustId())
										&& null != customerBasicInfo.getDemographicInformation().getAppAttrbKey()
										&& null != beneficiary.getAppAttrbKey()
										&& beneficiary.getAppAttrbKey().equals(
												customerBasicInfo.getDemographicInformation().getAppAttrbKey())))
								.collect(Collectors.toList());

						if (!CollectionUtils.isEmpty(filtertedCustomerBasicInfoList)) {
							disbursalDecisionInfo.setAPPLICANT_ID(
									filtertedCustomerBasicInfoList.get(0).getDemographicInformation().getCustId());
						}
						
						logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
								"mapDisbursal_DisbursalDecisionInfo() - Filtering bank detils on apptrbkey for identifying account type beneficiary key : "
										+ beneficiary.getBeneficiaryDetKey() + ", applicationId : "
										+ disbursementBean.getApplicationId());
						filterBankDetailList = bankDetailList.stream()
								.filter(bankDetail -> (null != bankDetail.getAppAttrbKey()
										&& null != beneficiary.getAppAttrbKey()
										&& bankDetail.getAppAttrbKey().equals(beneficiary.getAppAttrbKey())
										&& StringUtils.hasLength(bankDetail.getBankAccountNumber())
										&& bankDetail.getBankAccountNumber()
												.equalsIgnoreCase(beneficiary.getAccNumber())
										&& StringUtils.hasLength(bankDetail.getIfscCode())
										&& bankDetail.getIfscCode().equalsIgnoreCase(beneficiary.getIfscCode())))
								.collect(Collectors.toList());
						
						if (!CollectionUtils.isEmpty(filterBankDetailList)
								&& null != filterBankDetailList.get(0).getAccountType()
								&& StringUtils.hasLength(filterBankDetailList.get(0).getAccountType().getCode())) {

							logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
									"mapDisbursal_DisbursalDecisionInfo() - Fetching LMS key for account type code : "
											+ filterBankDetailList.get(0).getAccountType().getCode());
							QmAccountType qmAccountType = qmAccountTypeRepository.findByLoscodeAndIsactive(
									filterBankDetailList.get(0).getAccountType().getCode(),
									VridhiIntegrationConstant.ISACTIVE);
							if (null != qmAccountType) {
								disbursalDecisionInfo.setACCOUNT_TYPE(qmAccountType.getLmskey());
							}

						}

						if (StringUtils.hasLength(beneficiary.getBeneficiaryType())) {
							if (beneficiary.getBeneficiaryType()
									.equalsIgnoreCase(VridhiIntegrationConstant.APPLICANT_STRING)) {
								mapQmThirdPartyType(beneficiary, disbursalDecisionInfo,
										VridhiIntegrationConstant.APPLICANT);
							} else if (beneficiary.getBeneficiaryType()
									.equalsIgnoreCase(VridhiIntegrationConstant.CO_APPLICANT_STRING)) {
								mapQmThirdPartyType(beneficiary, disbursalDecisionInfo,
										VridhiIntegrationConstant.CO_APPLICANT);
							} else if (beneficiary.getBeneficiaryType()
									.equalsIgnoreCase(VridhiIntegrationConstant.COMPANY_STRING)) {
								mapQmThirdPartyType(beneficiary, disbursalDecisionInfo,
										VridhiIntegrationConstant.COMPANY);
							} else {
								mapQmThirdPartyType(beneficiary, disbursalDecisionInfo,
										VridhiIntegrationConstant.OTHER);
							}
						}
						disbursalDecisionInfo.setENTITY_NAME(StringUtils.hasLength(beneficiary.getBeneficiaryName())
								? beneficiary.getBeneficiaryName()
								: "");
						disbursalDecisionInfo.setDISBURSAL_AMOUNT(
								null != beneficiary.getNetAmount() ? String.valueOf(beneficiary.getNetAmount()) : "");

						logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
								"mapDisbursal_DisbursalDecisionInfo() - Fetching LMSKey for LOS code of disbursement mode, beneficiary key: "
										+ beneficiary.getBeneficiaryDetKey() + ", applicationId : "
										+ disbursementBean.getApplicationId());
						QmInstrumentType qmInstrumentType = qmInstrumentTypeRepository
								.findByLoscodeAndIsactive(StringUtils.hasLength(beneficiary.getDisbursementMode())
										? beneficiary.getDisbursementMode().toUpperCase()
										: "", VridhiIntegrationConstant.ISACTIVE);
						if (null != qmInstrumentType) {
							disbursalDecisionInfo.setINSTRUMENT_TYPE(qmInstrumentType.getLmskey());
						} else {
							logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
									"mapDisbursal_DisbursalDecisionInfo() - Mapping not found for Beneficiary disbursement mode : "
											+ beneficiary.getDisbursementMode() + ", applicationId : "
											+ disbursement.getApplicationkey() + ", beneficary key :"
											+ beneficiary.getBeneficiaryDetKey());
							throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(
									HttpStatus.INTERNAL_SERVER_ERROR.toString(),
									"mapDisbursal_DisbursalDecisionInfo() - Mapping not found for Beneficiary disbursement mode : "
											+ beneficiary.getDisbursementMode() + ", applicationId : "
											+ disbursement.getApplicationkey() + ", beneficary key :"
											+ beneficiary.getBeneficiaryDetKey()));
						}

						disbursalDecisionInfo
								.setBENEFICIARY_NAME(StringUtils.hasLength(beneficiary.getBeneficiaryName())
										? beneficiary.getBeneficiaryName()
										: "");
						disbursalDecisionInfo.setACCOUNT_NO(
								StringUtils.hasLength(beneficiary.getAccNumber()) ? beneficiary.getAccNumber() : "");
						disbursalDecisionInfo.setIFSC_CODE(
								StringUtils.hasLength(beneficiary.getIfscCode()) ? beneficiary.getIfscCode() : "");

						logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
								"mapDisbursal_DisbursalDecisionInfo() - Adding beneficiary details to Disbursal request, applicationId :"
										+ disbursementBean.getApplicationId() + ", beneficiary key : "
										+ beneficiary.getBeneficiaryDetKey());
						disbursalDecisionInfoList.add(disbursalDecisionInfo);
					});
					disbursalAPIRequest.setDISBURSAL_DECISION_INFO(disbursalDecisionInfoList);
				} else {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							"mapDisbursal_DisbursalDecisionInfo() - Beneficiary not fount for tranch key : "
									+ tranche.getTrancheDetKey());
					throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
							new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
									"mapDisbursal_DisbursalDecisionInfo() - Beneficiary not fount for tranch key : "
											+ tranche.getTrancheDetKey()));
				}
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"mapDisbursal_DisbursalDecisionInfo() - Ready for Disbursement tranche not fount for disbursement key : "
								+ disbursement.getDisbursementkey());
				throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(
						HttpStatus.INTERNAL_SERVER_ERROR.toString(),
						"mapDisbursal_DisbursalDecisionInfo() - Ready for Disbursement tranche not fount for disbursement key : "
								+ disbursement.getDisbursementkey()));
			}
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapDisbursal_DisbursalDecisionInfo() - Technical Exception occured while mapping beneficiary details, applicationId : "
							+ disbursementBean.getApplicationId() + ", exception : " + e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(
					HttpStatus.INTERNAL_SERVER_ERROR.toString(),
					"mapDisbursal_DisbursalDecisionInfo() - Technical Exception occured while mapping beneficiary details, applicationId : "
							+ disbursementBean.getApplicationId() + ", exception : " + e.getMessage()));
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Ending mapDisbursal_DisbursalDecisionInfo method, applicationID : "
						+ disbursementBean.getApplicationId());
	}

	private void mapQmThirdPartyType(Beneficiary beneficiary, DisbursalDecisionInfo disbursalDecisionInfo,
			String entityType) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Starting mapQmThirdPartyType started, entityType : " + entityType);
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"mapQmThirdPartyType() - Fetching LMS key for entityType code :" + entityType);
		QmThirdPartyType qmThirdPartyType = qmThirdPartyTypeRepository.findByLoscodeAndIsactive(entityType,
				VridhiIntegrationConstant.ISACTIVE);
		if (null != qmThirdPartyType) {
			disbursalDecisionInfo.setENTITY_TYPE(qmThirdPartyType.getLmskey());
		} else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapDisbursal_DisbursalDecisionInfo() - Mapping not found for Beneficiary type : "
							+ beneficiary.getBeneficiaryType() + ", Beneficiary key : "
							+ beneficiary.getBeneficiaryDetKey());
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"mapDisbursal_DisbursalDecisionInfo() - Mapping not found for Beneficiary type : "
									+ beneficiary.getBeneficiaryType() + ", Beneficiary key : "
									+ beneficiary.getBeneficiaryDetKey()));
		}
	}
	
	public void nullObjectCheck(Object object , String errorMessage , HttpStatus httpStatus)
	{
	      if(ObjectUtils.isEmpty(object))
	      {
	         ErrorBean errorBean=new ErrorBean(httpStatus.toString(), errorMessage);
	         throwException(httpStatus,errorMessage,errorBean,logger,CLASSNAME, BFLLoggerComponent.SERVICE);
	      }
	}

	@Override
	public ReceiptCancellationResponseBean cancelIMD(ReceiptCancellationRequestBean requestBean,
			Long applicationkey, HttpHeaders headers) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Start cancelIMD() method for application key - " + applicationkey);
		Date requestDatetime = new Date();
		ReceiptCancellationRequest receiptCancellationRequest = new ReceiptCancellationRequest();
		ReceiptCancellationResponseBean receiptCancellationResponseBean = new ReceiptCancellationResponseBean();
		String response = "";
		try {
			Disbursement disbursement = disbursementRepository.findByApplicationkeyAndIsactive(applicationkey,
					VridhiIntegrationConstant.ISACTIVE);

			if (null == disbursement || !StringUtils.hasLength(disbursement.getProspectcode())
					|| disbursement.getProspectcode().equals(VridhiIntegrationConstant.NULL)) {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"Disbursement record not found for given Application Id / Prospect Code is Empty - " + applicationkey);
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
						new ErrorBean(HttpStatus.NOT_FOUND.toString(),
								"Disbursement record not found for given Application Id / Prospect Code is Empty - " + applicationkey));
			}
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Disbursement record found for given application with disbursementkey :- "
							+ disbursement.getDisbursementkey());

			AuthenticationBean authenticationBean = mapAuthenticationBean();

			if (null != requestBean.getLocationInfo()) {
				authenticationBean.setIPADDRESS(requestBean.getLocationInfo().getIpAddress());
				authenticationBean.setLATITUDE(requestBean.getLocationInfo().getLatitude());
				authenticationBean.setLONGITUDE(requestBean.getLocationInfo().getLongitude());
			}

			receiptCancellationRequest.setAUTHENTICATION(authenticationBean);
			ReceiptCancellationBasicInfoBean basicInfoBean = new ReceiptCancellationBasicInfoBean();
			basicInfoBean.setPROSPECT_CODE(disbursement.getProspectcode());
			basicInfoBean.setCANCELLATION_REMARKS(requestBean.getRemarks());
			basicInfoBean.setRECEIPT_NO(requestBean.getLmsReceiptId());
			receiptCancellationRequest.setBASICINFO(basicInfoBean);

			Gson gson = new Gson();
			String requestJson = gson.toJson(receiptCancellationRequest);
			response = lmsApiHelper.callLmsApi(requestJson, receiptCancellation);

			if (null != response) {
				receiptCancellationResponseBean = gson.fromJson(response, ReceiptCancellationResponseBean.class);
				saveInMongo(String.valueOf(applicationkey), receiptCancellationRequest, receiptCancellationResponseBean,
						null, VridhiIntegrationConstant.RECEIPT_CANCELLATION_API, null, receiptCancellation, requestDatetime);
				saveReceiptCancellationDetails(authenticationBean, disbursement, receiptCancellationResponseBean,
						requestBean.getStage());
			}
		} catch (VridhiIntegrationServiceException e) {
			throw e;
		} catch (Exception e) {
			if (StringUtils.hasLength(response)) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"cancelIMD() - Saving error response in mongo, applicationId - " + applicationkey
								+ ", errorResponse - " + response);
				saveInMongo(String.valueOf(applicationkey), receiptCancellationRequest, receiptCancellationResponseBean,
						response, VridhiIntegrationConstant.RECEIPT_CANCELLATION_API, null, receiptCancellation, requestDatetime);
			}
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Failed during call to Receipt Cancellation API for application Id - " + applicationkey
							+ ", exception : " + e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"Failed during call to Receipt Cancellation API for application Id - " + applicationkey
									+ ", exception : " + e.getMessage()));
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"End cancelIMD() method for application key - " + applicationkey);
		return receiptCancellationResponseBean;
	}

	private void saveReceiptCancellationDetails(AuthenticationBean authenticationBean, Disbursement disbursement,
			ReceiptCancellationResponseBean responseBean, String stage) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Entered - saveReceiptCancellationDetails() method for application key - "
						+ disbursement.getApplicationkey());
		try {
			if (responseBean.getSTATUS().equalsIgnoreCase(VridhiIntegrationConstant.F)) {
				DisbursementStage disbursementStage = new DisbursementStage();
				disbursementStage.setDisbursementkey(disbursement.getDisbursementkey());
				disbursementStage.setReferenceid(authenticationBean.getUNIQUE_REQUEST_ID());
				disbursementStage.setStatusmessage(responseBean.getMESSAGE());
				disbursementStage.setStatus(responseBean.getSTATUS());
				disbursementStage.setApiname(VridhiIntegrationConstant.RECEIPT_CANCELLATION_API);
				disbursementStage.setCreatedby(VridhiIntegrationConstant.SYSTEM);
				disbursementStage.setCreateddt(new Timestamp(System.currentTimeMillis()));
				disbursementStage.setLstupdateby(VridhiIntegrationConstant.SYSTEM);
				disbursementStage.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
				disbursementStage.setIsactive(VridhiIntegrationConstant.ISACTIVE);
				disbursementStage.setStage(stage);
				disbursementStageRepository.save(disbursementStage);
			} else {
				@SuppressWarnings("unchecked")
				List<DisbursementStage> existingdisbursementStageList = disbursementStageRepository
						.findByDisbursementkeyAndApinameAndStatusAndIsactive(disbursement.getDisbursementkey(),
								VridhiIntegrationConstant.RECEIPT_CANCELLATION_API, VridhiIntegrationConstant.F,
								VridhiIntegrationConstant.ISACTIVE);

				if (!CollectionUtils.isEmpty(existingdisbursementStageList)) {
					for (DisbursementStage existingdisbursementStage : existingdisbursementStageList) {
						existingdisbursementStage.setIsactive(VridhiIntegrationConstant.INACTIVE);
						existingdisbursementStage.setLstupdateby(VridhiIntegrationConstant.SYSTEM);
						existingdisbursementStage.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
						disbursementStageRepository.saveAndFlush(existingdisbursementStage);
					}
					logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
							"Exisiting disbursement Stage details marked inactive for applicationkey :- "
									+ disbursement.getApplicationkey());
				}

				DisbursementStage disbursementStage = new DisbursementStage();
				disbursementStage.setDisbursementkey(disbursement.getDisbursementkey());
				disbursementStage.setReferenceid(authenticationBean.getUNIQUE_REQUEST_ID());
				disbursementStage.setReceiptid(responseBean.getRECEIPT_DETAILS().getRECIEPT_NO());
				disbursementStage.setStatusmessage(responseBean.getMESSAGE());
				disbursementStage.setStatus(responseBean.getSTATUS());
				disbursementStage.setApiname(VridhiIntegrationConstant.RECEIPT_CANCELLATION_API);
				disbursementStage.setCreatedby(VridhiIntegrationConstant.SYSTEM);
				disbursementStage.setCreateddt(new Timestamp(System.currentTimeMillis()));
				disbursementStage.setLstupdateby(VridhiIntegrationConstant.SYSTEM);
				disbursementStage.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
				disbursementStage.setIsactive(VridhiIntegrationConstant.ISACTIVE);
				disbursementStage.setStage(stage);
				disbursementStageRepository.save(disbursementStage);
			}

			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Saved new disbursement Stage details for applicationkey :- " + disbursement.getApplicationkey());
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Exception occured while saving Receipt Cancellation Details to disbursement_stage table for application key - "
							+ disbursement.getApplicationkey());
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(
					HttpStatus.INTERNAL_SERVER_ERROR.toString(),
					"Exception occured while saving Receipt Cancellation Details to disbursement_stage table for application key - "
							+ disbursement.getApplicationkey()));
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Ended - saveReceiptCancellationDetails() method for applicationkey :- "
						+ disbursement.getApplicationkey());
	}

	@Override
	public String getFinancialHealth(FinancialHealthRequestBean financialHealthRequestBean, Long applicationId,
			HttpHeaders headers) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Inside getfinancialhealth methoed." + financialHealthRequestBean);
		Date requestDatetime = new Date();
		String response = "";
		JSONObject finalObject = new JSONObject();
		String lastRejectedDate = "";
		try {	
			FinancialHealthBean finicialHealthBean = new FinancialHealthBean();
			AuthenticationBean authenticationBean = mapAuthentication(financialHealthRequestBean);
			ProspectCode prospectCode = new ProspectCode();
			finicialHealthBean.setAUTHENTICATION(authenticationBean);
			prospectCode.setCUSTOMER_CODE(financialHealthRequestBean.getCustomerid());
			finicialHealthBean.setBASICINFO(prospectCode);
			if(financialHealthRequestBean.getIsProspectCodeRequired()!=null && financialHealthRequestBean.getIsProspectCodeRequired()) {
				Disbursement disbursement = disbursementRepository.findByApplicationkeyAndIsactive
						(applicationId,VridhiIntegrationConstant.ISACTIVE);
				
				prospectCode.setPROSPECT_CODE(disbursement.getProspectcode());
			}
			else {
				prospectCode.setPROSPECT_CODE("");
			}

			Gson gson = new Gson();
			String requestJson = gson.toJson(finicialHealthBean);
			response = lmsApiHelper.callLmsApi(requestJson, financialHealthURL);

			JSONObject jsonObject = new JSONObject(response);
			List<JSONObject> list = new ArrayList<>();
			list.add(jsonObject);
			JSONArray jsonArray = new JSONArray(list);
			finalObject = new JSONObject();
			finalObject.put("LMS", jsonArray);
			List<JSONObject> list1 = new ArrayList<>();
			for (int i = 0; i < financialHealthRequestBean.getFinancialHealthRequestsList().size(); i++) {

				Disbursement disbursement = disbursementRepository.findByApplicationkeyAndIsactive(
						Long.parseLong(
								financialHealthRequestBean.getFinancialHealthRequestsList().get(i).getApplicationid()),
						VridhiIntegrationConstant.ISACTIVE);
				if (!(disbursement == null)) {

					String prospectcode = disbursement.getProspectcode();
					
//					Insurance Adding for LOS data
					InsuranceDetailsResponse insuranceDetailsResponse = insuranceDetailsServiceImpl
							.getInsuranceData(Long.parseLong(financialHealthRequestBean.getFinancialHealthRequestsList()
									.get(i).getApplicationid()),"financial health" );
					Integer premiumSum = 0;
					for (InsuranceDetail insuranceObj : insuranceDetailsResponse.getInsuranceDetails()) {
						premiumSum = premiumSum + Integer.parseInt(insuranceObj.getPremiumAmmount());
					}

//					Rejected date
					if (VridhiIntegrationConstant.REJECTED.equalsIgnoreCase(financialHealthRequestBean
							.getFinancialHealthRequestsList().get(i).getApplicationStatus())) {
						List<EventDetail> details = eventDetailRepository
								.findByReferenceIdAndEvntTypeOrderByCreatedDtDesc(financialHealthRequestBean
										.getFinancialHealthRequestsList().get(i).getApplicationid(), "REJECTED");

						lastRejectedDate = details.get(0).getCreatedDt().toString();
					}

//					
					LosDisbursementDataBean losDisbursementDataBean = new LosDisbursementDataBean();
					losDisbursementDataBean.setRejectedDate(lastRejectedDate);
					if (VridhiIntegrationConstant.REJECTED.equalsIgnoreCase(financialHealthRequestBean
							.getFinancialHealthRequestsList().get(i).getApplicationStatus())) {
						losDisbursementDataBean.setRejectionReasonlist(financialHealthRequestBean
								.getFinancialHealthRequestsList().get(i).getRejectionReasonlist());
					}
					losDisbursementDataBean.setInsuranceAmount(premiumSum.toString());
					losDisbursementDataBean.setGrossdisbursedamount(disbursement.getGrossdisbursedamount());
					losDisbursementDataBean.setGrossdisbursementamount(disbursement.getGrossdisbursementamount());
					losDisbursementDataBean
							.setDateOfDisbursement(losApiServiceImpl.fetchBusinessDate(headers).getBusinessDate());
					losDisbursementDataBean.setAppCreationDate(
							financialHealthRequestBean.getFinancialHealthRequestsList().get(i).getAppCreationDate());
					losDisbursementDataBean.setApplicantType(
							financialHealthRequestBean.getFinancialHealthRequestsList().get(i).getApplicantType());
					losDisbursementDataBean.setSchemeType(
							financialHealthRequestBean.getFinancialHealthRequestsList().get(i).getSchemeType());
					losDisbursementDataBean.setApplicationStatus(
							financialHealthRequestBean.getFinancialHealthRequestsList().get(i).getApplicationStatus());
					losDisbursementDataBean.setProspectCode(prospectcode);
					losDisbursementDataBean.setApplicationid(
							financialHealthRequestBean.getFinancialHealthRequestsList().get(i).getApplicationid());

					Gson gson1 = new Gson();
					String requestJson1 = gson1.toJson(losDisbursementDataBean);
					JSONObject jsonObject1 = new JSONObject(requestJson1);
					
					list1.add(jsonObject1);
					JSONArray jsonArray1 = new JSONArray(list1);

					finalObject.put("LOS", jsonArray1);

					logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
							"Start saving data in mongo for Financial Health : " + financialHealthURL);
					saveInMongo(String.valueOf(applicationId), finicialHealthBean, response, null,
							FINANCIAL_HEALTH_API, null, financialHealthURL, requestDatetime);

					logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
							"End getfinancialhealth methoed with response ." + response);

				}
//				return finalObject.toString();
			}
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "getfinancialhealth() " + e);
			saveInMongo(String.valueOf(applicationId), financialHealthRequestBean, response, null, FINANCIAL_HEALTH_API,
					null, financialHealthURL, requestDatetime);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(
					HttpStatus.INTERNAL_SERVER_ERROR.toString(), "Error occurs while calling financial health API"));

		}
		return finalObject.toString();

	}

	private AuthenticationBean mapAuthentication(FinancialHealthRequestBean financialHealthRequestBean) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside mapAuthentication methoed.");
		AuthenticationBean authenticationBean = new AuthenticationBean();
		ApplicationInformationBean applicationInformationBean=new ApplicationInformationBean();
		LocationInfo locationInfo = financialHealthRequestBean.getLocationInfo();
		authenticationBean.setAPP_NAME(appName);
		authenticationBean.setAPP_PASS(appPass);
		authenticationBean.setDEVICE_ID(deviceId);
		if (null != locationInfo && StringUtils.hasLength(locationInfo.getIpAddress())
				&& StringUtils.hasLength(locationInfo.getLatitude())
				&& StringUtils.hasLength(locationInfo.getLongitude())) {
			authenticationBean.setIPADDRESS(locationInfo.getIpAddress());
			authenticationBean.setLATITUDE(locationInfo.getLatitude());
			authenticationBean.setLONGITUDE(locationInfo.getLongitude());
		} 
		else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapAuthentication() - IP address, Latitude and Longitude is required for partner authentication, applicationId - "
							+ applicationInformationBean.getApplicationId());
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
					HttpStatus.BAD_REQUEST.toString(),
					"mapAuthentication() - IP address, Latitude and Longitude is required for partner authentication, applicationId - "
							+ applicationInformationBean.getApplicationId()));
		}
		authenticationBean.setUNIQUE_REQUEST_ID(RandomStringUtils.random(25, true, true));
		authenticationBean.setUSER_ID(userId);
		return authenticationBean;
	}
	
	//Start code PDE
	
		@Override
		public String callPdeApi(PdeRequest pdeRequest, Long applicationId, HttpHeaders httpHeaders) {
			Date requestDatetime = new Date();
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside callPdeApi() pdeRequest : " + pdeRequest);
			String response = null;
			PdeLmsRequest pdeLmsRequest = null;
			try {
				pdeLmsRequest = buildPdeLmsRequest(pdeRequest, applicationId);

				Gson gson = new Gson();
				String requestJson = gson.toJson(pdeLmsRequest);
				response = lmsApiHelper.callLmsApi(requestJson, pdeURL);

				saveInMongo(pdeRequest.getApplicationId(), pdeLmsRequest, response, null,
						VridhiIntegrationConstant.PDE_API, null, pdeURL, requestDatetime);

			}catch (VridhiIntegrationServiceException e) {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "callPdeApi() " + e);
				saveInMongo(pdeRequest.getApplicationId(), pdeLmsRequest, response, null,
						VridhiIntegrationConstant.PDE_API,null, pdeURL, requestDatetime);
				throw e;
			}catch (Exception e) {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "callPdeApi() " + e);
				saveInMongo(pdeRequest.getApplicationId(), pdeLmsRequest, response, null,
						VridhiIntegrationConstant.PDE_API,null, pdeURL, requestDatetime);
				throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(
						HttpStatus.INTERNAL_SERVER_ERROR.toString(), "Error occurs while calling PDE LMS API"));
			}
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "End callPdeApi method." + pdeRequest);
			return response;
		}

		private PdeLmsRequest buildPdeLmsRequest(PdeRequest pdeRequest, Long applicationId) {
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside buildPdeLmsRequest method." + applicationId);
			PdeLmsRequest pdeLmsRequest = new PdeLmsRequest();

			AuthenticationBean authenticationBean = mapAuthenticationBean();
			authenticationBean.setDEVICE_ID(deviceIdPde);//need to pick from
			authenticationBean.setAPP_PASS(appPassPde);
			if (null != pdeRequest.getLocationInfo()) {
				mapLocationInfo(authenticationBean, pdeRequest.getLocationInfo());
			}
			pdeLmsRequest.setAUTHENTICATION(authenticationBean);
			try {

				// set basic info
				BasicInfo basicInfo = new BasicInfo();
				Disbursement disbursement = disbursementRepository.findByApplicationkeyAndIsactive(applicationId,
						VridhiIntegrationConstant.ISACTIVE);

				if (Objects.nonNull(disbursement) && Objects.nonNull(disbursement.getProspectcode())) {
					basicInfo.setPROSPECT_CODE(disbursement.getProspectcode()); // set prospectcode based on application id
				} else {
					throw new VridhiIntegrationServiceException(
							HttpStatus.BAD_REQUEST, new ErrorBean(HttpStatus.BAD_REQUEST.toString(), "Prospect Code not found"));
				}

				// set APPLICANT_DETAILS
				List<ApplicantDetails> applicantDetails = new ArrayList<>();

				if (Objects.nonNull(pdeRequest.getPdeData()) && !pdeRequest.getPdeData().isEmpty()) {
					for (PdeData pdeData : pdeRequest.getPdeData()) {
						ApplicantDetails applicantDetail = new ApplicantDetails();

						AuthorisedSign authorised = new AuthorisedSign();
						authorised.setAPPLICANT_CODE("");
						applicantDetail.setAUTHORISED_SIGN(authorised);


						// Set Personal Information
						PersonalInformation personalInfo = setPersonalDetailsInPdeRequest(pdeData);
						applicantDetail.setPERSONAL_INFORMATION(personalInfo);

						// Set KYC Information
						IdentificationInformation identificationInformation = setKycDetailsInPdeRequest(pdeData);
						applicantDetail.setIDENTIFICATION_INFORMATION(identificationInformation);

						// Address Details

						List<DisbursementStage> existingdisbursementStageList = disbursementStageRepository
								.findByDisbursementkeyAndApinameAndStatusAndIsactive(disbursement.getDisbursementkey(),
										VridhiIntegrationConstant.NEW_LOAN_API, VridhiIntegrationConstant.S,
										VridhiIntegrationConstant.ISACTIVE);

						List<AddressDetails> addressDetails = new ArrayList<>();

						if (Objects.nonNull(pdeData.getPdeDemographicContactDetails())) {
							logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Started set address details in pde LMS API");
							setResidenceAddressInLmsRequest(pdeData, existingdisbursementStageList, addressDetails);
							setPermanentAddressInLmsRequest(pdeData, existingdisbursementStageList, addressDetails);
							setBusinessAddressInLmsRequest(pdeData, existingdisbursementStageList, addressDetails);
							logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "End set address details in pde LMS API");
						}
						applicantDetail.setADDRESS_DETAILS(addressDetails);

						// set bank details
						setBankDetailsInLmsPdeRequest(pdeRequest, pdeData, applicantDetail);

						applicantDetails.add(applicantDetail);
					}
				}
				pdeLmsRequest.setAPPLICANT_DETAILS(applicantDetails);
				pdeLmsRequest.setBASICINFO(basicInfo);

				Insurance insurance = setDefaultInsuranceDetails();
				pdeLmsRequest.setINSURANCE(insurance);

			} catch (VridhiIntegrationServiceException e) {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "buildPdeLmsRequest() " + e);
				throw e;
			} catch (Exception e) {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "buildPdeLmsRequest() " + e);
				throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(
						HttpStatus.INTERNAL_SERVER_ERROR.toString(), "Error occurs while buidling PDE LMS Request"));
			}
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "End buildPdeLmsRequest method" + applicationId);
			return pdeLmsRequest;
		}

	private static IdentificationInformation setKycDetailsInPdeRequest(PdeData pdeData) {
		IdentificationInformation identificationInformation = new IdentificationInformation();

		if (null != pdeData.getPdeKYCInformation()) {

			if (null != pdeData.getPdeKYCInformation().getPassportId()) {
				identificationInformation.setPASSPORTNO(pdeData.getPdeKYCInformation().getPassportId());
			}
			if (null != pdeData.getPdeKYCInformation().getVoterId()) {
				identificationInformation.setVOTER_ID(pdeData.getPdeKYCInformation().getVoterId());
			}
			if (null != pdeData.getPdeKYCInformation().getDrivingLicense()) {
				identificationInformation
						.setDRIVING_LICENCE_NO(pdeData.getPdeKYCInformation().getDrivingLicense());
			}
			if (null != pdeData.getPdeKYCInformation().getDrivingLicense()) {
				identificationInformation.setPAN_NO(pdeData.getPdeKYCInformation().getDrivingLicense());
			}
		}

		if (null != pdeData.getPdeBusinessDetails()
				&& null != pdeData.getPdeBusinessDetails().getBusinessUdyamNumber()) {
			identificationInformation
					.setUDYAM_REG_NO(pdeData.getPdeBusinessDetails().getBusinessUdyamNumber());
		}
		return identificationInformation;
	}

	private PersonalInformation setPersonalDetailsInPdeRequest(PdeData pdeData) {
		PersonalInformation personalInfo = new PersonalInformation();

		if (Objects.nonNull(pdeData.getPdePersonalDetail()) && Objects.nonNull(pdeData.getPdePersonalDetail().getSalutation())) {
			String salutation = pdeData.getPdePersonalDetail().getSalutation();
			switch (salutation.toLowerCase()) {
				case "mr":
					personalInfo.setSALUTATION(keyMr);
					break;
				case "mrs":
					personalInfo.setSALUTATION(keyMrs);
					break;
				case "ms":
					personalInfo.setSALUTATION(keyMs);
					break;
			}

			if (Objects.nonNull(pdeData.getPdePersonalDetail().getMaritalCode())) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Fetching lms maseter for : " + pdeData.getPdePersonalDetail().getMaritalCode());
				QmMaritalStatus maritalStatus = qmMaritalStatusRepository.findByLoscodeAndIsactive(
						pdeData.getPdePersonalDetail().getMaritalCode(),
						VridhiIntegrationConstant.ISACTIVE);
				nullObjectCheck(maritalStatus, "Maste data not found for : " + pdeData.getPdePersonalDetail().getMaritalCode(), HttpStatus.NOT_FOUND);
				if (null != maritalStatus) {
					personalInfo.setMARITAL_STATUS(maritalStatus.getLmskey());
				}
			}

			if (Objects.nonNull(pdeData.getPdePersonalDetail().getFirstNameSpouse())) {
				personalInfo.setSPOUSE_FNAME(pdeData.getPdePersonalDetail().getFirstNameSpouse());
			}
			if (Objects.nonNull(pdeData.getPdePersonalDetail().getMiddleNameSpouse())) {
				personalInfo.setSPOUSE_MNAME(pdeData.getPdePersonalDetail().getMiddleNameSpouse());
			}
			if (Objects.nonNull(pdeData.getPdePersonalDetail().getLastNameSpouse())) {
				personalInfo.setSPOUSE_LNAME(pdeData.getPdePersonalDetail().getLastNameSpouse());
			}

			if (Objects.nonNull(pdeData.getPdePersonalDetail().getEducationQualification())) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Fetching lms maseter for : " + pdeData.getPdePersonalDetail().getEducationQualification());
				QmQualification qmQualification = qmQualificationRepository.findByLoscodeAndIsactive(
						pdeData.getPdePersonalDetail().getEducationQualification(), VridhiIntegrationConstant.ISACTIVE);
				nullObjectCheck(qmQualification, "Maste data not found for : " + pdeData.getPdePersonalDetail().getEducationQualification(), HttpStatus.NOT_FOUND);
				if (null != qmQualification) {
					personalInfo.setEDUCATIONAL_QUALIFICATION(qmQualification.getLmskey());
				}
			}
			personalInfo.setSOCIAL_CATEGORY("");
			if (Objects.nonNull(pdeData.getPdePersonalDetail().getReligion())) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Fetching lms maseter for : " + pdeData.getPdePersonalDetail().getReligion());
				QmReligion qmReligion = qmReligionRepository.findByLoscodeAndIsactive(
						pdeData.getPdePersonalDetail().getReligion().toUpperCase(), VridhiIntegrationConstant.ISACTIVE);
				nullObjectCheck(qmReligion, "Maste data not found for : " + pdeData.getPdePersonalDetail().getReligion(), HttpStatus.NOT_FOUND);
				if (null != qmReligion) {
					personalInfo.setRELIGION(qmReligion.getLmskey());
				}
			}
		}
		return personalInfo;
	}

	private void setBankDetailsInLmsPdeRequest(PdeRequest pdeRequest, PdeData pdeData, ApplicantDetails applicantDetail) {

		if(Objects.nonNull(pdeRequest.getBankDetails()) && !pdeRequest.getBankDetails().isEmpty()) {
			List<PdeBankDetails> pdeBankDetails = pdeRequest.getBankDetails().stream()
					.filter(bankDetail -> bankDetail.getUserAttributeKey()
							.equalsIgnoreCase(pdeData.getApplicationAttributeKey()))
					.collect(Collectors.toList());
			List<FinancialDetails> financialDetails = new ArrayList<>();
			pdeBankDetails.stream().forEach(pdeBankDetail -> {
				FinancialDetails financialDetail = new FinancialDetails();
				financialDetail.setAPPLICANT_CODE(pdeData.getCustId());
				financialDetail.setACCOUNT_NUMBER(pdeBankDetail.getAccoutNumber());

				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Fetching lms maseter for : " + pdeBankDetail.getBankAccountTypeKey());
				QmAccountType qmAccountType = qmAccountTypeRepository.findByLoscodeAndIsactive(
						pdeBankDetail.getBankAccountTypeKey(), VridhiIntegrationConstant.ISACTIVE);
				nullObjectCheck(qmAccountType, "Maste data not found for : " + pdeBankDetail.getBankAccountTypeKey(), HttpStatus.NOT_FOUND);
				if (null != qmAccountType) {
					financialDetail.setACCOUNT_TYPE(qmAccountType.getLmskey());
				}
				financialDetail.setBENEFICIARY_NAME(pdeBankDetail.getBeneficiaryNames());
				financialDetail.setIFSC_CODE(pdeBankDetail.getIfscCode());
				financialDetails.add(financialDetail);
			});
			applicantDetail.setFINANCIAL_DETAILS(financialDetails);
		}
	}

	private static Insurance setDefaultInsuranceDetails() {
		Insurance insurance = new Insurance();
		String defaultValue = "";
		AssetInsurance assetInsurance = new AssetInsurance(defaultValue, defaultValue, defaultValue, defaultValue,
				defaultValue, defaultValue, defaultValue, defaultValue, defaultValue, defaultValue, defaultValue,
				defaultValue, defaultValue, defaultValue, defaultValue, defaultValue, defaultValue);
		insurance.setASSET_INSURANCE(assetInsurance);

		PersonalInsurance personalInsurance = new PersonalInsurance(defaultValue, defaultValue, defaultValue,
				defaultValue, defaultValue, defaultValue, defaultValue, defaultValue, defaultValue, defaultValue,
				defaultValue, defaultValue, defaultValue, defaultValue, defaultValue, defaultValue);
		insurance.setPERSONAL_INSURANCE(personalInsurance);
		return insurance;
	}

	private void setBusinessAddressInLmsRequest(PdeData pdeData, List<DisbursementStage> existingdisbursementStageList, List<AddressDetails> addressDetails) {

		logger.debug(CLASSNAME,BFLLoggerComponent.SERVICE,"Started setBusinessAddressInLmsRequest()");
		if (Objects.nonNull(pdeData.getPdeBusinessDetails())) {
			AddressDetails addressDetail = new AddressDetails();

			if (null != existingdisbursementStageList && !existingdisbursementStageList.isEmpty()
					&& null != existingdisbursementStageList.get(0).getOffaddressid()) {
				addressDetail.setAPPLICANT_ADDRESS_ID(existingdisbursementStageList.get(0).getOffaddressid());
			}

			logger.debug(CLASSNAME,BFLLoggerComponent.SERVICE,"Fetching master for : "+"OFFICE");
			QmAddressType addressType = qmAddressTypeRepository.findByLoscodeAndIsactive("OFFICE",
					VridhiIntegrationConstant.ISACTIVE);
			nullObjectCheck(addressType,"Master dats details not found for OFFICE",HttpStatus.NOT_FOUND);
			if (null != addressType) {
				addressDetail.setADDRESSTYPE(addressType.getLmskey());
			}

			addressDetail.setAPPLICANT_CODE(pdeData.getCustId());

			if(Objects.nonNull(pdeData.getPdeBusinessDetails().getOfficeAddressLine1())) {
				addressDetail.setADDRESS1(pdeData.getPdeBusinessDetails().getOfficeAddressLine1());
			}

			if(Objects.nonNull(pdeData.getPdeBusinessDetails().getOfficeAddressLine2())) {
				addressDetail.setADDRESS2(pdeData.getPdeBusinessDetails().getOfficeAddressLine2());
			}

			if(Objects.nonNull(pdeData.getPdeBusinessDetails().getOfficeCityKey())) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Fetching master for : " + pdeData.getPdeBusinessDetails().getOfficeCityKey());
				QmCityMaster qmCityMaster = qmCityMasterRepository.findByLoscodeAndIsactive(
						pdeData.getPdeBusinessDetails().getOfficeCityKey(), VridhiIntegrationConstant.ISACTIVE);
				nullObjectCheck(qmCityMaster,"Master dats details not found for : "+pdeData.getPdeBusinessDetails().getOfficeCityKey(),HttpStatus.NOT_FOUND);
				if (null != qmCityMaster) {
					addressDetail.setCITY(qmCityMaster.getLmskey());
				}
			}

			if(Objects.nonNull(pdeData.getPdeBusinessDetails().getOfficeStateKey())) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Fetching master for : " + pdeData.getPdeBusinessDetails().getOfficeStateKey());
				QmStateMaster qmStateMaster = qmStateMasterRepository.findByLoscodeAndIsactive(
						pdeData.getPdeBusinessDetails().getOfficeStateKey(), VridhiIntegrationConstant.ISACTIVE);
				nullObjectCheck(qmStateMaster,"Master dats details not found for : "+pdeData.getPdeBusinessDetails().getOfficeStateKey(),HttpStatus.NOT_FOUND);
				if (null != qmStateMaster) {
					addressDetail.setSTATE(qmStateMaster.getLmskey());
				}
			}

			if(Objects.nonNull(pdeData.getPdeBusinessDetails().getOfficePincode())) {
				addressDetail.setPINCODE(pdeData.getPdeBusinessDetails().getOfficePincode());
			}

			if(Objects.nonNull(pdeData.getPdeDemographicContactDetails().getPermanentAddress().getNumberOfMonths())) {
				addressDetail.setMONTHS_OF_STAY_CURRENT_AREA(
						pdeData.getPdeDemographicContactDetails().getPermanentAddress().getNumberOfMonths());
			}

			if(Objects.nonNull(pdeData.getPdeBusinessDetails().getOfficeTelephoneNumber())) {
				addressDetail.setMOBILE1(pdeData.getPdeBusinessDetails().getOfficeTelephoneNumber());
			}
			//setting mandatory fields
			addressDetail.setMOBILE1("");
			addressDetail.setYEAR_OF_STAY_CURRENT_AREA("");
			addressDetail.setGST_APPLICABLE("");
			addressDetail.setDESTINATION_ADDRESS("");
			addressDetail.setMAILING_ADDRESS("");
			addressDetails.add(addressDetail);
			logger.debug(CLASSNAME,BFLLoggerComponent.SERVICE,"End setBusinessAddressInLmsRequest()");
		}
	}

	private void setPermanentAddressInLmsRequest(PdeData pdeData, List<DisbursementStage> existingdisbursementStageList, List<AddressDetails> addressDetails) {

		logger.debug(CLASSNAME,BFLLoggerComponent.SERVICE,"Stared setPermanentAddressInLmsRequest()");
		if (Objects.nonNull(pdeData.getPdeDemographicContactDetails().getPermanentAddress())) {
			AddressDetails addressDetail = new AddressDetails();

			if (null != existingdisbursementStageList && !existingdisbursementStageList.isEmpty()
					&& null != existingdisbursementStageList.get(0).getPermaddressid()) {
				addressDetail.setAPPLICANT_ADDRESS_ID(existingdisbursementStageList.get(0).getPermaddressid());
			}

			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Fetching LMS Master for : " + "PERM");
			QmAddressType addressType = qmAddressTypeRepository.findByLoscodeAndIsactive("PERM",
					VridhiIntegrationConstant.ISACTIVE);
			if (null != addressType) {
				addressDetail.setADDRESSTYPE(addressType.getLmskey());
			}

			addressDetail.setAPPLICANT_CODE(pdeData.getCustId());
			if (Objects.nonNull(pdeData.getPdeDemographicContactDetails().getPermanentAddress().getAddressLine1())) {
				addressDetail.setADDRESS1(
						pdeData.getPdeDemographicContactDetails().getPermanentAddress().getAddressLine1());
			}

			if (Objects.nonNull(pdeData.getPdeDemographicContactDetails().getPermanentAddress().getAddressLine2())) {
				addressDetail.setADDRESS2(
						pdeData.getPdeDemographicContactDetails().getPermanentAddress().getAddressLine2());
			}

			if (Objects.nonNull(pdeData.getPdeDemographicContactDetails().getPermanentAddress().getAddressLine3())) {
				addressDetail.setLANDMARK(
						pdeData.getPdeDemographicContactDetails().getPermanentAddress().getAddressLine3());
			}

			if (Objects.nonNull(pdeData.getPdeDemographicContactDetails().getPermanentAddress().getCityKey())) {
				QmCityMaster qmCityMaster = qmCityMasterRepository.findByLoscodeAndIsactive(
						pdeData.getPdeDemographicContactDetails().getPermanentAddress().getCityKey(),
						VridhiIntegrationConstant.ISACTIVE);
				if (null != qmCityMaster) {
					addressDetail.setCITY(qmCityMaster.getLmskey());
				}
			}

			if (Objects.nonNull(pdeData.getPdeDemographicContactDetails().getPermanentAddress().getStateKey())) {
				QmStateMaster qmStateMaster = qmStateMasterRepository.findByLoscodeAndIsactive(
						pdeData.getPdeDemographicContactDetails().getPermanentAddress().getStateKey(),
						VridhiIntegrationConstant.ISACTIVE);
				if (null != qmStateMaster) {
					addressDetail.setSTATE(qmStateMaster.getLmskey());
				}
			}

			if (Objects.nonNull(pdeData.getPdeDemographicContactDetails().getPermanentAddress().getPincode())) {
				addressDetail
						.setPINCODE(pdeData.getPdeDemographicContactDetails().getPermanentAddress().getPincode());
			}

			if (Objects.nonNull(pdeData.getPdeDemographicContactDetails().getPermanentAddress().getNumberOfMonths())) {
				addressDetail.setMONTHS_OF_STAY_CURRENT_AREA(
						pdeData.getPdeDemographicContactDetails().getPermanentAddress().getNumberOfMonths());
			}

			if (Objects.nonNull(pdeData.getPdeDemographicContactDetails().getEmail()) && Objects.nonNull(pdeData.getPdeDemographicContactDetails().getEmail().getEmail())) {
				addressDetail.setEMAIL(pdeData.getPdeDemographicContactDetails().getEmail().getEmail());
			}

			if (Objects.nonNull(pdeData.getPdeDemographicContactDetails().getResidenceKey())) {
				addressDetail.setOCCUPANCY_STATUS(
						pdeData.getPdeDemographicContactDetails().getResidenceKey().toString());// set key
			}

			//setting mandatory fields
			addressDetail.setMOBILE1("");
			addressDetail.setYEAR_OF_STAY_CURRENT_AREA("");
			addressDetail.setGST_APPLICABLE("");

			addressDetail.setDESTINATION_ADDRESS("");
			addressDetail.setMAILING_ADDRESS("");
			addressDetails.add(addressDetail);
			logger.debug(CLASSNAME,BFLLoggerComponent.SERVICE,"End setPermanentAddressInLmsRequest()");
		}
	}

	private void setResidenceAddressInLmsRequest(PdeData pdeData, List<DisbursementStage> existingdisbursementStageList, List<AddressDetails> addressDetails) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Started setResidenceAddressInLmsRequest()");

		if (Objects.nonNull(pdeData.getPdeDemographicContactDetails().getResidenceAddress())) {
			AddressDetails addressDetail = new AddressDetails();
			addressDetail.setAPPLICANT_CODE(pdeData.getCustId());
			QmAddressType addressType = qmAddressTypeRepository.findByLoscodeAndIsactive("CURRENT",
					VridhiIntegrationConstant.ISACTIVE);
			if (null != addressType) {
				addressDetail.setADDRESSTYPE(addressType.getLmskey());
			}
			if (null != existingdisbursementStageList && !existingdisbursementStageList.isEmpty()
					&& null != existingdisbursementStageList.get(0).getResiaddressid()) {
				addressDetail.setAPPLICANT_ADDRESS_ID(existingdisbursementStageList.get(0).getResiaddressid());
			}
			addressDetail.setAPPLICANT_CODE(pdeData.getCustId());

			if (Objects.nonNull(pdeData.getPdeDemographicContactDetails().getResidenceAddress().getAddressLine1()))
				addressDetail.setADDRESS1(
						pdeData.getPdeDemographicContactDetails().getResidenceAddress().getAddressLine1());

			if (Objects.nonNull(pdeData.getPdeDemographicContactDetails().getResidenceAddress().getAddressLine2()))
				addressDetail.setADDRESS2(
						pdeData.getPdeDemographicContactDetails().getResidenceAddress().getAddressLine2());

			if (Objects.nonNull(pdeData.getPdeDemographicContactDetails().getResidenceAddress().getAddressLine3()))
				addressDetail.setLANDMARK(
						pdeData.getPdeDemographicContactDetails().getResidenceAddress().getAddressLine3());

			if (Objects.nonNull(pdeData.getPdeDemographicContactDetails().getResidenceAddress().getCityKey())) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Fetching LMS master for " + pdeData.getPdeDemographicContactDetails().getResidenceAddress().getCityKey());
				QmCityMaster qmCityMaster = qmCityMasterRepository.findByLoscodeAndIsactive(
						pdeData.getPdeDemographicContactDetails().getResidenceAddress().getCityKey(),//need to check
						VridhiIntegrationConstant.ISACTIVE);
				if (null != qmCityMaster) {
					addressDetail.setCITY(qmCityMaster.getLmskey());
				}
			}

			if (Objects.nonNull(pdeData.getPdeDemographicContactDetails().getResidenceAddress().getStateKey())) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Fetching LMS master for " + pdeData.getPdeDemographicContactDetails().getResidenceAddress().getStateKey());
				QmStateMaster qmStateMaster = qmStateMasterRepository.findByLoscodeAndIsactive(
						pdeData.getPdeDemographicContactDetails().getResidenceAddress().getStateKey(),
						VridhiIntegrationConstant.ISACTIVE);//need to check
				if (null != qmStateMaster) {
					addressDetail.setSTATE(qmStateMaster.getLmskey());
				}
			}

			if (Objects.nonNull(pdeData.getPdeDemographicContactDetails().getResidenceAddress().getPincode())) {
				addressDetail
						.setPINCODE(pdeData.getPdeDemographicContactDetails().getResidenceAddress().getPincode());
			}

			if (Objects.nonNull(pdeData.getPdeDemographicContactDetails().getResidenceAddress().getNumberOfMonths())) {
				addressDetail.setMONTHS_OF_STAY_CURRENT_AREA(
						pdeData.getPdeDemographicContactDetails().getResidenceAddress().getNumberOfMonths());
			}

			if (Objects.nonNull(pdeData.getPdeDemographicContactDetails().getEmail()) && Objects.nonNull(pdeData.getPdeDemographicContactDetails().getEmail().getEmail())) {
				addressDetail.setEMAIL(pdeData.getPdeDemographicContactDetails().getEmail().getEmail());
			}
			addressDetail.setOCCUPANCY_STATUS("");

			//setting mandatory fields - //check in predisbursal
			addressDetail.setMOBILE1("");
			addressDetail.setGST_APPLICABLE("");

			if (Objects.nonNull(pdeData.getPdeDemographicContactDetails().getResidenceAddress().getNumberOfMonths())) {
				addressDetail.setYEAR_OF_STAY_CURRENT_AREA(
						pdeData.getPdeDemographicContactDetails().getResidenceAddress().getNumberOfMonths());
			}
			addressDetail.setDESTINATION_ADDRESS("");
			addressDetail.setMAILING_ADDRESS("");

			addressDetails.add(addressDetail);
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Started setResidenceAddressInLmsRequest()");
		}
	}

	@Override
	public Object getFinancialHealthDetails(FinancialHealthRequestBean financialHealthRequestBean,
			HttpHeaders httpHeaders) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Inside getFinancialHealthDetails methoed." + financialHealthRequestBean);
		String response = "";
		Object finicialHealthResponseBean=new Object();

		Date requestDatetime = new Date();
		try {	
			FinancialHealthBeanLoanSummary finicialHealthBean = new FinancialHealthBeanLoanSummary();
			AuthenticationBean authenticationBean = mapAuthentication(financialHealthRequestBean);
			ProspectCodeLoanSummary prospectCode = new ProspectCodeLoanSummary();
			finicialHealthBean.setAUTHENTICATION(authenticationBean);
			prospectCode.setCUSTOMER_CODE(financialHealthRequestBean.getCustomerid());
			finicialHealthBean.setBASICINFO(prospectCode);

			Gson gson = new Gson();
			String requestJson = gson.toJson(finicialHealthBean);
			response = lmsApiHelper.callLmsApi(requestJson, financialHealthURL);
			finicialHealthResponseBean = new Gson().fromJson (response, Object.class);
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Start saving data in mongo for getFinancialHealthDetails: " + financialHealthURL);
			saveInMongoFinancialHealth(financialHealthRequestBean.getCustomerid(), financialHealthRequestBean, finicialHealthResponseBean, null, FINANCIAL_HEALTH_API, financialHealthURL, requestDatetime);
			return finicialHealthResponseBean;

		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "getFinancialHealthDetails() ", e);
			saveInMongoFinancialHealth(financialHealthRequestBean.getCustomerid(), financialHealthRequestBean, finicialHealthResponseBean, e.getMessage(), FINANCIAL_HEALTH_API, financialHealthURL, requestDatetime);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(
					HttpStatus.INTERNAL_SERVER_ERROR.toString(), "Error occurs while calling financial health API"));
		}
	}

	@Override
	public PaymentDetailsResponseBean getPaymentHistoryDetails(PaymentHistoryRequestBean paymentHistoryRequestBean,
			Long applicationId, HttpHeaders httpHeaders) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Inside getPaymentHistoryDetails methoed." + paymentHistoryRequestBean);
		Date requestDatetime = new Date();
		PaymentDetailsResponseBean paymentDetailsResponseBean=new PaymentDetailsResponseBean();
		String response="";
		
		PaymentDetailsLMSRequestBean finicialHealthBean = new PaymentDetailsLMSRequestBean();

		AuthenticationBean authenticationBean = mapAuthenticationPayment(paymentHistoryRequestBean);
		ProspeCodeDetailsForPayment prospectCode = new ProspeCodeDetailsForPayment();
		finicialHealthBean.setAUTHENTICATION(authenticationBean);
		try {
		Disbursement disbursement = disbursementRepository.findByApplicationkeyAndIsactive(applicationId,
				VridhiIntegrationConstant.ISACTIVE);

		if (Objects.nonNull(disbursement) && Objects.nonNull(disbursement.getProspectcode())) {
			prospectCode.setPROSPECT_CODE(disbursement.getProspectcode()); // set prospectcode based on application id
		} else {
			throw new VridhiIntegrationServiceException(
					HttpStatus.BAD_REQUEST, new ErrorBean(HttpStatus.BAD_REQUEST.toString(), "Prospect Code not found"));
		}

		finicialHealthBean.setBASICINFO(prospectCode);

		Gson gson = new Gson();
		String requestJson = gson.toJson(finicialHealthBean);
		response = lmsApiHelper.callLmsApi(requestJson, paymentHistoryLmsUrl);
		if (null != response) {
			paymentDetailsResponseBean = gson.fromJson(response, PaymentDetailsResponseBean.class);
			saveInMongo(String.valueOf(applicationId), finicialHealthBean, paymentDetailsResponseBean,
					null, VridhiIntegrationConstant.PAYMENT_HISTORY_API, null, paymentHistoryLmsUrl, requestDatetime);
			
		}
		}catch (VridhiIntegrationServiceException e) {
			throw e;
		} catch (Exception e) {
			if (StringUtils.hasLength(response)) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"getPaymentHistoryDetails() - Saving error response in mongo, applicationId - " + applicationId
								+ ", errorResponse - " + response);
				saveInMongo(String.valueOf(applicationId), finicialHealthBean, paymentDetailsResponseBean,
						null, VridhiIntegrationConstant.PAYMENT_HISTORY_API, null, paymentHistoryLmsUrl, requestDatetime);
			}
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Failed during call to Payment History API for application Id - " + applicationId
							+ ", exception : " + e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"Failed during call to Payment History API for application Id - " + applicationId
									+ ", exception : " + e.getMessage()));
		}
		

		return paymentDetailsResponseBean;
	}
	
	
	private AuthenticationBean mapAuthenticationPayment(PaymentHistoryRequestBean paymentRequestBean) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside mapAuthentication methoed.");
		AuthenticationBean authenticationBean = new AuthenticationBean();
		ApplicationInformationBean applicationInformationBean=new ApplicationInformationBean();
		LocationInfo locationInfo = paymentRequestBean.getLocationInfo();
		authenticationBean.setAPP_NAME(appName);
		authenticationBean.setAPP_PASS(appPass);
		authenticationBean.setDEVICE_ID("PAYMENT_HISTORY");
		if (null != locationInfo && StringUtils.hasLength(locationInfo.getIpAddress())
				&& StringUtils.hasLength(locationInfo.getLatitude())
				&& StringUtils.hasLength(locationInfo.getLongitude())) {
			authenticationBean.setIPADDRESS(locationInfo.getIpAddress());
			authenticationBean.setLATITUDE(locationInfo.getLatitude());
			authenticationBean.setLONGITUDE(locationInfo.getLongitude());
		} 
		else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapAuthentication() - IP address, Latitude and Longitude is required for partner authentication, applicationId - "
							+ applicationInformationBean.getApplicationId());
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
					HttpStatus.BAD_REQUEST.toString(),
					"mapAuthentication() - IP address, Latitude and Longitude is required for partner authentication, applicationId - "
							+ applicationInformationBean.getApplicationId()));
		}
		authenticationBean.setUNIQUE_REQUEST_ID(RandomStringUtils.random(25, true, true));
		authenticationBean.setUSER_ID(userId);
		return authenticationBean;
	}
	
	private AuthenticationBean mapAuthenticationGetEmi(GetEmiRequestBean paymentRequestBean) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside mapAuthentication methoed.");
		AuthenticationBean authenticationBean = new AuthenticationBean();
		ApplicationInformationBean applicationInformationBean=new ApplicationInformationBean();
		LocationInfo locationInfo = paymentRequestBean.getLocationInfo();
		authenticationBean.setAPP_NAME(appName);
		authenticationBean.setAPP_PASS(appPass);
		authenticationBean.setDEVICE_ID("CRM360");
		if (null != locationInfo && StringUtils.hasLength(locationInfo.getIpAddress())
				&& StringUtils.hasLength(locationInfo.getLatitude())
				&& StringUtils.hasLength(locationInfo.getLongitude())) {
			authenticationBean.setIPADDRESS(locationInfo.getIpAddress());
			authenticationBean.setLATITUDE(locationInfo.getLatitude());
			authenticationBean.setLONGITUDE(locationInfo.getLongitude());
		} 
		else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapAuthentication() - IP address, Latitude and Longitude is required for partner authentication, applicationId - "
							+ applicationInformationBean.getApplicationId());
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
					HttpStatus.BAD_REQUEST.toString(),
					"mapAuthentication() - IP address, Latitude and Longitude is required for partner authentication, applicationId - "
							+ applicationInformationBean.getApplicationId()));
		}
		authenticationBean.setUNIQUE_REQUEST_ID(RandomStringUtils.random(25, true, true));
		authenticationBean.setUSER_ID(userId);
		return authenticationBean;
	}

	@Override
	public GetEmiDetailsWithDueDays getEmiDetails(GetEmiRequestBean getEmiRequestBean,Long applicationId,
			HttpHeaders httpHeaders) {
		Date requestDatetime = new Date();
		GetEmiDetailsWithDueDays getEmiDetailsWithDueDays=new GetEmiDetailsWithDueDays();
		GetEmiDetailsResponseBean paymentDetailsResponseBean=new GetEmiDetailsResponseBean();
		String response="";
		
		PaymentDetailsLMSRequestBean finicialHealthBean = new PaymentDetailsLMSRequestBean();

		AuthenticationBean authenticationBean = mapAuthenticationGetEmi(getEmiRequestBean);
		ProspeCodeDetailsForPayment prospectCode = new ProspeCodeDetailsForPayment();
		finicialHealthBean.setAUTHENTICATION(authenticationBean);
		try {
//		Disbursement disbursement = disbursementRepository.findByApplicationkeyAndIsactive(applicationId,
//				VridhiIntegrationConstant.ISACTIVE);

		if (Objects.nonNull(getEmiRequestBean.getProspectcode())) {
			prospectCode.setPROSPECT_CODE(getEmiRequestBean.getProspectcode());
			finicialHealthBean.setBASICINFO(prospectCode);

			Gson gson = new Gson();
			String requestJson = gson.toJson(finicialHealthBean);
			response = lmsApiHelper.callLmsApi(requestJson, getEmiAndOtheDuesLmsUrl);
			
			if (null != response) {
				paymentDetailsResponseBean = gson.fromJson(response, GetEmiDetailsResponseBean.class);
				getEmiDetailsWithDueDays.setGetEmiDetailsResponseBean(paymentDetailsResponseBean);
				
				BusinessDate businessDate=losApiServiceImpl.fetchBusinessDate(httpHeaders);

				if(null!=paymentDetailsResponseBean && !(paymentDetailsResponseBean.getSTATUS().equalsIgnoreCase("F")) && paymentDetailsResponseBean.getNEXT_EMI().size()!=0){
				SimpleDateFormat inputFormat = new SimpleDateFormat("dd-MMM-yyyy");
	          
	            
	            // Parse the input date
	            Date parsedDate = inputFormat.parse(paymentDetailsResponseBean.getNEXT_EMI().get(0).getDUE_DATE());
	            
	            // Convert to LocalDate to format in new format
	            LocalDate localDate = new java.sql.Date(parsedDate.getTime()).toLocalDate();
	            
	            // Define the output format (yyyy-MM-dd)
	            DateTimeFormatter outputFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd");
	            
	            // Format the LocalDate to the desired format
	            String formattedDate = localDate.format(outputFormat);
	           
	            SimpleDateFormat sdf
	            = new SimpleDateFormat(
	                "yyyy-MM-dd");
	            Date d1 = sdf.parse(formattedDate);
//	            Date d2 = sdf.parse(businessDate.getBusinessDate());
	            Date d2 = new Date();
	 
	            // Calculate time difference
	            // in milliseconds
	            long difference_In_Time
	                = d1.getTime() - d2.getTime();
	            
	            
	            long difference_In_Days
                = (difference_In_Time
                   / (1000 * 60 * 60 * 24));
	            getEmiDetailsWithDueDays.setDueDays(String.valueOf(difference_In_Days + 1));
				}
				
				saveInMongo(String.valueOf(applicationId), finicialHealthBean, paymentDetailsResponseBean,
						null, VridhiIntegrationConstant.GET_EMI_AND_OTHER_DUES_API, null, getEmiAndOtheDuesLmsUrl, requestDatetime);
				
			}// set prospectcode based on application id
		} else {
			throw new VridhiIntegrationServiceException(
					HttpStatus.BAD_REQUEST, new ErrorBean(HttpStatus.BAD_REQUEST.toString(), "Prospect Code not found"));
		}
		
		//prospectCode.setPROSPECT_CODE(getEmiRequestBean.getProspectcode()); // set prospectcode based on application id

		
		}catch (VridhiIntegrationServiceException e) {
			throw e;
		} catch (Exception e) {
			if (StringUtils.hasLength(response)) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"getEmiDetails() - Saving error response in mongo, applicationId - " + applicationId
								+ ", errorResponse - " + response);
				saveInMongo(String.valueOf(applicationId), finicialHealthBean, paymentDetailsResponseBean,
						null, VridhiIntegrationConstant.GET_EMI_AND_OTHER_DUES_API, null, getEmiAndOtheDuesLmsUrl, requestDatetime);
			}
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Failed during call to Get EMI API for application Id - " + applicationId
							+ ", exception : " + e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"Failed during call to Get EMI API for application Id - " + applicationId
									+ ", exception : " + e.getMessage()));
		}
		return getEmiDetailsWithDueDays;
	}
	
	public static org.json.simple.JSONObject getJSONObject(Object object) {
		String jsonString = objectToJson(object);
		Gson g = new GsonBuilder().disableHtmlEscaping().create();
		return g.fromJson(jsonString, org.json.simple.JSONObject.class);
	}
	
	public static String objectToJson(Object object) {
		if (object != null && object instanceof String)
			return object.toString();
		Gson gson = new GsonBuilder().disableHtmlEscaping().serializeNulls().create();
		return gson.toJson(object);
	}
	
	
////documents
	
	@Override
	public DocumentDetailsResponseBean getDocumentDetails(DocumentRequestBean documentRequestBean, Long applicationId,
			HttpHeaders httpHeaders) {
		Date requestDateTime = new Date();
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Inside getDocumentDetails method." + documentRequestBean);
		DocumentDetailsResponseBean documentDetailsResponseBean=new DocumentDetailsResponseBean();
		String response="";
		
		DocumentDetailsLMSRequestBean docDetailsLMSRequestBean = new DocumentDetailsLMSRequestBean();

		AuthenticationBean authenticationBean = mapAuthenticationDocuments(documentRequestBean);
		ProspeCodeDetailsForDocument prospectCodeDetailsForDocument = new ProspeCodeDetailsForDocument();
		docDetailsLMSRequestBean.setAUTHENTICATION(authenticationBean);
		try {
		String prospectCode = null;
		if (Objects.nonNull(documentRequestBean.getDocumentDetailsResBean()) && Objects.nonNull(documentRequestBean.getDocumentDetailsResBean().getProspectCode())) {
			prospectCode = documentRequestBean.getDocumentDetailsResBean().getProspectCode();
			prospectCodeDetailsForDocument.setPROSPECT_CODE(prospectCode); // set prospectcode based on application id
			prospectCodeDetailsForDocument.setACTION_ID(documentRequestBean.getDocumentDetailsResBean().getActionId());
			prospectCodeDetailsForDocument.setFINANCIAL_YEAR(documentRequestBean.getDocumentDetailsResBean().getFinancialYear());
			prospectCodeDetailsForDocument.setSTART_DATE(documentRequestBean.getDocumentDetailsResBean().getStartDate());
			prospectCodeDetailsForDocument.setEND_DATE(documentRequestBean.getDocumentDetailsResBean().getEndDate());

		} else {
			throw new VridhiIntegrationServiceException(
					HttpStatus.BAD_REQUEST, new ErrorBean(HttpStatus.BAD_REQUEST.toString(), "Prospect Code not found"));
		}

		docDetailsLMSRequestBean.setBASICINFO(prospectCodeDetailsForDocument);

		Gson gson = new Gson();
		String requestJson = gson.toJson(docDetailsLMSRequestBean);
		response = lmsApiHelper.callLmsApi(requestJson, documentDetailsUrl);
		if (null != response) {
			documentDetailsResponseBean = gson.fromJson(response, DocumentDetailsResponseBean.class);
//			byte[] byteArray = Base64.getDecoder().decode(documentDetailsResponseBean.getPdfFILE().getBase64());
//			MultipartFile file = new MockMultipartFile("Mansi.pdf", byteArray);
//			
//			File f = new File("file.pdf");
//			file.transferTo(f);
//					
//			byte[] decodedBytes = decoder.decodeBuffer(encodedBytes);
			if (applicationId.equals(Long.valueOf(oldLoanEmiApplicationId))) {
				saveInMongoOldApplication(prospectCode, docDetailsLMSRequestBean, documentDetailsResponseBean,
						null, VridhiIntegrationConstant.DOCUMENT_API, null, documentDetailsUrl, requestDateTime);
			} else {
				saveInMongo(String.valueOf(applicationId), docDetailsLMSRequestBean, documentDetailsResponseBean,
						null, VridhiIntegrationConstant.DOCUMENT_API, null, documentDetailsUrl, requestDateTime);
			}
		}
		}catch (VridhiIntegrationServiceException e) {
			throw e;
		} catch (Exception e) {
			if (StringUtils.hasLength(response)) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"getDocumentDetails() - Saving error response in mongo, applicationId - " + applicationId
								+ ", errorResponse - " + response);
				saveInMongo(String.valueOf(applicationId), docDetailsLMSRequestBean, documentDetailsResponseBean,
						null, VridhiIntegrationConstant.DOCUMENT_API, null, documentDetailsUrl,requestDateTime);
			}
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Failed during call to document details API for application Id - " + applicationId
							+ ", exception : " + e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"Failed during call to document details API for application Id - " + applicationId
									+ ", exception : " + e.getMessage()));
		}
		

	
		return documentDetailsResponseBean;
	}
	

//document
	private AuthenticationBean mapAuthenticationDocuments(DocumentRequestBean documentRequestBean) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside mapAuthentication methoed.");
		AuthenticationBean authenticationBean = new AuthenticationBean();
		ApplicationInformationBean applicationInformationBean=new ApplicationInformationBean();
		LocationInfo locationInfo = documentRequestBean.getLocationInfo();
		authenticationBean.setAPP_NAME(appName);
		authenticationBean.setAPP_PASS(appPass);
		authenticationBean.setDEVICE_ID("GET_REPORT_API");
		if (null != locationInfo && StringUtils.hasLength(locationInfo.getIpAddress())
				&& StringUtils.hasLength(locationInfo.getLatitude())
				&& StringUtils.hasLength(locationInfo.getLongitude())) {
			authenticationBean.setIPADDRESS(locationInfo.getIpAddress());
			authenticationBean.setLATITUDE(locationInfo.getLatitude());
			authenticationBean.setLONGITUDE(locationInfo.getLongitude());
		} 
		else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"mapAuthentication() - IP address, Latitude and Longitude is required for partner authentication, applicationId - "
							+ applicationInformationBean.getApplicationId());
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
					HttpStatus.BAD_REQUEST.toString(),
					"mapAuthentication() - IP address, Latitude and Longitude is required for partner authentication, applicationId - "
							+ applicationInformationBean.getApplicationId()));
		}
		authenticationBean.setUNIQUE_REQUEST_ID(RandomStringUtils.random(25, true, true));
		authenticationBean.setUSER_ID(userId);
		return authenticationBean;
	}

	@Override
	public NachGenerationResponseBean generateNach(String applicationId, NachGenerationRequestBean nachGenerationRequestBean) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "generateNach() start:" + applicationId + " mandateregkey:" + nachGenerationRequestBean.getEmandateRegKey());
		NachGenerationResponseBean responseBean = null;
		NachGenerationMongo nachGenerationMongo = new NachGenerationMongo();
		nachGenerationMongo.setApiName(VridhiIntegrationConstant.NACH_GENERATION);
		nachGenerationMongo.setApiUrl(nachGenerationUrl);
		nachGenerationMongo.setApplicationId(applicationId);
		nachGenerationMongo.setCustomerId(nachGenerationRequestBean.getCustomerCode());
		nachGenerationMongo.setDateTime(new Timestamp(System.currentTimeMillis()));
		nachGenerationMongo.setProviderName(VridhiIntegrationConstant.QUALTECH);
		nachGenerationMongo.setLosIdentifier(nachGenerationRequestBean.getEmandateRegKey().toString());
		LmsBusinessDate lmsBusinessDate = lmsBusinessDateRepository.findByIsactive(VridhiIntegrationConstant.ISACTIVE);
		if (!lmsBusinessDate.getLmsblockedflag().booleanValue()) {
			Disbursement disbursement = disbursementRepository.findByApplicationkeyAndIsactive(Long.valueOf(applicationId), ISACTIVE);
			if(null != disbursement) {
				nachGenerationMongo.setProviderRefId(disbursement.getProspectcode());
				try {
					AuthenticationBean authentication = new AuthenticationBean();
					authentication.setAPP_NAME(appName);
					authentication.setAPP_PASS(appPass);
					authentication.setDEVICE_ID(deviceId);
					authentication.setUNIQUE_REQUEST_ID(RandomStringUtils.random(25, true, true));
					authentication.setUSER_ID(userId);
					authentication.setIPADDRESS(nachGenerationRequestBean.getIpAddress());
					authentication.setLATITUDE(nachGenerationRequestBean.getLatitude());
					authentication.setLONGITUDE(nachGenerationRequestBean.getLongitude());
					NachGenerationLMSInfo basicInfo = new NachGenerationLMSInfo();
					basicInfo.setProspectCode(disbursement.getProspectcode());
					basicInfo.setBankAccountNo(nachGenerationRequestBean.getBankAccountNo());
					basicInfo.setCustomerCode(nachGenerationRequestBean.getCustomerCode());
					basicInfo.setIfscCode(nachGenerationRequestBean.getIfscCode());			
					basicInfo.setNachEndDate(nachGenerationRequestBean.getNachEndDate());
					basicInfo.setNachStartDate(nachGenerationRequestBean.getNachStartDate());
					basicInfo.setNachRegStatus(String.valueOf(NachStatusEnum.REGISTERED.getStatusCode()));
					basicInfo.setUmrn(nachGenerationRequestBean.getUmrn());
					NachGenerationLMSRequest nachGenerationLMSRequest = new NachGenerationLMSRequest();
					nachGenerationLMSRequest.setAuthenticationBean(authentication);
					nachGenerationLMSRequest.setGenerationLMSInfo(basicInfo);
					Gson gson = new GsonBuilder().serializeNulls().create();
					String nachGenerationJson = gson.toJson(nachGenerationLMSRequest);
					String nachGenerationLMSResponse = lmsApiHelper.callLmsApi(nachGenerationJson, nachGenerationUrl);
					String properJsonResponse = nachGenerationLMSResponse.replace("\"null\"", "null");
					NachGenerationLMSResponse lmsResponse = gson.fromJson(properJsonResponse, NachGenerationLMSResponse.class);
					responseBean = new NachGenerationResponseBean();
					NachGenerationResponse nachGenerationResponse = lmsResponse.getNachGenerationResponse();
					if(null != nachGenerationResponse) {
						responseBean.setProspectCode(nachGenerationResponse.getProspectCode());
						responseBean.setProspectId(nachGenerationResponse.getProspectId());	
					}
					responseBean.setMessage(lmsResponse.getMessage());
					responseBean.setStatus(lmsResponse.getStatus());	
					DisbursementStage disbursementStage = new DisbursementStage();
					disbursementStage.setDisbursementkey(disbursement.getDisbursementkey());
					disbursementStage.setReferenceid(authentication.getUNIQUE_REQUEST_ID());
					disbursementStage.setStatus(lmsResponse.getStatus());
					disbursementStage.setStatusmessage(lmsResponse.getMessage());
					disbursementStage.setApiname(VridhiIntegrationConstant.NACH_GENERATION);
					disbursementStage.setStage(nachGenerationRequestBean.getApplicationStage());
					disbursementStage.setCreatedby(nachGenerationRequestBean.getUserKey());
					disbursementStage.setCreateddt(new Timestamp(System.currentTimeMillis()));
					disbursementStage.setLstupdateby(nachGenerationRequestBean.getUserKey());
					disbursementStage.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
					disbursementStage.setIsactive(VridhiIntegrationConstant.ISACTIVE);
					disbursementStageRepository.save(disbursementStage);
					String errorMessage = "F".equalsIgnoreCase(lmsResponse.getStatus()) ? lmsResponse.getMessage() : null;
					nachGenerationMongo.setErrorResponse(errorMessage);
					nachGenerationMongo.setRequest(nachGenerationLMSRequest);
					nachGenerationMongo.setResponse(nachGenerationResponse);
					mongoDBRepository.insertMongoDB(vridhiDisbursementMongoTemplate, nachGenerationMongo, vridhiDisbursementCollectionName);
				} catch (VridhiIntegrationServiceException e) {
					mongoDBRepository.insertMongoDB(vridhiDisbursementMongoTemplate, nachGenerationMongo, vridhiDisbursementCollectionName);
					throw e;
				} catch (Exception e) {
					mongoDBRepository.insertMongoDB(vridhiDisbursementMongoTemplate, nachGenerationMongo, vridhiDisbursementCollectionName);
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "Exception occured while calling LMS nach generation:" + applicationId, e);
					throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.name(), "Exception occured while calling LMS nach generation"));
				}
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "Disbursement details not found for given applicationid:" + applicationId);
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND, new ErrorBean(HttpStatus.NOT_FOUND.name(), "Disbursement details not found for given applicationid"));
			}
		} else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "LMS is blocked currently:" + applicationId);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.name(), "LMS is blocked currently"));
		}
		return responseBean;
	}

	@Override
	public ImdResponse saveImdMakerDetailsUsingProspectCode(ImdMakerRequestbean imdMakerRequestBean, String prospectcode, HttpHeaders httpHeaders) {
		Date requestDatetime = new Date();
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Inside saveImdMakerDetails with request - " + imdMakerRequestBean + " and Application id - " + prospectcode);
		ImdResponse imdResponse = new ImdResponse();
		ImdMakerResponse imdMakerResponse = new ImdMakerResponse();
		ImdMakerRequest imdMakerRequest = new ImdMakerRequest();
		String response = "";
		Long applicationkey = Long.valueOf(oldLoanEmiApplicationId);
		try {
			LmsBusinessDate lmsBusinessDate = lmsBusinessDateRepository.findByIsactive(VridhiIntegrationConstant.ISACTIVE);
			if (!lmsBusinessDate.getLmsblockedflag()) {
				if (!StringUtils.hasLength(prospectcode) || prospectcode.equals(VridhiIntegrationConstant.NULL)) {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "Prospect Id is Null / Empty :- " + prospectcode);
					throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
							new ErrorBean(HttpStatus.NOT_FOUND.toString(), "Prospect Id is Null / Empty :- " + prospectcode));
				}

				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"saveImdMakerDetails() - Calling IMD Maker API for prospect code - " + prospectcode);
				checkAlreadySuccessImdReceipt(applicationkey, imdMakerRequestBean.getReceiptNo());

				AuthenticationBean authenticationBean = mapAuthenticationBean();

				if (null != imdMakerRequestBean.getLocationInfo()) {
					authenticationBean.setIPADDRESS(imdMakerRequestBean.getLocationInfo().getIpAddress());
					authenticationBean.setLATITUDE(imdMakerRequestBean.getLocationInfo().getLatitude());
					authenticationBean.setLONGITUDE(imdMakerRequestBean.getLocationInfo().getLongitude());
				}

				imdMakerRequest.setAUTHENTICATION(authenticationBean);

				Disbursement disbursement = new Disbursement();
				disbursement.setApplicationkey(applicationkey);
				disbursement.setProspectcode(prospectcode);

				ImdMakerBasicInfoBean imdMakerBasicInfoBean = mapImdMakerBasicInfo(imdMakerRequestBean, disbursement, applicationkey);
				imdMakerRequest.setBASICINFO(imdMakerBasicInfoBean);

				Gson gson = new Gson();
				String requestJson = gson.toJson(imdMakerRequest);
				response = lmsApiHelper.callLmsApi(requestJson, imdMakerUrl);

				if (null != response) {
					imdMakerResponse = gson.fromJson(response, ImdMakerResponse.class);
					mapImdDetailsResponse(imdResponse, imdMakerResponse, applicationkey);
					saveInMongo(String.valueOf(applicationkey), imdMakerRequest, imdMakerResponse, null,
							VridhiIntegrationConstant.IMD_MAKER_API,null, imdMakerUrl, requestDatetime);

//					saveImdMakerDetails(authenticationBean, disbursement, imdMakerResponse, imdMakerRequestBean);
				}
			}
			else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"EOD batch is InProgress, kindly try after sometime");
				throw new VridhiIntegrationServiceException(HttpStatus.PRECONDITION_FAILED,
						new ErrorBean(HttpStatus.PRECONDITION_FAILED.toString(),
								"EOD batch is InProgress, kindly try after sometime"));
			}
		} catch (VridhiIntegrationServiceException e) {
			throw e;
		} catch (Exception e) {
			if (null != imdMakerRequest && StringUtils.hasLength(response)) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"saveImdMakerDetails() - Saving error response in mongo, applicationId - " + applicationkey
								+ ", errorResponse - " + response);
				saveInMongo(String.valueOf(applicationkey), imdMakerRequest, imdMakerResponse, response,
						VridhiIntegrationConstant.IMD_MAKER_API,null, imdMakerUrl, requestDatetime);
			}
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Failed during call to imd maker API for application Id - " + applicationkey + ", exception : " + e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(
					HttpStatus.INTERNAL_SERVER_ERROR.toString(), "Failed during call to imd maker API for application Id - "+applicationkey + ", exception : " + e.getMessage()));
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Exiting saveImdMakerDetails with response - " + imdResponse+" and Application id - "+applicationkey);
		return imdResponse;
	}

	private void checkAlreadySuccessImdReceipt(Long applicationKey, String receiptNumber) {
		List<ExternalApiMongodata> details = mongoDBRepository.fetchImdObjectByApplicationIdAndReceiptNo(
				vridhiDisbursementMongoTemplate, String.valueOf(applicationKey), receiptNumber,
				vridhiDisbursementCollectionName);
		if (!CollectionUtils.isEmpty(details)) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "IMD Maker API already success with the receipt number"
					+ applicationKey + " receipt: " + receiptNumber);
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
					new ErrorBean(HttpStatus.BAD_REQUEST.name(),
							"IMD Maker API already success with the receipt number " + receiptNumber));
		}
	}
}
