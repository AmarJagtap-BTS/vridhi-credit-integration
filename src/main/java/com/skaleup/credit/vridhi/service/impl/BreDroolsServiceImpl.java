package com.skaleup.credit.vridhi.service.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.kie.api.runtime.KieSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.BRELoanEligiblityDetail;
import com.skaleup.credit.vridhi.bean.BRELoanEligiblityDetailsResponse;
import com.skaleup.credit.vridhi.bean.BreRequest;
import com.skaleup.credit.vridhi.bean.CalculateEligibility;
import com.skaleup.credit.vridhi.bean.IncomeDetails;
import com.skaleup.credit.vridhi.bean.ObligationDetails;
import com.skaleup.credit.vridhi.bean.Property;
import com.skaleup.credit.vridhi.bean.PropertyValueMap;

@Component
public class BreDroolsServiceImpl {

	@Autowired
	private BFLLoggerUtilExt logger;

	@Autowired
	private KieSession session;
	public static final Set<String> propertyType;

	private static final String CLASSNAME = BreDroolsServiceImpl.class.getCanonicalName();

	static {
		Set<String> set = new HashSet<>();
		set.add("Market Value");
		set.add("Land value");
		set.add("Construction Value");
		propertyType = set;
	}

	public BRELoanEligiblityDetailsResponse getEligiblity(CalculateEligibility calculateEligibility,
			String applicationId) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Start getEligiblity with applicationId - " + applicationId);
		BRELoanEligiblityDetailsResponse bRELoanEligiblityDetailsResponse = new BRELoanEligiblityDetailsResponse();

