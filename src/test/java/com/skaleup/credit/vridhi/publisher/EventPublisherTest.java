package com.skaleup.credit.vridhi.publisher;

import static org.junit.Assert.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import com.bajaj.markets.credit.bean.EventMessage;
import com.bajaj.markets.credit.publisher.service.PublisherService;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtil;
import com.skaleup.credit.vridhi.bean.QueueMgmtCompltTaskReqBean;

@ExtendWith(MockitoExtension.class)
class EventPublisherTest {

	@InjectMocks
	private EventPublisher eventPublisher;

	@Mock
	private BFLLoggerUtil logger;

	@Mock
	private PublisherService publisherService;;

	@BeforeEach
	public void init() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void publishEventToAmbitDisbursementDataTest_Success() {
		Mockito.doNothing().when(publisherService).publishToQueue(any(), any());
		eventPublisher.publishEventToVridhiDisbursementData(new EventMessage());
	}

	@Test
	void testPublishCustomerUpdateEvent(){
		Mockito.doNothing().when(publisherService).publishToQueue(any(), any());
		eventPublisher.publishCustomerUpdateEvent(new EventMessage());
	}

	@Test
	void testPublishEventToUserTaskQueue() {
		doNothing().when(publisherService).publishToQueue(any(), any());
		eventPublisher.publishEventToUserTaskQueue(new QueueMgmtCompltTaskReqBean(), "test", 123l);
		verify(publisherService, times(1)).publishToQueue(any(), any());
	}

	@Test
	void testPublishEventToUserTaskQueueException() {
		QueueMgmtCompltTaskReqBean bean = new QueueMgmtCompltTaskReqBean();
		doThrow(new NullPointerException()).when(publisherService).publishToQueue(any(), any());
		eventPublisher.publishEventToUserTaskQueue(bean, "test", null);
		assertNotNull(bean);
	}
}
