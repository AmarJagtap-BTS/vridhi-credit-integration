package com.skaleup.credit.vridhi.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.BaseRateResponse;
import com.skaleup.credit.vridhi.bean.CompletionPercentage;
import com.skaleup.credit.vridhi.bean.ErrorBean;
import com.skaleup.credit.vridhi.bean.InsuranceCompanyBean;
import com.skaleup.credit.vridhi.bean.InsurancePaymentBean;
import com.skaleup.credit.vridhi.bean.InsuranceTypeBean;
import com.skaleup.credit.vridhi.bean.NegativeList;
import com.skaleup.credit.vridhi.bean.Reference;
import com.skaleup.credit.vridhi.bean.RepaymentModeResponse;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;
import com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant;
import com.skaleup.credit.vridhi.model.BaseRate;
import com.skaleup.credit.vridhi.model.DisbursementCompletionPercentage;
import com.skaleup.credit.vridhi.model.InsuranceCompany;
import com.skaleup.credit.vridhi.model.InsurancePayment;
import com.skaleup.credit.vridhi.model.InsuranceType;
import com.skaleup.credit.vridhi.model.NegativeListModel;
import com.skaleup.credit.vridhi.model.RepaymentMode;
import com.skaleup.credit.vridhi.repository.BaseRateRepository;
import com.skaleup.credit.vridhi.repository.CompletionPercentageRepository;
import com.skaleup.credit.vridhi.repository.InsuranceCompanyRepository;
import com.skaleup.credit.vridhi.repository.InsurancePaymentRepository;
import com.skaleup.credit.vridhi.repository.InsuranceTypeRepository;
import com.skaleup.credit.vridhi.repository.NegativeListRepository;
import com.skaleup.credit.vridhi.repository.RepaymentModeRepository;
import com.skaleup.credit.vridhi.service.MasterDataService;

@Component
public class MasterDataServiceImpl implements MasterDataService {

	@Autowired
	InsuranceCompanyRepository repository;
	
	@Autowired
	NegativeListRepository negativeListRepository;
	
	@Autowired
	InsuranceTypeRepository insuranceTypeRepo;
	
	@Autowired
	CompletionPercentageRepository completionPercentageRepository;
	
	@Autowired
	InsurancePaymentRepository insurancePaymentRepo;
	
	@Autowired
	BaseRateRepository baseRateRepository;
	
	@Autowired
	RepaymentModeRepository repaymentModeRepository;

	@Autowired
	BFLLoggerUtilExt logger;

	private static final String CLASSNAME = MasterDataServiceImpl.class.getCanonicalName();

