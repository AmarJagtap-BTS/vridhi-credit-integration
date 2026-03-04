package com.skaleup.credit.vridhi.controller;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.ArrayList;
import java.util.List;

import com.skaleup.credit.vridhi.bean.finhaat.FetchCoiDocumentRequest;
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
import org.springframework.validation.ObjectError;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.finhaat.CreateCoiEmiProtectRequest;
import com.skaleup.credit.vridhi.bean.CancelCoiRequest;
import com.skaleup.credit.vridhi.bean.finhaat.CreateCoiAssetRequest;
import com.skaleup.credit.vridhi.bean.finhaat.CreateCoiLifeRequest;
import com.skaleup.credit.vridhi.bean.finhaat.InsurancePremiumRequest;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;
import com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant;
import com.skaleup.credit.vridhi.service.FinhaatApiIntegrationService;

@ExtendWith(MockitoExtension.class)
public class FinhaatApisControllerTest {

    @InjectMocks
    FinhaatApisController controller;

    @Mock
    private BFLLoggerUtilExt logger;

    @Mock
    private FinhaatApiIntegrationService finhaatApiIntegrationService;

    @Mock
    private HttpHeaders httpHeaders;

    @Mock
    private MockMvc mockMvc;

    @BeforeEach
    public void setUp() {
    	MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(controller).setControllerAdvice(
                VridhiIntegrationControllerAdvice.class).build();
    }
    
    

    @Test
    public void testCallCalculateInsurancePremimum_Success() throws Exception {
        InsurancePremiumRequest insurancePremiunRequest = new InsurancePremiumRequest();
        insurancePremiunRequest.setApplicationId("12345");
        ObjectMapper mapper = new ObjectMapper();
        String requestJson = mapper.writeValueAsString(insurancePremiunRequest);
        mockMvc.perform(post("/v1/vridhiintegration/applications/{applicationid}/calculatepremium", "123")
                        .content(requestJson)
                        .contentType(MediaType.APPLICATION_JSON_VALUE))
                        .andExpect(status().isOk());
    }

    @Test
    public void testCallCalculateInsurancePremimum_BindingError() {
        List<ObjectError> fieldErrors = new ArrayList<>();
        String[] codes = { VridhiIntegrationConstant.NOT_NULL, VridhiIntegrationConstant.NOT_EMPTY, "pqr" };
        ObjectError objectError = new ObjectError("abc", codes, null, "xyz");
        fieldErrors.add(objectError);
        BindingResult bindingResult = Mockito.mock(BindingResult.class);
        Mockito.when(bindingResult.hasFieldErrors()).thenReturn(true);
        Mockito.when(bindingResult.getAllErrors()).thenReturn(fieldErrors);
        assertThrows(VridhiIntegrationServiceException.class, () -> {
            controller.callCalculateInsurancePremimum(new InsurancePremiumRequest(), bindingResult, "1234", "",httpHeaders);
        });
    }

