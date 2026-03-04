package com.skaleup.credit.vridhi.service.impl;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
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

import com.bajaj.bfsd.security.beans.CustomDefaultHeaders;
import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.CopyOverDdeDetailsBean;
import com.skaleup.credit.vridhi.bean.DdeFieldsBean;
import com.skaleup.credit.vridhi.bean.DdeFieldsResponseBean;
import com.skaleup.credit.vridhi.bean.DdeSaveRequestBean;
import com.skaleup.credit.vridhi.bean.ErrorBean;
import com.skaleup.credit.vridhi.bean.StatusBean;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;
import com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant;
import com.skaleup.credit.vridhi.repository.MongoDBRepository;
import com.skaleup.credit.vridhi.service.DdeDetailsService;


@Service
public class DdeDetailsServiceImpl implements DdeDetailsService {

	private static final String CLASS_NAME = DdeDetailsServiceImpl.class.getSimpleName();

	@Autowired
	private BFLLoggerUtilExt logger;

	@Autowired
	private MongoDBRepository mongoDBRepository;
	
	@Autowired
	private CustomDefaultHeaders customDefaultHeaders;

	@Value("${aws.db.document.verification.dde.collection.name}")
	private String ddeCollectionName;

	@Autowired
	@Qualifier("verificationMongoTemplate")
	private MongoOperations verificationMongoTemplate;

	@Override
	@SuppressWarnings("unchecked")
	public DdeFieldsResponseBean fetchDdeDetails(String appAttrbKey, HttpHeaders headers) {
		logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE,
				"Started fetchDdeDetails() with appAttrbKey - " + appAttrbKey);
		List<DdeFieldsBean> ddeFieldsBeanList = new ArrayList<>();
		DdeFieldsResponseBean ddeFieldsResponseBean = new DdeFieldsResponseBean();
		try {

			Map<String, Object> requestParam = new HashMap<>();
			requestParam.put("appattrbkey", appAttrbKey);
			ddeFieldsBeanList = (List<DdeFieldsBean>) mongoDBRepository
					.fetchSingleObjectFromMongo(verificationMongoTemplate, requestParam, ddeCollectionName);
			ddeFieldsResponseBean.setDdeFieldsBeans(ddeFieldsBeanList);

		} catch (Exception e) {
			logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE,
					"Exception occured while fetching the fetchDdeDetails method for appAttrbKey - " + appAttrbKey
							+ ", Exception : " + e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(
					HttpStatus.INTERNAL_SERVER_ERROR.toString(),
					"Exception occured while fetching the fetchDdeDetails method for appAttrbKey - " + appAttrbKey));
		}
		logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Ending fetchDdeDetails()");

		return ddeFieldsResponseBean;
	}

	@Override
	@Transactional
	public StatusBean saveDdeDetails(DdeSaveRequestBean ddeSaveRequestBean, String appattrbkey, String action,
			HttpHeaders headers) {
		logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Started saveDdeDetails() with appattrbkey " + appattrbkey);
		StatusBean bean = new StatusBean();

		DdeFieldsBean ddeFieldsBean = null;
		try {
			ddeFieldsBean = validateSaveDdeRequestBean(ddeSaveRequestBean);
			ddeFieldsBean.setLstUpdatedDt(String.valueOf(Timestamp.from(Instant.now())));
			ddeFieldsBean.setLstUpdatedBy(String.valueOf(customDefaultHeaders.getUserKey()));
			ddeFieldsBean.setAction(action);

			ddeFieldsBean.setAppattrbkey(ddeFieldsBean.getAppattrbkey());

			mongoDBRepository.insertMongoDB(verificationMongoTemplate, ddeFieldsBean, ddeCollectionName);
			bean.setStatus(VridhiIntegrationConstant.SUCCESS);
			bean.setMessage(VridhiIntegrationConstant.DDE_FIELDS_UPLOAD);

			logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "DDE saved for appattrbkey - " + appattrbkey);

		} catch (VridhiIntegrationServiceException e) {
			throw e;
		} catch (Exception e) {
			logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE,
					"Exception occured  while saving DDE Fields for getAppattrbkey - " + appattrbkey + ", Exception : "
							+ e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"Exception occured while saving the DDE Fields for getAppattrbkey - " + appattrbkey));
		}

		logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Exiting saveDdeDetails()");
