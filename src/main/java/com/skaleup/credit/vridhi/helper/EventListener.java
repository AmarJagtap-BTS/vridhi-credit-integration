package com.skaleup.credit.vridhi.helper;

import javax.jms.JMSException;
import javax.jms.Message;
import javax.jms.TextMessage;

import org.apache.commons.lang3.ObjectUtils;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtil;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.ColendingEventBean;
import com.skaleup.credit.vridhi.bean.EventDetails;
import com.skaleup.credit.vridhi.bean.EventMessage;
import com.skaleup.credit.vridhi.bean.EventRequest;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;
import com.skaleup.credit.vridhi.bean.colending.ApplicationData;
import com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant;
import com.skaleup.credit.vridhi.model.LmsBusinessDate;
import com.skaleup.credit.vridhi.repository.LmsBusinessDateRepository;
import com.skaleup.credit.vridhi.service.ColendingApiService;
import com.skaleup.credit.vridhi.service.LmsApiIntegrationService;
import com.skaleup.credit.vridhi.service.impl.EventDetailServiceImpl;

import java.util.HashMap;
import java.util.Map;

/**
 * @author sachinpadwal
 *
 */

@Component
public class EventListener {

	private static final String CLASSNAME = EventListener.class.getCanonicalName();

	@Autowired
	private BFLLoggerUtilExt logger;

	@Autowired
	private EventDetailServiceImpl eventDetailServiceImpl;
	
	@Autowired
	private ColendingApiService apiService;
	
	@Autowired
	private LmsBusinessDateRepository lmsBusinessDateRepository; 
	
	@Autowired
	private LmsApiIntegrationService lmsApiIntegrationService;

	private ObjectMapper mapper = new ObjectMapper();