		try {
			BreRequest breRequest = new BreRequest();
			breRequest.setTypeOfLoan(calculateEligibility.getCollateralDetailBRE().get(0).getTypeOfLoan());
			breRequest.setRequestedLoanAmount(calculateEligibility.getLoanParameter().getRequestedLoanAmount());
			List<Property> properties = calculateEligibility.getCollateralDetailBRE().get(0).getProperties();

			combineValues(breRequest, properties);

			List<IncomeDetails> incomeDetailsList = calculateEligibility.getApplicantIncome();
			List<ObligationDetails> obligationDetailsList = calculateEligibility.getApplicantObligation();
			double emiPerLac = calculateEligibility.getLoanParameter().geteMIPerLac();
			Long netIncome = (incomeDetailsList.stream().mapToLong(IncomeDetails::getTotalConsideredIncome).sum());
			Long netObligation = obligationDetailsList.stream().mapToLong(ObligationDetails::getConsideredObligation)
					.sum();

			breRequest.setMonthlyIncome(netIncome);
			breRequest.setNetIncome(netIncome * 12);
			breRequest.setNetConsideredObligation(netObligation);
			breRequest.setEmiPerLac(emiPerLac);

			if (null != calculateEligibility.getProposedLoanAmount()) {
				calculateProposedFields(calculateEligibility, breRequest, emiPerLac, netIncome, netObligation);
			}

			session.insert(breRequest);
			session.fireAllRules();
			mapEligiblityResponse(calculateEligibility, bRELoanEligiblityDetailsResponse, breRequest, netIncome,
					netObligation);

		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "Error in calculateEligibility" + e);
			throw e;
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "End getEligiblity with applicationId - " + applicationId);
		return bRELoanEligiblityDetailsResponse;

	}

	private void mapEligiblityResponse(CalculateEligibility calculateEligibility,
			BRELoanEligiblityDetailsResponse bRELoanEligiblityDetailsResponse, BreRequest breRequest, Long netIncome,
			Long netObligation) {
		List<BRELoanEligiblityDetail> bRELoanEligiblityDetails = new ArrayList<>();
		BRELoanEligiblityDetail breLoanEligiblityDetail = new BRELoanEligiblityDetail();
		BigDecimal eligibilityBasedOnFOIR = BigDecimal.valueOf(breRequest.getEligibilityBasedOnFOIR()).setScale(2,
				RoundingMode.CEILING);
		BigDecimal eligibilityBasedOnLCR = BigDecimal.valueOf(breRequest.getEligibleLCR()).setScale(2,
				RoundingMode.CEILING);
		BigDecimal eligibilityBasedOnLTV = BigDecimal.valueOf(breRequest.getEligibleLTV()).setScale(2,
				RoundingMode.CEILING);
		breLoanEligiblityDetail.setEligibilityBasedOnFOIR(eligibilityBasedOnFOIR);
		breLoanEligiblityDetail.setEligibilityBasedOnLCR(eligibilityBasedOnLCR);
		breLoanEligiblityDetail.setEligibilityBasedOnLTV(eligibilityBasedOnLTV);

		breLoanEligiblityDetail.setCombinedNetIncome(breRequest.getMonthlyIncome());
		breLoanEligiblityDetail.setCombinedNetObligation(breRequest.getNetConsideredObligation());
		breLoanEligiblityDetail.setApplicationId(calculateEligibility.getApplicationId());
		breLoanEligiblityDetail
				.setLoanEligiblity(breLoanEligiblityDetail.getEligibilityBasedOnFOIR().min(breLoanEligiblityDetail
						.getEligibilityBasedOnLCR().min(breLoanEligiblityDetail.getEligibilityBasedOnLTV())));
		breLoanEligiblityDetail.setLoanProgram(calculateEligibility.getSecuredType());
		breLoanEligiblityDetail.setLoanRequiredAmount(calculateEligibility.getLoanParameter().getRequestedLoanAmount());
		breLoanEligiblityDetail.setEligibleEMI(
				Float.parseFloat(String.valueOf(calculateEligibility.getLoanParameter().geteMIPerLac())));

		if (null != calculateEligibility.getProposedLoanAmount()) {
			float eligibleFOIR = ((float) (calculateEligibility.getLoanParameter().geteMIPerLac() + netObligation)
					* 100) / netIncome;
			float eligibleLTV = (float) (0 != (breRequest.getCombinedMarketValue())
					? ((float) calculateEligibility.getProposedLoanAmount() * 100)
							/ (breRequest.getCombinedMarketValue())
					: 0);
			float eligibleLCR = (float) (0 != (breRequest.getCombinedDocumentedCost())
					? ((float) calculateEligibility.getProposedLoanAmount() * 100)
							/ (breRequest.getCombinedDocumentedCost())
					: 0);

			breLoanEligiblityDetail.setEligibleFOIR(eligibleFOIR);
			breLoanEligiblityDetail.setEligibleLTV(eligibleLTV);
			breLoanEligiblityDetail.setEligibleLCR(eligibleLCR);
		}

		if ("bt".equalsIgnoreCase(calculateEligibility.getSecuredType())) {
			if ("bt + construction"
					.equalsIgnoreCase(calculateEligibility.getCollateralDetailBRE().get(0).getTypeOfLoan())) {
				breLoanEligiblityDetail.setLoanEligiblity(
						eligibilityBasedOnFOIR.min(eligibilityBasedOnLCR.min(eligibilityBasedOnLTV)));
			} else {
				breLoanEligiblityDetail.setLoanEligiblity(eligibilityBasedOnFOIR.min(eligibilityBasedOnLTV));
			}
		} else {
			breLoanEligiblityDetail
					.setLoanEligiblity(eligibilityBasedOnFOIR.min(eligibilityBasedOnLCR.min(eligibilityBasedOnLTV)));
		}
		bRELoanEligiblityDetails.add(breLoanEligiblityDetail);
		bRELoanEligiblityDetailsResponse.setbRELoanEligiblityDetails(bRELoanEligiblityDetails);
		bRELoanEligiblityDetailsResponse.setFinalLoanProgram(calculateEligibility.getEligibilityComputeType());
	}

	private void calculateProposedFields(CalculateEligibility calculateEligibility, BreRequest breRequest,
			double emiPerLac, Long netIncome, Long netObligation) {
		double proposedEMI = emiPerLac;
		double proposedFOIR = ((proposedEMI + netObligation) * 100) / netIncome;
		double proposedLTV = (calculateEligibility.getProposedLoanAmount() * 100)
				/ (breRequest.getCombinedMarketValue());
		double proposedLCR = (calculateEligibility.getProposedLoanAmount() * 100)
				/ (breRequest.getCombinedDocumentedCost());
		breRequest.setProposedFOIR(proposedFOIR);
		breRequest.setProposedLCR(proposedLCR);
		breRequest.setProposedLTV(proposedLTV);
	}

	private void combineValues(BreRequest breRequest, List<Property> properties) {
		double combinedDocumentedValue = 0.0;
		double combinedMarketValue = 0.0;
		double combinedLandValue = 0.0;
		double combinedConstructionValue = 0.0;
		double combinedPlotRegisteredValue = 0.0;
		double combinedConstructionEstimateValue = 0.0;
		for (Property property : properties) {
			for (PropertyValueMap propertyValueMap : property.getPropertyValueMap()) {
				if (propertyValueMap.getPropertyType().equalsIgnoreCase("Market Value")) {
					combinedMarketValue += propertyValueMap.getPropertyValue();
				} else if (propertyValueMap.getPropertyType().equalsIgnoreCase("Land value")) {
					combinedLandValue += propertyValueMap.getPropertyValue();
				} else if (propertyValueMap.getPropertyType().equalsIgnoreCase("Plot Registered Value")) {
					combinedPlotRegisteredValue += propertyValueMap.getPropertyValue();
				} else if (propertyValueMap.getPropertyType().equalsIgnoreCase("Construction Estimate")) {
					combinedConstructionEstimateValue += propertyValueMap.getPropertyValue();
				} else if (propertyValueMap.getPropertyType().equalsIgnoreCase("Construction Value")) {
					combinedConstructionValue += propertyValueMap.getPropertyValue();
				}
				if (!propertyType.contains(propertyValueMap.getPropertyType())) {
					combinedDocumentedValue += propertyValueMap.getPropertyValue();
				}
			}
		}
		breRequest.setCombinedDocumentedCost(combinedDocumentedValue);
		breRequest.setCombinedMarketValue(combinedMarketValue);
		breRequest.setCombinedLandValue(combinedLandValue);
		breRequest.setCombinedConstructionValue(combinedConstructionValue);
		breRequest.setCombinedPlotRegisteredValue(combinedPlotRegisteredValue);
		breRequest.setCombinedConstructionEstimateValue(combinedConstructionEstimateValue);
	}

}
