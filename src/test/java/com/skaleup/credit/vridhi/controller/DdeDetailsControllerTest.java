package com.skaleup.credit.vridhi.controller;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpHeaders;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;

import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.CopyOverDdeDetailsBean;
import com.skaleup.credit.vridhi.bean.StatusBean;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;
import com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant;
import com.skaleup.credit.vridhi.service.DdeDetailsService;
@ExtendWith(MockitoExtension.class)
public class DdeDetailsControllerTest {

	@InjectMocks
	DdeDetailsController ddeDetailsController;

	@Mock
	DdeDetailsService ddeDetailsService;
	
	@Mock
	private BFLLoggerUtilExt logger;

	private MockMvc mockMvc;

	@Mock
	private HttpHeaders headers;

	@SuppressWarnings("deprecation")
	@BeforeEach
	public void setup() {
		MockitoAnnotations.initMocks(this);
		mockMvc = MockMvcBuilders.standaloneSetup(ddeDetailsController)
				.setControllerAdvice(VridhiIntegrationControllerAdvice.class).build();
	}

	@Test
	public void fetchDdeDetails() {
		ddeDetailsController.fetchDdeDetails("123", headers);
	}

	@Test
	public void saveDdeDetailsTest() {
		StatusBean statusBean = new StatusBean();
		BindingResult bindingResult = Mockito.mock(BindingResult.class);
		Mockito.when(ddeDetailsService.saveDdeDetails(Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any()))
				.thenReturn(statusBean);
		ddeDetailsController.saveDdeDetails("123", VridhiIntegrationConstant.SAVE, null, bindingResult, headers);
	}

	@Test
	public void saveDdeDetailsTest_Exception() {
		StatusBean statusBean = new StatusBean();
		BindingResult bindingResult = Mockito.mock(BindingResult.class);
		assertThrows(VridhiIntegrationServiceException.class, () -> {
			ddeDetailsController.saveDdeDetails("123", "xyz", null, bindingResult, headers);
		});
	}

	@Test
	public void saveDdeDetailsTest_BindingError_Submit() {
		StatusBean statusBean = new StatusBean();
		List<ObjectError> fieldErrors = new ArrayList<>();
		String[] codes = { VridhiIntegrationConstant.NOT_NULL, VridhiIntegrationConstant.NOT_EMPTY, "pqr" };
		ObjectError objectError = new ObjectError("abc", codes, null, "xyz");
		fieldErrors.add(objectError);
		BindingResult bindingResult = Mockito.mock(BindingResult.class);
		Mockito.when(bindingResult.hasFieldErrors()).thenReturn(true);
		Mockito.when(bindingResult.getAllErrors()).thenReturn(fieldErrors);
		assertThrows(VridhiIntegrationServiceException.class, () -> {
			ddeDetailsController.saveDdeDetails("123", VridhiIntegrationConstant.SUBMIT, null, bindingResult, headers);
		});
	}

	@Test
	public void saveDdeDetailsTest_BindingError_Save() {
		StatusBean statusBean = new StatusBean();
		List<ObjectError> fieldErrors = new ArrayList<>();
		String[] codes = { VridhiIntegrationConstant.NOT_NULL, VridhiIntegrationConstant.NOT_EMPTY, "pqr" };
		ObjectError objectError = new ObjectError("abc", codes, null, "xyz");
		fieldErrors.add(objectError);
		BindingResult bindingResult = Mockito.mock(BindingResult.class);
		Mockito.when(bindingResult.hasFieldErrors()).thenReturn(true);
		Mockito.when(bindingResult.getAllErrors()).thenReturn(fieldErrors);
		assertThrows(VridhiIntegrationServiceException.class, () -> {
			ddeDetailsController.saveDdeDetails("123", VridhiIntegrationConstant.SAVE, null, bindingResult, headers);
		});
	}

	@Test
	public void copyOverDdeDetailsTest() {
		CopyOverDdeDetailsBean ddeDetailsBean = new CopyOverDdeDetailsBean();
		ddeDetailsBean.setDestinationId("123");
		ddeDetailsController.copyOverDdeDetails(ddeDetailsBean, null, headers);
	}
}
