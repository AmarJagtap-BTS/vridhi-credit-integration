package com.skaleup.credit.vridhi.service.impl;

import java.beans.PropertyDescriptor;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import javax.transaction.Transactional;

import org.apache.commons.lang3.BooleanUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeanWrapper;
import org.springframework.beans.BeanWrapperImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import com.bajaj.bfsd.security.beans.CustomDefaultHeaders;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.BeneficiaryDetails;
import com.skaleup.credit.vridhi.bean.DisbursementDetails;
import com.skaleup.credit.vridhi.bean.ErrorBean;
import com.skaleup.credit.vridhi.bean.Remarks;
import com.skaleup.credit.vridhi.bean.StatusDetails;
import com.skaleup.credit.vridhi.bean.TechnicalVerificationDetails;
import com.skaleup.credit.vridhi.bean.TrancheDetail;
import com.skaleup.credit.vridhi.bean.TrancheDetails;
import com.skaleup.credit.vridhi.bean.TrancheFeesDetails;
import com.skaleup.credit.vridhi.bean.TrancheRequest;
import com.skaleup.credit.vridhi.bean.TrancheResponse;
import com.skaleup.credit.vridhi.bean.TrancheVerificationDetailsRequest;
import com.skaleup.credit.vridhi.bean.TrancheVerificationDetailsResponse;
import com.skaleup.credit.vridhi.bean.Tranches;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;
import com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant;
import com.skaleup.credit.vridhi.model.Beneficiary;
import com.skaleup.credit.vridhi.model.Disbursement;
import com.skaleup.credit.vridhi.model.DisbursementStage;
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

@Service
public class TrancheDetailsServiceImpl {

	public enum TranchStatusEnum {
		DRAFT("DRAFT"), SUBMITTED("SUBMITTED"), APPROVED("APPROVED");

		private String status;

		private TranchStatusEnum(String status) {
			this.status = status;
		}

		public String getStatus() {
			return status;
		}
	}

	private static final String CLASSNAME = TrancheDetailsServiceImpl.class.getSimpleName();

	@Autowired
	private BFLLoggerUtilExt logger;

	@Autowired
	private TrancheRepository trancheRepository;

	@Autowired
	private DisbursementRepository disbursementRepository;

	@Autowired
	private BeneficiaryDetailsRepository beneficiaryDetailsRepository;

	@Autowired
	private TrancheFeesRepository trancheFeesRepository;

	@Autowired
	private TrancheLogRepository trancheLogRepository;

	@Autowired
	private LmsBusinessDateRepository lmsBusinessDateRepository;

	@Autowired
	private DisbursementRespository disbursementRespository;
	
	@Autowired
	private DisbursementStageRepository disbursementStageRepository;

	@Autowired
	private CustomDefaultHeaders customDefaultHeaders;
	
	@Autowired
	private TrancheVerificationRepository trancheVerificationRepository;
	
	private ObjectMapper objectMapper = new ObjectMapper();
	private ModelMapper modelMapper = new ModelMapper();