    @Test
    public void testCreateCoiLifeInsurance_Success() throws Exception {
        CreateCoiLifeRequest createCoiLifeRequest = new CreateCoiLifeRequest();
        createCoiLifeRequest.setApplicationId("12345");
        ObjectMapper mapper = new ObjectMapper();
        String requestJson = mapper.writeValueAsString(createCoiLifeRequest);
        mockMvc.perform(post("/v1/vridhiintegration/applications/{applicationid}/createcoilife", "123")
                        .content(requestJson)
                        .contentType(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(status().isOk());
    }

    @Test
    public void testCreateCoiLifeInsurance_BindingError() {
        List<ObjectError> fieldErrors = new ArrayList<>();
        String[] codes = { VridhiIntegrationConstant.NOT_NULL, VridhiIntegrationConstant.NOT_EMPTY, "pqr" };
        ObjectError objectError = new ObjectError("abc", codes, null, "xyz");
        fieldErrors.add(objectError);
        BindingResult bindingResult = Mockito.mock(BindingResult.class);
        Mockito.when(bindingResult.hasFieldErrors()).thenReturn(true);
        Mockito.when(bindingResult.getAllErrors()).thenReturn(fieldErrors);
        assertThrows(VridhiIntegrationServiceException.class, () -> {
            controller.createCoiLifeInsurance(new CreateCoiLifeRequest(), bindingResult, "1234",httpHeaders);
        });
    }

    @Test
    public void testCreateCoiAssetInsurance_Success() throws Exception {
        CreateCoiAssetRequest createCoiAssetRequest = new CreateCoiAssetRequest();
        createCoiAssetRequest.setApplicationId("12345");
        ObjectMapper mapper = new ObjectMapper();
        String requestJson = mapper.writeValueAsString(createCoiAssetRequest);
        mockMvc.perform(post("/v1/vridhiintegration/applications/{applicationid}/createcoiasset", "123")
                        .content(requestJson)
                        .contentType(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(status().isOk());
    }

    @Test
    public void testCreateCoiAssetInsurance_BindingError() {
        List<ObjectError> fieldErrors = new ArrayList<>();
        String[] codes = { VridhiIntegrationConstant.NOT_NULL, VridhiIntegrationConstant.NOT_EMPTY, "pqr" };
        ObjectError objectError = new ObjectError("abc", codes, null, "xyz");
        fieldErrors.add(objectError);
        BindingResult bindingResult = Mockito.mock(BindingResult.class);
        Mockito.when(bindingResult.hasFieldErrors()).thenReturn(true);
        Mockito.when(bindingResult.getAllErrors()).thenReturn(fieldErrors);
        assertThrows(VridhiIntegrationServiceException.class, () -> {
            controller.createCoiAssetInsurance(new CreateCoiAssetRequest(), bindingResult, "1234",httpHeaders);
        });
    }

    @Test
    public void testCalcelCoi_Success() throws Exception {
        CancelCoiRequest cancelCoiRequest = new CancelCoiRequest();
        cancelCoiRequest.setApplicationId("12345");
        ObjectMapper mapper = new ObjectMapper();
        String requestJson = mapper.writeValueAsString(cancelCoiRequest);
        mockMvc.perform(post("/v1/vridhiintegration/applications/{applicationid}/cancelcoi", "123")
                        .content(requestJson)
                        .contentType(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(status().isOk());
    }

    @Test
    public void testCalcelCoi_BindingError() {
        List<ObjectError> fieldErrors = new ArrayList<>();
        String[] codes = { VridhiIntegrationConstant.NOT_NULL, VridhiIntegrationConstant.NOT_EMPTY, "pqr" };
        ObjectError objectError = new ObjectError("abc", codes, null, "xyz");
        fieldErrors.add(objectError);
        BindingResult bindingResult = Mockito.mock(BindingResult.class);
        Mockito.when(bindingResult.hasFieldErrors()).thenReturn(true);
        Mockito.when(bindingResult.getAllErrors()).thenReturn(fieldErrors);
        assertThrows(VridhiIntegrationServiceException.class, () -> {
            controller.cancelCoi(new CancelCoiRequest(), bindingResult, "1234",httpHeaders);
        });
    }

    @Test
    public void createCoiEmiProtect_Success() throws Exception {
        CancelCoiRequest cancelCoiRequest = new CancelCoiRequest();
        cancelCoiRequest.setApplicationId("12345");
        ObjectMapper mapper = new ObjectMapper();
        String requestJson = mapper.writeValueAsString(cancelCoiRequest);
        mockMvc.perform(post("/v1/vridhiintegration/applications/{applicationid}/createcoiemiprotect", "123")
                        .content(requestJson)
                        .contentType(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(status().isOk());
    }

    @Test
    public void createCoiEmiProtect_BindingError() {
        List<ObjectError> fieldErrors = new ArrayList<>();
        String[] codes = { VridhiIntegrationConstant.NOT_NULL, VridhiIntegrationConstant.NOT_EMPTY, "pqr" };
        ObjectError objectError = new ObjectError("abc", codes, null, "xyz");
        fieldErrors.add(objectError);
        BindingResult bindingResult = Mockito.mock(BindingResult.class);
        Mockito.when(bindingResult.hasFieldErrors()).thenReturn(true);
        Mockito.when(bindingResult.getAllErrors()).thenReturn(fieldErrors);
        assertThrows(VridhiIntegrationServiceException.class, () -> {
            controller.createCoiEmiProtect(new CreateCoiEmiProtectRequest(), bindingResult, "1234",httpHeaders);
        });
    }

    @Test
    public void fetchCoiDocument_Success() throws Exception {
        FetchCoiDocumentRequest fetchCoiDocumentRequest = new FetchCoiDocumentRequest();
        fetchCoiDocumentRequest.setApplicationId("12345");
        fetchCoiDocumentRequest.setPartnerRefNo("1234");
        ObjectMapper mapper = new ObjectMapper();
        String requestJson = mapper.writeValueAsString(fetchCoiDocumentRequest);
        mockMvc.perform(post("/v1/vridhiintegration/applications/{applicationid}/fetchcoidoc", "123")
                        .content(requestJson)
                        .contentType(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(status().isOk());
    }

    @Test
    public void fetchCoiDocument_BindingError() {
        List<ObjectError> fieldErrors = new ArrayList<>();
        String[] codes = { VridhiIntegrationConstant.NOT_NULL, VridhiIntegrationConstant.NOT_EMPTY, "pqr" };
        ObjectError objectError = new ObjectError("abc", codes, null, "xyz");
        fieldErrors.add(objectError);
        BindingResult bindingResult = Mockito.mock(BindingResult.class);
        Mockito.when(bindingResult.hasFieldErrors()).thenReturn(true);
        Mockito.when(bindingResult.getAllErrors()).thenReturn(fieldErrors);
        assertThrows(VridhiIntegrationServiceException.class, () -> {
            controller.fetchCoiDocument(new FetchCoiDocumentRequest(), bindingResult, "1234",httpHeaders);
        });
    }
}
