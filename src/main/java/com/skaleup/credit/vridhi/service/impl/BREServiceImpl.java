package com.skaleup.credit.vridhi.service.impl;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;

import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.BRELoanEligiblityDetail;
import com.skaleup.credit.vridhi.bean.BRELoanEligiblityDetailsResponse;
import com.skaleup.credit.vridhi.bean.CalculateEligibility;
import com.skaleup.credit.vridhi.bean.CollateralDetailBRE;
import com.skaleup.credit.vridhi.bean.IncomeDetails;
import com.skaleup.credit.vridhi.bean.LoanParameterReqEligiblity;
import com.skaleup.credit.vridhi.bean.ObligationDetails;
import com.skaleup.credit.vridhi.bean.Property;
import com.skaleup.credit.vridhi.bean.PropertyValueMap;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;
import com.skaleup.credit.vridhi.exception.ExceptionHandler;
import com.skaleup.credit.vridhi.service.BREService;

/**
 * @author rohitbachhav
 *
 */
@Service
public class BREServiceImpl implements BREService, ExceptionHandler {

	@Autowired
	private BFLLoggerUtilExt logger;

	private static final String CLASSNAME = BREServiceImpl.class.getCanonicalName();

	@Value("#{${vridhi.credit.integration.ltvmap}}")
	private Map<String, List<Integer>> ltvmap;

	@Value("#{${vridhi.credit.integration.lcrmap}}")
	private Map<String, List<Integer>> lcrmap;

