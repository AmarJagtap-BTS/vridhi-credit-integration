package com.skaleup.credit.vridhi.service.impl;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertThrows;
import static org.mockito.ArgumentMatchers.any;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.util.ReflectionTestUtils;

import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.DialerRequest;
import com.skaleup.credit.vridhi.bean.ResponseBean;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;
import com.skaleup.credit.vridhi.bean.dialer.CallbackDetails;
import com.skaleup.credit.vridhi.helper.ApiCallHelper;
import com.skaleup.credit.vridhi.helper.DialerInegrationUtilty;
import com.skaleup.credit.vridhi.repository.MongoDBRepository;

@ExtendWith(MockitoExtension.class)
public class DialerIntegrationServiceImplTest {

	@InjectMocks
	DialerIntegrationServiceImpl dialerIntegrationServiceImpl;

	@Mock
	private BFLLoggerUtilExt logger;

	@Mock
	private DialerInegrationUtilty dialerInegrationUtilty;

	@Mock
	private MongoDBRepository mongoDBRepository;

	@Mock
	private MongoOperations dialerMongoTemplate;

	@Mock
	private ApiCallHelper apiCallHelper;

	@BeforeEach
	public void setup() {
		ReflectionTestUtils.setField(dialerIntegrationServiceImpl, "initiateCallUrl",
				"https://api-smartflo.tatateleservices.com/v1/click_to_call");
		ReflectionTestUtils.setField(dialerIntegrationServiceImpl, "vridhiDialerCollectionName", "dialer");
		ReflectionTestUtils.setField(dialerIntegrationServiceImpl, "providersList", List.of("TATA"));

	}

//	@Test
//	public void test_initiateCall_Success() {
//		Mockito.when(dialerInegrationUtilty.generateToken()).thenReturn("test");
//		assertNotNull(dialerIntegrationServiceImpl.initiateCall(new DialerRequest().setAgentNumber("1234567890")
//				.setDestinationNumber("1234567890").setReferenceType("LeadId").setReferneceId("1234")));
//
//	}

	@Test
	public void test_initiateCall_VridhiIntegrationServiceException() {
		Mockito.when(dialerInegrationUtilty.generateToken()).thenThrow(new VridhiIntegrationServiceException());
		assertThrows(VridhiIntegrationServiceException.class,
				() -> dialerIntegrationServiceImpl.initiateCall(new DialerRequest().setAgentNumber("1234567890")
						.setDestinationNumber("1234567890").setReferenceType("LeadId").setReferneceId("1234")));
	}

	@Test
	public void test_initiateCall_Exception() {
		Mockito.when(dialerInegrationUtilty.generateToken())
				.thenThrow(new RuntimeException("Exception while parsing jason"));
		assertThrows(Exception.class,
				() -> dialerIntegrationServiceImpl.initiateCall(new DialerRequest().setAgentNumber("1234567890")
						.setDestinationNumber("1234567890").setReferenceType("LeadId").setReferneceId("1234")));
	}

	@Test
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public void test_CallBack_Success() {
		HttpHeaders httpHeaders = new HttpHeaders();
		httpHeaders.set("Authorization", "Basic RElBTEVSOkRJQUxFUkAxMjM=");
		ResponseBean response = new ResponseBean();
		response.setStatus("SUCCESS");
		Mockito.when(apiCallHelper.invokeRestEndpoint(any(), any(), any(), any(), any(), any()))
				.thenReturn(new ResponseEntity(response, HttpStatus.OK));
		dialerIntegrationServiceImpl.callBack("TATA", new CallbackDetails(), httpHeaders);
	}

	@Test
	public void test_CallBack_Missing_Autorisation() {
		assertThrows(VridhiIntegrationServiceException.class,
				() -> dialerIntegrationServiceImpl.callBack("TATA", new CallbackDetails(), new HttpHeaders()));
	}
	
