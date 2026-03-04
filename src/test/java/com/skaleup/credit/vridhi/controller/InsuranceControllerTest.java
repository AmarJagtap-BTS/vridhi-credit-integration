package com.skaleup.credit.vridhi.controller;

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
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.InsuranceDetail;
import com.skaleup.credit.vridhi.service.InsuranceDetailsService;

@ExtendWith(MockitoExtension.class)
public class InsuranceControllerTest {

    @InjectMocks
    InsuranceController controller;

    @Mock
    private InsuranceDetailsService insuranceDetailsService;

    @Mock
    private BFLLoggerUtilExt logger;

    @Mock
    private MockMvc mockMvc;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc
                = MockMvcBuilders.standaloneSetup(controller).setControllerAdvice(
                VridhiIntegrationControllerAdvice.class).build();
    }

    @Test
    public void testSaveInsuranceDetails() throws Exception {
        InsuranceDetail insuranceDetailRequest = new InsuranceDetail();
        String
                request = objectMapper.writeValueAsString(insuranceDetailRequest);
        mockMvc.perform(post(
                "/v1/vridhiintegration/credit/application/{applicationid}/insurance", "12345").
                headers(new
                        HttpHeaders()).content(request).contentType(MediaType.APPLICATION_JSON_VALUE)
        ).andExpect(status().isCreated());

    }

    @Test
    public void testGetInsuranceDetails() throws Exception {
        mockMvc.perform(get(
                "/v1/vridhiintegration/credit/application/{applicationid}/insurance", "12345").
                headers(new
                        HttpHeaders()).contentType(MediaType.APPLICATION_JSON_VALUE)).andExpect(
                status().isOk());

    }

    @Test
    public void testUpdateInsuranceDetails() throws Exception {
        InsuranceDetail insuranceDetailRequest = new InsuranceDetail();
        String
                request = objectMapper.writeValueAsString(insuranceDetailRequest);
        mockMvc.perform(put(
                "/v1/vridhiintegration/credit/application/{applicationid}/insurance/{insuranceid}"
                , "12345", "12345").headers(new
                HttpHeaders()).content(request).contentType(MediaType.APPLICATION_JSON_VALUE)
        ).andExpect(status().isOk());

    }

    @Test
    public void testDeleteInsuranceDetails() throws Exception {
        mockMvc.perform(delete(
                "/v1/vridhiintegration/credit/application/{applicationid}/insurance/{insuranceid}"
                , "12345", "12345").headers(new
                HttpHeaders()).contentType(MediaType.APPLICATION_JSON_VALUE)).andExpect(
                status().isOk());

    }

    @Test
    public void testDeleteInsuranceNomineeDetails() throws Exception {
        mockMvc.perform(delete(
                "/v1/vridhiintegration/credit/application/{applicationid}/insurance/{insuranceid}/nominee/{nomineeid}"
                , "12345", "12345","12345").headers(new
                HttpHeaders()).contentType(MediaType.APPLICATION_JSON_VALUE)).andExpect(
                status().isOk());

    }

}