	@Override
	public List<InsuranceCompanyBean> getCompanyData() {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Start method getCompanyData()");
		try {
			List<InsuranceCompanyBean> list = new ArrayList<>();

			List<InsuranceCompany> insuranceCompanys = repository.findByIsactive(1);
			if (!CollectionUtils.isEmpty(insuranceCompanys)) {

				insuranceCompanys.forEach(insuranceCompany -> {
					InsuranceCompanyBean bean = new InsuranceCompanyBean();
					BeanUtils.copyProperties(insuranceCompany, bean);
					list.add(bean);
				});

			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,"Inside getCompanyData() method No data found for for isActive 1 " );
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND, new ErrorBean(
						String.valueOf(HttpStatus.NOT_FOUND.value()), "No data found for for isActive 1"));
			}
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "End method getCompanyData()");
			return list;
		} 
		catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Technical exception occured in deleteInsuraceDetails for insuranceId");
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean("Technical exception occured in deleteInsuraceDetails() method", "Technical exception occured in deleteInsuraceDetails() method" + e));
		}
	}

	@Override
	public List<InsuranceTypeBean> getInsuranceType() {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Start method getInsuranceType()");
		try {
			List<InsuranceTypeBean> list = new ArrayList<>();

			List<InsuranceType> insuranceTypes = insuranceTypeRepo.findByIsactive(1);
			if (!CollectionUtils.isEmpty(insuranceTypes)) {

				insuranceTypes.forEach(insuranceType -> {
					InsuranceTypeBean bean = new InsuranceTypeBean();
					bean.setInsurancetypekey(insuranceType.getInsurancetypekey());
					bean.setInsurancetype(insuranceType.getInsurancetype());
					bean.setInsurancetypecode(insuranceType.getInsurancetypecode());
					bean.setIsactive(insuranceType.getIsactive());
					list.add(bean);
				});

			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,"Inside getInsuranceType() method No data found for for isActive true " );
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND, new ErrorBean(
						String.valueOf(HttpStatus.NOT_FOUND.value()), "No data found for for isActive true"));
			}
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "End method getInsuranceType()");
			return list;
		} 
		catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Technical exception occured in getInsuranceType for insuranceId");
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean("Technical exception occured in getInsuranceType() method", "Technical exception occured in getInsuranceType() method" + e));
		}
	}

	@Override
	public List<InsurancePaymentBean> getInsurancePayment() {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Start method getInsurancePaymentOption()");
		try {
			List<InsurancePaymentBean> list = new ArrayList<>();

			List<InsurancePayment> insurancePayments = insurancePaymentRepo.findByIsactive(1);
			if (!CollectionUtils.isEmpty(insurancePayments)) {

				insurancePayments.forEach(insurancePayment -> {
					InsurancePaymentBean bean = new InsurancePaymentBean();
					bean.setInsurancepaymentkey(insurancePayment.getInsurancepaymentkey());
					bean.setInsurancepayment(insurancePayment.getInsurancepayment());
					bean.setIsactive(insurancePayment.getIsactive());
					bean.setInsurancepaymentcode(insurancePayment.getInsurancepaymentcode());
					bean.setIsactive(insurancePayment.getIsactive());
					list.add(bean);
				});

			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,"Inside getInsurancePayment() method No data found for for isActive true " );
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND, new ErrorBean(
						String.valueOf(HttpStatus.NOT_FOUND.value()), "No data found for for isActive true"));
			}
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "End method getInsurancePaymentOption()");
			return list;
		} 
		catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Technical exception occured in getInsuranceType for insuranceId");
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean("Technical exception occured in getInsurancePaymentOption() method", "Technical exception occured in getInsurancePaymentOption() method" + e));
		}
	}
	
	@Override
	public List<BaseRateResponse> getBaseRate() {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Start method getBaseRate()");
		try {
			List<BaseRateResponse> list = new ArrayList<>();

			List<BaseRate> baseRates = baseRateRepository.findByIsactive(VridhiIntegrationConstant.ISACTIVE);
			if (!CollectionUtils.isEmpty(baseRates)) {

				baseRates.forEach(baseRate -> {
					BaseRateResponse bean = new BaseRateResponse();
					Reference base = new Reference();
					base.setKey(baseRate.getBaseratekey());
					base.setCode(baseRate.getBaseratecd());
					base.setValue(baseRate.getBaseratevalue());
					bean.setBaseRate(base);
					list.add(bean);
				});

			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,"Inside getBaseRate() method No data found for for isActive true " );
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND, new ErrorBean(
						String.valueOf(HttpStatus.NOT_FOUND.value()), "No data found for for isActive true"));
			}
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "End method getBaseRate()");
			return list;
		} 
		catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Technical exception occured in getBaseRate");
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean("Technical exception occured in getBaseRate() method", "Technical exception occured in getBaseRate() method" + e));
		}
	}
	@Override
	public List<RepaymentModeResponse> getRepaymentMode() {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Start method getRepaymentMode()");
		try {
			List<RepaymentModeResponse> list = new ArrayList<>();

			List<RepaymentMode> repaymentModes = repaymentModeRepository.findByIsactive(VridhiIntegrationConstant.ISACTIVE);
			if (!CollectionUtils.isEmpty(repaymentModes)) {

				repaymentModes.forEach(repaymentMode -> {
					RepaymentModeResponse bean = new RepaymentModeResponse();
					Reference modes = new Reference();
					modes.setKey(repaymentMode.getRepyamentmodekey());
					modes.setCode(repaymentMode.getRepyamentmodecd());
					modes.setValue(repaymentMode.getRepyamentmodevalue());
					bean.setRepaymentMode(modes);
					list.add(bean);
				});

			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,"Inside getRepaymentMode() method No data found for for isActive true " );
				throw new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND, new ErrorBean(
						String.valueOf(HttpStatus.NOT_FOUND.value()), "No data found for for isActive true"));
			}
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "End method getRepaymentMode()");
			return list;
		} 
		catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Technical exception occured in getRepaymentMode");
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean("Technical exception occured in getRepaymentMode() method", "Technical exception occured in getBaseRate() method" + e));
		}
	}

	@Override
	public List<NegativeList> getNegativeList(String name, String currentaddr, String permanentaddr,
			String officeaddr) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Start method getNegativeList() Request : " + "name : " + name + " currentaddr : " + currentaddr
						+ " permanentaddr : " + permanentaddr + " officeaddr : " + officeaddr);
		
		List<NegativeList> neglist = new ArrayList<>();
		
		neglist = Stream
				.concat(Stream.concat(negativeListRepository.findByAddress(officeaddr).stream(),
						negativeListRepository.findByAddress(permanentaddr).stream()),
						negativeListRepository.findByAddress(currentaddr).stream())
				.map(this::createNegativeList).collect(Collectors.toList());
		neglist.addAll(Stream
				.concat(negativeListRepository.findByBorrowername(name).stream(),
						negativeListRepository.findByDirectorname(name).stream())
				.map(this::createNegativeList).collect(Collectors.toList()));

		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "End method getNegativeList() with Response : " + neglist);
		return neglist;
	}

	private NegativeList createNegativeList(NegativeListModel model) {
		
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Start method createNegativeList() Request : "+ model);
		
		NegativeList neg = new NegativeList();
		neg.setAddress(model.getAddress());
		neg.setBorrowername(model.getBorrowername());
		neg.setConstitution(model.getConstitution());
		neg.setCreateddt(model.getCreateddt());
		neg.setDefaulterlistkey(model.getDefaulterlistkey());
		neg.setDirectorname(model.getDirectorname());
		neg.setLstupdatedt(model.getLstupdatedt());
		neg.setNegativelisttype(model.getNegativelisttype());
		
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "End method createNegativeList() with Response : " + neg);
		
		return neg;
	}

	@Override
	public List<CompletionPercentage> getCompletionPercentage( double percentage) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Start method getCompletionPercentage()");
		try {
			
			List<DisbursementCompletionPercentage> completionPercentageList = new ArrayList<>();
			
			if(percentage==0.0) {
				 completionPercentageList = completionPercentageRepository
						.findByIsactive(1);
			}
			else {
				 completionPercentageList = completionPercentageRepository
						.findTop1ByIsactiveAndPropertycomppercentageGreaterThanEqual(1,percentage);
			}
			
			List<CompletionPercentage> percentageList=new ArrayList<>();
			for (DisbursementCompletionPercentage value:completionPercentageList ) {
				
				CompletionPercentage completionPercentage=new CompletionPercentage();
				completionPercentage.setDisbeligibilitycd(value.getDisbeligibilitycd());
				completionPercentage.setDisbeligibilitykey(value.getDisbeligibilitykey());
				completionPercentage.setMaxdisbeligibilitypercentage(value.getMaxdisbursalpercentage());
				completionPercentage.setPropertycomppercentage(value.getPropertycomppercentage());
				percentageList.add(completionPercentage);
			}
			
			
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "End method getCompletionPercentage()");
			return percentageList;
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Technical exception occured in getCompletionPercentage",e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean("Technical exception occured in getCompletionPercentage() method",
							"Technical exception occured in getCompletionPercentage() method" + e));
		}

	}

}
