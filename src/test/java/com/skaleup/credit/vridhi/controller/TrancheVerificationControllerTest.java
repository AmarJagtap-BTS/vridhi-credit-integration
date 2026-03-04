/**
 * 
 */
package com.skaleup.credit.vridhi.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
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

import com.fasterxml.jackson.databind.ObjectMapper;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.ErrorBean;
import com.skaleup.credit.vridhi.bean.TechnicalVerificationDetails;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;
import com.skaleup.credit.vridhi.service.impl.TrancheDetailsServiceImpl;

/**
 * @author madhumatitotre
 *
 */
@ExtendWith(MockitoExtension.class)
class TrancheVerificationControllerTest {

	@InjectMocks
	private TrancheVerificationController trancheVerificationController;

	@Mock
	private TrancheDetailsServiceImpl trancheDetailsServiceImpl;

	@Mock
	private BFLLoggerUtilExt logger;

	private MockMvc mockMvc;

	@BeforeEach
	public void setup() {
		mockMvc = MockMvcBuilders.standaloneSetup(trancheVerificationController)
				.setControllerAdvice(VridhiIntegrationControllerAdvice.class).build();
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void testUpdateTechnicalVerificationDetails_Success() throws Exception {
		ObjectMapper mapper = new ObjectMapper();
		String request = mapper.writeValueAsString(new TechnicalVerificationDetails());
		mockMvc.perform(put("/v1/vridhiintegration/tranches/{tranchekey}/technicalverification", "123").content(request)
				.contentType(MediaType.APPLICATION_JSON_VALUE)).andExpect(status().isOk());
	}

	@Test
	void testUpdateTechnicalVerificationDetails_NotFound() throws Exception {
		ObjectMapper mapper = new ObjectMapper();
		String request = mapper.writeValueAsString(new TechnicalVerificationDetails());
		Mockito.doThrow(new VridhiIntegrationServiceException(HttpStatus.NOT_FOUND,
				new ErrorBean(HttpStatus.NOT_FOUND.name(), "No tranche details found"))).when(trancheDetailsServiceImpl)
				.updateTechnicalVerification(any(), any(), any());
		mockMvc.perform(put("/v1/vridhiintegration/tranches/{tranchekey}/technicalverification", "123").content(request)
				.contentType(MediaType.APPLICATION_JSON_VALUE)).andExpect(status().isNotFound());
	}

	@Test
	void testGetTrancheVerificationDetails_Success() throws Exception {
		mockMvc.perform(get("/v1/vridhiintegration/tranches/{tranchekey}/trancheverification", 123L)
				.param("applicationId", "123").contentType(MediaType.APPLICATION_JSON_VALUE))
				.andExpect(status().isOk());
	}

}
