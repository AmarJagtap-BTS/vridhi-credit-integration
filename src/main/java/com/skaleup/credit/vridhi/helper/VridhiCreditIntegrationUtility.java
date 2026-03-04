package com.skaleup.credit.vridhi.helper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.skaleup.credit.vridhi.bean.ErrorBean;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;
import com.skaleup.credit.vridhi.model.Disbursement;
import com.skaleup.credit.vridhi.model.Tranche;
import com.skaleup.credit.vridhi.repository.DisbursementRepository;
import com.skaleup.credit.vridhi.repository.TrancheRepository;

@Component
public class VridhiCreditIntegrationUtility {

	@Autowired
	private TrancheRepository trancheRepository;
	
	@Autowired
	private DisbursementRepository disbursementRepository;
	
	@Autowired
	private BFLLoggerUtilExt logger;
	
	private static final String CLASSNAME = VridhiCreditIntegrationUtility.class.getSimpleName();
	
	public void validateApplicationAndTranche(Long applicationId, Long trancheKey) {
		logger.debug(CLASSNAME, BFLLoggerComponent.UTILITY, "start validateApplicationAndTranche");
		try {
			Disbursement disbursement = disbursementRepository.findByApplicationkeyAndIsactive(applicationId, 1);
			if (disbursement != null) {
				Tranche tranche = trancheRepository.findByTrancheDetKeyAndDisbursementKeyAndIsActive(trancheKey,
						disbursement.getDisbursementkey(), 1);
				if (tranche != null) {
					logger.debug(CLASSNAME, BFLLoggerComponent.UTILITY, "Validation successful for applicationId: "
							+ applicationId + " and trancheKey: " + trancheKey);
				} else {
					logger.error(CLASSNAME, BFLLoggerComponent.UTILITY,
							"Validation failed for applicationId: " + applicationId + " and trancheKey: " + trancheKey);
					throw new VridhiIntegrationServiceException(HttpStatus.UNPROCESSABLE_ENTITY,
							new ErrorBean(HttpStatus.UNPROCESSABLE_ENTITY.name(),
									"validation failed for applicationId and trancheKey"));
				}
			} else {
				logger.error(CLASSNAME, BFLLoggerComponent.UTILITY,
						"disbursement details not found for" + applicationId);
				throw new VridhiIntegrationServiceException(HttpStatus.UNPROCESSABLE_ENTITY,
						new ErrorBean(HttpStatus.UNPROCESSABLE_ENTITY.name(),
								"disbursement details not found for" + applicationId));
			}
		} catch (VridhiIntegrationServiceException e) {
			throw e;
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.UTILITY,
					"Technical exception occured while validation applicationId and trancheKey "+applicationId+" " + e);
			throw new VridhiIntegrationServiceException(HttpStatus.UNPROCESSABLE_ENTITY,
					new ErrorBean(HttpStatus.UNPROCESSABLE_ENTITY.name(),
							"Technical exception occured while validation applicationId and trancheKey "));
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.UTILITY, "end validateApplicationAndTranche");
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
}