	@JmsListener(destination = "${credit-status-queue.queue.name}", containerFactory = "getJmsListenerFactory")
	public void consumeEvent(Message message) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside consumeEvent() with message: " + message);
		try {
			EventMessage eventMessage = hanldeEvent(message, EventMessage.class);
			if (null != eventMessage) {
				EventRequest eventRequest = mapper.convertValue(eventMessage.getPayload(), EventRequest.class);
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"Inside consumeEvent() EventListener, Message mapped to EventRequest : " + eventRequest);
				message.acknowledge();
				EventDetails eventDetails = new EventDetails();
				LmsBusinessDate businessDate = lmsBusinessDateRepository
						.findByIsactive(VridhiIntegrationConstant.ISACTIVE);
				if (!ObjectUtils.isEmpty(businessDate)) {
					logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "BusinessDate: " + businessDate);
					eventDetails.setEvntBusinessDate(
							null != businessDate.getBusinessdate() ? businessDate.getBusinessdate() : null);
				}
				eventDetails.setRemarks(eventRequest.getRemarks());
				eventDetails.setTriggerSource(eventRequest.getTriggerSource());
				eventDetails.setEvntType(eventRequest.getEventType());
				eventDetails.setReferenceId(eventRequest.getReferenceId());
				eventDetailServiceImpl.saveEventData(eventDetails,eventMessage.getHeaders());
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "consumeEvent() ends: " + message);
			}
		} catch (Exception e) {
			acknowledgeMessage(message);
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "Exception occured while Consuming event: " + e);
		}
	}

	private void acknowledgeMessage(Message message) {
		try {
			message.acknowledge();
		} catch (JMSException e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Inside acknowledgeMessage method for Event Logging Listener acknowledgement failed for, Message: "
							+ message + "exception : ",
					e);
		}
	}

	private <T> T hanldeEvent(Message message, Class<T> responseType) {
		T queueRequestObj = null;
		if (message instanceof TextMessage) {
			TextMessage textMessage = ((TextMessage) message);
			try {
				String text = textMessage.getText();
				logger.debug(CLASSNAME, BFLLoggerComponent.CONTROLLER, "Converting message " + text);
				JSONObject jsonObject = new JSONObject(text);
				String msg = jsonObject.getString("Message");
				queueRequestObj = mapper.readValue(msg, responseType);
			} catch (Exception e) {
				logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
						"Exception occured while parsing response message: " + e);
			}
		}
		return queueRequestObj;
	}
	
	@JmsListener(destination = "${vridhi-credit-initiate-disbursement-queue.queue.name}", containerFactory = "getJmsListenerFactory")
	public void onMessage(Message message) {
		logger.debug(CLASSNAME, BFLLoggerComponent.UTILITY, "onMessage method Started with message : " + message);
		try {
			message.acknowledge();
			String newMessage = handleMessage(message);
			logger.debug(CLASSNAME, BFLLoggerComponent.UTILITY, "Received MSG: " + newMessage);
			processMessage(newMessage);
		}catch (VridhiIntegrationServiceException e) {
			throw e;
		} catch (JMSException e) {
			logger.error(CLASSNAME, BFLLoggerComponent.UTILITY,
					"JMS Exception occured while consuming message :" + message, e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					"JMS Exception occured while consuming message : " + message);
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.UTILITY,
					"Exception occured while calling onMessage :" + message, e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					"Exception occured while calling onMessage");
		}
	}

	public String handleMessage(Message message) throws JMSException {
		logger.debug(CLASSNAME, BFLLoggerComponent.UTILITY,
				"Got message Id inside handle message " + message.getJMSMessageID());
		if (message instanceof TextMessage) {
			TextMessage txtMessage = (TextMessage) message;
			logger.debug(CLASSNAME, BFLLoggerComponent.UTILITY, "Got text message " + txtMessage.getText());
			return txtMessage.getText();
		}
		return null;
	}

	public void processMessage(String newMessage) {
		logger.debug(CLASSNAME, BFLLoggerComponent.UTILITY,
				"processMessage method Started with message : " + newMessage);
		try {
			JSONObject jsonObject = mapStringtoJson(newMessage);
			Object payload = jsonObject.get(VridhiIntegrationConstant.PAYLOAD);
			Object disbursementPayloadObject = ((JSONObject) payload).get(VridhiIntegrationConstant.DISBURSMENT_BEAN);

			String authToken = getAuthTokenFromEvent(jsonObject);

			logger.debug(CLASSNAME, BFLLoggerComponent.UTILITY, "processMessage : Payload Extracted.");
			JSONObject jsonPayloadObject = mapStringtoJson(String.valueOf(disbursementPayloadObject));
//			JSONObject jsonHeaderObject = mapStringtoJson(String.valueOf(headersObject));
			lmsApiIntegrationService.initiateVridhiDisbursement(jsonPayloadObject, authToken);
		} catch (VridhiIntegrationServiceException e) {
			throw e;
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.UTILITY,
					"Exception occured while processing Message :" + newMessage, e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					"Exception occured while processing Message");
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.UTILITY, "processMessage method Ended.");
	}

	private static String getAuthTokenFromEvent(JSONObject jsonObject) {
		JSONObject headersObject = jsonObject.getJSONObject("headers");
		Map<String, String> headersMap = new HashMap<>();
		for (String key : headersObject.keySet()) {
			headersMap.put(key, headersObject.getString(key));
		}
		return headersMap.get("authtoken");
	}

	public JSONObject mapStringtoJson(String newMessage) {
		logger.debug(CLASSNAME, BFLLoggerComponent.UTILITY, "mapStringtoJson method Started.");
		JSONObject jsonObject = null;
		try {
			jsonObject = new JSONObject(newMessage);
			logger.debug(CLASSNAME, BFLLoggerComponent.UTILITY, "Converted to JsonObject " + jsonObject);
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.UTILITY,
					"Exception occured while mapping String to Json :" + newMessage, e);
			throw new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
					"Exception occured while mapping String to Json");
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.UTILITY, "mapStringtoJson method Ended.");
		return jsonObject;
	}
	
	@JmsListener(destination = "${vridhi-colending-queue.queue.name}", containerFactory = "getJmsListenerFactory")
	public void consumeColendingEvent(Message message) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside consumeEvent() with message: " + message);
		try {
			String messageString = handleMessage(message);
			if (null != messageString && !messageString.isBlank()) {
				EventMessage eventMessage = mapper.readValue(messageString, EventMessage.class);
				ColendingEventBean colendingEventBean = mapper.convertValue(eventMessage.getPayload(),
						ColendingEventBean.class);
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"Inside consumeEvent() EventListener, Message mapped to applicationId : "
								+ colendingEventBean.getApplicationId());
				apiService.callColendingApis(colendingEventBean.getApplicationId(), colendingEventBean.getHeaders());
				message.acknowledge();
			}
		} catch (Exception e) {
			acknowledgeMessage(message);
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "Exception occured while Consuming event: " + e);
		}
	}
}
