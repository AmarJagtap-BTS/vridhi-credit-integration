package com.skaleup.credit.vridhi.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.json.simple.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.CoLendingMongoBean;
import com.skaleup.credit.vridhi.bean.DdeFieldsBean;
import com.skaleup.credit.vridhi.bean.ErrorBean;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;
import com.skaleup.credit.vridhi.bean.ExternalApiMongodata;
import com.skaleup.credit.vridhi.bean.LoanParameter;
import com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant;


@Component
public class MongoDBRepository {

	@Autowired
	BFLLoggerUtilExt logger;

	private static final String CLASS_NAME = MongoDBRepository.class.getName();
	
	public Object insertMongoDB(MongoOperations mongoTemplate, Object obj, String collectionName) {
		try {
			return mongoTemplate.save(obj, collectionName);
		} catch (Exception ex) {
			logger.error(CLASS_NAME, BFLLoggerComponent.REPOSITORY,
					"Mongo DB Insertion failed in collection: " + collectionName, ex);
			throw new VridhiIntegrationServiceException(HttpStatus.EXPECTATION_FAILED,
					"Failed to update/save requested data");
		}
		
	}
	
	public Object updateDocumentDB(MongoOperations mongoTemplate, Object obj, String collectionName, String id) {
		try {
			Query query = new Query();
			query.addCriteria(Criteria.where("_id").is(id));
			return mongoTemplate.findAndReplace(query, obj, collectionName);
		} catch (Exception ex) {
			logger.error(CLASS_NAME, BFLLoggerComponent.REPOSITORY,
					"Failed to update/save for requested data in MongoDB");
			throw new VridhiIntegrationServiceException(HttpStatus.EXPECTATION_FAILED,
					"Failed to update/save requested data");
		}
	}

	public List<Object> fetchObject(MongoOperations mongoTemplate, Long key, String collectionName) {
		Query query = new Query();
		query.addCriteria(Criteria.where("_id").is(key));
		try {
			return mongoTemplate.find(query, Object.class, collectionName);
		} catch (Exception e) {
			logger.error(CLASS_NAME, BFLLoggerComponent.REPOSITORY,
					"Mongo DB Fetch failed in collection: " + collectionName + " for document id " + key, e);
			throw new VridhiIntegrationServiceException(HttpStatus.EXPECTATION_FAILED,
					"Failed to fetch for requested data");
		}
	}

	public Object fetchObjectByApplicationId(MongoOperations mongoTemplate, String applicationId,
			String collectionName) {
		Query query = new Query();
		query.addCriteria(Criteria.where(VridhiIntegrationConstant.APPLICATION_ID).is(applicationId));
		Object reports = null;
		try {
			reports = mongoTemplate.find(query, Object.class, collectionName);
		} catch (Exception e) {
			logger.error(CLASS_NAME, BFLLoggerComponent.REPOSITORY,
					"Mongo DB Fetch failed in collection: " + collectionName + " for query " + query, e);
			throw new VridhiIntegrationServiceException(HttpStatus.EXPECTATION_FAILED,
					"Failed to fetch for requested data from MongoDB collectionName : " + collectionName
							+ " exception : " + e);
		}
		return reports;
	}

	public Object fetchSingleObjectFromMongo(MongoOperations mongoTemplate, Map<String, Object> requestParam,
			String collectionName) {
		logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE,
				"Inside fetchObjectFromMongo() - requestParam : " + requestParam.toString());

		Query query = new Query();
		Criteria criteria = new Criteria();
		List<Criteria> expressionlist = new ArrayList<>();
		requestParam.forEach((key, value) -> {
			Criteria expression = new Criteria();
			expression.and(key).is(value);
			expressionlist.add(expression);
		});
		query.limit(1);
		query.with(Sort.by(Sort.Direction.DESC, "_id"));
		query.addCriteria(criteria.andOperator(expressionlist.toArray(new Criteria[expressionlist.size()])));
		Object mongoDetails = null;
		try {
			mongoDetails = mongoTemplate.find(query, Object.class, collectionName);
		} catch (Exception e) {
			logger.error(CLASS_NAME, BFLLoggerComponent.REPOSITORY,
					"Exception occured while fetching objects from Mongo DB - collection : " + collectionName
							+ " for query : " + query,
					e);
			throw new VridhiIntegrationServiceException(HttpStatus.EXPECTATION_FAILED,
					"Exception occured while fetching objects from Mongo DB - collection : " + collectionName
							+ " for query : " + query + e);
		}

		logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE,
				"Returning from fetchObjectFromMongo() - details : " + mongoDetails.toString());
		return mongoDetails;
	}
	
	public List<ExternalApiMongodata> fetchObjectByApplicationIdAndLosIdentifierAndLmsApiName(MongoOperations mongoTemplate, String applicationId,
			String lmsApiName, String losIdentifier, String collectionName) {
		logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE,
				"Start fetchObjectByApplicationIdAndLosIdentifierAndLmsApiName() for applicationId :" + applicationId + ", apiName : "
						+ lmsApiName);
		Query query = new Query();
		List<ExternalApiMongodata> details = null;
		List<Criteria> criterias = new ArrayList<>();
		try {
			criterias.add(Criteria.where(VridhiIntegrationConstant.APPLICATION_ID).is(applicationId));
			criterias.add(Criteria.where(VridhiIntegrationConstant.API_NAME).is(lmsApiName));// you can add all your fields here as above
			criterias.add(Criteria.where(VridhiIntegrationConstant.LOS_IDENTIFIER).is(losIdentifier));
			query.addCriteria(new Criteria().andOperator(criterias.toArray(new Criteria[criterias.size()])));
//			query = new Query(Criteria.where(VridhiIntegrationConstant.APPLICATION_ID).is(applicationId)
//					.andOperator(Criteria.where(VridhiIntegrationConstant.API_NAME).is(lmsApiName))
//					.andOperator(Criteria.where(VridhiIntegrationConstant.LOS_INDENTIFIER).is(losIdentifier)));
			details = mongoTemplate.find(query, ExternalApiMongodata.class, collectionName);
		} catch (Exception e) {
			logger.error(CLASS_NAME, BFLLoggerComponent.REPOSITORY,
					"fetchObjectByApplicationIdAndLmsApiName() - Mongo DB Fetch failed in collection: " + collectionName
							+ " for query " + query + " and applicationId :" + applicationId,
					e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(
					HttpStatus.INTERNAL_SERVER_ERROR.toString(),
					"fetchObjectByApplicationIdAndLosIdentifierAndLmsApiName() - Failed to fetch for requested data from MongoDB for LMS API, applicationId : "
							+ applicationId + ", apiName : " + lmsApiName + ", LosIdentifier : " + losIdentifier
							+ ", collectionName : " + collectionName + " exception : " + e.getMessage()));
		}
		logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE,
				"End fetchObjectByApplicationIdAndLosIdentifierAndLmsApiName() for applicationId :" + applicationId);
		return details;
	}
	
	public List<CoLendingMongoBean> fetchObjectByApplicationIdAndLosIdentifierAndApiName(MongoOperations mongoTemplate, String applicationId,
			String apiName, String collectionName) {
		logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE,
				"Start fetchObjectByApplicationIdAndLosIdentifierAndLmsApiName() for applicationId :" + applicationId + ", apiName : "
						+ apiName);
		Query query = new Query();
		List<CoLendingMongoBean> details = null;
		List<Criteria> criterias = new ArrayList<>();
		try {
			criterias.add(Criteria.where(VridhiIntegrationConstant.APPLICATION_ID).is(applicationId));
			criterias.add(Criteria.where(VridhiIntegrationConstant.API_NAME).is(apiName));// you can add all your fields here as above
			query.addCriteria(new Criteria().andOperator(criterias.toArray(new Criteria[criterias.size()])));
			details = mongoTemplate.find(query, CoLendingMongoBean.class, collectionName);
		} catch (Exception e) {
			logger.error(CLASS_NAME, BFLLoggerComponent.REPOSITORY,
					"fetchObjectByApplicationIdAndLmsApiName() - Mongo DB Fetch failed in collection: " + collectionName
							+ " for query " + query + " and applicationId :" + applicationId,
					e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean(
					HttpStatus.INTERNAL_SERVER_ERROR.toString(),
					"fetchObjectByApplicationIdAndLosIdentifierAndLmsApiName() - Failed to fetch for requested data from MongoDB for LMS API, applicationId : "
							+ applicationId + ", apiName : " + apiName + ", LosIdentifier : "
							+ ", collectionName : " + collectionName + " exception : " + e.getMessage()));
		}
		logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE,
				"End fetchObjectByApplicationIdAndLosIdentifierAndLmsApiName() for applicationId :" + applicationId);
		return details;
	}
	
	public List<ExternalApiMongodata> fetchObjectByApplicationIdAndLmsApiName(MongoOperations mongoTemplate, String applicationId,
			String lmsApiName, String collectionName) {
		logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE,
				"Start fetchObjectByApplicationIdAndLmsApiName() for applicationId :" + applicationId + ", apiName : "
						+ lmsApiName);
		Query query = new Query();
		List<ExternalApiMongodata> details = null;
		try {
			query = new Query(Criteria.where(VridhiIntegrationConstant.APPLICATION_ID).is(applicationId)
					.andOperator(Criteria.where(VridhiIntegrationConstant.API_NAME).is(lmsApiName)));
			details = mongoTemplate.find(query, ExternalApiMongodata.class, collectionName);
		} catch (Exception e) {
			logger.error(CLASS_NAME, BFLLoggerComponent.REPOSITORY,
					"fetchObjectByApplicationIdAndLmsApiName() - Mongo DB Fetch failed in collection: " + collectionName
							+ " for query " + query + " and applicationId :" + applicationId,
					e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					"fetchObjectByApplicationIdAndLmsApiName() - Failed to fetch for requested data from MongoDB for LMS API, applicationId : "
							+ applicationId + ", apiName : " + lmsApiName + ", collectionName : " + collectionName
							+ " exception : " + e.getMessage());
		}
		logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE,
				"End fetchObjectByApplicationIdAndLmsApiName() for applicationId :" + applicationId);
		return details;
	}
	
	public List<DdeFieldsBean> fetchMultipleObjectFromMongo(MongoOperations mongoTemplate, List<String> appAttrbKeyList,
			String collectionName) {
		logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Inside fetchMultipleObjectFromMongo(): ");
		Query query = new Query();
		query = new Query(Criteria.where("appattrbkey").in(appAttrbKeyList));
		query.with(Sort.by(Sort.Direction.DESC, "_id"));
		List<DdeFieldsBean> responseBeansList = new ArrayList<DdeFieldsBean>();
		try {
			responseBeansList = mongoTemplate.find(query, DdeFieldsBean.class, collectionName);
		} catch (Exception e) {
			logger.error(CLASS_NAME, BFLLoggerComponent.REPOSITORY,
					"Exception occured while fetching objects from Mongo DB - collection : " + collectionName
							+ " for query : " + query,
					e);
			throw new VridhiIntegrationServiceException(HttpStatus.EXPECTATION_FAILED,
					"Exception occured while fetching objects from Mongo DB - collection : " + collectionName
							+ " for query : " + query + e);
		}

		logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Returning from fetchMultipleObjectFromMongo(): ");
		return responseBeansList;
	}

	public Object insertMultipleMongoDB(MongoOperations mongoTemplate, List<DdeFieldsBean> obj, String collectionName) {
		logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE, "Inside insertMultipleMongoDB(): ");
		try {
			return mongoTemplate.insert(obj, collectionName);
		} catch (Exception ex) {
			logger.error(CLASS_NAME, BFLLoggerComponent.REPOSITORY,
					"Mongo DB Insertion failed in collection: " + collectionName, ex);
			throw new VridhiIntegrationServiceException(HttpStatus.EXPECTATION_FAILED,
					"Failed to update/save requested data");
		}
	}
	
