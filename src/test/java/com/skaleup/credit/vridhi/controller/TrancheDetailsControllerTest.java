package com.skaleup.credit.vridhi.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.DisbursementDetails;
import com.skaleup.credit.vridhi.bean.ErrorBean;
import com.skaleup.credit.vridhi.bean.StatusDetails;
import com.skaleup.credit.vridhi.bean.TrancheDetails;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;
import com.skaleup.credit.vridhi.helper.VridhiCreditIntegrationUtility;
import com.skaleup.credit.vridhi.service.impl.TrancheDetailsServiceImpl;

@ExtendWith(MockitoExtension.class)
class TrancheDetailsControllerTest {

	@InjectMocks
	private TrancheDetailsController trancheDetailsController;

	@Mock
	private TrancheDetailsServiceImpl trancheDetailsServiceImpl;

	@Mock
	private BFLLoggerUtilExt logger;

	private MockMvc mockMvc;

	@Mock
	private VridhiCreditIntegrationUtility utility;
	
	private ObjectMapper mapper = new ObjectMapper();

	@BeforeEach
	public void setup() {
		mockMvc = MockMvcBuilders.standaloneSetup(trancheDetailsController)
				.setControllerAdvice(VridhiIntegrationControllerAdvice.class).build();
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void testFetchTrancheDetails() throws Exception {
		mockMvc.perform(get("/v1/vridhiintegration/tranches", "123").param("applicationid", "123")
				.contentType(MediaType.APPLICATION_JSON_VALUE)).andExpect(status().isOk());
	}

	@Test
	void testAddTranche_Created() throws Exception {
		TrancheDetails trancheDetails = new TrancheDetails();
		String request = mapper.writeValueAsString(trancheDetails);
		mockMvc.perform(post("/v1/vridhiintegration/tranches", "123").content(request).param("applicationid", "123")
				.contentType(MediaType.APPLICATION_JSON_VALUE)).andExpect(status().isCreated());
	}

	@Test
	void testAddTranche_NotFound() throws Exception {
		TrancheDetails trancheDetails = new TrancheDetails();
		String request = mapper.writeValueAsString(trancheDetails);
		Mockito.when(trancheDetailsServiceImpl.addTranche(any(), any()))
				.thenThrow(new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
						new ErrorBean(HttpStatus.NOT_FOUND.name(), "No disbursement detail found ")));
		mockMvc.perform(post("/v1/vridhiintegration/tranches", "123").param("applicationid", "123").content(request)
				.contentType(MediaType.APPLICATION_JSON_VALUE)).andExpect(status().isNotFound());
	}