	@Test
	public void test_CallBack_Invalid_Autorisation() {
		HttpHeaders httpHeaders = new HttpHeaders();
		httpHeaders.set("Authorization", "somegibberish");
		assertThrows(VridhiIntegrationServiceException.class,
				() -> dialerIntegrationServiceImpl.callBack("TATA", new CallbackDetails(), httpHeaders));
	}
	
	@Test
	public void test_CallBack_Invalid_Autorisation_Decoding_Error() {
		HttpHeaders httpHeaders = new HttpHeaders();
		httpHeaders.set("Authorization", "Basic somegibberish");
		assertThrows(VridhiIntegrationServiceException.class,
				() -> dialerIntegrationServiceImpl.callBack("TATA", new CallbackDetails(), httpHeaders));
	}
	
	@Test
	public void test_CallBack_Invalid_Autorisation_Length_Error() {
		HttpHeaders httpHeaders = new HttpHeaders();
		httpHeaders.set("Authorization", "Basic dGVzdA==");
		assertThrows(VridhiIntegrationServiceException.class,
				() -> dialerIntegrationServiceImpl.callBack("TATA", new CallbackDetails(), httpHeaders));
	}

	@Test
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public void test_CallBack_Invalid_Provider() {
		HttpHeaders httpHeaders = new HttpHeaders();
		httpHeaders.set("Authorization", "Basic RElBTEVSOkRJQUxFUkAxMjM=");
		ResponseBean response = new ResponseBean();
		response.setStatus("SUCCESS");
		Mockito.when(apiCallHelper.invokeRestEndpoint(any(), any(), any(), any(), any(), any()))
				.thenReturn(new ResponseEntity(response, HttpStatus.OK));
		assertThrows(VridhiIntegrationServiceException.class,
				() -> dialerIntegrationServiceImpl.callBack("TEST", new CallbackDetails(), httpHeaders));
	}

	@Test
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public void test_CallBack_Failed_Authentication() {
		HttpHeaders httpHeaders = new HttpHeaders();
		httpHeaders.set("Authorization", "Basic RElBTEVSOkRJQUxFUkAxMjM=");
		ResponseBean response = new ResponseBean();
		response.setStatus("FAILURE");
		Mockito.when(apiCallHelper.invokeRestEndpoint(any(), any(), any(), any(), any(), any()))
				.thenReturn(new ResponseEntity(response, HttpStatus.OK));
		assertThrows(VridhiIntegrationServiceException.class,
				() -> dialerIntegrationServiceImpl.callBack("TATA", new CallbackDetails(), httpHeaders));
	}

	@Test
	public void test_CallBack_Authentication_Exception() {
		HttpHeaders httpHeaders = new HttpHeaders();
		httpHeaders.set("Authorization", "Basic RElBTEVSOkRJQUxFUkAxMjM=");
		Mockito.when(apiCallHelper.invokeRestEndpoint(any(), any(), any(), any(), any(), any()))
				.thenThrow(new RuntimeException());
		assertThrows(VridhiIntegrationServiceException.class,
				() -> dialerIntegrationServiceImpl.callBack("TATA", new CallbackDetails(), httpHeaders));
	}

	@Test
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public void test_CallBack_SaveInMongo_Exception() {
		HttpHeaders httpHeaders = new HttpHeaders();
		httpHeaders.set("Authorization", "Basic RElBTEVSOkRJQUxFUkAxMjM=");
		ResponseBean response = new ResponseBean();
		response.setStatus("SUCCESS");
		Mockito.when(apiCallHelper.invokeRestEndpoint(any(), any(), any(), any(), any(), any()))
				.thenReturn(new ResponseEntity(response, HttpStatus.OK));
		Mockito.when(mongoDBRepository.insertMongoDB(any(), any(), any())).thenThrow(new RuntimeException());
		dialerIntegrationServiceImpl.callBack("TATA", new CallbackDetails(), httpHeaders);
	}

}