//	public List<LoanParameter> fetchObjectByKey(MongoOperations mongoTemplate, String key, String value
//			) {
//		Query query = new Query();
//		query.addCriteria(Criteria.where(key).is(value));
//		try {
//			return mongoTemplate.find(query, Object.class, "loan");
//		} catch (Exception e) {
//			logger.error(CLASS_NAME, BFLLoggerComponent.REPOSITORY, "Failed to fetch for requested data from MongoDB");
//			throw new VridhiIntegrationServiceException(HttpStatus.EXPECTATION_FAILED,
//					"Failed to update/save requested data");
//		}
//	}
	
	public List<LoanParameter> fetchObjectFromPdeByApplicationId(
			MongoOperations mongoTemplate, String applicationId, String collectionName) {
		logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE,
				"Start fetchObjectFromPdeByApplicationId() for applicationId :" + applicationId);
		Query query = new Query();
		List<LoanParameter> details = null;
		try {
			query = new Query(Criteria.where("applicationId").in(applicationId));
			query.with(Sort.by(Sort.Direction.DESC, "_id"));
			details = mongoTemplate.find(query, LoanParameter.class, collectionName);
		} catch (Exception e) {
			logger.error(CLASS_NAME, BFLLoggerComponent.REPOSITORY, "Mongo DB Fetch failed in collection: "
					+ collectionName + " for query " + query + " and applicationId :" + applicationId, e);
			logger.error(CLASS_NAME, BFLLoggerComponent.REPOSITORY, "Failed to fetch for requested data from MongoDB");
			throw new VridhiIntegrationServiceException(HttpStatus.EXPECTATION_FAILED,
					"Failed to update/save requested data");
		}
		logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE,
				"End fetchObjectFromPdeByApplicationId() for applicationId :" + applicationId);
		return details;
	}
	
	public List<JSONObject> fetchObjectByDDE(MongoOperations mongoTemplate, String key, String value,
			String collectionName) {
		Query query = new Query();
		query.addCriteria(Criteria.where("applicantType").is("1"));
		query.addCriteria(Criteria.where(key).is(value));
		query = query.addCriteria(Criteria.where("ddeFields.ddeApplicationBean.schemeType").ne(null));
		query.with(Sort.by(Sort.Direction.DESC, "_id"));
		try {
			return mongoTemplate.find(query, JSONObject.class, collectionName);
		} catch (Exception e) {
			logger.error(CLASS_NAME, BFLLoggerComponent.REPOSITORY, "Failed to fetch for requested data from MongoDB");
			throw new VridhiIntegrationServiceException(HttpStatus.EXPECTATION_FAILED,
					"Failed to fetch requested data");
		}
	}
	
	public List<ExternalApiMongodata> fetchImdObjectByApplicationIdAndReceiptNo(MongoOperations mongoTemplate,
			String applicationId, String receiptNumber, String collectionName) {
		logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE,
				"Start fetchObjectByApplicationIdAndLmsApiName() for applicationId :" + applicationId + ", receipt : "
						+ receiptNumber);
		Query query = new Query();
		List<ExternalApiMongodata> details = null;
		List<Criteria> criterias = new ArrayList<>();
		try {
			criterias.add(Criteria.where(VridhiIntegrationConstant.APPLICATION_ID).is(applicationId));
			criterias.add(
					Criteria.where(VridhiIntegrationConstant.API_NAME).is(VridhiIntegrationConstant.IMD_MAKER_API));
			criterias.add(Criteria.where("request.BASICINFO.RECEIPT_NO").is(receiptNumber));
			criterias.add(Criteria.where("response.STATUS").is("S"));
			query.addCriteria(new Criteria().andOperator(criterias.toArray(new Criteria[criterias.size()])));
			details = mongoTemplate.find(query, ExternalApiMongodata.class, collectionName);
		} catch (Exception e) {
			logger.error(CLASS_NAME, BFLLoggerComponent.REPOSITORY,
					"fetchObjectByApplicationIdAndLmsApiName() - Mongo DB Fetch failed in collection: " + collectionName
							+ " for query " + query + " and applicationId :" + applicationId,
					e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					"fetchObjectByApplicationIdAndLmsApiName() - Failed to fetch for requested data from MongoDB for LMS API, applicationId : "
							+ applicationId + ", receipt : " + receiptNumber + ", collectionName : " + collectionName
							+ " exception : " + e.getMessage());
		}
		logger.debug(CLASS_NAME, BFLLoggerComponent.SERVICE,
				"End fetchObjectByApplicationIdAndLmsApiName() for applicationId :" + applicationId);
		return details;
	}
}
