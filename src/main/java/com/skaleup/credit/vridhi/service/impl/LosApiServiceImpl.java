package com.skaleup.credit.vridhi.service.impl;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import com.bajaj.markets.credit.bean.EventMessage;
import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.google.gson.Gson;
import com.skaleup.credit.vridhi.bean.BusinessDate;
import com.skaleup.credit.vridhi.bean.BusinessDateBean;
import com.skaleup.credit.vridhi.bean.BusinessDateResponse;
import com.skaleup.credit.vridhi.bean.DisbursalAPIRequest;
import com.skaleup.credit.vridhi.bean.ErrorBean;
import com.skaleup.credit.vridhi.bean.ExternalApiMongodata;
import com.skaleup.credit.vridhi.bean.LocationInfo;
import com.skaleup.credit.vridhi.bean.PublishQueueMsg;
import com.skaleup.credit.vridhi.bean.RepaymentScheduleRequestBean;
import com.skaleup.credit.vridhi.bean.RepaymentScheduleResponseBean;
import com.skaleup.credit.vridhi.bean.RepaymentSummaryResponse;
import com.skaleup.credit.vridhi.bean.TrancheCancellationReqBean;
import com.skaleup.credit.vridhi.bean.TrancheFeeDetails;
import com.skaleup.credit.vridhi.bean.TrancheStatusRequestBean;
import com.skaleup.credit.vridhi.bean.TrancheStatusResponseBean;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;
import com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant;
import com.skaleup.credit.vridhi.model.Disbursement;
import com.skaleup.credit.vridhi.model.DisbursementStage;
import com.skaleup.credit.vridhi.model.LmsBusinessDate;
import com.skaleup.credit.vridhi.model.LmsBusinessDateLogs;
import com.skaleup.credit.vridhi.model.Tranche;
import com.skaleup.credit.vridhi.model.TrancheFee;
import com.skaleup.credit.vridhi.model.TrancheLog;
import com.skaleup.credit.vridhi.publisher.EventPublisher;
import com.skaleup.credit.vridhi.repository.BeneficiaryDetailsRepository;
import com.skaleup.credit.vridhi.repository.DisbursementRepository;
import com.skaleup.credit.vridhi.repository.DisbursementStageRepository;
import com.skaleup.credit.vridhi.repository.LmsBusinessDateLogsRepository;
import com.skaleup.credit.vridhi.repository.LmsBusinessDateRepository;
import com.skaleup.credit.vridhi.repository.MongoDBRepository;
import com.skaleup.credit.vridhi.repository.TrancheFeesRepository;
import com.skaleup.credit.vridhi.repository.TrancheLogRepository;
import com.skaleup.credit.vridhi.repository.TrancheRepository;
import com.skaleup.credit.vridhi.service.LmsApiIntegrationService;
import com.skaleup.credit.vridhi.service.LosApiService;

@Service
public class LosApiServiceImpl implements LosApiService {

	@Autowired
	private BFLLoggerUtilExt logger;

	@Autowired
	private LmsBusinessDateRepository lmsBusinessDateRepository;

	@Autowired
	private LmsBusinessDateLogsRepository lmsBusinessDateLogsRepository;

	@Autowired
	private DisbursementRepository disbursementRepository;

	@Autowired
	private TrancheRepository trancheDetailsRepository;

	@Autowired
	private TrancheFeesRepository trancheFeesDetailsRepository;

	@Autowired
	private TrancheLogRepository trancheLogRepository;

	@Autowired
	private EventPublisher eventPublisher;

	@Autowired
	private LmsApiIntegrationService lmsApiIntegrationService;

	@Autowired
	@Qualifier("vridhiDisbursementMongoTemplate")
	private MongoOperations vridhiDisbursementMongoTemplate;

	@Autowired
	private MongoDBRepository mongoDBRepository;

	@Value("${aws.db.document.vridhidisbursement.collection.name}")
	private String vridhiDisbursementCollectionName;

	@Autowired
	private DisbursementStageRepository disbursementStageRepository;

	private static final String CLASSNAME = LosApiServiceImpl.class.getCanonicalName();

