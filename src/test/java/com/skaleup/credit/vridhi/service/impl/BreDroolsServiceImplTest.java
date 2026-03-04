package com.skaleup.credit.vridhi.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.kie.api.runtime.KieSession;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.google.gson.Gson;
import com.skaleup.credit.vridhi.bean.BRELoanEligiblityDetailsResponse;
import com.skaleup.credit.vridhi.bean.CalculateEligibility;

public class BreDroolsServiceImplTest {

    @InjectMocks
    private BreDroolsServiceImpl breDroolsServiceImpl;

    @Mock
    private BFLLoggerUtilExt logger;

    @Mock
    private KieSession session;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGetEligiblity_Success() {
    	
    	String request = "{\n"
				+ "    \"applicationId\": \"1100000000043265\",\n"
				+ "    \"applicantIncome\": [\n"
				+ "        {\n"
				+ "            \"name\": \"Test Income Docs\",\n"
				+ "            \"type\": \"1\",\n"
				+ "            \"occupationDetails\": [\n"
				+ "                {\n"
				+ "                    \"type\": \"Salaried(A)\",\n"
				+ "                    \"isConsidered\": true,\n"
				+ "                    \"cashflowIncome\": null,\n"
				+ "                    \"consideredIncome\": 60000\n"
				+ "                }\n"
				+ "            ],\n"
				+ "            \"userAttributeKey\": \"54216\",\n"
				+ "            \"totalConsideredIncome\": 60000,\n"
				+ "            \"remark\": null\n"
				+ "        }\n"
				+ "    ],\n"
				+ "    \"applicantObligation\": [\n"
				+ "        {\n"
				+ "            \"name\": \"Test Income Docs\",\n"
				+ "            \"userAttributeKey\": \"54216\",\n"
				+ "            \"userType\": \"1\",\n"
				+ "            \"consideredObligation\": 0\n"
				+ "        }\n"
				+ "    ],\n"
				+ "    \"collateralDetailBRE\": [\n"
				+ "        {\n"
				+ "            \"typeOfLoan\": \"Self-construction / Extension\",\n"
				+ "            \"properties\": [\n"
				+ "                {\n"
				+ "                    \"propertyReference\": \"7880\",\n"
				+ "                    \"propertyValueMap\": [\n"
				+ "                        {\n"
				+ "                            \"propertyType\": \"Market Value\",\n"
				+ "                            \"propertyValue\": 8000000\n"
				+ "                        },\n"
				+ "                        {\n"
				+ "                            \"propertyType\": \"Registered Value\",\n"
				+ "                            \"propertyValue\": 0\n"
				+ "                        },\n"
				+ "                        {\n"
				+ "                            \"propertyType\": \"Construction Estimate\",\n"
				+ "                            \"propertyValue\": 8000000\n"
				+ "                        },\n"
				+ "                        {\n"
				+ "                            \"propertyType\": \"Plot Registered Value\",\n"
				+ "                            \"propertyValue\": 0\n"
				+ "                        },\n"
				+ "                        {\n"
				+ "                            \"propertyType\": \"Land value\",\n"
				+ "                            \"propertyValue\": 8000000\n"
				+ "                        },\n"
				+ "                        {\n"
				+ "                            \"propertyType\": \"Construction Value\",\n"
				+ "                            \"propertyValue\": 8000000\n"
				+ "                        }\n"
				+ "                    ]\n"
				+ "                }\n"
				+ "            ]\n"
				+ "        }\n"
				+ "    ],\n"
				+ "    \"loanParameter\": {\n"
				+ "        \"applicationId\": \"1100000000043265\",\n"
				+ "        \"tenorMonth\": 120,\n"
				+ "        \"roiSystemGenerated\": 14.0,\n"
				+ "        \"requestedLoanAmount\": 5000000,\n"
				+ "        \"remark\": \"test\",\n"
				+ "        \"applicableFOIR\": null,\n"
				+ "        \"applicableLTV\": null,\n"
				+ "        \"applicableLCR\": null,\n"
				+ "        \"eMIPerLac\": 32993\n"
				+ "    },\n"
				+ "    \"bRELoanEligiblityDetail\": {\n"
				+ "        \"applicationId\": null,\n"
				+ "        \"loanEligiblity\": null,\n"
				+ "        \"loanProgram\": null,\n"
				+ "        \"loanEligiblityAmount\": null,\n"
				+ "        \"loanRequiredAmount\": null,\n"
				+ "        \"eligibleTenor\": null,\n"
				+ "        \"eligibleROI\": null,\n"
				+ "        \"eligibleEMI\": null,\n"
				+ "        \"eligibleFOIR\": null,\n"
				+ "        \"eligibleLTV\": null,\n"
				+ "        \"eligibleLCR\": null,\n"
				+ "        \"combinedNetIncome\": null,\n"
				+ "        \"combinedNetObligation\": null,\n"
				+ "        \"combinedNetValuation\": null\n"
				+ "    },\n"
				+ "    \"eligibilityComputeType\": \"proposed eligibility\",\n"
				+ "    \"securedType\": \"non-bt\",\n"
				+ "    \"topUpRequirementAmount\": 0,\n"
				+ "    \"outstandingAmount\": 0,\n"
				+ "    \"proposedLoanAmount\": 2124919,\n"
				+ "    \"latestLoanEligibility\": 2124919\n"
				+ "}";
		
		Gson gson = new Gson();
		
		CalculateEligibility calculateEligibility = gson.fromJson(request, CalculateEligibility.class);

        doNothing().when(logger).debug(anyString(), any(), anyString());
        when(session.fireAllRules()).thenReturn(1);

        BRELoanEligiblityDetailsResponse response = breDroolsServiceImpl.getEligiblity(calculateEligibility, "12345");

        assertNotNull(response);
        assertEquals("1100000000043265", response.getbRELoanEligiblityDetails().get(0).getApplicationId());
    }

    @Test
    public void testGetEligiblity_Exception() {
        // Arrange
        CalculateEligibility calculateEligibility = null; // Invalid input to cause an exception

        // Mock behavior
        doNothing().when(logger).debug(anyString(), any(), anyString());

        // Act & Assert
        assertThrows(Exception.class, () -> breDroolsServiceImpl.getEligiblity(calculateEligibility, "12345"));
    }
}