	public TrancheResponse fetchTrancheDetails(String applicationid, String prospectCode ,String status) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Inside fetchTrancheDetails() in service for: " + applicationid);
		List<Tranche> trancheDetails = new ArrayList<>();
		TrancheResponse response = new TrancheResponse();
		List<Tranches> tranches = new ArrayList<>();
		DisbursementDetails disbursementDetails = new DisbursementDetails();
		ModelMapper modelMapper = new ModelMapper();
		modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STANDARD);
		objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
		try {
			Disbursement disbursement = !StringUtils.isEmpty(applicationid)? 
					disbursementRepository.findByApplicationkeyAndIsactive(Long.valueOf(applicationid), VridhiIntegrationConstant.ISACTIVE):
					disbursementRepository.findByProspectcodeAndIsactive(prospectCode, VridhiIntegrationConstant.ISACTIVE);
	
			if (ObjectUtils.isEmpty(disbursement)) {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "Disbursement data not found for :" + applicationid);
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
						new ErrorBean(HttpStatus.NOT_FOUND.name(), "Disbursement data not found for :" + applicationid));
			}
			modelMapper.map(disbursement, disbursementDetails);
			trancheDetails = !StringUtils.isEmpty(status)
					? trancheRepository.findByDisbursementKeyAndStatusAndIsActive(disbursement.getDisbursementkey(),
							status, VridhiIntegrationConstant.ISACTIVE)
					: trancheRepository.findByDisbursementKeyAndIsActive(disbursement.getDisbursementkey(),
							VridhiIntegrationConstant.ISACTIVE);
			if (!CollectionUtils.isEmpty(trancheDetails)) {
				trancheDetails.stream().forEach(tranchKey -> {
					TrancheDetails trancheDtls = new TrancheDetails();
					Tranches tranche = new Tranches();
					mapBenefecirayDetails(tranchKey, tranche);
					mapTrancheFeeDetails(tranchKey, tranche);
					BeanUtils.copyProperties(tranchKey, trancheDtls);
					fetchRemarks(trancheDtls);
					trancheDtls.setCreatedDt(String.valueOf(tranchKey.getCreatedDt()));
					trancheDtls.setLastUpdatedDt(String.valueOf(tranchKey.getLstUpdateDt()));
					trancheDtls.setTrancheSource(tranchKey.getTrancheSource());
					tranche.setTrancheDetails(trancheDtls);
					tranches.add(tranche);
					
				});
			}
			response.setTranches(tranches);
			response.setDisbursement(disbursementDetails);
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"fetchTrancheDetails() ends in service for: " + applicationid + " with response: " + response);

		} catch (VridhiIntegrationServiceException ex) {
			throw ex;
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Some technical exception occured for applicationid: " + applicationid , e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.name(),
							"Some technical exception occured for applicationid: " + applicationid));
		}
		return response;
	}

	private void mapTrancheFeeDetails(Tranche tranchKey, Tranches tranche) {
		List<TrancheFee> trancheFees = trancheFeesRepository
				.findByTrancheDetKeyAndIsActive(tranchKey.getTrancheDetKey(), VridhiIntegrationConstant.ISACTIVE);
		if (!CollectionUtils.isEmpty(trancheFees)) {
			List<TrancheFeesDetails> trancheDetail = new ArrayList<>();
			trancheFees.stream().map(tran -> objectMapper.convertValue(tran, TrancheFeesDetails.class))
					.collect(Collectors.toCollection(() -> trancheDetail));
			tranche.setTrancheFeesDetails(trancheDetail);
		}
	}

	private void mapBenefecirayDetails(Tranche tranchKey, Tranches tranche) {
		List<Beneficiary> beneficiary = beneficiaryDetailsRepository
				.findByTrancheDetKeyAndIsActive(tranchKey.getTrancheDetKey(), VridhiIntegrationConstant.ISACTIVE);
		if (!CollectionUtils.isEmpty(beneficiary)) {
			List<BeneficiaryDetails> beneficiaries = new ArrayList<>();
			beneficiary.stream().map(benf -> objectMapper.convertValue(benf, BeneficiaryDetails.class))
					.collect(Collectors.toCollection(() -> beneficiaries));
			tranche.setBeneficiaryDetails(beneficiaries);
		}
	}

	public Tranches addTranche(TrancheRequest trancheRequest, Long applicationId) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "addTranche method start with applicatoinId : "
				+ applicationId + " and tranche request : " + trancheRequest);
		Disbursement disbursement = disbursementRepository.findByApplicationkeyAndIsactive(applicationId, 1);
		if (null != disbursement) {
			try {
				checkTrancheStatusToAddTranche(applicationId, disbursement.getDisbursementkey(),trancheRequest.getTrancheDetails().getTrancheSource());
				disbursement = saveAndUpdateDisbursement(applicationId, trancheRequest.getDisbursementDetails(),
						disbursement);
				Tranche tranche = saveAndUpdateTranche(applicationId, trancheRequest.getTrancheDetails(), null,
						disbursement.getDisbursementkey());
				
//				save tranche verification
				List<TrancheVerificationDetailsRequest> detailsRequestsList = new ArrayList<>();
				TrancheVerificationDetailsRequest trancheVerificationDetails = new TrancheVerificationDetailsRequest();
				if (!CollectionUtils.isEmpty(trancheRequest.getTrancheDetails().getVerificationId())) {
					List<TrancheVerificationDetailsRequest> verificationId = trancheRequest.getTrancheDetails()
							.getVerificationId();
					trancheVerificationDetails.setIsmanualverification(verificationId.get(0).getIsmanualverification());
					trancheVerificationDetails.setVerificationid(verificationId.get(0).getVerificationid());
				    detailsRequestsList.add(trancheVerificationDetails);
				    addVerification(tranche.getTrancheDetKey(), detailsRequestsList);
				}
			
				saveTrancheLog(tranche, applicationId);
				List<TrancheFee> trancheFees = saveAndUpdateTrancheFees(applicationId,
						trancheRequest.getTrancheFeesDetails(), tranche.getTrancheDetKey());
				return mapTrancheResponse(applicationId, tranche, trancheFees, disbursement);
			} catch (VridhiIntegrationServiceException e) {
				throw e;
			} catch (Exception e) {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"Some technical exception occured while adding tranche for applicationid : " + applicationId
								+ " " , e);
				throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
						new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.name(),
								"Some technical exception occured while adding tranche"));
			}
		} else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"No disbursement detail found for given applicationid : " + applicationId);
			throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
					new ErrorBean(HttpStatus.NOT_FOUND.name(), "No disbursement detail found for given applicationid"));
		}
	}

	private Tranches mapTrancheResponse(Long applicationId, Tranche tranche, List<TrancheFee> trancheFees,
			Disbursement disbursement) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"mapTrancheResponse method start with applicatoinId : " + applicationId);
		Tranches trancheResponse = new Tranches();
		DisbursementDetails disbursementDetails = new DisbursementDetails();
		ModelMapper modelMapper = new ModelMapper();
		modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STANDARD);
		modelMapper.map(disbursement, disbursementDetails);
		trancheResponse.setDisbursementDetails(disbursementDetails);
		
		
		if (null != tranche) {
			TrancheDetails trancheDetails = new TrancheDetails();
			modelMapper.map(tranche, trancheDetails);
			fetchRemarks(trancheDetails);
			trancheResponse.setTrancheDetails(trancheDetails);
		}
		if (!CollectionUtils.isEmpty(trancheFees)) {
			List<TrancheFeesDetails> feesDetails = new ArrayList<>();
			for (TrancheFee trancheFee : trancheFees) {
				TrancheFeesDetails trancheFeesDetails = new TrancheFeesDetails();
				modelMapper.map(trancheFee, trancheFeesDetails);
				feesDetails.add(trancheFeesDetails);
			}
			trancheResponse.setTrancheFeesDetails(feesDetails);
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"updateTranche method end with applicatoinId : " + applicationId);
		return trancheResponse;
	}

	private Disbursement saveAndUpdateDisbursement(Long applicationId, DisbursementDetails disbursementDetails,
			Disbursement disbursement) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"saveAndUpdateDisbursement method start with applicatoinId : " + applicationId);
		disbursement.setEmion(
				disbursementDetails.getEmiOn() != null ? disbursementDetails.getEmiOn() : disbursement.getEmion());
		disbursement.setEmitype(disbursementDetails.getEmiType() != null ? disbursementDetails.getEmiType()
				: disbursement.getEmitype());
		disbursement.setGrossdisbursedamount(
				disbursementDetails.getGrossDisbursedAmount() != null ? disbursementDetails.getGrossDisbursedAmount()
						: disbursement.getGrossdisbursedamount());
		disbursement.setGrossdisbursementamount(disbursementDetails.getGrossDisbursementAmount() != null
				? disbursementDetails.getGrossDisbursementAmount()
				: disbursement.getGrossdisbursementamount());
		disbursement.setNetdisbursementamount(
				disbursementDetails.getNetDisbursementAmount() != null ? disbursementDetails.getNetDisbursementAmount()
						: disbursement.getNetdisbursementamount());
		disbursement.setTotalfees(disbursementDetails.getTotalFees() != null ? disbursementDetails.getTotalFees()
				: disbursement.getTotalfees());
		disbursement.setInstallmentduedate(
				disbursementDetails.getInstallmentDueDate() != null ? disbursementDetails.getInstallmentDueDate()
						: disbursement.getInstallmentduedate());
		disbursement.setLoanagreementdate(disbursementDetails.getLoanAgreementDate());
		disbursement.setLstupdateby(String.valueOf(customDefaultHeaders.getUserKey()));
		disbursement.setLstupdatedt(Timestamp.from(Instant.now()));
		disbursement.setIsactive(1);
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"saveAndUpdateDisbursement method end with applicatoinId : " + applicationId);
		return disbursementRepository.save(disbursement);
	}

	private Tranche saveAndUpdateTranche(Long applicationId, TrancheDetails trancheDetails, Long trancheKey,
			Long disbursementKey) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"saveAndUpdateTranche method start with applicatoinId : " + applicationId);
		Tranche tranche = null;
		String businessdate = lmsBusinessDateRepository.findBusinessdateByIsactive();
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "BusinessDate: " + businessdate+"applicationId: "+applicationId);
		if (null != trancheKey) {
			tranche = trancheRepository.findByTrancheDetKeyAndIsActive(trancheKey, 1);
		} else {
			tranche = new Tranche();
			tranche.setCreatedBy(String.valueOf(customDefaultHeaders.getUserKey()));
			tranche.setCreatedDt(Timestamp.from(Instant.now()));
		}