//		publishTrackApplicationEvent(verificationsManual.getProduct(),VridhiIntegrationConstant.DDE_URL, headers, VridhiIntegrationConstant.CAPTURED, customerInfo.getLan());
		return bean;

	}

	private DdeFieldsBean validateSaveDdeRequestBean(DdeSaveRequestBean ddeSaveRequestBean) {
		if (null == ddeSaveRequestBean || null == ddeSaveRequestBean.getDdeApplicationDetailsBean()
				|| null == ddeSaveRequestBean.getDdeFieldsBean()) {
			logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE, "Invalid Request Body");
			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
					new ErrorBean(HttpStatus.BAD_REQUEST.toString(), "Invalid Request Body"));
		}
		DdeFieldsBean ddeFieldsBean = ddeSaveRequestBean.getDdeFieldsBean();

//		if ((null != ddeSaveRequestBean.getDdeApplicationDetailsBean().getL3prodcode() && ddeSaveRequestBean
//				.getDdeApplicationDetailsBean().getL3prodcode().equalsIgnoreCase(VridhiIntegrationConstant.LAP))
//				&& (null == ddeFieldsBean.getDdeFields() || null == ddeFieldsBean.getDdeFields().getDdeApplicationBean()
//						|| null == ddeFieldsBean.getDdeFields().getDdeApplicationBean().getEndUse())
//				&& ddeFieldsBean.getApplicantType().equals(VridhiIntegrationConstant.APPLICANT)) {
//			logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE,
//					"End Use is mandatory for Product : " + VridhiIntegrationConstant.LAP);
//			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
//					new ErrorBean(HttpStatus.BAD_REQUEST.toString(),
//							"End Use is mandatory for Product : " + VridhiIntegrationConstant.LAP));
//		}

//		if (null != ddeSaveRequestBean.getDdeApplicationDetailsBean().getOccupationCode()
//				&& !ddeSaveRequestBean.getDdeApplicationDetailsBean().getOccupationCode()
//						.equalsIgnoreCase(VridhiIntegrationConstant.SALARIED)
//				&& (null == ddeFieldsBean.getDdeFields().getDdeBorrowersBean()
//						|| null == ddeFieldsBean.getDdeFields().getDdeBorrowersBean().getAuthorizedSignatory())) {
//			logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE,
//					"Authorized Signatory is mandatory for Occupation Code : "
//							+ ddeSaveRequestBean.getDdeApplicationDetailsBean().getOccupationCode());
//			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
//					new ErrorBean(HttpStatus.BAD_REQUEST.toString(),
//							"Authorized Signatory is mandatory for Occupation Code : "
//									+ ddeSaveRequestBean.getDdeApplicationDetailsBean().getOccupationCode()));
//		}

//		if (!ddeFieldsBean.getApplicantType().equalsIgnoreCase(VridhiIntegrationConstant.APPLICANT)
//				&& (null != ddeFieldsBean.getDdeFields().getDdeApplicationBean())) {
//			logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE, "Application Bean should be null for non-applicants");
//			throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
//					HttpStatus.BAD_REQUEST.toString(), "Application Bean should be null for non-applicants"));
//
//		}

