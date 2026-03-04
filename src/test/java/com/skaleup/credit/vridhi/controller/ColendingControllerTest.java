package com.skaleup.credit.vridhi.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.service.ColendingApiService;

@ExtendWith(MockitoExtension.class)
public class ColendingControllerTest {
	
	@InjectMocks
	private ColendingController colendingController ;
	
	@Mock
	private BFLLoggerUtilExt logger;

	@Mock
	private ColendingApiService colendingApiService;
	
	@Test
	void createApplicationTest() throws Exception {
		MockMvc mockMvc = MockMvcBuilders.standaloneSetup(colendingController).build();
		Mockito.when(colendingApiService.createApplication(Mockito.any()))
				.thenReturn("case_id");
		mockMvc.perform(post("/v1/vridhiintegration/applications/{applicationid}/colending", "1234")
				.headers(new HttpHeaders()).contentType(MediaType.APPLICATION_JSON)).andExpect(status().isCreated());
	}

}
