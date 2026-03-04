package com.skaleup.credit.vridhi.service.impl;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.bajaj.bfsd.security.beans.CustomDefaultHeaders;
import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.ErrorBean;
import com.skaleup.credit.vridhi.bean.InsuranceApplicantBean;
import com.skaleup.credit.vridhi.bean.InsuranceDetail;
import com.skaleup.credit.vridhi.bean.InsuranceDetailsResponse;
import com.skaleup.credit.vridhi.bean.InsuranceQuestionnaireBean;
import com.skaleup.credit.vridhi.bean.NomineeDetails;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;
import com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant;
import com.skaleup.credit.vridhi.model.Disbursement;
import com.skaleup.credit.vridhi.model.InsuranceApplicant;
import com.skaleup.credit.vridhi.model.InsuranceCollateral;
import com.skaleup.credit.vridhi.model.InsuranceDetails;
import com.skaleup.credit.vridhi.model.InsuranceNomineeDetails;
import com.skaleup.credit.vridhi.model.InsuranceQuestionnaire;
import com.skaleup.credit.vridhi.model.LmsBusinessDateLogs;
import com.skaleup.credit.vridhi.repository.DisbursementRepository;
import com.skaleup.credit.vridhi.repository.InsuranceApplicantRepository;
import com.skaleup.credit.vridhi.repository.InsuranceDetailsRepository;
import com.skaleup.credit.vridhi.repository.InsuranceNomineeDetailsRepository;
import com.skaleup.credit.vridhi.repository.InsuranceQuestionarieRepo;
import com.skaleup.credit.vridhi.repository.LmsBusinessDateLogsRepository;
import com.skaleup.credit.vridhi.service.InsuranceDetailsService;

@Service
public class InsuranceDetailsServiceImpl implements InsuranceDetailsService {

	@Autowired
	private InsuranceDetailsRepository insuranceRepository;

	@Autowired
	private InsuranceApplicantRepository insuranceApplicant;

	@Autowired
	private InsuranceQuestionarieRepo insuranceQuestionarieRepo;

	@Autowired
	private InsuranceNomineeDetailsRepository nomineeRepository;

	@Autowired
	private LmsBusinessDateLogsRepository lmsBusinessDateLogsRepository;

	@Autowired
	private DisbursementRepository disbursementRepository;

	@Autowired
	private BFLLoggerUtilExt logger;

	@Autowired
	CustomDefaultHeaders headers;

	private static final String CLASSNAME = InsuranceDetailsServiceImpl.class.getCanonicalName();