	@Override
	public BusinessDateResponse saveBusinessDate(BusinessDateBean businessDateBean, HttpHeaders httpHeaders) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Inside saveBusinessDate with request - " + businessDateBean);
		BusinessDateResponse businessDateResponse = new BusinessDateResponse();
		LmsBusinessDate lmsBusinessDate = null;
		try {
			if (null != businessDateBean) {
				if (StringUtils.hasLength(businessDateBean.getCurrentBusinessDate())
						&& !StringUtils.hasLength(businessDateBean.getNewBusinessDate())
						&& businessDateBean.getLmsBlockedFlag()) {

					logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
							"saveBusinessDate() -> Fetching Business date details for business date - "
									+ businessDateBean.getCurrentBusinessDate());
					lmsBusinessDate = lmsBusinessDateRepository.findByBusinessdateAndIsactive(
							businessDateBean.getCurrentBusinessDate(), VridhiIntegrationConstant.ISACTIVE);

					if (null != lmsBusinessDate) {
						if (!lmsBusinessDate.getLmsblockedflag()) {
							updateLmsBusinessDate(lmsBusinessDate, businessDateBean.getLmsBlockedFlag(), null);
							businessDateResponse.setStatusMessage(VridhiIntegrationConstant.EOD_BATCH_STARTED);
						} else {
							businessDateResponse.setStatusMessage(VridhiIntegrationConstant.EOD_BATCH_ALREADY_STARTED);
						}
						businessDateResponse.setStatus(VridhiIntegrationConstant.SUCCESS);
					} else {
						logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
								"saveBusinessDate() -> Business date details not found for business date - "
										+ businessDateBean.getCurrentBusinessDate());
						throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
								new ErrorBean(VridhiIntegrationConstant.FAILURE,
										VridhiIntegrationConstant.INCORRECT_BUSINESS_DATE
												+ businessDateBean.getCurrentBusinessDate()));
					}
				} else if (!StringUtils.hasLength(businessDateBean.getCurrentBusinessDate())
						&& StringUtils.hasLength(businessDateBean.getNewBusinessDate())
						&& !businessDateBean.getLmsBlockedFlag()) {

					logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
							"saveBusinessDate() -> Fetching Business date details for blocked business date - "
									+ businessDateBean.getCurrentBusinessDate());
					lmsBusinessDate = lmsBusinessDateRepository.findByLmsblockedflagAndIsactive(true,
							VridhiIntegrationConstant.ISACTIVE);
					if (null != lmsBusinessDate) {
						updateLmsBusinessDate(lmsBusinessDate, businessDateBean.getLmsBlockedFlag(), businessDateBean);
						businessDateResponse.setStatus(VridhiIntegrationConstant.SUCCESS);
						businessDateResponse.setStatusMessage(VridhiIntegrationConstant.BUSINESS_DATE_CHANGED);
					} else {
						logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
								"saveBusinessDate() -> Business date details not found or business date is not blocked for business date - "
										+ businessDateBean.getCurrentBusinessDate());
						throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
								new ErrorBean(VridhiIntegrationConstant.FAILURE,
										VridhiIntegrationConstant.INCORRECT_ACTIVE_BUSINESS_DATE));
					}

				} else {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "saveBusinessDate() -> Invalid Request Body");
					throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
							VridhiIntegrationConstant.FAILURE, VridhiIntegrationConstant.INVALID_REQUEST_BODY));
				}
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"saveBusinessDate() -> Business detail bean is empty.");
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
						new ErrorBean(VridhiIntegrationConstant.FAILURE, VridhiIntegrationConstant.BUSINESS_DATE_NULL));
			}
		} catch (VridhiIntegrationServiceException e) {
			throw e;
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"saveBusinessDate() - Exception occured while saving Business date, exception - " + e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(VridhiIntegrationConstant.FAILURE, VridhiIntegrationConstant.INTERNAL_SERVER_ERROR));

		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Exit from saveBusinessDate, response - " + businessDateResponse);
		return businessDateResponse;
	}

	private void updateLmsBusinessDate(LmsBusinessDate lmsBusinessDate, Boolean lmsBlockFlag,
			BusinessDateBean businessDateBean) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Inside updateLmsBusinessDate method, businessDateBean - " + businessDateBean);
		lmsBusinessDate.setLmsblockedflag(lmsBlockFlag);
		if (null != businessDateBean) {
			lmsBusinessDate.setEodenddatetime(new Timestamp(System.currentTimeMillis()));
			lmsBusinessDate.setOldbusinessdate(lmsBusinessDate.getBusinessdate());
			lmsBusinessDate.setBusinessdate(businessDateBean.getNewBusinessDate());
		} else {
			lmsBusinessDate.setEodstartdatetime(new Timestamp(System.currentTimeMillis()));
			lmsBusinessDate.setEodenddatetime(null);
		}
		lmsBusinessDate.setLstupdateby(VridhiIntegrationConstant.LMS);
		lmsBusinessDate.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
		lmsBusinessDateRepository.save(lmsBusinessDate);
		insertBusinessDateLog(lmsBusinessDate);
	}

	private void insertBusinessDateLog(LmsBusinessDate lmsBusinessDate) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside insertBusinessDateLog method.");
		LmsBusinessDateLogs lmsBusinessDateLogs = new LmsBusinessDateLogs();
		lmsBusinessDateLogs.setLmsbusinessdtkey(lmsBusinessDate.getLmsbusinessdtkey());
		lmsBusinessDateLogs.setLmsblockedflag(lmsBusinessDate.getLmsblockedflag());
		lmsBusinessDateLogs.setEodstartdatetime(lmsBusinessDate.getEodstartdatetime());
		lmsBusinessDateLogs.setEodenddatetime(lmsBusinessDate.getEodenddatetime());
		lmsBusinessDateLogs.setBusinessdate(lmsBusinessDate.getBusinessdate());
		lmsBusinessDateLogs.setOldbusinessdate(lmsBusinessDate.getOldbusinessdate());
		lmsBusinessDateLogs.setIsactive(VridhiIntegrationConstant.ISACTIVE);
		lmsBusinessDateLogs.setCreatedby(lmsBusinessDate.getCreatedby());
		lmsBusinessDateLogs.setCreateddt(lmsBusinessDate.getCreateddt());
		lmsBusinessDateLogs.setLstupdateby(lmsBusinessDate.getLstupdateby());
		lmsBusinessDateLogs.setLstupdatedt(lmsBusinessDate.getLstupdatedt());
		lmsBusinessDateLogsRepository.save(lmsBusinessDateLogs);

	}

	@Override
	@Transactional
	public TrancheStatusResponseBean updateTrancheStatus(TrancheStatusRequestBean trancheStatusRequestBean,
			HttpHeaders httpHeaders) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Inside updateTrancheStatus with request - " + trancheStatusRequestBean);
		TrancheStatusResponseBean trancheStatusResponseBean = new TrancheStatusResponseBean();
		Gson gson = new Gson();
		RepaymentScheduleRequestBean repaymentScheduleRequestBean = null;
		ExternalApiMongodata externalApiMongodata = null;
		List<ExternalApiMongodata> disbursalMongoDetails = null;
		DisbursalAPIRequest disbursalAPIRequest = null;
		RepaymentScheduleResponseBean repaymentScheduleResponseBean = null;
		String requestJson = null;
		try {
			if (null == trancheStatusRequestBean.getProspectCode()) {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"updateTrancheStatus() - ProspectCode is mandatory");
				throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
						new ErrorBean(HttpStatus.BAD_REQUEST.toString(), "ProspectCode is mandatory"));
			}
			if (null == trancheStatusRequestBean.getPaymentStatus() || !trancheStatusRequestBean.getPaymentStatus()
					.equalsIgnoreCase(VridhiIntegrationConstant.DISBURSED_PAYMENT_DONE)) {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "updateTrancheStatus() - Invalid Payment Status");
				throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
						new ErrorBean(HttpStatus.BAD_REQUEST.toString(), "Invalid Payment Status"));
			}

			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Fetching disbursement details for prospectCode : " + trancheStatusRequestBean.getProspectCode());

			Disbursement disbursement = disbursementRepository.findByProspectcodeAndIsactive(
					trancheStatusRequestBean.getProspectCode(), VridhiIntegrationConstant.ISACTIVE);

			if (null == disbursement) {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"updateTrancheStatus() - Disbursement details not found for prospectcode : "
								+ trancheStatusRequestBean.getProspectCode());
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
						new ErrorBean(HttpStatus.NOT_FOUND.toString(), "Disbursement details not found"));
			}

			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Fetching tranche details with status AUTHORIZED for disbursementKey  : "
							+ disbursement.getDisbursementkey());

			List<Tranche> trancheList = trancheDetailsRepository.findByDisbursementKeyAndStatusAndIsActive(
					disbursement.getDisbursementkey(), VridhiIntegrationConstant.AUTHORIZED,
					VridhiIntegrationConstant.ISACTIVE);

			if (CollectionUtils.isEmpty(trancheList)) {
				trancheList = trancheDetailsRepository.findByDisbursementKeyAndStatusAndIsActive(
						disbursement.getDisbursementkey(), VridhiIntegrationConstant.DISBURSED_PAYMENT_DONE,
						VridhiIntegrationConstant.ISACTIVE);
				if (CollectionUtils.isEmpty(trancheList)) {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
							"updateTrancheStatus() - Authorized Tranche Details not found for disbursement key : "
									+ disbursement.getDisbursementkey());
					throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
							new ErrorBean(HttpStatus.NOT_FOUND.toString(), "Authorized Tranche Details not found"));
				}
			}
			
			long dpdCount = trancheList.stream()
					.filter(tranche -> VridhiIntegrationConstant.DISBURSED_PAYMENT_DONE.equalsIgnoreCase(tranche.getStatus()))
					.count();

			String appStatus = dpdCount > 1 ? VridhiIntegrationConstant.PARTIALLY_DISBURSED
					: VridhiIntegrationConstant.APPROVED_STATUS;
			
			Collections.sort(trancheList, (t1, t2) -> (t2.getTrancheDetKey().compareTo(t1.getTrancheDetKey())));
			Tranche tranche = trancheList.get(0);

			if (tranche.getStatus().equalsIgnoreCase(VridhiIntegrationConstant.AUTHORIZED)) {

//				tranche.setStatus(VridhiIntegrationConstant.DISBURSED_PAYMENT_DONE);
//				tranche.setLstUpdateBy(VridhiIntegrationConstant.LMS);
//				tranche.setLstUpdateDt(new Timestamp(System.currentTimeMillis()));
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"updateTrancheStatus() - Fetching Disbursal mongo data, applicationId : "
								+ disbursement.getApplicationkey());
				disbursalMongoDetails = mongoDBRepository.fetchObjectByApplicationIdAndLmsApiName(
						vridhiDisbursementMongoTemplate, String.valueOf(disbursement.getApplicationkey()),
						VridhiIntegrationConstant.DISBURSAL_API, vridhiDisbursementCollectionName);

				if (!CollectionUtils.isEmpty(disbursalMongoDetails)) {
					repaymentScheduleRequestBean = new RepaymentScheduleRequestBean();
					externalApiMongodata = disbursalMongoDetails.get(0);
					logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
							"updateTrancheStatus() - Fetching location info from disbursal request, applicationId : "
									+ disbursement.getApplicationkey());
					requestJson = gson.toJson(externalApiMongodata.getRequest());
					disbursalAPIRequest = gson.fromJson(requestJson, DisbursalAPIRequest.class);
					logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
							"updateTrancheStatus() - mapping location info for repayment schedule API, applicationId : "
									+ disbursement.getApplicationkey());
					LocationInfo locationInfo = new LocationInfo();
					locationInfo.setIpAddress(disbursalAPIRequest.getAUTHENTICATION().getIPADDRESS());
					locationInfo.setLatitude(disbursalAPIRequest.getAUTHENTICATION().getLATITUDE());
					locationInfo.setLongitude(disbursalAPIRequest.getAUTHENTICATION().getLONGITUDE());
					repaymentScheduleRequestBean.setLocationInfo(locationInfo);
					repaymentScheduleRequestBean.setApplicationId(String.valueOf(disbursement.getApplicationkey()));
					logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
							"updateTrancheStatus() - Calling Repayment schedule API for applicationID : "
									+ disbursement.getApplicationkey());
					repaymentScheduleResponseBean = lmsApiIntegrationService
							.fetchRepaymentSchedule(repaymentScheduleRequestBean, httpHeaders);

					if (null != repaymentScheduleResponseBean
							&& !CollectionUtils.isEmpty(repaymentScheduleResponseBean.getRepaymentSummary())
							&& repaymentScheduleResponseBean.getRepaymentSummary().size() > 1) {
						logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
								"updateTrancheStatus() - Setting EMI amount from Repayment schedule API, applicationID : "
										+ disbursement.getApplicationkey());
						RepaymentSummaryResponse repaymentSummaryResponse = repaymentScheduleResponseBean
								.getRepaymentSummary().get(1);
						BigDecimal emiAmount = new BigDecimal(
								repaymentSummaryResponse.getInstallmentAmount().replaceAll(",", ""));
						tranche.setEmi(emiAmount);
					}
				}

				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Updating tranche details");

				List<TrancheFee> tranchefeesList = trancheFeesDetailsRepository
						.findByTrancheDetKeyAndIsActive(tranche.getTrancheDetKey(), VridhiIntegrationConstant.ISACTIVE);

				List<TrancheFeeDetails> trancheFeeDetailsList = new ArrayList<>();
				BigDecimal trancheFeeSum = BigDecimal.valueOf(0);
				for (TrancheFee trancheFee : tranchefeesList) {
					TrancheFeeDetails trancheFeeDetails = new TrancheFeeDetails();
					trancheFeeDetails.setAppFeeDetailsKey(String.valueOf(trancheFee.getFeeId()));
					trancheFeeDetails.setPaymentStatus(VridhiIntegrationConstant.PAID);
					trancheFeeDetailsList.add(trancheFeeDetails);

					trancheFee.setFeeAdjusted(VridhiIntegrationConstant.FEES_ADJUSTED);
					trancheFee.setLstUpdateDt(new Timestamp(System.currentTimeMillis()));
					trancheFeesDetailsRepository.save(trancheFee);
					if (null != trancheFee.getFeeAmount()) {
						trancheFeeSum = trancheFeeSum.add(trancheFee.getFeeAmount());
					}
				}
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Tranche fee sum - " + trancheFeeSum);
//				tranche.setFeeAdjustedAmt(trancheFeeSum);
//				trancheDetailsRepository.save(tranche);

				BigDecimal grossDisbursedAmount = BigDecimal.valueOf(0);
