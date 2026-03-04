package com.skaleup.credit.vridhi.service.impl;

import java.beans.PropertyDescriptor;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeanWrapper;
import org.springframework.beans.BeanWrapperImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import com.bajaj.bfsd.security.beans.CustomDefaultHeaders;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.BeneficiaryDetails;
import com.skaleup.credit.vridhi.bean.ErrorBean;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;
import com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant;
import com.skaleup.credit.vridhi.model.Beneficiary;
import com.skaleup.credit.vridhi.model.Tranche;
import com.skaleup.credit.vridhi.repository.BeneficiaryDetailsRepository;
import com.skaleup.credit.vridhi.repository.TrancheRepository;
import com.skaleup.credit.vridhi.service.BeneficiaryService;

@Service
public class BeneficiaryServiceImpl implements BeneficiaryService {

	@Autowired
	private BeneficiaryDetailsRepository beneficiaryDetailsRepository;

	@Autowired
	private TrancheRepository trancheRepository;

	@Autowired
	CustomDefaultHeaders customDefaultHeaders;

	@Autowired
	private BFLLoggerUtilExt logger;

	private static final String CLASSNAME = BeneficiaryServiceImpl.class.getSimpleName();

	private static final String ERROR_MESSAGE = "No beneficiary details found for tranche:";

	private static final String ERROR_MESSAGE_TRANCHE = "No active tranch found for trancheKey: ";

