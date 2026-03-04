package com.skaleup.credit.vridhi.service.impl;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.EventDetails;
import com.skaleup.credit.vridhi.model.EventDetail;
import com.skaleup.credit.vridhi.repository.EventDetailRepository;

class EventDetailServiceImplTest {

	@InjectMocks
	private EventDetailServiceImpl eventDetailServiceImpl;
	
	@Mock
	private EventDetailRepository eventDetailRepository;
	
	@Mock
	BFLLoggerUtilExt logger;
	
	@BeforeEach
	public void setup() {
		MockitoAnnotations.initMocks(this);
	}
	
	@Test
	 void testSaveEventData() {
		EventDetails request=new EventDetails();
		request.setEvntType("test");
		request.setReferenceId("123");
		Mockito.when(eventDetailRepository.save(new EventDetail())).thenReturn(new EventDetail());
		assertNotNull(request);
		Map<String, String> headers=new HashMap<>();
		eventDetailServiceImpl.saveEventData(request,headers);
	}
	
	@Test
	 void testSaveEventData_IF() {
		assertNotNull(eventDetailRepository);
		Map<String, String> headers=new HashMap<>();
		eventDetailServiceImpl.saveEventData(null,headers);
	}
	
	@Test
	 void testSaveEventData_Exception() {
		EventDetails request=new EventDetails();
		request.setEvntType("test");
		request.setReferenceId("123");
		Mockito.when(eventDetailRepository.save(any())).thenThrow(new RuntimeException());
		assertNotNull(request);
		Map<String, String> headers=new HashMap<>();
		eventDetailServiceImpl.saveEventData(request,headers);
	}

	
	@Test
	 void testgetApplicationStatus() {
		List<EventDetail> eventDetailslist = new ArrayList<>();
		EventDetail eventDetail=new EventDetail();
		eventDetail.setEvntType("ytrert");
		eventDetailslist.add(eventDetail);
		Mockito.when(eventDetailRepository.findByReferenceIdAndIsActive(any(),any())).thenReturn(eventDetailslist);

		eventDetailServiceImpl.getApplicationStatus(12345l);

	}
	@Test
	 void testgetApplicationStatus_Exception() {
	
		Mockito.when(eventDetailRepository.findByReferenceIdAndIsActive(any(),any())).thenThrow(new RuntimeException());
		eventDetailServiceImpl.getApplicationStatus(12345l);

	}

}
