package com.skaleup.credit.vridhi.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.DialerRequest;
import com.skaleup.credit.vridhi.service.DialerIntegrationService;

@ExtendWith(MockitoExtension.class)
public class DialerIntegrationControllerTest {

	@InjectMocks
	private DialerIntegrationController dialerIntegrationController;

	@Mock
	private DialerIntegrationService dialerIntegrationService;

	@Mock
	private BFLLoggerUtilExt logger;

	private MockMvc mockMvc;

	@BeforeEach
	public void setup() {
		mockMvc = MockMvcBuilders.standaloneSetup(dialerIntegrationController)
				.setControllerAdvice(VridhiIntegrationControllerAdvice.class).build();
	}

	@Test
	void initiateCallTest() throws Exception {
		ObjectMapper mapper = new ObjectMapper();
		String request = mapper.writeValueAsString(new DialerRequest().setAgentNumber("1234567890")
				.setDestinationNumber("1234567890").setReferenceType("LeadId").setReferneceId("1234"));
		mockMvc.perform(
				post("/v1/vridhiintegration/dialer").content(request).contentType(MediaType.APPLICATION_JSON_VALUE))
				.andExpect(status().isCreated());
	}

	@Test
	void callbackTest() throws Exception {
		String request = "{\n"
				+ "  \"uuid\": \"66b213339e5d9\",\n"
				+ "  \"call_to_number\": \"918144008482\",\n"
				+ "  \"caller_id_number\": \"8069649485\",\n"
				+ "  \"start_stamp\": \"2024-08-06 17:42:25\",\n"
				+ "  \"answer_stamp\": \"2024-08-06 17:42:35\",\n"
				+ "  \"end_stamp\": \"2024-08-06 17:42:55\",\n"
				+ "  \"hangup_cause\": \"disconnected_by_caller\",\n"
				+ "  \"billsec\": \"19\",\n"
				+ "  \"digits_dialed\": \"\",\n"
				+ "  \"direction\": \"clicktocall\",\n"
				+ "  \"duration\": \"19\",\n"
				+ "  \"answered_agent\": {\n"
				+ "    \"id\": \"0504134280012\",\n"
				+ "    \"name\": \"VridhiAPI\",\n"
				+ "    \"dialst\": \"Dialed\",\n"
				+ "    \"number\": \"+918805763817\",\n"
				+ "    \"agent_number\": \"+918805763817\"\n"
				+ "  },\n"
				+ "  \"answered_agent_name\": \"VridhiAPI\",\n"
				+ "  \"answered_agent_number\": \"+918805763817\",\n"
				+ "  \"missed_agent\": \"\",\n"
				+ "  \"call_flow\": [\n"
				+ "    {\n"
				+ "      \"type\": \"init\",\n"
				+ "      \"value\": \"1722946345.475254\",\n"
				+ "      \"time\": \"1722946355\"\n"
				+ "    },\n"
				+ "    {\n"
				+ "      \"type\": \"Agent\",\n"
				+ "      \"id\": \"0504134280012\",\n"
				+ "      \"name\": \"VridhiAPI\",\n"
				+ "      \"dialst\": \"Dialed\",\n"
				+ "      \"num\": \"+918805763817\",\n"
				+ "      \"time\": 1722946355\n"
				+ "    },\n"
				+ "    {\n"
				+ "      \"type\": \"ClickToCall\",\n"
				+ "      \"name\": \"PJSIP%2F%2B08144008482%40FINSERV-8069649499_65c3310f12728\",\n"
				+ "      \"time\": 1722946355\n"
				+ "    },\n"
				+ "    {\n"
				+ "      \"type\": \"Agent\",\n"
				+ "      \"id\": null,\n"
				+ "      \"name\": null,\n"
				+ "      \"number\": \"08144008482\",\n"
				+ "      \"time\": 1722946362,\n"
				+ "      \"dialst\": \"Answered\"\n"
				+ "    },\n"
				+ "    {\n"
				+ "      \"anstime\": 1722946362,\n"
				+ "      \"time\": 1722946375\n"
				+ "    },\n"
				+ "    {\n"
				+ "      \"type\": \"hangup\",\n"
				+ "      \"time\": 1722946375\n"
				+ "    }\n"
				+ "  ],\n"
				+ "  \"broadcast_lead_fields\": \"\",\n"
				+ "  \"recording_url\": \"https://cloudphone.tatateleservices.com/file/recording?callId=1722946345.475254&type=rec&token=WlZ6eE5STWxLTEFxVGVITWRHcW1zcHc1bEhVTXhWTkdndXJXYUQvc3RXYlk1SXdaRFMzTEJ3U2xpMC9SZkoyWTo6YWIxMjM0Y2Q1NnJ0eXl1dQ%3D%3D\",\n"
				+ "  \"call_status\": \"answered\",\n"
				+ "  \"call_id\": \"1722946345.475254\",\n"
				+ "  \"outbound_sec\": \"13\",\n"
				+ "  \"agent_ring_time\": \"10\",\n"
				+ "  \"agent_transfer_ring_time\": \"$agent_transfer_ring_time\",\n"
				+ "  \"billing_circle\": {\n"
				+ "    \"operator\": \"Reliance Mobile GSM\",\n"
				+ "    \"circle\": \"Chennai\"\n"
				+ "  },\n"
				+ "  \"call_connected\": \"1\",\n"
				+ "  \"aws_call_recording_identifier\": \"32c5bab60662e7c9202a5abc87367cf7\",\n"
				+ "  \"customer_no_with_prefix \": \"918144008482\",\n"
				+ "  \"campaign_name\": \"$campaign_name\",\n"
				+ "  \"campaign_id\": \"$campaign_id\",\n"
				+ "  \"customer_ring_time\": \"7\",\n"
				+ "  \"reason_key\": \"Call Disconnected By Caller\",\n"
				+ "  \"custom_identifier\": \"1100000000042357\",\n"
				+ "  \"get_call_id\": 1\n"
				+ "}";
		mockMvc.perform(post("/v1/vridhiintegration/providers/{provider}/dialer", "TATA").content(request)
				.contentType(MediaType.APPLICATION_JSON_VALUE)).andExpect(status().isOk());
	}

}