	@Override
	public InsuranceDetail saveInsurace(InsuranceDetail insuranceDetailRequest, HttpHeaders httpHeaders) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Start  method saveInsurace for request" + insuranceDetailRequest);
		try {
			InsuranceDetails insuranceDetails = new InsuranceDetails();
			InsuranceQuestionnaire insuranceQuestionnaire1 = new InsuranceQuestionnaire();

			insuranceDetails.setApplicationkey(insuranceDetailRequest.getApplicationKey());
			insuranceDetails.setInsurancecompanyname(insuranceDetailRequest.getInsuranceCompanyName());
			insuranceDetails.setInsurancetype(insuranceDetailRequest.getInsuranceType());
			insuranceDetails.setPaymentoption(insuranceDetailRequest.getPaymentOption());
			insuranceDetails.setPolicynumber(insuranceDetailRequest.getPolicyNumber());
			insuranceDetails.setPremiumammount(insuranceDetailRequest.getPremiumAmmount());
			insuranceDetails.setSumassured(insuranceDetailRequest.getSumAssured());
			insuranceDetails.setTenor(insuranceDetailRequest.getTenor());
			insuranceDetails.setIsactive(1);
			insuranceDetails.setCreatedby(headers.getUserKey());
			insuranceDetails.setCreateddt(new Timestamp(System.currentTimeMillis()));
			insuranceDetails.setLstupdateby(headers.getUserKey());
			insuranceDetails.setLstupdatedt(new Timestamp(System.currentTimeMillis()));

			// List<InsuranceApplicant> insuranceApplicantsList = new ArrayList<>();
			List<InsuranceNomineeDetails> insuranceNomineeDetailsList = new ArrayList<>();
			List<InsuranceCollateral> insurancePropertysList = new ArrayList<>();
			List<InsuranceQuestionnaire> insuranceQuestionnaireList = new ArrayList<>();


			if (insuranceDetailRequest.getPropertyRefKeyList() != null) {
				for (long id : insuranceDetailRequest.getPropertyRefKeyList()) {
					InsuranceCollateral property = new InsuranceCollateral();
					property.setPropertyrefkey(id);
					property.setIsactive(1);
					property.setCreatedby(headers.getUserKey());
					property.setCreateddt(new Timestamp(System.currentTimeMillis()));
					property.setLstupdateby(headers.getUserKey());
					property.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
					insurancePropertysList.add(property);
				}
			}
				if (insuranceDetailRequest.getNomineeDetailsList() != null) {
					for (NomineeDetails nomineeDetails : insuranceDetailRequest.getNomineeDetailsList()) {
						InsuranceNomineeDetails insuranceNomineeDetails = new InsuranceNomineeDetails();
						insuranceNomineeDetails.setNomineename(nomineeDetails.getNomineeName());
						insuranceNomineeDetails.setNomineedob(nomineeDetails.getNomineeDob());
						insuranceNomineeDetails.setNomineerelationship(nomineeDetails.getNomineeRelationship());
						insuranceNomineeDetails.setGuardiandob(nomineeDetails.getGuardianDob());
						insuranceNomineeDetails.setGuardianname(nomineeDetails.getGuardianName());
						insuranceNomineeDetails.setNomineegender(nomineeDetails.getNomineeGender());
						insuranceNomineeDetails.setGuardianrelationship(nomineeDetails.getGuardianRelationship());
						insuranceNomineeDetails.setIsactive(1);
						insuranceNomineeDetails.setCreatedby(headers.getUserKey());
						insuranceNomineeDetails.setCreateddt(new Timestamp(System.currentTimeMillis()));
						insuranceNomineeDetails.setLstupdateby(headers.getUserKey());
						insuranceNomineeDetails.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
						insuranceNomineeDetailsList.add(insuranceNomineeDetails);
					}
				}
			
			insuranceDetails.setInsuranceNomineeDetails(insuranceNomineeDetailsList);
			insuranceDetails.setInsuranceCollaterals(insurancePropertysList);
//			insuranceDetails.setInsuranceQuestionnaires(insuranceQuestionnaireList);

			InsuranceDetails savedInsurance = insuranceRepository.save(insuranceDetails);

			if (insuranceDetailRequest.getInsuranceApplicants() != null) {
				for (InsuranceApplicantBean applicantBean : insuranceDetailRequest.getInsuranceApplicants()) {
					InsuranceApplicant bean = new InsuranceApplicant();
					bean.setInsurancedetkey(savedInsurance.getInsurancedetkey());
					bean.setApplicantkey(applicantBean.getApplicantkey());
					bean.setApplicantinskey(applicantBean.getApplicantkey());
					bean.setHeight(applicantBean.getHeight());
					bean.setWeight(applicantBean.getWeight());
					bean.setIsactive(1);
					bean.setCreatedby(headers.getUserKey());
					bean.setCreateddt(new Timestamp(System.currentTimeMillis()));
					bean.setLstupdateby(headers.getUserKey());
					bean.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
					InsuranceApplicant savedInsuranceApplicant = insuranceApplicant.save(bean);

				}
			}
			List<InsuranceQuestionnaireBean> beans=new ArrayList<>();
			if (insuranceDetailRequest.getInsuranceQuestionaires() != null) {
				for (InsuranceQuestionnaireBean insuranceQuestionnaireBean : insuranceDetailRequest
						.getInsuranceQuestionaires()) {
					InsuranceQuestionnaire insuranceQuestionnaire = new InsuranceQuestionnaire();
					insuranceQuestionnaire.setInsurancedetkey(savedInsurance.getInsurancedetkey());
					insuranceQuestionnaire.setAnswer(insuranceQuestionnaireBean.getAnswer());
					insuranceQuestionnaire.setInsurancequeskey(insuranceQuestionnaireBean.getInsurancequeskey());
					insuranceQuestionnaire.setQuesmastkey(insuranceQuestionnaireBean.getQuesmastkey());
					insuranceQuestionnaire.setIsactive(1);
					insuranceQuestionnaire.setRemark(insuranceQuestionnaireBean.getRemark());
					insuranceQuestionnaire.setCreatedby(String.valueOf(headers.getUserKey()));
					insuranceQuestionnaire.setCreateddt(new Timestamp(System.currentTimeMillis()));
					insuranceQuestionnaire.setLstupdateby(String.valueOf(headers.getUserKey()));
					insuranceQuestionnaire.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
//					insuranceQuestionnaireList.add(insuranceQuestionnaire);
					InsuranceQuestionnaire savedInsuranceQuestionnaire = insuranceQuestionarieRepo
							.save(insuranceQuestionnaire);
					insuranceQuestionnaireBean.setInsurancequeskey(savedInsuranceQuestionnaire.getInsurancequeskey());
					insuranceQuestionnaireBean.setAnswer(savedInsuranceQuestionnaire.getAnswer());
					insuranceQuestionnaire.setQuesmastkey(savedInsuranceQuestionnaire.getQuesmastkey());
					insuranceQuestionnaire.setRemark(savedInsuranceQuestionnaire.getRemark());
					beans.add(insuranceQuestionnaireBean);
				}
			}

			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"End  method saveInsurace for request" + insuranceDetailRequest);

