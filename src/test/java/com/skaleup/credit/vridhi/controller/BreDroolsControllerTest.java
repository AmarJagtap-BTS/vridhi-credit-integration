package com.skaleup.credit.vridhi.controller;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.BRELoanEligiblityDetailsResponse;
import com.skaleup.credit.vridhi.bean.CalculateEligibility;
import com.skaleup.credit.vridhi.service.impl.BreDroolsServiceImpl;

class BreDroolsControllerTest {

    @Mock
    private BFLLoggerUtilExt logger;

    @Mock
    private BreDroolsServiceImpl breDroolsServiceImpl;

    @InjectMocks
    private BreDroolsController breDroolsController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCalculateBreEligibility() {
       
        String applicationId = "12345";
        CalculateEligibility mockRequest = new CalculateEligibility();
        BRELoanEligiblityDetailsResponse mockResponse = new BRELoanEligiblityDetailsResponse();

        when(breDroolsServiceImpl.getEligiblity(mockRequest, applicationId)).thenReturn(mockResponse);

        HttpHeaders headers = new HttpHeaders();

        ResponseEntity<BRELoanEligiblityDetailsResponse> response = breDroolsController
                .calculateBreEligibilty(mockRequest, applicationId, headers);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(mockResponse, response.getBody());

        verify(breDroolsServiceImpl, times(1)).getEligiblity(mockRequest, applicationId);
    }
}
