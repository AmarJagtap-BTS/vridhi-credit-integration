/**
 * 
 */
package com.skaleup.credit.vridhi.service.impl;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.skaleup.credit.vridhi.service.EventDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.EventDetails;
import com.skaleup.credit.vridhi.bean.EventDetailsResponse;
import com.skaleup.credit.vridhi.model.EventDetail;
import com.skaleup.credit.vridhi.repository.EventDetailRepository;

/**
 * @author sachinpadwal
 *
 */
@Service
public class EventDetailServiceImpl implements EventDetailsService {

	@Autowired
	private EventDetailRepository eventDetailRepository;

	@Autowired
	BFLLoggerUtilExt logger;
	
	private static final String CLASSNAME = EventDetailServiceImpl.class.getSimpleName();

	public void saveEventData(EventDetails request,Map<String, String> headers) {
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside saveEventData() with request: " + request);
		try {
			if (null != request) {
				EventDetail detail = new EventDetail();
				detail.setEvntBusinessDate(request.getEvntBusinessDate());
				detail.setReferenceId(request.getReferenceId());
				detail.setEvntType(request.getEvntType());
				detail.setIsActive(1);
				detail.setCreatedDt(new Timestamp(System.currentTimeMillis()));
				detail.setRemark(request.getRemarks());
				detail.setTriggerSource(request.getTriggerSource());
				detail.setCreatedBy(headers.get("userrolekey"));
				eventDetailRepository.saveAndFlush(detail);
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
						"saveEventData() ends for: " + request.getReferenceId());
			} else {
				logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "No message recieved");
			}
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE, "Exception occured while saving meesage: " + e);
		}

	}

	/**
	 * Method to fetch the applications status from event listener table
	 */
	@Override
	public EventDetailsResponse getApplicationStatus(Long applicationid) {
		EventDetailsResponse detailsResponse = new EventDetailsResponse();
		List<EventDetail> eventDetails = new ArrayList<>();
		List<EventDetails> detailsList = new ArrayList<>();
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE, "Inside getEventData() with request: " + applicationid);
		try {

			eventDetails = eventDetailRepository.findByReferenceIdAndIsActive(applicationid.toString(), 1);
			for (EventDetail e : eventDetails) {
				EventDetails details = new EventDetails();
				details.setEvntType(e.getEvntType());
				details.setRemarks(e.getRemark());
				details.setReferenceId(e.getReferenceId());
				details.setTriggerSource(e.getTriggerSource());
				details.setEvntBusinessDate(e.getEvntBusinessDate());
				details.setCreateddt(e.getCreatedDt());
				detailsList.add(details);
			}
			detailsResponse.setEventDetails(detailsList);
		} catch (Exception e) {
			logger.error(CLASSNAME, BFLLoggerComponent.SERVICE,
					"Exception occured while saving meesage:" + e + applicationid);
		}
		logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,
				"Outside getEventData() with request: " + detailsResponse + "and applicationID" + applicationid);
		return detailsResponse;

	}
}