	@Override
	public BRELoanEligiblityDetailsResponse calculateEligibility(CalculateEligibility calculateEligibility,
			String applicationId, HttpHeaders httpHeaders) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Start calculateEligibility with applicationId - " + applicationId);
		BRELoanEligiblityDetailsResponse breLoanEligiblityDetailsResponse = new BRELoanEligiblityDetailsResponse();
		BRELoanEligiblityDetail breLoanEligiblityDetail = new BRELoanEligiblityDetail();
		try {
			List<IncomeDetails> applicantIncome = calculateEligibility.getApplicantIncome();
			List<ObligationDetails> applicantObligation = calculateEligibility.getApplicantObligation();
			List<CollateralDetailBRE> collateralDetailBRE = calculateEligibility.getCollateralDetailBRE();
			LoanParameterReqEligiblity loanParameter = calculateEligibility.getLoanParameter();
			Long netIncome = (applicantIncome.stream().mapToLong(IncomeDetails::getTotalConsideredIncome).sum());
			Long netObligation = applicantObligation.stream().mapToLong(ObligationDetails::getConsideredObligation)
					.sum();
			Long loanAmount = loanParameter.getRequestedLoanAmount();
			Long marketValue = 0l;
			Long registeredValue = 0l;
			Long constructionEstimate = 0l;
			Long plotRegisteredValue = 0l;
			Long landvalue = 0l;
			Long constructionValue = 0l;
			String typeOfLoan = collateralDetailBRE.get(0).getTypeOfLoan().toLowerCase();

			List<Property> properties = collateralDetailBRE.get(0).getProperties();
			for (Property property : properties) {
				for (PropertyValueMap valueMap : property.getPropertyValueMap()) {
					switch (valueMap.getPropertyType()) {
					case "Market Value":
						marketValue += valueMap.getPropertyValue();
						break;

					case "Registered Value":
						registeredValue += valueMap.getPropertyValue();
						break;

					case "Construction Estimate":
						constructionEstimate += valueMap.getPropertyValue();
						break;

					case "Plot Registered Value":
						plotRegisteredValue += valueMap.getPropertyValue();
						break;

					case "Land value":
						landvalue += valueMap.getPropertyValue();
						break;

					case "Construction Value":
						constructionValue += valueMap.getPropertyValue();
						break;

					default:
						break;
					}
				}
			}
			long combinedDocumentedCost = registeredValue + plotRegisteredValue + constructionEstimate;
			if ("loan eligibility".equalsIgnoreCase(calculateEligibility.getEligibilityComputeType())) {

				BigDecimal eligibilityBasedOnFOIR = eligibilityBasedOnFOIR(loanParameter, netIncome, netObligation);

				BigDecimal eligibilityBasedOnLTV = eligibilityBasedOnLTV(loanAmount, marketValue, landvalue,
						constructionValue, typeOfLoan);

				BigDecimal eligibilityBasedOnLCR = eligibilityBasedOnLCR(loanAmount, plotRegisteredValue,
						constructionEstimate, typeOfLoan, combinedDocumentedCost);

				if ("bt".equalsIgnoreCase(calculateEligibility.getSecuredType())) {
					if ("bt + construction".equalsIgnoreCase(typeOfLoan)) {
						breLoanEligiblityDetail.setLoanEligiblity(
								eligibilityBasedOnFOIR.min(eligibilityBasedOnLCR.min(eligibilityBasedOnLTV)));
					} else {
						breLoanEligiblityDetail.setLoanEligiblity(eligibilityBasedOnFOIR.min(eligibilityBasedOnLTV));
					}
				} else {
					breLoanEligiblityDetail.setLoanEligiblity(
							eligibilityBasedOnFOIR.min(eligibilityBasedOnLCR.min(eligibilityBasedOnLTV)));
				}

				breLoanEligiblityDetail.setEligibilityBasedOnFOIR(eligibilityBasedOnFOIR);
				breLoanEligiblityDetail.setEligibilityBasedOnLCR(eligibilityBasedOnLCR);
				breLoanEligiblityDetail.setEligibilityBasedOnLTV(eligibilityBasedOnLTV);

			} else {
				float eligibleFOIR = ((float) (loanParameter.geteMIPerLac() + netObligation) * 100) / netIncome;
				float eligibleLTV = 0 != marketValue
						? ((float) calculateEligibility.getProposedLoanAmount() * 100) / marketValue
						: 0;
				float eligibleLCR = 0 != combinedDocumentedCost
						? ((float) calculateEligibility.getProposedLoanAmount() * 100) / combinedDocumentedCost
						: 0;
				breLoanEligiblityDetail.setEligibleEMI(Float.parseFloat(String.valueOf(loanParameter.geteMIPerLac())));
				breLoanEligiblityDetail.setEligibleFOIR(eligibleFOIR);
				breLoanEligiblityDetail.setEligibleLTV(eligibleLTV);
				breLoanEligiblityDetail.setEligibleLCR(eligibleLCR);
			}
			breLoanEligiblityDetail.setApplicationId(applicationId);
			breLoanEligiblityDetail.setLoanProgram(calculateEligibility.getSecuredType());
			breLoanEligiblityDetail.setLoanRequiredAmount(loanParameter.getRequestedLoanAmount());
			breLoanEligiblityDetail.setCombinedNetIncome(netIncome);
			breLoanEligiblityDetail.setCombinedNetObligation(netObligation);
			breLoanEligiblityDetailsResponse.setFinalLoanProgram(calculateEligibility.getEligibilityComputeType());
			breLoanEligiblityDetailsResponse.setbRELoanEligiblityDetails(List.of(breLoanEligiblityDetail));
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
					"End calculateEligibility with applicationId - " + applicationId);
		} catch (VridhiIntegrationServiceException e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "Error in calculateEligibility" + e);
			throw e;
		}
		return breLoanEligiblityDetailsResponse;
	}

	private BigDecimal eligibilityBasedOnLCR(Long loanAmount, Long plotRegisteredValue, Long constructionEstimate,
			String typeOfLoan, Long combinedDocumentedCost) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Start eligibilityBasedOnLCR");
		int lcrPercentage = 0;
		String eligibilityBasedOnLCR = "0";
		try {
			if ("semi-constructed house purchase + construction".equalsIgnoreCase(typeOfLoan)) {
				eligibilityBasedOnLCR = String
						.valueOf((((double) plotRegisteredValue * 0.60) + ((double) constructionEstimate * 0.80)));
			} else if ("plot purchase + construction".equalsIgnoreCase(typeOfLoan)) {
				eligibilityBasedOnLCR = String
						.valueOf((((double) plotRegisteredValue * 0.70) + ((double) constructionEstimate * 0.80)));
			} else if ("bt + construction".equalsIgnoreCase(typeOfLoan)) {
				eligibilityBasedOnLCR = String
						.valueOf((((double) plotRegisteredValue * 0.60) + ((double) constructionEstimate * 0.80)));
			} else if (lcrmap.containsKey(typeOfLoan)) {
				lcrPercentage = loanAmount <= 1000000 ? lcrmap.get(typeOfLoan).get(0) : lcrmap.get(typeOfLoan).get(1);
				eligibilityBasedOnLCR = String.valueOf(combinedDocumentedCost * (double) lcrPercentage / 100);
			}
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "End eligibilityBasedOnLCR");
			return new BigDecimal(String.format("%.2f", Double.valueOf(eligibilityBasedOnLCR)));
		} catch (VridhiIntegrationServiceException e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "Error in eligibilityBasedOnLCR" + e);
			throw e;
		}
	}

	private BigDecimal eligibilityBasedOnLTV(Long loanAmount, Long marketValue, Long landvalue, Long constructionValue,
			String typeOfLoan) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Start eligibilityBasedOnLTV");
		int ltvPercentage = 0;
		String eligibilityBasedOnLTV = "0";
		try {
			if ("Self-construction / Extension".equalsIgnoreCase(typeOfLoan)) {
				eligibilityBasedOnLTV = String.valueOf(
						Math.min((double) constructionValue * 0.80, ((double) (landvalue + constructionValue) * 0.70)));
			} else if ("semi-constructed house purchase + construction".equalsIgnoreCase(typeOfLoan)) {
				eligibilityBasedOnLTV = String
						.valueOf((((double) landvalue * 0.60) + ((double) constructionValue * 0.80)));
			} else if ("plot purchase + construction".equalsIgnoreCase(typeOfLoan)) {
				eligibilityBasedOnLTV = String
						.valueOf((((double) landvalue * 0.60) + ((double) constructionValue * 0.80)));
			} else if ("bt + construction".equalsIgnoreCase(typeOfLoan)) {
				eligibilityBasedOnLTV = String
						.valueOf((((double) landvalue * 0.60) + ((double) constructionValue * 0.80)));
			} else if (ltvmap.containsKey(typeOfLoan)) {
				ltvPercentage = loanAmount <= 1000000 ? ltvmap.get(typeOfLoan).get(0) : ltvmap.get(typeOfLoan).get(1);
				eligibilityBasedOnLTV = String.valueOf(marketValue * (float) ltvPercentage / 100);
			}
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "End eligibilityBasedOnLTV");
			return new BigDecimal(String.format("%.2f", Double.valueOf(eligibilityBasedOnLTV)));
		} catch (VridhiIntegrationServiceException e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "Error in eligibilityBasedOnLTV" + e);
			throw e;
		}
	}

	private BigDecimal eligibilityBasedOnFOIR(LoanParameterReqEligiblity loanParameter, Long netIncome,
			Long netObligation) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Start eligibilityBasedOnFOIR");
		int emiPerLakh = loanParameter.geteMIPerLac();
		int applicableFoirPercentage = 0;
		try {
			if ((netIncome * 12) <= 240000) {
				applicableFoirPercentage = 40;
			} else if ((netIncome * 12) > 240000 && (netIncome * 12) <= 360000) {
				applicableFoirPercentage = 50;
			} else {
				applicableFoirPercentage = 55;
			}
			double eligibilityBasedOnFOIR = (((netIncome * (double) applicableFoirPercentage / 100) - netObligation)
					/ emiPerLakh) * 100000;
			logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "End eligibilityBasedOnFOIR");
			return new BigDecimal(String.format("%.2f", eligibilityBasedOnFOIR));
		} catch (VridhiIntegrationServiceException e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "Error in eligibilityBasedOnFOIR" + e);
			throw e;
		}
	}
}