//		if (!StringUtils.isEmpty(trancheDetails.getStatus())
//				&& Arrays.toString(TranchStatusEnum.values()).contains(trancheDetails.getStatus())) {
//			tranche.setBusinessDate(businessdate);
//		}
		tranche.setBusinessDate(businessdate);
		BeanUtils.copyProperties(trancheDetails, tranche, getNullPropertyNames(trancheDetails));
		setRemarks(trancheDetails.getRemarks(), tranche);
		if (Arrays.asList("DRAFT", "SUBMITTED").contains(trancheDetails.getStatus()))
			tranche.setIsTechnicalCompleted(Boolean.FALSE);
		
		tranche.setDisbursementKey(disbursementKey);
		tranche.setLstUpdateBy(String.valueOf(customDefaultHeaders.getUserKey()));
		tranche.setLstUpdateDt(Timestamp.from(Instant.now()));
		tranche.setIsActive(1);
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"saveAndUpdateTranche method end with applicationId : " + applicationId);
		return trancheRepository.save(tranche);
	}

	private List<TrancheFee> saveAndUpdateTrancheFees(Long applicationId, List<TrancheFeesDetails> trancheFeesDetails,
			Long trancheDetKey) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"saveAndUpdateTrancheFees method start with applicationId : " + applicationId);
		List<TrancheFee> trancheFees = new ArrayList<>();
		List<TrancheFee> existingFee = trancheFeesRepository.findByTrancheDetKeyAndIsActive(trancheDetKey, 1);
		if (!CollectionUtils.isEmpty(existingFee)) {
			existingFee.stream().forEach(fee -> {
				fee.setIsActive(0);
				fee.setLstUpdateBy(String.valueOf(customDefaultHeaders.getUserKey()));
				fee.setLstUpdateDt(Timestamp.from(Instant.now()));
			});
			trancheFees.addAll(existingFee);
		}
		if (!CollectionUtils.isEmpty(trancheFeesDetails)) {
			for (TrancheFeesDetails feesDetails : trancheFeesDetails) {
				TrancheFee trancheFee = new TrancheFee();
				BeanUtils.copyProperties(feesDetails, trancheFee, getNullPropertyNames(feesDetails));
				trancheFee.setTrancheDetKey(trancheDetKey);
				trancheFee.setTrancheFeeDetKey(null);
				trancheFee.setCreatedBy(String.valueOf(customDefaultHeaders.getUserKey()));
				trancheFee.setCreatedDt(Timestamp.from(Instant.now()));
				trancheFee.setLstUpdateBy(String.valueOf(customDefaultHeaders.getUserKey()));
				trancheFee.setLstUpdateDt(Timestamp.from(Instant.now()));
				trancheFee.setIsActive(1);
				trancheFees.add(trancheFee);
			}
		}
		if (!CollectionUtils.isEmpty(trancheFees)) {
			trancheFees = trancheFeesRepository.saveAll(trancheFees);
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "save trancheFees applicatoinId : " + applicationId);
			return trancheFees.stream().filter(fee -> fee.getIsActive().equals(1)).collect(Collectors.toList());
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"saveAndUpdateTrancheFees method end with applicatoinId : " + applicationId);
		return trancheFees;
	}

	public Tranches updateTranche(TrancheRequest trancheRequest, Long applicationId, Long trancheKey) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "updateTranche method start with applicatoinId : "
				+ applicationId + " and tranche request : " + trancheRequest);
		Disbursement disbursement = disbursementRepository.findByApplicationkeyAndIsactive(applicationId, 1);
		if (null != disbursement) {
			try {
//				checkTrancheStatusToUpdateTranche(trancheRequest.getTrancheDetails().getStatus(), applicationId);
				if (VridhiIntegrationConstant.SUBMITTED.equals(trancheRequest.getTrancheDetails().getStatus())) {
					List<Tranche> tranches = trancheRepository
							.findByDisbursementKeyAndIsActive(disbursement.getDisbursementkey(), 1);
					tranches.stream().filter(tranche -> VridhiIntegrationConstant.SUBMITTED.equals(tranche.getStatus()))
							.findFirst().ifPresent(b -> {
								throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
										new ErrorBean(HttpStatus.BAD_REQUEST.toString(), "tranche already in progress"));
							});
				}
				if (null != trancheKey && VridhiIntegrationConstant.READY_FOR_DISBURSEMENT
						.equals(trancheRequest.getTrancheDetails().getStatus())) {
					Tranche tranche = trancheRepository.findByTrancheDetKeyAndIsActive(trancheKey, 1);	
					if (VridhiIntegrationConstant.AUTHORIZED.equals(tranche.getStatus())) {
						logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
								"tranch is already AUTHORIZED" + applicationId);
						throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
								new ErrorBean(HttpStatus.BAD_REQUEST.toString(), "tranch is already AUTHORIZED"));
					}
				}
				disbursement = saveAndUpdateDisbursement(applicationId, trancheRequest.getDisbursementDetails(), 
						disbursement);
				Tranche tranche = null;
				if (null != trancheRequest.getTrancheDetails()) {
					tranche = saveAndUpdateTranche(applicationId, trancheRequest.getTrancheDetails(), trancheKey,
							disbursement.getDisbursementkey());
					saveTrancheLog(tranche, applicationId);
					if ("REJECTED".equals(tranche.getStatus())) {
						deactivateVerifications(tranche.getTrancheDetKey());
					}	
				}
				List<TrancheFee> trancheFees = null;
				trancheFees = saveAndUpdateTrancheFees(applicationId, trancheRequest.getTrancheFeesDetails(),
						trancheKey);
				
				return mapTrancheResponse(applicationId, tranche, trancheFees, disbursement);
				
			} catch (VridhiIntegrationServiceException e) {
				throw e;
			} catch (Exception e) {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"Some technical exception occured while updating tranche for applicationid : " + applicationId
								+ " " , e);
				throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
						new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.name(),
								"Some technical exception occured while updating tranche"));
			}
		} else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"No disbursment detail found for given applicationid : " + applicationId);
			throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
					new ErrorBean(HttpStatus.NOT_FOUND.name(), "No disbursment detail found for given applicationid"));
		}
	}

	private void saveTrancheLog(Tranche tranche, Long applicationId) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"saveTrancheLog() start for applicationId: " + applicationId);
		TrancheLog trancheLog = new TrancheLog();
		BeanUtils.copyProperties(tranche, trancheLog);
		trancheLog.setCreatedBy(String.valueOf(customDefaultHeaders.getUserKey()));
		trancheLog.setCreatedDt(Timestamp.from(Instant.now()));
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "saveTrancheLog() end for applicationId: " + applicationId);
		trancheLogRepository.save(trancheLog);
	}

	private String[] getNullPropertyNames(Object source) {
		final BeanWrapper srcWrapper = new BeanWrapperImpl(source);
		PropertyDescriptor[] descriptors = srcWrapper.getPropertyDescriptors();
		Set<String> emptyNames = new HashSet<>();
		for (PropertyDescriptor pd : descriptors) {
			Object srcValue = srcWrapper.getPropertyValue(pd.getName());
			if (srcValue == null) {
				emptyNames.add(pd.getName());
			}
		}
		String[] result = new String[emptyNames.size()];
		return emptyNames.toArray(result);
	}

	public TrancheDetails updateStatusAndRemarks(StatusDetails statusDetails, Long trancheKey) {
		logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER,
				"updateStatusAndRemarks method start with trancheKey : " + trancheKey);
		TrancheDetails trancheDetails = new TrancheDetails();
		try {
			Tranche tranche = trancheRepository.findByTrancheDetKeyAndIsActive(trancheKey, 1);
			if (ObjectUtils.isEmpty(tranche)) {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"No active tranch found for trancheKey: " + trancheKey);
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND, new ErrorBean(
						HttpStatus.NOT_FOUND.name(), "No active tranch found for trancheKey: " + trancheKey));
			}
			if (null != trancheKey && VridhiIntegrationConstant.READY_FOR_DISBURSEMENT.equals(statusDetails.getStatus())
					&& (VridhiIntegrationConstant.AUTHORIZED.equals(tranche.getStatus()))) {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "tranch is already AUTHORIZED" + trancheKey);
				throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
						new ErrorBean(HttpStatus.BAD_REQUEST.toString(), "tranch is already AUTHORIZED"));
			}
			tranche.setStatus(null != statusDetails.getStatus() ? statusDetails.getStatus() : tranche.getStatus());
			tranche.setLoginDocId(
					null != statusDetails.getLoginDocId() ? statusDetails.getLoginDocId() : tranche.getLoginDocId());
			tranche.setDisbursementDocId(
					null != statusDetails.getDisbursementDocId() ? statusDetails.getDisbursementDocId()
							: tranche.getDisbursementDocId());
			tranche.setIsPaymentRelease(statusDetails.getIsPaymentRelease());
			tranche.setFeeAdjustedAmt(statusDetails.getFeeAdjustedAmt());
			setRemarks(statusDetails.getRemarks(), tranche);
			trancheRepository.save(tranche);
			saveTrancheLog(tranche, null);
			ModelMapper modelMapper = new ModelMapper();
			modelMapper.map(tranche, trancheDetails);
			fetchRemarks(trancheDetails);
			logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER,
					"updateStatusAndRemarks method end with trancheKey : " + trancheKey);
			return trancheDetails;
		} catch (VridhiIntegrationServiceException ex) {
			throw ex;
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Some technical exception occured while updating tranche status for trancheKey: " + trancheKey , e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(
					HttpStatus.INTERNAL_SERVER_ERROR.name(),
					"Some technical exception occured while updating tranche status for tranchekey: " + trancheKey));
		}
	}
	
	// check that can remove this code
	private void checkTrancheStatusToAddTranche(Long applicationId, Long disbursementKey, String source) {
		List<String> statuses = Arrays.asList(VridhiIntegrationConstant.REJECTED,
				VridhiIntegrationConstant.DISBURSED_PAYMENT_DONE, VridhiIntegrationConstant.CANCELED);
		List<Tranche> tranches = trancheRepository.findByDisbursementKeyAndIsActiveAndStatusNotIn(disbursementKey, 1,
				statuses);
		boolean anyMatch = tranches.stream().anyMatch(tranche -> tranche.getTrancheSource().equals(source)
				&& tranche.getStatus().equals(VridhiIntegrationConstant.DRAFT));
		if (!CollectionUtils.isEmpty(tranches) && anyMatch) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"tranche already in progress for applicationid : " + applicationId);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.name(), "tranche already in progress"));

		}
	}
	
	@SuppressWarnings("unused")
	private void checkTrancheStatusToUpdateTranche(String status, Long applicationId) {
		if (!Arrays.toString(TranchStatusEnum.values()).contains(status) && !"REJECTED".equalsIgnoreCase(status)) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Tranche update not allowed for given status for applicationid : " + applicationId);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.name(), "Tranche update not allowed for given status"));
		}
	}

	public TrancheDetail retrieveTrancheDetails(Long applicationid, Long trancheKey) {

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Inside retrieveTrancheDetails() in service for: " + applicationid);
		Tranche trancheDetails = null;
		TrancheDetail response = new TrancheDetail();
		DisbursementDetails disbursementDetails = new DisbursementDetails();
		ModelMapper modelMapper = new ModelMapper();
		modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STANDARD);
		objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
		try {
			
			Disbursement disbursement = disbursementRepository.findByApplicationkeyAndIsactive(applicationid,
					VridhiIntegrationConstant.ISACTIVE);
			if (ObjectUtils.isEmpty(disbursement)) {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "Data not found for: " + applicationid);
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
						new ErrorBean(HttpStatus.NOT_FOUND.name(), "Data not found for: " + applicationid));
			}
			modelMapper.map(disbursement, disbursementDetails);
			trancheDetails = trancheRepository.findByTrancheDetKeyAndIsActive(trancheKey,
					VridhiIntegrationConstant.ISACTIVE);
			
			
			
			Tranches tranche = new Tranches();
			if (!ObjectUtils.isEmpty(trancheDetails)) {
				TrancheDetails trancheDtls = new TrancheDetails();
				mapBenefecirayDetails(trancheDetails, tranche);
				mapTrancheFeeDetails(trancheDetails, tranche);
				BeanUtils.copyProperties(trancheDetails, trancheDtls);
				List<TrancheVerificationDetailsRequest> detailsRequests = Optional.ofNullable(
				        trancheVerificationRepository.findBytranchedetkeyAndIsActive(trancheKey, 1))
				    .orElse(Collections.emptyList())
				    .stream()
				    .map(request -> {
				        TrancheVerificationDetailsRequest verificationDetailsRequest = new TrancheVerificationDetailsRequest();
				        verificationDetailsRequest.setIsmanualverification(request.getIsmanualverification());
				        verificationDetailsRequest.setVerificationid(request.getVerificationid());
				        return verificationDetailsRequest;
				    })
				    .collect(Collectors.toList());

				trancheDtls.setVerificationId(detailsRequests);
				trancheDtls.setCreatedDt(String.valueOf(trancheDetails.getCreatedDt()));
				trancheDtls.setLastUpdatedDt(String.valueOf(trancheDetails.getLstUpdateDt()));
				fetchRemarks(trancheDtls);
				tranche.setTrancheDetails(trancheDtls);
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "No Tranche found for trancheKey:" + trancheKey);
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
						new ErrorBean(HttpStatus.NOT_FOUND.name(), "No Tranche found for trancheKey:" + trancheKey));
			}
			
			response.setTranches(tranche);
			response.setDisbursement(disbursementDetails);
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"retrieveTrancheDetails() ends in service for: " + applicationid + " with response: " + response);

		} catch (VridhiIntegrationServiceException e) {
			throw e;
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "Exception occured for: " + applicationid , e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.name(),
							"Some technical exception occured while fetching tranche detail"));
		}
		return response;
	}

	private void fetchRemarks(TrancheDetails trancheDetails) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"fetchRemarks start in service for: " + trancheDetails.getTrancheDetKey());
		List<TrancheLog> trancheLogs = trancheLogRepository.findByTrancheDetKeyAndIsActiveOrderByCreatedDtAsc(
				trancheDetails.getTrancheDetKey(), VridhiIntegrationConstant.ISACTIVE);
		if (CollectionUtils.isEmpty(trancheLogs))
			return;
		List<Remarks> remarkList = new ArrayList<>();
		trancheLogs.stream().filter(log -> !ObjectUtils.isEmpty(log.getRemarks())).forEach(log -> {
			Remarks remark = new Remarks();
			Map<String, List<String>> remrk = log.getRemarks();
			remark.setRemark(remrk.get("remarks"));
			remark.setCreatedDate(log.getCreatedDt().toString());
			remark.setCreatedBy(log.getCreatedBy());
			remarkList.add(remark);
		});
		trancheDetails.setRemarks(remarkList);
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"fetchRemarks end in service for: " + trancheDetails.getTrancheDetKey());
	}

	private void setRemarks(List<Remarks> remarks, Tranche tranche) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"setRemarks start in service for: " + tranche.getTrancheDetKey());
		tranche.setRemarks(null);
		if (!CollectionUtils.isEmpty(remarks)) {
			List<List<String>> remarkList = remarks.stream().filter(r -> !CollectionUtils.isEmpty(r.getRemark()))
					.map(Remarks::getRemark).collect(Collectors.toList());
			if (CollectionUtils.isEmpty(remarkList) || CollectionUtils.isEmpty(remarkList.get(0)))
				return;
			Map<String, List<String>> map = new HashMap<>(1);
			map.put("remarks", remarkList.get(0));
			tranche.setRemarks(map);
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"setRemarks end in service for: " + tranche.getTrancheDetKey());
	}

	@Transactional
	public void deleteTrancheDetails(Long trancheKey) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Start method deleteTrancheDetails for trancheKey:" + trancheKey);
		try {
			Tranche tranche = trancheRepository.findByTrancheDetKeyAndIsActive(trancheKey, VridhiIntegrationConstant.ISACTIVE);
			if (!ObjectUtils.isEmpty(tranche)) {
				if (("DRAFT").equalsIgnoreCase(tranche.getStatus())) {
					deactivateAllTrancheDetails(trancheKey);
					tranche.setIsActive(0);
					tranche.setLstUpdateBy(String.valueOf(customDefaultHeaders.getUserKey()));
					tranche.setLstUpdateDt(new Timestamp(System.currentTimeMillis()));
					trancheRepository.save(tranche);
					logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "End  method deleteTrancheDetails for trancheKey: " + trancheKey);
				} else {
					logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "Delete not allowed for tranche with status: " + tranche.getStatus() + " trancheKey:" + trancheKey);
					throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(String.valueOf(HttpStatus.INTERNAL_SERVER_ERROR.value()), "Delete not allowed for tranche with status : " + tranche.getStatus()));
				}
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "No tranche details found for trancheKey:" + trancheKey);
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND, new ErrorBean(String.valueOf(HttpStatus.NOT_FOUND.value()), "No tranche details found"));
			}
		} catch (VridhiIntegrationServiceException ex) {
			throw ex;
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "Technical exception occured while deleting tranche for trancheKey: " + trancheKey, e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.name(), "Technical exception occured while deleting tranche"));
		}
	}

	private void deactivateAllTrancheDetails(Long trancheKey) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Start method deactivateAllTrancheDetails for trancheKey:" + trancheKey);
		List<TrancheFee> trancheFees = trancheFeesRepository.findByTrancheDetKeyAndIsActive(trancheKey, VridhiIntegrationConstant.ISACTIVE);
		if (!CollectionUtils.isEmpty(trancheFees)) {
			List<TrancheFee> updatedTrancheFees = trancheFees.stream().map(fee -> {
				fee.setIsActive(0);
				fee.setLstUpdateBy(String.valueOf(customDefaultHeaders.getUserKey()));
				fee.setLstUpdateDt(new Timestamp(System.currentTimeMillis()));
				return fee;
			}).collect(Collectors.toList());
			trancheFeesRepository.saveAll(updatedTrancheFees);
		}
		List<Beneficiary> beneficiaryDetails = beneficiaryDetailsRepository.findByTrancheDetKeyAndIsActive(trancheKey, VridhiIntegrationConstant.ISACTIVE);
		if (!CollectionUtils.isEmpty(beneficiaryDetails)) {
			List<Beneficiary> updatedBeneficiaryDetails = beneficiaryDetails.stream().map(beneficiary -> {
				beneficiary.setIsActive(0);
				beneficiary.setLstUpdateBy(String.valueOf(customDefaultHeaders.getUserKey()));
				beneficiary.setLstUpdateDt(new Timestamp(System.currentTimeMillis()));
				return beneficiary;
			}).collect(Collectors.toList());
			beneficiaryDetailsRepository.saveAll(updatedBeneficiaryDetails);
		}
		List<TrancheLog> trancheLogs = trancheLogRepository.findByTrancheDetKeyAndIsActive(trancheKey, VridhiIntegrationConstant.ISACTIVE);
		if (!CollectionUtils.isEmpty(trancheLogs)) {
			List<TrancheLog> updatedTracheLogs = trancheLogs.stream().map(log -> {
				log.setIsActive(0);
				return log;
			}).collect(Collectors.toList());
			trancheLogRepository.saveAll(updatedTracheLogs);
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "End method deactivateAllTrancheDetails for trancheKey:" + trancheKey);
	}

	public List<DisbursementStage> getDisbursementStage(Long applicationid, Long trancheKey, List<String> apiname) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Start method getDisbursementStage for applicationId:" + applicationid + "and trancheKey" + trancheKey);
		List<DisbursementStage> disbursementStages = new ArrayList<>();
		try {
			Disbursement disbursement = disbursementRespository.findByApplicationkeyAndIsactive(applicationid,
					VridhiIntegrationConstant.ISACTIVE);
			if (null != disbursement) {
				if (null != trancheKey) {
					List<DisbursementStage> existingPreDisbursalStageList = disbursementStageRepository
							.findByTranchekeyOrDisbursementkeyAndIsactiveOrderByCreateddtDesc(trancheKey,
									disbursement.getDisbursementkey(), VridhiIntegrationConstant.ISACTIVE);
					existingPreDisbursalStageList = existingPreDisbursalStageList.stream()
							.filter(disbursementstage -> apiname.contains(disbursementstage.getApiname())
									&& disbursementstage.getIsactive() == VridhiIntegrationConstant.ISACTIVE)
							.collect(Collectors.toList());
					disbursementStages.addAll(existingPreDisbursalStageList);
				} else {
					List<DisbursementStage> existingPreDisbursalStageList = disbursementStageRepository
							.findByDisbursementkeyAndIsactiveOrderByCreateddtDesc(disbursement.getDisbursementkey(),
									VridhiIntegrationConstant.ISACTIVE);
					existingPreDisbursalStageList = existingPreDisbursalStageList.stream()
							.filter(disbursementstage -> apiname.contains(disbursementstage.getApiname())
									&& disbursementstage.getIsactive() == VridhiIntegrationConstant.ISACTIVE)
							.collect(Collectors.toList());
					disbursementStages.addAll(existingPreDisbursalStageList);
				}
			}
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Technical exception occured while fetching disbursement stage details for applicationId: "
							+ applicationid,
					e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.name(),
							"Technical exception occured while fetching disbursement stage details "));
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"End method getDisbursementStage for applicationId:" + applicationid + "and trancheKey" + trancheKey);
		return disbursementStages;
	}

	public List<TrancheVerificationDetailsResponse> getTrancheVerificationDetails(Long tranchekey, Long applicationId) {
		try {
			List<TrancheVerificationDetails> trancheVerificationDetails = null;
			if (null != applicationId) {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"Inside getTrancheVerificationDetails() in service for applicationId : " + applicationId);
				Disbursement disbursement = disbursementRespository.findByApplicationkeyAndIsactive(applicationId,
						VridhiIntegrationConstant.ISACTIVE);
				List<Tranche> tranches = trancheRepository.findByDisbursementKeyAndIsActive(
						disbursement.getDisbursementkey(), VridhiIntegrationConstant.ISACTIVE);
				List<Long> trancheKeys = tranches.stream().map(Tranche::getTrancheDetKey).collect(Collectors.toList());
				trancheVerificationDetails = trancheVerificationRepository.findBytranchedetkeyInAndIsActive(trancheKeys,
						VridhiIntegrationConstant.ISACTIVE);
			} else {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"Inside getTrancheVerificationDetails() in service for: " + tranchekey);
				trancheVerificationDetails = trancheVerificationRepository.findBytranchedetkeyAndIsActive(tranchekey,
						VridhiIntegrationConstant.ISACTIVE);
			}
			List<TrancheVerificationDetailsResponse> detailsResponse = trancheVerificationDetails.stream()
					.map(tranche -> modelMapper.map(tranche, TrancheVerificationDetailsResponse.class))
					.collect(Collectors.toList());

			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"getTrancheVerificationDetails() ends with response: " + detailsResponse);

			return detailsResponse;

		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "Exception occured for: " + tranchekey, e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.name(),
							"Some technical exception occured while fetching tranche verification detail"));
		}
	}
	
	public List<TrancheVerificationDetailsResponse> addVerification(Long trancheKey,
			List<TrancheVerificationDetailsRequest> trancheVerificationDetailsRequest) {

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Start method addVerification for request: " + trancheVerificationDetailsRequest);

		try {
			List<TrancheVerificationDetails> resultList = new ArrayList<>();

			List<TrancheVerificationDetails> detailsResponses = trancheVerificationRepository
					.findBytranchedetkeyAndIsActive(trancheKey, 1);
			boolean idExists=false;
			for (TrancheVerificationDetailsRequest request : trancheVerificationDetailsRequest) {
				if (!detailsResponses.isEmpty()) {
					idExists = detailsResponses.stream().anyMatch(
							response -> request.getVerificationid().equalsIgnoreCase(response.getVerificationid()));
				}

				if (!idExists) {
					TrancheVerificationDetails trancheVerificationDetails = new TrancheVerificationDetails();
					trancheVerificationDetails.setIsActive(1);
					trancheVerificationDetails.setCreatedBy(customDefaultHeaders.getUserKey());
					trancheVerificationDetails.setCreatedDt(new Timestamp(System.currentTimeMillis()));
					trancheVerificationDetails.setLstUpdateBy(customDefaultHeaders.getUserKey());
					trancheVerificationDetails.setLstUpdateDt(new Timestamp(System.currentTimeMillis()));
					trancheVerificationDetails.setIsmanualverification(request.getIsmanualverification());
					trancheVerificationDetails.setTranchedetkey(trancheKey);
					trancheVerificationDetails.setVerificationid(request.getVerificationid());
					resultList.add(trancheVerificationDetails);
				}
			}

			if (!resultList.isEmpty()) {
				trancheVerificationRepository.saveAll(resultList);
				List<TrancheVerificationDetailsResponse> detailsResponse = resultList.stream()
						.map(tranche -> modelMapper.map(tranche, TrancheVerificationDetailsResponse.class))
						.collect(Collectors.toList());
				return detailsResponse;
			}

			return null;

		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "Exception occurred for trancheKey: " + trancheKey, e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.name(),
							"Some technical exception occured while adding tranche verification detail"));
		}
	}

	public TechnicalVerificationDetails updateTechnicalVerification(Long trancheKey,
			TechnicalVerificationDetails technicalVerificationRequest, Boolean delete) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Start method updateTechnicalVerification for request: " + technicalVerificationRequest);
		
		updateTechVerifyTranche(trancheKey, technicalVerificationRequest);
		
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Saved tranche details of technical verification for TrancheKey : " + trancheKey);
		if (BooleanUtils.isTrue(delete)) {
			deactivateVerifications(trancheKey);
			return technicalVerificationRequest;
		}
		if (CollectionUtils.isEmpty(technicalVerificationRequest.getVerificationList()))
			return technicalVerificationRequest;

		List<TrancheVerificationDetails> verificationDetails = trancheVerificationRepository
				.findBytranchedetkeyAndIsActive(trancheKey, VridhiIntegrationConstant.ISACTIVE);
		List<TrancheVerificationDetails> verificationList = new ArrayList<>();
		technicalVerificationRequest.getVerificationList().forEach(verification -> {
			boolean isPresent = verificationDetails.stream().map(TrancheVerificationDetails::getVerificationid)
					.anyMatch(vid -> vid.equals(verification.getVerificationid()));
			if (!isPresent) {
				verificationList.add(createVerification(trancheKey, verification));
			}
		});
		trancheVerificationRepository.saveAll(verificationList);

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"End method updateTechnicalVerification for request: " + technicalVerificationRequest);
		return technicalVerificationRequest;
	}

	private void deactivateVerifications(Long trancheKey) {
		List<TrancheVerificationDetails> verificationDetails = trancheVerificationRepository
				.findBytranchedetkeyAndIsActive(trancheKey, VridhiIntegrationConstant.ISACTIVE);
		if (CollectionUtils.isEmpty(verificationDetails))
			return;
		verificationDetails.stream().forEach(v -> {
			v.setIsActive(VridhiIntegrationConstant.INACTIVE);
			v.setLstUpdateBy(customDefaultHeaders.getUserKey());
			v.setLstUpdateDt(new Timestamp(System.currentTimeMillis()));
		});
		trancheVerificationRepository.saveAll(verificationDetails);
	}

	private void updateTechVerifyTranche(Long trancheKey, TechnicalVerificationDetails technicalVerificationRequest) {
		Tranche trancheDetails = trancheRepository.findByTrancheDetKeyAndIsActive(trancheKey,
				VridhiIntegrationConstant.ISACTIVE);
		if (null == trancheDetails) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "Tranche Data not found for: " + trancheKey);
			throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
					new ErrorBean(HttpStatus.NOT_FOUND.name(), "Tranche Data not found for: " + trancheKey));
		}
		TrancheDetails trancheRequest = technicalVerificationRequest.getTrancheDetails();
		trancheDetails.setIsTechnicalCompleted(
				trancheRequest.getIsTechnicalCompleted() != null ? trancheRequest.getIsTechnicalCompleted()
						: trancheDetails.getIsTechnicalCompleted());
		trancheDetails.setLstUpdateBy(String.valueOf(customDefaultHeaders.getUserKey()));
		trancheDetails.setLstUpdateDt(Timestamp.from(Instant.now()));
		Tranche tranche = trancheRepository.save(trancheDetails);
		tranche.setRemarks(null);
		saveTrancheLog(tranche, null);	
		
	}

	private TrancheVerificationDetails createVerification(Long trancheKey,
			TrancheVerificationDetailsRequest verification) {
		TrancheVerificationDetails trancheVerificationDetails = new TrancheVerificationDetails();
		trancheVerificationDetails.setIsActive(VridhiIntegrationConstant.ISACTIVE);
		trancheVerificationDetails.setCreatedBy(customDefaultHeaders.getUserKey());
		trancheVerificationDetails.setCreatedDt(new Timestamp(System.currentTimeMillis()));
		trancheVerificationDetails.setLstUpdateBy(customDefaultHeaders.getUserKey());
		trancheVerificationDetails.setLstUpdateDt(new Timestamp(System.currentTimeMillis()));
		trancheVerificationDetails.setIsmanualverification(verification.getIsmanualverification());
		trancheVerificationDetails.setTranchedetkey(trancheKey);
		trancheVerificationDetails.setVerificationid(verification.getVerificationid());
		return trancheVerificationDetails;
	}

	public DisbursementDetails saveNewLoanDetails(DisbursementDetails disbursementDetails, Long applicationId) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Start method saveNewLoanDetails for request: " + disbursementDetails);
		Disbursement disbursement = disbursementRepository.findByApplicationkeyAndIsactive(applicationId,
				VridhiIntegrationConstant.ISACTIVE);
		if (disbursement != null) {
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.name(),
							"Disbursement details already exist for applicationId: " + applicationId));
		}
		disbursement = new Disbursement();
		disbursement.setApplicationkey(applicationId);
		disbursement.setProspectcode(disbursementDetails.getProspectCode());
		disbursement.setIsactive(VridhiIntegrationConstant.ISACTIVE);
		disbursement.setCreatedby(String.valueOf(customDefaultHeaders.getUserKey()));
		disbursement.setCreateddt(new Timestamp(System.currentTimeMillis()));
		disbursement.setLstupdateby(String.valueOf(customDefaultHeaders.getUserKey()));
		disbursement.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
		disbursement = disbursementRepository.save(disbursement);
		disbursementDetails.setApplicationkey(applicationId);
		disbursementDetails.setDisbursementKey(disbursement.getDisbursementkey());
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"end method saveNewLoanDetails for response: " + disbursementDetails);
		return disbursementDetails;
	}
}
 