//		if (null != ddeFieldsBean.getDdeFields().getDdeApplicationBean()
//				&& null != ddeFieldsBean.getDdeFields().getDdeApplicationBean().getTypeOfROI()
//				&& ddeFieldsBean.getDdeFields().getDdeApplicationBean().getTypeOfROI()
//						.equalsIgnoreCase(VridhiIntegrationConstant.FLOATING)) {
//			if (null != ddeFieldsBean.getDdeFields().getDdeApplicationBean().getBaseRate()) {
//				if (null == ddeFieldsBean.getDdeFields().getDdeApplicationBean().getSpread()) {
//					logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE,
//							"Spread is mandatory if roi Base Rate is entered");
//					throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST, new ErrorBean(
//							HttpStatus.BAD_REQUEST.toString(), "Spread is mandatory if roi Base Rate is entered"));
//				}
//			} else {
//				logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE, "Base rate is mandatory for roi : "
//						+ ddeFieldsBean.getDdeFields().getDdeApplicationBean().getTypeOfROI());
//				throw new VridhiIntegrationServiceException(HttpStatus.BAD_REQUEST,
//						new ErrorBean(HttpStatus.BAD_REQUEST.toString(), "Base rate is mandatory for roi : "
//								+ ddeFieldsBean.getDdeFields().getDdeApplicationBean().getTypeOfROI()));
//			}
//		}
		return ddeFieldsBean;
	}

	@Override
	public void copyOverDdeDetails(CopyOverDdeDetailsBean ddeDetailsBean, HttpHeaders headers) {
		logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE,
				"Started copyOverDdeDetails() with application id " + ddeDetailsBean.getDestinationId());
		List<DdeFieldsBean> ddeFieldsBeans = new ArrayList<DdeFieldsBean>();
		Map<String, String> map = ddeDetailsBean.getParentChildAppAttrbKey();
		List<String> integers = new ArrayList<String>();
		List<DdeFieldsBean> ddeFieldsBeansLatest = new ArrayList<DdeFieldsBean>();
		try {
			for (Map.Entry<String, String> entry : map.entrySet()) {
				integers.add(entry.getKey());
			}
			ddeFieldsBeans = mongoDBRepository.fetchMultipleObjectFromMongo(verificationMongoTemplate, integers,
					ddeCollectionName);

			if (!CollectionUtils.isEmpty(ddeFieldsBeans)) {
				for (Map.Entry<String, String> entry : map.entrySet()) {
					List<DdeFieldsBean> ddeFieldsBeansSortedList = new ArrayList<DdeFieldsBean>();
					ddeFieldsBeansSortedList = ddeFieldsBeans.stream()
							.filter(ddeFields -> ddeFields.getAppattrbkey().equalsIgnoreCase(entry.getKey()))
							.collect(Collectors.toList());

					if (!CollectionUtils.isEmpty(ddeFieldsBeansSortedList)) {
						ddeFieldsBeansLatest.add(ddeFieldsBeansSortedList.get(0));
					}
				}
			}

			List<DdeFieldsBean> copyDdeFieldsBeans = new ArrayList<DdeFieldsBean>();
			for (DdeFieldsBean bean : ddeFieldsBeansLatest) {
				DdeFieldsBean copyOverDdeBean = new DdeFieldsBean();
				copyOverDdeBean.setAppattrbkey(map.get(bean.getAppattrbkey()));
				copyOverDdeBean.setLstUpdatedDt(String.valueOf(Timestamp.from(Instant.now())));
				copyOverDdeBean.setLstUpdatedBy(String.valueOf(customDefaultHeaders.getUserKey()));
				copyOverDdeBean.setApplicantType(bean.getApplicantType());
				copyOverDdeBean.setAction(bean.getAction());
				copyOverDdeBean.setDdeFields(bean.getDdeFields());
				copyDdeFieldsBeans.add(copyOverDdeBean);
			}
			mongoDBRepository.insertMultipleMongoDB(verificationMongoTemplate, copyDdeFieldsBeans, ddeCollectionName);
		} catch (VridhiIntegrationServiceException e) {
			throw e;
		} catch (Exception e) {
			logger.error(CLASS_NAME, BFLLoggerComponent.SERVICE,
					"Exception occured  while copying DDE details for application id "
							+ ddeDetailsBean.getDestinationId() + " - Exception  " + e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.toString(),
							"Exception occured while copying DDE details for application id "
									+ ddeDetailsBean.getDestinationId()));
		}
		logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE,
				"Exiting copyOverDdeDetails() with application id " + ddeDetailsBean.getDestinationId());
	}
}