			List<NomineeDetails> nomineeDetailsList = new ArrayList<>();
			savedInsurance.getInsuranceNomineeDetails().forEach(e -> {
				NomineeDetails savedNominee = new NomineeDetails();
				savedNominee.setNomineeDetKey(e.getNomineedetkey());
				savedNominee.setNomineeName(e.getNomineename());
				savedNominee.setNomineeDob(e.getNomineedob());
				savedNominee.setNomineeRelationship(e.getNomineerelationship());
				savedNominee.setGuardianName(e.getGuardianname());
				savedNominee.setNomineeGender(e.getNomineegender());
				savedNominee.setGuardianDob(e.getGuardiandob());
				savedNominee.setGuardianRelationship(e.getGuardianrelationship());
				nomineeDetailsList.add(savedNominee);
			});
			insuranceDetailRequest.setInsuranceQuestionaires(beans);
			insuranceDetailRequest.setNomineeDetailsList(nomineeDetailsList);
			insuranceDetailRequest.setInsuranceDetKey(savedInsurance.getInsurancedetkey());

			return insuranceDetailRequest;
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Technical exception occured in saveInsurace for request" + insuranceDetailRequest, e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean("Technical exception occured in saveInsurace() method",
							"Technical exception occured in saveInsurace() method" + e));
		}
	}

	public InsuranceDetailsResponse getInsuranceData(Long applicationId, String source) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Start  method getInsuranceData for insuranceId" + applicationId);
		InsuranceDetailsResponse detailsResponse = new InsuranceDetailsResponse();
		List<InsuranceDetail> insuranceDetailsList = new ArrayList<>();
		try {
			
			List<InsuranceDetails> InsuranceList = new ArrayList<>();
			if ("PreDisbursal".equalsIgnoreCase(source)) {
				InsuranceList = insuranceRepository.findByApplicationkey(applicationId);
			}else {
				InsuranceList = insuranceRepository.findByApplicationkeyAndIsactive(applicationId,1);
			}
			if (InsuranceList != null) {

				for (InsuranceDetails e : InsuranceList) {
					InsuranceDetail detail = new InsuranceDetail();

					detail.setApplicationKey(e.getApplicationkey());
					detail.setInsuranceCompanyName(e.getInsurancecompanyname());
					detail.setInsuranceDetKey(e.getInsurancedetkey());
					detail.setInsuranceType(e.getInsurancetype());
					detail.setPaymentOption(e.getPaymentoption());
					detail.setPolicyNumber(e.getPolicynumber());
					detail.setPremiumAmmount(e.getPremiumammount());
					detail.setSumAssured(e.getSumassured());
					detail.setTenor(e.getTenor());
					detail.setCoistatus(e.getCoistatus());
					detail.setPartnerrefnumber(e.getPartnerrefnumber());
					detail.setIsactive(e.getIsactive());
					detail.setLmsreceiptnumber(e.getLmsreceiptnumber());
					detail.setSendtolms(e.getSendtolms());
					detail.setCoidocavailable(e.getCoidocavailable());
					
					Disbursement disbursement = disbursementRepository.findByApplicationkeyAndIsactive(applicationId,
												VridhiIntegrationConstant.ISACTIVE);
										
//										if(null == disbursement || null == disbursement.getProspectcode()) {
//											throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
//													new ErrorBean(String.valueOf(HttpStatus.NOT_FOUND.value()),
//															"Disbursement record not found for - " + applicationId));
//									
//										}
										if(disbursement!=null) {
										String prospectcode = disbursement.getProspectcode();
										detail.setProspectcode(prospectcode);
										}
					

					List<InsuranceApplicantBean> insuranceApplicantlist = new ArrayList<>();
					e.getInsuranceApplicants().forEach(t -> {
						if (t.getIsactive() == 1) {
							InsuranceApplicantBean insuranceApplicantBean = new InsuranceApplicantBean();
							insuranceApplicantBean.setApplicantInsuranceKey(t.getApplicantinskey());
							insuranceApplicantBean.setApplicantkey(t.getApplicantkey());
							insuranceApplicantBean.setHeight(t.getHeight());
							insuranceApplicantBean.setWeight(t.getWeight());
							insuranceApplicantlist.add(insuranceApplicantBean);
						}
					});

					List<InsuranceQuestionnaireBean> insuranceQuestionnaireBeans = new ArrayList<>();
					e.getInsuranceQuestionnaires().forEach(t -> {
						if (t.getIsactive() == 1) {
							InsuranceQuestionnaireBean insuranceQuestionnaireBean = new InsuranceQuestionnaireBean();
//							insuranceQuestionnaireBean.setInsurancedetKey(t.getInsurancedetkey());
							insuranceQuestionnaireBean.setInsurancequeskey(t.getInsurancequeskey());
							insuranceQuestionnaireBean.setQuesmastkey(t.getQuesmastkey());
							insuranceQuestionnaireBean.setAnswer(t.getAnswer());
							insuranceQuestionnaireBean.setRemark(t.getRemark());
//							insuranceQuestionnaireBean.setIsactive(t.getIsactive());
							insuranceQuestionnaireBeans.add(insuranceQuestionnaireBean);
						}
					});

					Set<Long> propertyRefKeyList = e.getInsuranceCollaterals().stream()
							.filter(a -> a.getIsactive() == 1).map(t -> t.getPropertyrefkey())
							.collect(Collectors.toSet());

					List<NomineeDetails> nomineeDetailsList = new ArrayList<>();
					
						e.getInsuranceNomineeDetails().forEach(t -> {
							if (t.getIsactive() == 1) {
								NomineeDetails nomineeDetails = new NomineeDetails();
								nomineeDetails.setNomineeDetKey(t.getNomineedetkey());
								nomineeDetails.setNomineeName(t.getNomineename());
								nomineeDetails.setNomineeRelationship(t.getNomineerelationship());
								nomineeDetails.setNomineeDob(t.getNomineedob());
								nomineeDetails.setGuardianName(t.getGuardianname());
								nomineeDetails.setNomineeGender(t.getNomineegender());
								nomineeDetails.setGuardianRelationship(t.getGuardianrelationship());
								nomineeDetails.setGuardianDob(t.getGuardiandob());
								nomineeDetailsList.add(nomineeDetails);
							}
						});
					

					detail.setPropertyRefKeyList(propertyRefKeyList);
					detail.setInsuranceApplicants(insuranceApplicantlist);
					detail.setInsuranceQuestionaires(insuranceQuestionnaireBeans);

					detail.setNomineeDetailsList(nomineeDetailsList);

					LmsBusinessDateLogs businessDateResponse = lmsBusinessDateLogsRepository
							.findTop1ByLmsblockedflagAndEodstartdatetimeLessThanAndIsactiveOrderByEodstartdatetimeDesc(
									false, e.getLstupdatedt(), 1);
					detail.setBusinessdate(businessDateResponse.getBusinessdate());

					insuranceDetailsList.add(detail);

				}
				detailsResponse.setInsuranceDetails(insuranceDetailsList);

				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"End  method getInsuranceData for insuranceId:" + applicationId);

				return detailsResponse;
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"Inside getInsuranceData() method No data found for insuranceid: " + applicationId);
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
						new ErrorBean(String.valueOf(HttpStatus.NOT_FOUND.value()),
								"No data found for insuranceid: " + applicationId));
			}
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Technical exception occured in getInsuranceData for insuranceId" + applicationId, e);
			throw e;
		}
	}

	public InsuranceDetail updateInsuraceDetails(Long insuranceId, InsuranceDetail insuranceDetailRequest) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Start  method updateInsuraceDetails for insuranceId"
				+ insuranceId + "Request:" + insuranceDetailRequest);

		try {
			InsuranceDetails insuranceDetails = insuranceRepository.findByInsurancedetkeyAndIsactive(insuranceId, 1);
			if (insuranceDetails != null) {

				// not null for every field
				insuranceDetails.setInsurancecompanyname(insuranceDetailRequest.getInsuranceCompanyName());
				insuranceDetails.setInsurancetype(insuranceDetailRequest.getInsuranceType());
				insuranceDetails.setPaymentoption(insuranceDetailRequest.getPaymentOption());
				insuranceDetails.setPolicynumber(insuranceDetailRequest.getPolicyNumber());
				insuranceDetails.setPremiumammount(insuranceDetailRequest.getPremiumAmmount());
				insuranceDetails.setSumassured(insuranceDetailRequest.getSumAssured());
				insuranceDetails.setTenor(insuranceDetailRequest.getTenor());
				insuranceDetails.setLstupdateby(headers.getUserKey());
				insuranceDetails.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
				insuranceDetails.setSendtolms(false);

				for (InsuranceApplicantBean insuranceApplicantBean : insuranceDetailRequest.getInsuranceApplicants()) {
					for (InsuranceApplicant insuranceApplicant : insuranceDetails.getInsuranceApplicants()) {
						insuranceApplicant.setHeight(insuranceApplicantBean.getHeight());
						insuranceApplicant.setWeight(insuranceApplicantBean.getWeight());
						insuranceApplicant.setApplicantkey(insuranceApplicantBean.getApplicantkey());
						insuranceApplicant.setIsactive(1);
						insuranceApplicant.setCreatedby(insuranceDetails.getInsuranceApplicants().get(0).getCreatedby());
						insuranceApplicant.setCreateddt(insuranceDetails.getInsuranceApplicants().get(0).getCreateddt());
						insuranceApplicant.setLstupdateby(headers.getUserKey());
						insuranceApplicant.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
						break;
					}
				}

				// Collateral
				if (insuranceDetailRequest.getPropertyRefKeyList() == null)
					insuranceDetailRequest.setPropertyRefKeyList(new HashSet<>());

				insuranceDetails.getInsuranceCollaterals().forEach(e -> {
					e.setIsactive(
							insuranceDetailRequest.getPropertyRefKeyList().contains(e.getPropertyrefkey()) ? 1 : 0);
					e.setLstupdateby(headers.getUserKey());
					e.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
				});
				Set<Long> repoProperty = insuranceDetails.getInsuranceCollaterals().stream()
						.map(t -> t.getPropertyrefkey()).collect(Collectors.toSet());
				List<Long> reamainingProperty = insuranceDetailRequest.getPropertyRefKeyList().stream()
						.filter(e -> !repoProperty.contains(e)).collect(Collectors.toList());
				for (long id : reamainingProperty) {
					InsuranceCollateral property = new InsuranceCollateral();
					property.setPropertyrefkey(id);
					property.setIsactive(1);
					property.setCreatedby(headers.getUserKey());
					property.setCreateddt(new Timestamp(System.currentTimeMillis()));
					property.setLstupdateby(headers.getUserKey());
					property.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
					insuranceDetails.getInsuranceCollaterals().add(property);
				}

				// Nominee Update
					if(!insuranceDetailRequest.getNomineeDetailsList().isEmpty()) {
						for (NomineeDetails requestNominee : insuranceDetailRequest.getNomineeDetailsList()) {
							if (requestNominee.getNomineeDetKey() == null) {
								InsuranceNomineeDetails insuranceNomineeDetails = new InsuranceNomineeDetails();
								insuranceNomineeDetails.setNomineename(requestNominee.getNomineeName());
								insuranceNomineeDetails.setNomineedob(requestNominee.getNomineeDob());
								insuranceNomineeDetails.setNomineerelationship(requestNominee.getNomineeRelationship());
								insuranceNomineeDetails.setGuardiandob(requestNominee.getGuardianDob());
								insuranceNomineeDetails.setGuardianname(requestNominee.getGuardianName());
								insuranceNomineeDetails.setNomineegender(requestNominee.getNomineeGender());
								insuranceNomineeDetails.setGuardianrelationship(requestNominee.getGuardianRelationship());
								insuranceNomineeDetails.setIsactive(1);
								insuranceNomineeDetails.setCreatedby(headers.getUserKey());
								insuranceNomineeDetails.setCreateddt(new Timestamp(System.currentTimeMillis()));
								insuranceNomineeDetails.setLstupdateby(headers.getUserKey());
								insuranceNomineeDetails.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
								insuranceDetails.getInsuranceNomineeDetails().add(insuranceNomineeDetails);
							} else {
								for (InsuranceNomineeDetails repoNominee : insuranceDetails.getInsuranceNomineeDetails()) {
									if (requestNominee.getNomineeDetKey().equals(repoNominee.getNomineedetkey())) {
										repoNominee.setNomineename(requestNominee.getNomineeName());
										repoNominee.setNomineedob(requestNominee.getNomineeDob());
										repoNominee.setNomineegender(requestNominee.getNomineeGender());
										repoNominee.setNomineerelationship(requestNominee.getNomineeRelationship());
										repoNominee.setGuardianname(requestNominee.getGuardianName());
										repoNominee.setGuardiandob(requestNominee.getGuardianDob());
										repoNominee.setGuardianrelationship(requestNominee.getGuardianRelationship());
										repoNominee.setLstupdateby(headers.getUserKey());
										repoNominee.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
										break;
									}
								}

							}
						}
					}

				// InsuranceQuestionaries Update
				if(insuranceDetailRequest.getInsuranceType().equalsIgnoreCase("Life")) {
					for (InsuranceQuestionnaireBean insuranceQuestionnaireBean : insuranceDetailRequest.getInsuranceQuestionaires()) {
						if (insuranceQuestionnaireBean.getInsurancequeskey() == null) {
							InsuranceQuestionnaire insuranceQuestionnaire = new InsuranceQuestionnaire();
							if (null != insuranceQuestionnaireBean.getAnswer()) {
								insuranceQuestionnaire.setAnswer(insuranceQuestionnaireBean.getAnswer());
							}
							if (null != insuranceQuestionnaireBean.getQuesmastkey()) {
								insuranceQuestionnaire.setQuesmastkey(insuranceQuestionnaireBean.getQuesmastkey());
							}
							if (null != insuranceQuestionnaireBean.getInsurancequeskey()) {
								insuranceQuestionnaire.setInsurancequeskey(insuranceQuestionnaireBean.getInsurancequeskey());
							}
							if (null != insuranceQuestionnaireBean.getRemark()) {
								insuranceQuestionnaire.setRemark(insuranceQuestionnaireBean.getRemark());
							}

							insuranceQuestionnaire.setIsactive(1);
							insuranceQuestionnaire.setCreatedby(String.valueOf(headers.getUserKey()));
							insuranceQuestionnaire.setCreateddt(new Timestamp(System.currentTimeMillis()));
							insuranceQuestionnaire.setLstupdateby(String.valueOf(headers.getUserKey()));
							insuranceQuestionnaire.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
							insuranceDetails.getInsuranceQuestionnaires().add(insuranceQuestionnaire);


						} else {
							for (InsuranceQuestionnaire insuranceQuestionnaire : insuranceDetails
									.getInsuranceQuestionnaires()) {
								if (insuranceQuestionnaireBean.getInsurancequeskey()
										.equals(insuranceQuestionnaire.getInsurancequeskey())) {
									insuranceQuestionnaire.setAnswer(insuranceQuestionnaireBean.getAnswer());
									insuranceQuestionnaire
											.setInsurancequeskey(insuranceQuestionnaireBean.getInsurancequeskey());
									insuranceQuestionnaire.setIsactive(1);
									insuranceQuestionnaire.setRemark(insuranceQuestionnaireBean.getRemark());
									insuranceQuestionnaire.setQuesmastkey(insuranceQuestionnaireBean.getQuesmastkey());
									insuranceQuestionnaire.setCreatedby(String.valueOf(headers.getUserKey()));
									insuranceQuestionnaire.setCreateddt(new Timestamp(System.currentTimeMillis()));
									insuranceQuestionnaire.setLstupdateby(String.valueOf(headers.getUserKey()));
									insuranceQuestionnaire.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
									break;
								}
							}

						}
					}
				}

				InsuranceDetails savedInsurance = insuranceRepository.save(insuranceDetails);

				List<NomineeDetails> nomineeDetailsList = new ArrayList<>();
				savedInsurance.getInsuranceNomineeDetails().forEach(e -> {
					NomineeDetails savedNominee = new NomineeDetails();
					savedNominee.setNomineeDetKey(e.getNomineedetkey());
					savedNominee.setNomineeName(e.getNomineename());
					savedNominee.setNomineeDob(e.getNomineedob());
					savedNominee.setNomineeRelationship(e.getNomineerelationship());
					savedNominee.setGuardianName(e.getGuardianname());
					savedNominee.setNomineeGender(e.getNomineegender());
					savedNominee.setGuardianDob(e.getGuardiandob());
					savedNominee.setGuardianRelationship(e.getGuardianrelationship());
					nomineeDetailsList.add(savedNominee);
				});
				
				List<InsuranceQuestionnaireBean> insuranceQuestionnaireBeansList = new ArrayList<>();
				savedInsurance.getInsuranceQuestionnaires().forEach(e -> {
					InsuranceQuestionnaireBean bean = new InsuranceQuestionnaireBean();
					bean.setAnswer(e.getAnswer());
					bean.setInsurancequeskey(e.getInsurancequeskey());
					bean.setQuesmastkey(e.getQuesmastkey());
					bean.setRemark(e.getRemark());
					insuranceQuestionnaireBeansList.add(bean);
				});
				insuranceDetailRequest.setInsuranceQuestionaires(insuranceQuestionnaireBeansList);
				insuranceDetailRequest.setNomineeDetailsList(nomineeDetailsList);
				insuranceDetailRequest.setInsuranceDetKey(savedInsurance.getInsurancedetkey());
				insuranceDetailRequest.setSendtolms(false);

				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"End  method updateInsuraceDetails for insuranceId" + insuranceId);

				return insuranceDetailRequest;
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"Inside updateInsuraceDetails() method No data found for insuranceid: " + insuranceId);
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND, new ErrorBean(
						String.valueOf(HttpStatus.NOT_FOUND.value()), "No data found for insuranceid: " + insuranceId));
			}
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Technical exception occured in updateInsuraceDetails for insuranceId" + insuranceId, e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean("Technical exception occured in updateInsuraceDetails() method",
							"Technical exception occured in updateInsuraceDetails() method" + e));
		}

	}

	// Soft Delete Mapping
	public ResponseEntity<?> deleteInsuraceDetails(Long insuranceId) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Start  method deleteInsuraceDetails for insuranceId" + insuranceId);
		try {
			InsuranceDetails insuranceDetails = insuranceRepository.findByInsurancedetkeyAndIsactive(insuranceId, 1);
			if (insuranceDetails != null) {

				insuranceDetails.setIsactive(0);
				insuranceDetails.setSendtolms(false);
				insuranceDetails.setLstupdateby(headers.getUserKey());
				insuranceDetails.setLstupdatedt(new Timestamp(System.currentTimeMillis()));

				insuranceDetails.getInsuranceApplicants().forEach(applicant -> {
					applicant.setIsactive(0);
					applicant.setLstupdateby(headers.getUserKey());
					applicant.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
				});

				insuranceDetails.getInsuranceCollaterals().forEach(collateral -> {
					collateral.setIsactive(0);
					collateral.setLstupdateby(headers.getUserKey());
					collateral.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
				});

				insuranceDetails.getInsuranceNomineeDetails().forEach(nominee -> {
					nominee.setIsactive(0);
					nominee.setLstupdateby(headers.getUserKey());
					nominee.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
				});

				insuranceRepository.save(insuranceDetails);

				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"End  method deleteInsuraceDetails for insuranceId" + insuranceId);
				return new ResponseEntity<>(HttpStatus.ACCEPTED);
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"Inside deleteInsuraceDetails() method No data found for insuranceid: " + insuranceId);
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND, new ErrorBean(
						String.valueOf(HttpStatus.NOT_FOUND.value()), "No data found for insuranceid: " + insuranceId));
			}
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Technical exception occured in deleteInsuraceDetails for insuranceId" + insuranceId, e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean("Technical exception occured in deleteInsuraceDetails() method",
							"Technical exception occured in deleteInsuraceDetails() method" + e));
		}
	}

	@Override
	public ResponseEntity<?> deleteInsuraceNomineeDetails(Long insuranceId, Long nomineeId) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Start  method deleteInsuraceNomineeDetails for nomineeID" + insuranceId);
		try {
			InsuranceNomineeDetails nomineeDetails = nomineeRepository
					.findByInsurancedetkeyAndNomineedetkeyAndIsactive(insuranceId, nomineeId, 1);

			if (nomineeDetails != null) {

				nomineeDetails.setIsactive(0);
				nomineeDetails.setLstupdateby(headers.getUserKey());
				nomineeDetails.setLstupdatedt(new Timestamp(System.currentTimeMillis()));

				nomineeRepository.save(nomineeDetails);

				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"End  method deleteInsuraceNomineeDetails for insuranceId" + insuranceId);
				return new ResponseEntity<>(HttpStatus.ACCEPTED);
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"Inside deleteInsuraceNomineeDetails() method No data found for nomineeID: " + insuranceId);
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND, new ErrorBean(
						String.valueOf(HttpStatus.NOT_FOUND.value()), "No data found for nomineeID: " + insuranceId));
			}
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Technical exception occured in deleteInsuraceNomineeDetails for insuranceId" + insuranceId, e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean("Technical exception occured in deleteInsuraceNomineeDetails() method",
							"Technical exception occured in deleteInsuraceNomineeDetails() method" + e));
		}
	}

}
