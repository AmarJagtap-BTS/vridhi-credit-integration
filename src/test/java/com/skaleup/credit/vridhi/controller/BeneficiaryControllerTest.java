package com.skaleup.credit.vridhi.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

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

import com.fasterxml.jackson.databind.ObjectMapper;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.BeneficiaryDetails;
import com.skaleup.credit.vridhi.bean.ErrorBean;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;
import com.skaleup.credit.vridhi.service.impl.BeneficiaryServiceImpl;

@ExtendWith(MockitoExtension.class)
class BeneficiaryControllerTest {

	@InjectMocks
	private BeneficiaryController beneficiaryController;

	@Mock
	private BeneficiaryServiceImpl beneficiaryServiceImpl;

	@Mock
	private BFLLoggerUtilExt logger;

	private MockMvc mockMvc;

	@SuppressWarnings("deprecation")
	@BeforeEach
	public void setup() {
		mockMvc = MockMvcBuilders.standaloneSetup(beneficiaryController)
				.setControllerAdvice(VridhiIntegrationControllerAdvice.class).build();
		MockitoAnnotations.initMocks(this);
	}

	@Test
	void getBeneficiariesTest() throws Exception {
		mockMvc.perform(get("/v1/vridhiintegration/tranches/{tranchekey}/beneficiaries", "123")
				.contentType(MediaType.APPLICATION_JSON_VALUE)).andExpect(status().isOk());
	}

	@Test
	void getBeneficiariesTest_NotFound() throws Exception {
		Mockito.when(beneficiaryServiceImpl.getBeneficiaries(any())).thenThrow(new VridhiIntegrationServiceException(
				HttpStatus.NOT_FOUND, new ErrorBean(HttpStatus.NOT_FOUND.name(), "Beneficiary details not found")));
		mockMvc.perform(get("/v1/vridhiintegration/tranches/{tranchekey}/beneficiaries", "123")
				.contentType(MediaType.APPLICATION_JSON_VALUE)).andExpect(status().isNotFound());
	}

	@Test
	void getBeneficiariesTest_BadRequest() throws Exception {
		mockMvc.perform(get("/v1/vridhiintegration/tranches/{tranchekey}/beneficiaries", "abc")
				.contentType(MediaType.APPLICATION_JSON_VALUE)).andExpect(status().isBadRequest());
	}

