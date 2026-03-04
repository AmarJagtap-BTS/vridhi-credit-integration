package com.skaleup.credit.vridhi.controller;

import com.skaleup.credit.vridhi.bean.*;
import com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.validation.BindingResult;

import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.google.gson.Gson;
import com.skaleup.credit.vridhi.service.LmsApiIntegrationService;
import org.springframework.validation.ObjectError;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class LmsApiControllerTest {
	
	@InjectMocks
	private LmsApisController lmsApisController;
	
	@Mock
	private BFLLoggerUtilExt logger;

	@Mock
	private LmsApiIntegrationService lmsApiIntegrationService;
	
	@Mock
	private HttpHeaders httpHeaders;
	
	private MockMvc mockMvc;
	
	private Gson gson = new Gson();
	
	@BeforeEach
	public void setup() {
		MockitoAnnotations.openMocks(this);
		mockMvc = MockMvcBuilders.standaloneSetup(lmsApisController)
				.setControllerAdvice(VridhiIntegrationControllerAdvice.class)
				.build();
	}

	@Mock
	BindingResult bindingResult;
	
	@Test
	public void saveNewLoanDetailsTest() {
		lmsApisController.saveNewLoanDetails(new ApplicationInformationBean(), bindingResult,"1234", httpHeaders);
	}
	
	@Test
	public void fetchRepaymentScheduleTest() {
		lmsApisController.fetchRepaymentSchedule(new RepaymentScheduleRequestBean(), bindingResult, "1234",httpHeaders);
	}
	
	@Test
	public void saveChargeCreationDetailsTest() {
		lmsApisController.saveChargeCreationDetails(new ChargeCreationRequestBean(), bindingResult, 1L,httpHeaders);
	}
	
	@Test
	public void fetchRpsDetailsTest() {
		lmsApisController.fetchRpsDetails(new RpsRequestBean(), bindingResult, 1L,"ELIGIBILTY",httpHeaders);
	}

	@Test
	public void saveImdMakerTest() {
		lmsApisController.saveImdMaker(new ImdMakerRequestbean(), bindingResult, 1L,httpHeaders);
	}
	
	

	@Test
	public void customerSwapTest() {
		lmsApisController.customerSwap(new CustomerSwapRequestBean(), bindingResult, "1234",httpHeaders);
	}

	@Test
	public void customerSwapTest_BindingError() {
		List<ObjectError> fieldErrors = new ArrayList<>();
		String[] codes = { VridhiIntegrationConstant.NOT_NULL, VridhiIntegrationConstant.NOT_EMPTY, "pqr" };
		ObjectError objectError = new ObjectError("abc", codes, null, "xyz");
		fieldErrors.add(objectError);
		BindingResult bindingResult = Mockito.mock(BindingResult.class);
		Mockito.when(bindingResult.hasFieldErrors()).thenReturn(true);
		Mockito.when(bindingResult.getAllErrors()).thenReturn(fieldErrors);
		assertThrows(VridhiIntegrationServiceException.class, () -> {
			lmsApisController.customerSwap(null, bindingResult, "1234", httpHeaders);
		});
	}

	@Test
	public void getCustomerDetailsTest() {
		lmsApisController.getCustomerDetails(new CustomerDetailsRequestBean(), bindingResult, "1234",httpHeaders);
	}

	@Test
	public void getCustomerDetailsTest_BindingError() {
		List<ObjectError> fieldErrors = new ArrayList<>();
		String[] codes = { VridhiIntegrationConstant.NOT_NULL, VridhiIntegrationConstant.NOT_EMPTY, "pqr" };
		ObjectError objectError = new ObjectError("abc", codes, null, "xyz");
		fieldErrors.add(objectError);
		BindingResult bindingResult = Mockito.mock(BindingResult.class);
		Mockito.when(bindingResult.hasFieldErrors()).thenReturn(true);
		Mockito.when(bindingResult.getAllErrors()).thenReturn(fieldErrors);
		assertThrows(VridhiIntegrationServiceException.class, () -> {
			lmsApisController.getCustomerDetails(null, bindingResult, "1234", httpHeaders);
		});
	}
	
	@Test
	public void deleteIMDMakerTest() {
		lmsApisController.cancelIMD(new ReceiptCancellationRequestBean(), bindingResult, 1L, httpHeaders);
	}

	@Test
	public void deleteIMDMakerTest_BindingError() {
		List<ObjectError> fieldErrors = new ArrayList<>();
		String[] codes = { VridhiIntegrationConstant.NOT_NULL, VridhiIntegrationConstant.NOT_EMPTY, "pqr" };
		ObjectError objectError = new ObjectError("abc", codes, null, "xyz");
		fieldErrors.add(objectError);
		BindingResult bindingResult = Mockito.mock(BindingResult.class);
		Mockito.when(bindingResult.hasFieldErrors()).thenReturn(true);
		Mockito.when(bindingResult.getAllErrors()).thenReturn(fieldErrors);
		assertThrows(VridhiIntegrationServiceException.class, () -> {
			lmsApisController.cancelIMD(new ReceiptCancellationRequestBean(), bindingResult, 1L, httpHeaders);
		});
	}
	
	@Test
	public void postDisbursmentEditTest() {
		List<ObjectError> fieldErrors = new ArrayList<>();
		String[] codes = { VridhiIntegrationConstant.NOT_NULL, VridhiIntegrationConstant.NOT_EMPTY, "pqr" };
		ObjectError objectError = new ObjectError("abc", codes, null, "xyz");
		fieldErrors.add(objectError);
		BindingResult bindingResult = Mockito.mock(BindingResult.class);
		Mockito.when(bindingResult.hasFieldErrors()).thenReturn(true);
		Mockito.when(bindingResult.getAllErrors()).thenReturn(fieldErrors);
		assertThrows(VridhiIntegrationServiceException.class, () -> {
			lmsApisController.postDisbursmentEdit(new PdeRequest(), bindingResult, 1L, httpHeaders);
		});
	}
	
	
	@Test
	public void fetchPaymentHistoryTest() {
		lmsApisController.fetchPaymentHistory(new PaymentHistoryRequestBean(), bindingResult, 1L, httpHeaders);
	}

	@Test
	public void fetchPaymentHistoryError() {
		List<ObjectError> fieldErrors = new ArrayList<>();
		String[] codes = { VridhiIntegrationConstant.NOT_NULL, VridhiIntegrationConstant.NOT_EMPTY, "pqr" };
		ObjectError objectError = new ObjectError("abc", codes, null, "xyz");
		fieldErrors.add(objectError);
		BindingResult bindingResult = Mockito.mock(BindingResult.class);
		Mockito.when(bindingResult.hasFieldErrors()).thenReturn(true);
		Mockito.when(bindingResult.getAllErrors()).thenReturn(fieldErrors);
		assertThrows(VridhiIntegrationServiceException.class, () -> {
			lmsApisController.fetchPaymentHistory(new PaymentHistoryRequestBean(), bindingResult, 1L, httpHeaders);
		});
	}
	
	

//	@Test
//	public void getFinancialHealthError() {
//		
//		assertThrows(VridhiIntegrationServiceException.class, () -> {
//			lmsApisController.getFinancialHealth(1L, new FinancialHealthRequestBean(),httpHeaders);
//		});
//	}
//	
	@Test
	public void getFinancialHealthTest() {
		lmsApisController.getFinancialHealthDetails(new FinancialHealthRequestBean(),httpHeaders);
	}
	
	
	@Test
	public void fetchGetEMIDetailsTest() {
		lmsApisController.fetchGetEMIDetails(new GetEmiRequestBean(), bindingResult, 1L, httpHeaders);
	}

	@Test
	public void fetchGetEMIDetailsError() {
		List<ObjectError> fieldErrors = new ArrayList<>();
		String[] codes = { VridhiIntegrationConstant.NOT_NULL, VridhiIntegrationConstant.NOT_EMPTY, "pqr" };
		ObjectError objectError = new ObjectError("abc", codes, null, "xyz");
		fieldErrors.add(objectError);
		BindingResult bindingResult = Mockito.mock(BindingResult.class);
		Mockito.when(bindingResult.hasFieldErrors()).thenReturn(true);
		Mockito.when(bindingResult.getAllErrors()).thenReturn(fieldErrors);
		assertThrows(VridhiIntegrationServiceException.class, () -> {
			lmsApisController.fetchGetEMIDetails(new GetEmiRequestBean(), bindingResult, 1L, httpHeaders);
		});
	}
	
	@Test
	void testNachGeneration() throws Exception {
		mockMvc.perform(post("/v1/vridhiintegration/applications/{applicationid}/nachgeneration", "123")
				.contentType(MediaType.APPLICATION_JSON)
				.content(prepareRequestJson(new NachGenerationRequestBean())))
		.andExpect(status().isCreated());
	}

	private String prepareRequestJson(Object request) {
		return gson.toJson(request);
	}
	
}