//				grossDisbursedAmount = grossDisbursedAmount.add(trancheFeeSum);

				if (null != tranche.getRequestedAmt()) {
					grossDisbursedAmount = grossDisbursedAmount.add(tranche.getRequestedAmt());
				}

				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"Fetching all tranche details for disbursementKey : " + disbursement.getDisbursementkey());

				List<Tranche> tranches = trancheDetailsRepository.findByDisbursementKeyAndIsActive(
						disbursement.getDisbursementkey(), VridhiIntegrationConstant.ISACTIVE);
				BigDecimal trancheFeeAdjustedSum = BigDecimal.ZERO;

				for (Tranche tranch : tranches) {
					if (null != tranch.getFeeAdjustedAmt()) {
						trancheFeeAdjustedSum = trancheFeeAdjustedSum.add(tranch.getFeeAdjustedAmt());
					}
				}
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"Tranche Fee Adjusted Sum - " + trancheFeeAdjustedSum);

				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"Saving tranch details in tranche_log_details table for disbursementKey : "
								+ disbursement.getDisbursementkey());
				// savingTrancheLogs(tranche);
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"Tranch details in tranche_log_details table for disbursementKey : "
								+ disbursement.getDisbursementkey() + " saved successfully.");

				disbursement.setTotalfeesadjusted(trancheFeeAdjustedSum);
				if (null != disbursement.getGrossdisbursedamount()) {
					grossDisbursedAmount = grossDisbursedAmount.add(disbursement.getGrossdisbursedamount());
				}
				disbursement.setGrossdisbursedamount(grossDisbursedAmount);

				disbursementRepository.save(disbursement);

				Boolean isDisbursementComplete = Boolean.FALSE;
				if (disbursement.getEmitype().equals(VridhiIntegrationConstant.EMITYPE))
					isDisbursementComplete = Boolean.TRUE;

				publishMsgToQueue(String.valueOf(disbursement.getApplicationkey()), trancheFeeDetailsList,
						isDisbursementComplete, tranche.getTrancheDetKey(), appStatus);
			}

			tranche.setStatus(VridhiIntegrationConstant.DISBURSED_PAYMENT_DONE);
			tranche.setLstUpdateBy(VridhiIntegrationConstant.LMS);
			tranche.setLstUpdateDt(new Timestamp(System.currentTimeMillis()));
			trancheDetailsRepository.save(tranche);
			savingTrancheLogs(tranche);

			trancheStatusResponseBean.setStatus(VridhiIntegrationConstant.SUCCESS);
			trancheStatusResponseBean.setMessage(VridhiIntegrationConstant.PAYMENT_STATUS_UPDATE_SUCCESS);

		} catch (VridhiIntegrationServiceException e) {
			throw e;
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"updateTrancheStatus() - Exception occured while updating Tranche Status, exception - " + e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(VridhiIntegrationConstant.FAILURE, VridhiIntegrationConstant.INTERNAL_SERVER_ERROR));
		}

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Ended updateTrancheStatus with response - " + trancheStatusResponseBean);
		return trancheStatusResponseBean;
	}

	private void savingTrancheLogs(Tranche tranche) {
		TrancheLog trancheLog = new TrancheLog();
		trancheLog.setBusinessDate(tranche.getBusinessDate());
		trancheLog.setCreatedBy(VridhiIntegrationConstant.LMS);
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
	}

	private void publishMsgToQueue(String applicationKey, List<TrancheFeeDetails> trancheFeeDetailsList,
			Boolean isDisbursementComplete, Long trancheDetKey, String appStatus) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside publishMsgToQueue method.");
		PublishQueueMsg publishQueueMsg = new PublishQueueMsg();
		EventMessage eventMessage = new EventMessage();
		publishQueueMsg.setApplicationKey(applicationKey);
		publishQueueMsg.setTrancheDetKey(trancheDetKey);
		publishQueueMsg.setIsDisbursementComplete(isDisbursementComplete);
		publishQueueMsg.setAppStatus(appStatus);
		publishQueueMsg.setTrancheFeeDetailsList(trancheFeeDetailsList);
		eventMessage.setPayload(publishQueueMsg);
		eventMessage.setEventName("credit-disbursement-status");
		eventMessage.setEventType("credit-disbursement-status");
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Calling eventPublisher to publish message -> " + eventMessage.toString());
		eventPublisher.publishEventToVridhiDisbursementData(eventMessage);
	}

	@Override
	public BusinessDate fetchBusinessDate(HttpHeaders httpHeaders) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside fetchBusinessDate() method");
		BusinessDate businessDate = new BusinessDate();

		try {
			LmsBusinessDate lmsBusinessDate = lmsBusinessDateRepository
					.findByIsactive(VridhiIntegrationConstant.ISACTIVE);
			businessDate.setBusinessDate(lmsBusinessDate.getBusinessdate());
			businessDate.setEodEndDateTime(lmsBusinessDate.getEodenddatetime());
			businessDate.setEodStartDateTime(lmsBusinessDate.getEodstartdatetime());
			businessDate.setLmsBlockedFlag(lmsBusinessDate.getLmsblockedflag());
			businessDate.setLmsBusinessDtKey(lmsBusinessDate.getLmsbusinessdtkey());
			businessDate.setOldBusinessDate(lmsBusinessDate.getOldbusinessdate());
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"fetchBusinessDate() - Exception occured while fetching Business Date, exception - " + e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(
					VridhiIntegrationConstant.FAILURE, "Exception occurred while fetching Business details."));
		}

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Exiting fetchBusinessDate() method");
		return businessDate;
	}

	@Override
	public String trancheOrLoanCancellation(TrancheCancellationReqBean trancheCancellationReqBean) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Start trancheOrLoanCancellation with request : " + trancheCancellationReqBean);
		try {
			Disbursement disbursement = disbursementRepository
					.findByProspectcodeAndIsactive(trancheCancellationReqBean.getProspectCode(), 1);
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Inside trancheOrLoanCancellation for applicationId : " + disbursement.getApplicationkey());

			List<Tranche> trancheDetails = getTrancheDetails(trancheCancellationReqBean.getProspectCode(),
					disbursement);
			if (VridhiIntegrationConstant.CANCELLATION_TYPE_TRANCHE
					.equalsIgnoreCase(trancheCancellationReqBean.getCancellationType())) {
				validateAndProcessTranches(trancheDetails, disbursement);
			} else
				loanCancellation(disbursement, trancheDetails);
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"End trancheOrLoanCancellation for applicationId : " + disbursement.getApplicationkey());
			return "SUCCESS";
		} catch (VridhiIntegrationServiceException e) {
			throw e;
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"trancheOrLoanCancellation - Exception occurred while cancelling tranche for request : "
							+ trancheCancellationReqBean + " error message : " + e.getMessage());
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(VridhiIntegrationConstant.FAILURE, "Exception occurred while cancelling tranche "));
		}
	}

	private void loanCancellation(Disbursement disbursement, List<Tranche> trancheDetails) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Start loanCancellation for applicationId : " + disbursement.getApplicationkey());

		Tranche latestTranche = trancheDetails.get(0);
		if (VridhiIntegrationConstant.DISBURSED_PAYMENT_DONE.equalsIgnoreCase(latestTranche.getStatus())) {
			updateSingleTrancheStatus(latestTranche, disbursement, VridhiIntegrationConstant.LOAN_CANCELLATION_API);
			publishMsgToCreditDomain(latestTranche, true, disbursement.getApplicationkey(), VridhiIntegrationConstant.CANCELED);	
		} else if (VridhiIntegrationConstant.AUTHORIZED.equalsIgnoreCase(latestTranche.getStatus())) {
			disbursement.setGrossdisbursementamount(BigDecimal.ZERO);
			disbursement.setLstupdateby(VridhiIntegrationConstant.LMS);
			disbursement.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
			disbursementRepository.saveAndFlush(disbursement);
			updateTrancheStatusAndLogs(latestTranche);
			saveDisbursementStage(latestTranche, disbursement, VridhiIntegrationConstant.LOAN_CANCELLATION_API);
			publishMsgToCreditDomain(latestTranche, false, disbursement.getApplicationkey(), VridhiIntegrationConstant.CANCELED);
		} else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"LoanCancellation - Not allowed to cancel Loan , Invalid tranche status");
			throw new VridhiIntegrationServiceException(HttpStatus.UNPROCESSABLE_ENTITY,
					new ErrorBean(VridhiIntegrationConstant.FAILURE, "Exception occurred while cancelling tranche : Invalid tranche status"));
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"End loanCancellation for applicationId : " + disbursement.getApplicationkey());

	}

	private void publishMsgToCreditDomain(Tranche singleTranche, Boolean isImd, Long applicationKey, String appStatus) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Start publishMsgToCreditDomain for applicationId : " + applicationKey);

		List<TrancheFeeDetails> trancheFeeDetailsList = trancheFeesDetailsRepository
				.findByTrancheDetKeyAndIsActive(applicationKey, 1).stream().map(tranche -> {
					TrancheFeeDetails feeDetails = new TrancheFeeDetails();
					feeDetails.setAppFeeDetailsKey(String.valueOf(tranche.getFeeId()));
					feeDetails.setPaymentStatus(VridhiIntegrationConstant.PENDING);
					return feeDetails;
				}).collect(Collectors.toList());
		publishMsgtoDisbursementQueue(String.valueOf(applicationKey), trancheFeeDetailsList,singleTranche.getTrancheDetKey(),isImd,appStatus);

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"End publishMsgToCreditDomain for applicationId : " + applicationKey);
	}

	private void publishMsgtoDisbursementQueue(String applicationKey, List<TrancheFeeDetails> trancheFeeDetailsList,
			Long trancheDetKey, Boolean isImd, String appStatus) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Start publishtoQueue method for applicationId: " + applicationKey);
		PublishQueueMsg publishQueueMsg = new PublishQueueMsg();
		EventMessage eventMessage = new EventMessage();
		publishQueueMsg.setApplicationKey(applicationKey);
		publishQueueMsg.setTrancheDetKey(trancheDetKey);
		publishQueueMsg.setIsIMD(isImd);
		publishQueueMsg.setTrancheFeeDetailsList(trancheFeeDetailsList);
		publishQueueMsg.setAppStatus(appStatus);
		publishQueueMsg.setEventType(VridhiIntegrationConstant.LOAN_TRANCHE_CANCELLATION);
		eventMessage.setPayload(publishQueueMsg);
		eventMessage.setEventName("credit-disbursement-status");
		eventMessage.setEventType(VridhiIntegrationConstant.LOAN_TRANCHE_CANCELLATION);
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Calling eventPublisher to publish message -> " + eventMessage.toString());
		eventPublisher.publishEventToVridhiDisbursementData(eventMessage);
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"End publishtoQueue method for application : " + applicationKey);
	}

	private void validateAndProcessTranches(List<Tranche> trancheDetails, Disbursement disbursement) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Start validateAndProcessTranches for applicationId : " + disbursement.getApplicationkey());

		long dpdCount = trancheDetails.stream()
				.filter(tranche -> VridhiIntegrationConstant.DISBURSED_PAYMENT_DONE.equalsIgnoreCase(tranche.getStatus()))
				.count();

		String appStatus = dpdCount > 1 ? VridhiIntegrationConstant.PARTIALLY_DISBURSED
				: VridhiIntegrationConstant.APPROVED_STATUS;

		for (Tranche tranche : trancheDetails) {

			if (VridhiIntegrationConstant.AUTHORIZED.equalsIgnoreCase(tranche.getStatus())) {
				updateTrancheStatusAndLogs(tranche);
				saveDisbursementStage(tranche, disbursement, VridhiIntegrationConstant.TRANCHE_CANCELLATION_API);
				break;
			} else if (VridhiIntegrationConstant.DISBURSED_PAYMENT_DONE.equalsIgnoreCase(tranche.getStatus())) {
				updateSingleTrancheStatus(tranche, disbursement, VridhiIntegrationConstant.TRANCHE_CANCELLATION_API);
				boolean isImd = false;
				if (appStatus.equalsIgnoreCase(VridhiIntegrationConstant.APPROVED_STATUS))
					isImd = true;
				publishMsgToCreditDomain(tranche, isImd, disbursement.getApplicationkey(), appStatus);
				break;
			} else if (!Arrays.asList(VridhiIntegrationConstant.REJECTED, VridhiIntegrationConstant.CANCELED)
					.contains(tranche.getStatus())) {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"validateAndProcessTranches - Not allowed to cancel the tranche, No valid tranche status found  ");
				throw new VridhiIntegrationServiceException(HttpStatus.UNPROCESSABLE_ENTITY,
						new ErrorBean(VridhiIntegrationConstant.FAILURE, "No valid tranche status found "));

			}
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"End validateAndProcessTranches for applicationId : " + disbursement.getApplicationkey());
	}

	private List<Tranche> getTrancheDetails(String prospectCode, Disbursement disbursement) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Start getTrancheDetails for applicationId : " + disbursement.getApplicationkey());

		List<Tranche> trancheList = Optional.ofNullable(disbursement)
				.map(d -> trancheDetailsRepository
						.findByDisbursementKeyAndIsActiveOrderByTrancheDetKeyDesc(d.getDisbursementkey(), 1))
				.filter(list -> !list.isEmpty())
				.orElseThrow(() -> new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
						new ErrorBean(VridhiIntegrationConstant.FAILURE,
								" No active tranches found for the Prospect Code + " + prospectCode)));
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"End getTrancheDetails for applicationId : " + disbursement.getApplicationkey());
		return trancheList;
	}

	private void updateSingleTrancheStatus(Tranche singleTranche, Disbursement disbursement, String cancellationType) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Start updateSingleTrancheStatus for applicationId : " + disbursement.getApplicationkey());

		BigDecimal totalDisbursed = singleTranche.getDisbursalAmt().add(singleTranche.getFeeAdjustedAmt());
		disbursement.setGrossdisbursedamount(disbursement.getGrossdisbursedamount().subtract(totalDisbursed));
		disbursement
				.setTotalfeesadjusted(disbursement.getTotalfeesadjusted().subtract(singleTranche.getFeeAdjustedAmt()));
		disbursement.setLstupdateby(VridhiIntegrationConstant.LMS);
		disbursement.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
		if (VridhiIntegrationConstant.LOAN_CANCELLATION_API.equals(cancellationType))
			disbursement.setGrossdisbursementamount(BigDecimal.ZERO);
		disbursementRepository.saveAndFlush(disbursement);

		updateTrancheStatusAndLogs(singleTranche);
		saveDisbursementStage(singleTranche, disbursement, cancellationType);

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"End updateSingleTrancheStatus for applicationId : " + disbursement.getApplicationkey());

	}

	//to be confirmed
	private void saveDisbursementStage(Tranche singleTranche, Disbursement disbursement, String cancellationType) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Start saveDisbursementStage for applicationId : " + disbursement.getApplicationkey());

		DisbursementStage stage = new DisbursementStage();
		stage.setApiname(cancellationType);
		stage.setDisbursementkey(disbursement.getDisbursementkey());
		stage.setTranchekey(singleTranche.getTrancheDetKey());
		stage.setCreateddt(new Timestamp(System.currentTimeMillis()));
		stage.setCreatedby(VridhiIntegrationConstant.LMS);
		stage.setLstupdateby(VridhiIntegrationConstant.LMS);
		stage.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
		disbursementStageRepository.saveAndFlush(stage);
		
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"End saveDisbursementStage for applicationId : " + disbursement.getApplicationkey());

	}

	private void updateTrancheStatusAndLogs(Tranche singleTranche) {
		singleTranche.setStatus(VridhiIntegrationConstant.CANCELED);
		singleTranche.setLstUpdateBy(VridhiIntegrationConstant.LMS);
		singleTranche.setLstUpdateDt(new Timestamp(System.currentTimeMillis()));
		trancheDetailsRepository.saveAndFlush(singleTranche);
		savingTrancheLogs(singleTranche);
	}
}
