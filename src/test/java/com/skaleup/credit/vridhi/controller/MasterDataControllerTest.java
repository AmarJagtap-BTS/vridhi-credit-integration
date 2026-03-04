package com.skaleup.credit.vridhi.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.skaleup.credit.vridhi.service.MasterDataService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;

@ExtendWith(MockitoExtension.class)
public class MasterDataControllerTest {

    @InjectMocks
    MasterDataController controller;

    @Mock
    private BFLLoggerUtilExt logger;

    @Mock
    private MockMvc mockMvc;

    @Mock
    private MasterDataService service;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.initMocks(this);
        mockMvc
                = MockMvcBuilders.standaloneSetup(controller)
                .setControllerAdvice(VridhiIntegrationControllerAdvice.class).build();
    }

    @Test
    public void testGetInsuranceDetails() throws Exception {
        mockMvc.perform(get("/v1/vridhiintegration/credit/application/insurancecompany")
                .contentType(MediaType.APPLICATION_JSON_VALUE)).andExpect(status().isOk());
    }

    @Test
    public void testGetInsuranceType() throws Exception {
        mockMvc.perform(get("/v1/vridhiintegration/credit/application/insurancetype")
                .contentType(MediaType.APPLICATION_JSON_VALUE)).andExpect(status().isOk());
    }

    @Test
    public void testGetInsurancePayment() throws Exception {
        mockMvc.perform(get("/v1/vridhiintegration/credit/application/insurancepayment")
                .contentType(MediaType.APPLICATION_JSON_VALUE)).andExpect(status().isOk());
    }

    @Test
    public void testGetBaseRate() throws Exception {
        mockMvc.perform(get("/v1/vridhiintegration/credit/application/baserate")
                .contentType(MediaType.APPLICATION_JSON_VALUE)).andExpect(status().isOk());
    }

    @Test
    public void testGetRepaymentMode() throws Exception {
        mockMvc.perform(get("/v1/vridhiintegration/credit/application/repaymentmode")
                .contentType(MediaType.APPLICATION_JSON_VALUE)).andExpect(status().isOk());
    }

    @Test
    public void testGetNegativeList() throws Exception {
        mockMvc.perform(get("/v1/vridhiintegration/credit/application/negativeList")
                .param("name", "test").param("currentaddr", "currentaddr").param("permanentaddr", "permanentaddr").param("officeaddr", "officeaddr")
                .contentType(MediaType.APPLICATION_JSON_VALUE)).andExpect(status().isOk());
    }
    
    @Test
    public void testGetCompletionPercentage() throws Exception {
        mockMvc.perform(get("/v1/vridhiintegration/credit/application/completionpercentage")
                .param("percentage","50")
                .contentType(MediaType.APPLICATION_JSON_VALUE)).andExpect(status().isOk());
    }
}
