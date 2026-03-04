package com.skaleup.credit.vridhi.publisher;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.bajaj.markets.credit.bean.EventMessage;
import com.bajaj.markets.credit.publisher.service.PublisherService;
import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtil;
import com.google.gson.Gson;

@Component
public class EventPublisher {
	
	private static final String CLASS_NAME = EventPublisher.class.getName();
	
	@Autowired
	private BFLLoggerUtil logger;
	
	@Value("${vridhi-credit-disbursement-status-queue.queue.name}")
	private String queueForPublishVridhiDisbursement;
	
	@Autowired
	private PublisherService publisherService;
	
	@Value("${user-task-queue.queue.name}")
	private String userTaskQueue;

	@Value("${applicant-customer-sync-queue.queue.name}")
	private String applicantCustomerUpdateQueue;
	
	public void publishEventToVridhiDisbursementData(EventMessage eventMessage) {
		publisherService.publishToQueue(queueForPublishVridhiDisbursement, eventMessage);
    }

	public void publishCustomerUpdateEvent(EventMessage eventMessage){
		publisherService.publishToQueue(applicantCustomerUpdateQueue, eventMessage);
	}

	public void publishEventToUserTaskQueue(Object eventRequest, String eventType, Long applicationId) {
		logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY,
				"Started publishEventToUserTaskQueue with application id " + applicationId);
		try {
			EventMessage eventMessage = new EventMessage();
			eventMessage.setEventName("user-task-queue");
			eventMessage.setEventType(eventType);
			eventMessage.setPayload(eventRequest);
			Gson gson = new Gson();
			String messageJson = gson.toJson(eventMessage);
			logger.debug(CLASS_NAME, BFLLoggerComponent.PROCESSOR,
					"Publishing message : " + messageJson + " for applicationkey: " + applicationId);
			publisherService.publishToQueue(userTaskQueue, eventMessage);
			logger.debug(CLASS_NAME, BFLLoggerComponent.UTILITY,
					"End publishEventToUserTaskQueue for application id " + applicationId);
		} catch (Exception e) {
			logger.error(CLASS_NAME, BFLLoggerComponent.UTILITY,
					"publishEventToUserTaskQueue:- error while sending message to Queue for application id "
							+ applicationId,
					e);
		}
	}
}