	@Test
	void getBeneficiariesTest_InternalServerError() throws Exception {
		Mockito.when(beneficiaryServiceImpl.getBeneficiaries(any()))
				.thenThrow(new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
						new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.name(), "Technical exception occured")));
		mockMvc.perform(get("/v1/vridhiintegration/tranches/{tranchekey}/beneficiaries", "123")
				.contentType(MediaType.APPLICATION_JSON_VALUE)).andExpect(status().isInternalServerError());
	}

	@Test
	void deleteBeneficiaryTest() throws Exception {
		mockMvc.perform(
				delete("/v1/vridhiintegration/tranches/{tranchekey}/beneficiaries/{beneficiarykey}",
						"123", "1").contentType(MediaType.APPLICATION_JSON_VALUE))
				.andExpect(status().isNoContent());
	}
	
	@Test
	void deleteBeneficiaryTest_InternalServerError() throws Exception {
		Mockito.doThrow(new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
				new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.name(), "Some exception occured")))
				.when(beneficiaryServiceImpl).deleteBeneficiary(any(), any());
		mockMvc.perform(
				delete("/v1/vridhiintegration/tranches/{tranchekey}/beneficiaries/{beneficiarykey}",
						"123", "1").contentType(MediaType.APPLICATION_JSON_VALUE))
				.andExpect(status().isInternalServerError());
	}
	
	@Test
	void deleteBeneficiaryTest_NotFound() throws Exception {
		Mockito.doThrow(new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
				new ErrorBean(HttpStatus.NOT_FOUND.name(), "Details not found")))
				.when(beneficiaryServiceImpl).deleteBeneficiary(any(), any());
		mockMvc.perform(
				delete("/v1/vridhiintegration/tranches/{tranchekey}/beneficiaries/{beneficiarykey}",
						"123", "1").contentType(MediaType.APPLICATION_JSON_VALUE))
				.andExpect(status().isNotFound());
	}
	
	@Test
	void deleteBeneficiaryTest_BadRequest() throws Exception {
		mockMvc.perform(
				delete("/v1/vridhiintegration/tranches/{tranchekey}/beneficiaries/{beneficiarykey}",
						"123", "abc").contentType(MediaType.APPLICATION_JSON_VALUE))
				.andExpect(status().isBadRequest());
	}
	
	@Test
	void saveBeneficiaryTest_BadRequest() throws Exception{
		mockMvc.perform(
				post("/v1/vridhiintegration/tranches/{tranchekey}/beneficiaries",
						"123").contentType(MediaType.APPLICATION_JSON_VALUE))
				.andExpect(status().isBadRequest());
	}
	
	@Test
	void saveBeneficiaryTest() throws Exception{
		List<BeneficiaryDetails> beneficiary = List.of(new BeneficiaryDetails());
		ObjectMapper mapper = new ObjectMapper();
		String request = mapper.writeValueAsString(beneficiary);
		mockMvc.perform(
				post("/v1/vridhiintegration/tranches/{tranchekey}/beneficiaries",
						"123").content(request).contentType(MediaType.APPLICATION_JSON_VALUE))
				.andExpect(status().isCreated());
	}
	
	@Test
	void saveBeneficiaryTest_InternalServerError() throws Exception {
		List<BeneficiaryDetails> beneficiary = List.of(new BeneficiaryDetails());
		ObjectMapper mapper = new ObjectMapper();
		String request = mapper.writeValueAsString(beneficiary);
		Mockito.when(beneficiaryServiceImpl.saveBeneficiaries(any(), any()))
				.thenThrow(new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
						new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.name(), "Some exception occured")));
		mockMvc.perform(post("/v1/vridhiintegration/tranches/{tranchekey}/beneficiaries", "123")
				.content(request).contentType(MediaType.APPLICATION_JSON_VALUE)).andExpect(status().isInternalServerError());
	}
	
	@Test
	void updateBeneficiaryTest() throws Exception{
		List<BeneficiaryDetails> beneficiary = List.of(new BeneficiaryDetails());
		ObjectMapper mapper = new ObjectMapper();
		String request = mapper.writeValueAsString(beneficiary);
		mockMvc.perform(put("/v1/vridhiintegration/tranches/{tranchekey}/beneficiaries", "123")
				.content(request).contentType(MediaType.APPLICATION_JSON_VALUE)).andExpect(status().isOk());
	}
	
	@Test
	void updateBeneficiaryTest_BadRequest() throws Exception{
		mockMvc.perform(put("/v1/vridhiintegration/tranches/{tranchekey}/beneficiaries", "123")
				.contentType(MediaType.APPLICATION_JSON_VALUE)).andExpect(status().isBadRequest());
	}
	
	@Test
	void updateBeneficiaryTest_InternalServerError() throws Exception{
		List<BeneficiaryDetails> beneficiary = List.of(new BeneficiaryDetails());
		ObjectMapper mapper = new ObjectMapper();
		String request = mapper.writeValueAsString(beneficiary);
		Mockito.when(beneficiaryServiceImpl.updateBeneficiaries(any(), any())).thenThrow(new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
				new ErrorBean(HttpStatus.INTERNAL_SERVER_ERROR.name(), "Some exception occured")));
		mockMvc.perform(put("/v1/vridhiintegration/tranches/{tranchekey}/beneficiaries", "123")
				.content(request).contentType(MediaType.APPLICATION_JSON_VALUE)).andExpect(status().isInternalServerError());
	}

}