	public void deleteBeneficiary(Long trancheKey, Long beneficiaryKey) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"start deleteBeneficiary for tranche:" + trancheKey + " beneficiaryKey:" + beneficiaryKey);
		Beneficiary beneficiary = beneficiaryDetailsRepository
				.findByTrancheDetKeyAndBeneficiaryDetKeyAndIsActive(trancheKey, beneficiaryKey, 1);
		if (beneficiary != null) {
			beneficiary.setIsActive(0);
			beneficiary.setLstUpdateBy(String.valueOf(customDefaultHeaders.getUserKey()));
			beneficiary.setLstUpdateDt(new Timestamp(System.currentTimeMillis()));
			beneficiaryDetailsRepository.save(beneficiary);
		} else {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, ERROR_MESSAGE + trancheKey);
			throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
					new ErrorBean(HttpStatus.NOT_FOUND.name(), ERROR_MESSAGE + trancheKey));
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"end deleteBeneficiary for tranche:" + trancheKey + " beneficiaryKey:" + beneficiaryKey);
	}

	public List<BeneficiaryDetails> getBeneficiaries(Long trancheKey) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "start getBeneficiaries for tranche:" + trancheKey);
		List<Beneficiary> beneficiaries = beneficiaryDetailsRepository.findByTrancheDetKeyAndIsActive(trancheKey, 1);
		if (CollectionUtils.isEmpty(beneficiaries)) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, ERROR_MESSAGE + trancheKey);
			throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
					new ErrorBean(HttpStatus.NOT_FOUND.name(), ERROR_MESSAGE + trancheKey));
		}
		ObjectMapper mapper = new ObjectMapper();
		mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
		List<BeneficiaryDetails> beneficiaryDetails = mapper.convertValue(beneficiaries,
				new TypeReference<List<BeneficiaryDetails>>() {
				});
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"end getBeneficiaries for tranche:" + trancheKey + "Response: " + beneficiaryDetails);
		return beneficiaryDetails;
	}

	public List<BeneficiaryDetails> saveBeneficiaries(Long trancheKey, List<BeneficiaryDetails> beneficiaryDetails) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "start saveBeneficiary for tranche: " + trancheKey);
		List<Beneficiary> beneficiariesList = new ArrayList<>();
		List<BeneficiaryDetails> response = null;
		Tranche tranche = trancheRepository.findByTrancheDetKeyAndIsActive(trancheKey,
				VridhiIntegrationConstant.ISACTIVE);
		if (ObjectUtils.isEmpty(tranche)) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, ERROR_MESSAGE_TRANCHE + trancheKey);
			throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
					new ErrorBean(HttpStatus.NOT_FOUND.name(), ERROR_MESSAGE_TRANCHE + trancheKey));
		}
		try {
			if (!CollectionUtils.isEmpty(beneficiaryDetails)) {
				for (BeneficiaryDetails details : beneficiaryDetails) {
					Beneficiary beneficiary = new Beneficiary();
					beneficiary.setAccHolderName(details.getAccHolderName());
					beneficiary.setAccNumber(details.getAccNumber());
					beneficiary.setBeneficiaryName(details.getBeneficiaryName());
					beneficiary.setBeneficiaryType(details.getBeneficiaryType());
					beneficiary.setCreatedBy(String.valueOf(customDefaultHeaders.getUserKey()));
					beneficiary.setCreatedDt(new Timestamp(System.currentTimeMillis()));
					beneficiary.setDisbursementMode(details.getDisbursementMode());
					beneficiary.setIfscCode(details.getIfscCode());
					beneficiary.setIsActive(1);
					beneficiary.setLenderName(details.getLenderName());
					beneficiary.setLstUpdateBy(String.valueOf(customDefaultHeaders.getUserKey()));
					beneficiary.setLstUpdateDt(new Timestamp(System.currentTimeMillis()));
					beneficiary.setNetAmount(details.getNetAmount());
					beneficiary.setTrancheDetKey(trancheKey);
					beneficiary.setAppAttrbKey(details.getAppAttrbKey());
					beneficiariesList.add(beneficiary);
				}
			}
			List<Beneficiary> beneficiaries = beneficiaryDetailsRepository.saveAll(beneficiariesList);
			ObjectMapper mapper = new ObjectMapper();
			mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
			response = mapper.convertValue(beneficiaries, new TypeReference<List<BeneficiaryDetails>>() {
			});
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "end saveBeneficiary for tranche: " + trancheKey);
			return response;
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Exception occured while saving BeneficiaryDetails for tranche: " + trancheKey + "Error: " + e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.name(),
							"Some technical exception occured while Adding Beneficiary Details for: " + trancheKey));
		}
	}

	@Override
	public List<BeneficiaryDetails> updateBeneficiaries(Long trancheKey, List<BeneficiaryDetails> beneficiaryDetails) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "start updateBeneficiaries for tranche: " + trancheKey);
		List<Beneficiary> beneficiariesList = new ArrayList<>();
		List<BeneficiaryDetails> response = new ArrayList<>();
		Tranche tranche = trancheRepository.findByTrancheDetKeyAndIsActive(trancheKey,
				VridhiIntegrationConstant.ISACTIVE);
		if (ObjectUtils.isEmpty(tranche)) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, ERROR_MESSAGE_TRANCHE + trancheKey);
			throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
					new ErrorBean(HttpStatus.NOT_FOUND.name(), ERROR_MESSAGE_TRANCHE + trancheKey));
		}
		try {
			if (!CollectionUtils.isEmpty(beneficiaryDetails)) {
				for (BeneficiaryDetails details : beneficiaryDetails) {
					Beneficiary beneficiary = null;
					if (details.getBeneficiaryDetKey() != null) {
						 beneficiary = beneficiaryDetailsRepository
								.findByTrancheDetKeyAndBeneficiaryDetKeyAndIsActive(trancheKey,
										details.getBeneficiaryDetKey(), VridhiIntegrationConstant.ISACTIVE);
					}else {
						beneficiary = new Beneficiary();
						beneficiary.setIsActive(1);
						beneficiary.setCreatedBy(String.valueOf(customDefaultHeaders.getUserKey()));
						beneficiary.setCreatedDt(new Timestamp(System.currentTimeMillis()));
					}
					BeanUtils.copyProperties(details, beneficiary, getNullPropertyNames(details));
					beneficiary.setLstUpdateBy(String.valueOf(customDefaultHeaders.getUserKey()));
					beneficiary.setLstUpdateDt(new Timestamp(System.currentTimeMillis()));
					beneficiariesList.add(beneficiary);
				}
				List<Beneficiary> beneficiaries = beneficiaryDetailsRepository.saveAll(beneficiariesList);
				ObjectMapper mapper = new ObjectMapper();
				mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
				response = mapper.convertValue(beneficiaries, new TypeReference<List<BeneficiaryDetails>>() {
				});
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"end updateBeneficiaries for tranche: " + trancheKey);
			}
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Exception occured while updating BeneficiaryDetails for: " + trancheKey + "Error: " + e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.name(),
							"Some technical exception occured while updating Beneficiary Details for: " + trancheKey));
		}
		return response;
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
}