	@Test
	void testAddTranche_InternalServerError() throws Exception {
		TrancheDetails trancheDetails = new TrancheDetails();
		String request = mapper.writeValueAsString(trancheDetails);
		Mockito.when(trancheDetailsServiceImpl.addTranche(any(), any()))
				.thenThrow(new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
						new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.name(), "Some technical error occurred")));
		mockMvc.perform(post("/v1/vridhiintegration/tranches", "123").param("applicationid", "123").content(request)
				.contentType(MediaType.APPLICATION_JSON_VALUE)).andExpect(status().isInternalServerError());
	}

	@Test
	void testUpdateTranche_Ok() throws Exception {
		TrancheDetails trancheDetails = new TrancheDetails();
		String request = mapper.writeValueAsString(trancheDetails);
		mockMvc.perform(put("/v1/vridhiintegration/tranches/{tranchekey}", "123").param("applicationid", "123")
				.content(request).contentType(MediaType.APPLICATION_JSON_VALUE)).andExpect(status().isOk());
	}

	@Test
	void testUpdateTranche_NotFound() throws Exception {
		TrancheDetails trancheDetails = new TrancheDetails();
		String request = mapper.writeValueAsString(trancheDetails);
		Mockito.when(trancheDetailsServiceImpl.updateTranche(any(), any(), any()))
				.thenThrow(new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
						new ErrorBean(HttpStatus.NOT_FOUND.name(), "No disbursment detail found")));
		mockMvc.perform(put("/v1/vridhiintegration/tranches/{tranchekey}", "123").param("applicationid", "123")
				.content(request).contentType(MediaType.APPLICATION_JSON_VALUE)).andExpect(status().isNotFound());
	}

	@Test
	void testUpdateTranche_InternalServerError() throws Exception {
		TrancheDetails trancheDetails = new TrancheDetails();
		String request = mapper.writeValueAsString(trancheDetails);
		Mockito.when(trancheDetailsServiceImpl.updateTranche(any(), any(), any()))
				.thenThrow(new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
						new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.name(), "Some technical error occurred")));
		mockMvc.perform(put("/v1/vridhiintegration/tranches/{tranchekey}", "123").param("applicationid", "123")
				.content(request).contentType(MediaType.APPLICATION_JSON_VALUE))
				.andExpect(status().isInternalServerError());
	}

	@Test
	void testFetchTranche_Ok() throws Exception {
		mockMvc.perform(get("/v1/vridhiintegration/tranches/{tranchekey}", "123").param("applicationid", "123")
				.contentType(MediaType.APPLICATION_JSON_VALUE)).andExpect(status().isOk());
	}

	@Test
	void testFetchTranche_NotFound() throws Exception {
		Mockito.when(trancheDetailsServiceImpl.retrieveTrancheDetails(any(), any()))
				.thenThrow(new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
						new ErrorBean(HttpStatus.NOT_FOUND.name(), "No Tranche found for trancheKey")));
		mockMvc.perform(get("/v1/vridhiintegration/tranches/{tranchekey}", "123").param("applicationid", "123")
				.contentType(MediaType.APPLICATION_JSON_VALUE)).andExpect(status().isNotFound());
	}

	@Test
	void testFetchTranche_InternalServerError() throws Exception {
		Mockito.when(trancheDetailsServiceImpl.retrieveTrancheDetails(any(), any()))
				.thenThrow(new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
						new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.name(), "Some technical exception occured")));
		mockMvc.perform(get("/v1/vridhiintegration/tranches/{tranchekey}", "123").param("applicationid", "123")
				.contentType(MediaType.APPLICATION_JSON_VALUE)).andExpect(status().isInternalServerError());
	}

	@Test
	void testUpdateStatus() throws JsonProcessingException, Exception {
		StatusDetails details=new StatusDetails();
		details.setRemarks(null);
		details.setStatus("test");
		String request = mapper.writeValueAsString(details);
		mockMvc.perform(put("/v1/vridhiintegration/tranches/{tranchekey}/status", "123").content(request)
				.contentType(MediaType.APPLICATION_JSON_VALUE)).andExpect(status().isOk());
	}

	@Test
	void testDeleteTrancheDetails() throws Exception {
		mockMvc.perform(delete("/v1/vridhiintegration/tranches/{tranchekey}", 111l)).andExpect(status().isNoContent());
	}

	@Test
	void testDeleteTrancheDetails_NotFound() throws Exception {
		Mockito.doThrow(new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
						new ErrorBean(HttpStatus.NOT_FOUND.name(), "No tranche details found"))).when(trancheDetailsServiceImpl).deleteTrancheDetails(any());
		mockMvc.perform(delete("/v1/vridhiintegration/tranches/{tranchekey}", 111l)).andExpect(status().isNotFound());
	}
	
	@Test
	void testDeleteTrancheDetails_InternalServerError() throws Exception {
		Mockito.doThrow(new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
						new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.name(), "Technical Exception Occured"))).when(trancheDetailsServiceImpl).deleteTrancheDetails(any());
		mockMvc.perform(delete("/v1/vridhiintegration/tranches/{tranchekey}", 111l)).andExpect(status().isInternalServerError());
	}
	
	@Test
	void testSaveNewLoanDetails_Created() throws Exception {
		DisbursementDetails disbursementDetails = new DisbursementDetails();
		String request = mapper.writeValueAsString(disbursementDetails);
		mockMvc.perform(post("/v1/vridhiintegration/applications/{applicationid}/newloan", "123").content(request)
				.contentType(MediaType.APPLICATION_JSON_VALUE)).andExpect(status().isCreated());
	}
}
