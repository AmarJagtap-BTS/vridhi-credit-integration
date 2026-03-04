package com.skaleup.credit.vridhi.helper;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;

import javax.jms.JMSException;

import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import com.amazon.sqs.javamessaging.message.SQSTextMessage;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.EventMessage;
import com.skaleup.credit.vridhi.bean.EventRequest;
import com.skaleup.credit.vridhi.model.LmsBusinessDate;
import com.skaleup.credit.vridhi.repository.LmsBusinessDateRepository;
import com.skaleup.credit.vridhi.service.impl.EventDetailServiceImpl;
import com.skaleup.credit.vridhi.service.impl.LmsApiIntegrationServiceImpl;

@ExtendWith(MockitoExtension.class)
class EventListenerTest {

	@InjectMocks
	private EventListener eventListener;

	@Mock
	private BFLLoggerUtilExt logger;

	@Mock
	private EventDetailServiceImpl eventDetailServiceImpl;
	
	@Mock
	private LmsBusinessDateRepository lmsBusinessDateRepository;  
	
	@Mock
	JSONObject jsonObject;
	
	@Mock
	SQSTextMessage txtMessage;
	
	@Mock
	LmsApiIntegrationServiceImpl lmsApiIntegrationServiceImpl;

	private EventRequest eventRequest = new EventRequest();
	private ObjectMapper mapper = new ObjectMapper();
	private EventMessage eventMessage;

	@BeforeEach
	public void setup() {
		MockitoAnnotations.initMocks(this);
		eventMessage = new EventMessage();
	}

	@Test
	void testConsumeEvent() throws JMSException, JsonProcessingException {
		SQSTextMessage txtMessage = new SQSTextMessage();
		eventRequest.setReferenceId("1234");
		eventRequest.setEventType("test");
		eventMessage.setPayload(eventRequest);
		JSONObject jsonObject = new JSONObject();
		mapper.writeValueAsString(eventMessage);
		jsonObject.put("Message", mapper.writeValueAsString(eventMessage));
		txtMessage.setText(jsonObject.toString());
		LmsBusinessDate businessDate=new LmsBusinessDate();
		businessDate.setBusinessdate("123");
		Mockito.when(lmsBusinessDateRepository.findByIsactive(any())).thenReturn(businessDate);
		assertNotNull(jsonObject);
		eventListener.consumeEvent(txtMessage);
	}
	
	@Test
	void testConsumeEvent_If_BusinessDateEmpty() throws JMSException, JsonProcessingException {
		SQSTextMessage txtMessage = new SQSTextMessage();
		eventRequest.setReferenceId("1234");
		eventRequest.setEventType("test");
		eventMessage.setPayload(eventRequest);
		
		JSONObject jsonObject = new JSONObject();
		mapper.writeValueAsString(eventMessage);
		jsonObject.put("Message", mapper.writeValueAsString(eventMessage));
		txtMessage.setText(jsonObject.toString());
		LmsBusinessDate businessDate=new LmsBusinessDate();
		Mockito.when(lmsBusinessDateRepository.findByIsactive(any())).thenReturn(null);
		assertNotNull(jsonObject);
		eventListener.consumeEvent(txtMessage);
	}
	
	@Test
	void testConsumeEvent_Exception() throws JMSException, JsonProcessingException {
		SQSTextMessage txtMessage = new SQSTextMessage();
		eventMessage.setPayload(null);
		JSONObject jsonObject = new JSONObject();
		mapper.writeValueAsString(eventMessage);
		jsonObject.put("Message", mapper.writeValueAsString(eventMessage));
		txtMessage.setText(jsonObject.toString());
		assertNotNull(jsonObject);
		eventListener.consumeEvent(txtMessage);
	}
	
	@Test
	public void onMessageTest() throws Exception {
		SQSTextMessage message = new SQSTextMessage();
		message.setText("{\n"
				+ "    \"headers\": {\n"
				+ "        \"cmptcorrid\": \"60492f8b b01f 41e5 b5ef ce3c3bbae2d4|1d2b2baf 727b 47fa 89eb 94d6bbe4a784\",\n"
				+ "        \"authtoken\": \"eyJhbGciOiJIUzI1NiJ9.eyJpc3MiOiJCYWphakZpblNlcnYiLCJleHAiOjE2NzQwNDY5ODgsImlhdCI6MTY3NDA0NTE4OCwic3ViIjoiYXV0aGVudGljYXRpb24iLCJsb2dpbiI6Ijg5MzUwMjQ4NTMiLCJ1c2VyVHlwZSI6MTF9.lRAtkDKhpnIQh15JJoERrjDm4_yI0AFF-pIIr0nLzyg\",\n"
				+ "        \"userKey\": \"8935024853\"\n"
				+ "    },\n"
				+ "    \"eventSchema\": null,\n"
				+ "    \"payload\": {\n"
				+ "        \"disbursementBean\": {\n"
				+ "            \"demographicInformation\": {\n"
				+ "                \"name\": {\n"
				+ "                    \"firstName\": \"Santanufdsfdsfdfdfddss\",\n"
				+ "                    \"middleName\": null,\n"
				+ "                    \"lastName\": \"Bhattacharjee\",\n"
				+ "                    \"salutationKey\": null,\n"
				+ "                    \"verification\": null\n"
				+ "                },\n"
				+ "                \"phoneNumber\": \"8600832843\",\n"
				+ "                \"dateOfBirth\": \"1991-11-17\",\n"
				+ "                \"gender\": {\n"
				+ "                    \"key\": 22.0,\n"
				+ "                    \"code\": \"M\",\n"
				+ "                    \"value\": \"Male\"\n"
				+ "                },\n"
				+ "                \"email\": [\n"
				+ "                    {\n"
				+ "                        \"typeKey\": 70.0,\n"
				+ "                        \"email\": \"vinod@gmail.com\",\n"
				+ "                        \"verification\": null,\n"
				+ "                        \"verifications\": null\n"
				+ "                    }\n"
				+ "                ],\n"
				+ "                \"maritalStatus\": {\n"
				+ "                    \"maritalStatusKey\": 27.0,\n"
				+ "                    \"maritalStatusCode\": \"M\",\n"
				+ "                    \"maritalStatusValue\": \"MARRIED\"\n"
				+ "                },\n"
				+ "                \"applicationId\": \"1100000000011817\",\n"
				+ "                \"personalPanNumber\": \"ALAPB0150H\",\n"
				+ "                \"nameAsPerPan\": null\n"
				+ "            },\n"
				+ "            \"occupationInformation\": {\n"
				+ "                \"occupationType\": {\n"
				+ "                    \"key\": 2.0,\n"
				+ "                    \"code\": \"SEMP\",\n"
				+ "                    \"value\": \"Business Owner\"\n"
				+ "                },\n"
				+ "                \"salariedDetail\": null,\n"
				+ "                \"businessOwnerDetails\": {\n"
				+ "                    \"businessName\": \"STATE BANK OF INDIA\",\n"
				+ "                    \"businessType\": {\n"
				+ "                        \"key\": 3.0,\n"
				+ "                        \"code\": \"PVT\",\n"
				+ "                        \"value\": \"Private Ltd.\"\n"
				+ "                    },\n"
				+ "                    \"natureOfBusiness\": {\n"
				+ "                        \"key\": 1.0,\n"
				+ "                        \"code\": \"B\",\n"
				+ "                        \"value\": \"AGRICULTURE AND ALLIED ACTIVITIES\"\n"
				+ "                    },\n"
				+ "                    \"industryType\": {\n"
				+ "                        \"key\": 1.0,\n"
				+ "                        \"code\": \"1\",\n"
				+ "                        \"value\": \"Automotive and Industrial Products\"\n"
				+ "                    },\n"
				+ "                    \"anualTurnover\": {\n"
				+ "                        \"key\": 5.0,\n"
				+ "                        \"code\": \"1\",\n"
				+ "                        \"value\": \"1-2 Cr.\"\n"
				+ "                    },\n"
				+ "                    \"businessVintage\": \"159\",\n"
				+ "                    \"proprieterName\": null,\n"
				+ "                    \"businessPan\": \"AAACR5055N\",\n"
				+ "                    \"gstNumber\": \"null\",\n"
				+ "                    \"profitAfterTax\": null,\n"
				+ "                    \"averageBankBalance\": 444444.0,\n"
				+ "                    \"netMonthlyIncome\": null,\n"
				+ "                    \"presentBusinessVintage\": null,\n"
				+ "                    \"officetype\": null,\n"
				+ "                    \"gstinDetails\": null,\n"
				+ "                    \"qualification\": null,\n"
				+ "                    \"specialization\": null,\n"
				+ "                    \"otherSpecialization\": null,\n"
				+ "                    \"yearOfGraduation\": null,\n"
				+ "                    \"yearOfPostGraduation\": null,\n"
				+ "                    \"regCouncil\": null,\n"
				+ "                    \"doctorRegistrationNumber\": null,\n"
				+ "                    \"hospital\": null,\n"
				+ "                    \"hospitalNameOther\": null,\n"
				+ "                    \"practiceType\": null,\n"
				+ "                    \"caRegistrationNumber\": null,\n"
				+ "                    \"certificateOfPracticeYear\": null,\n"
				+ "                    \"shopStatus\": null,\n"
				+ "                    \"corporateLinkageType\": null,\n"
				+ "                    \"businessNature\": null\n"
				+ "                },\n"
				+ "                \"profession\": null\n"
				+ "            },\n"
				+ "            \"address\": [\n"
				+ "                {\n"
				+ "                    \"addressKey\": \"25390\",\n"
				+ "                    \"addressType\": {\n"
				+ "                        \"key\": 48.0,\n"
				+ "                        \"code\": \"PERM\",\n"
				+ "                        \"value\": \"Permanent Address\"\n"
				+ "                    },\n"
				+ "                    \"resiType\": null,\n"
				+ "                    \"addressLine1\": \"null\",\n"
				+ "                    \"addressLine2\": \"null\",\n"
				+ "                    \"pincode\": \"411014\",\n"
				+ "                    \"city\": {\n"
				+ "                        \"key\": 1784.0,\n"
				+ "                        \"code\": \"1948\",\n"
				+ "                        \"value\": \"PUNE\"\n"
				+ "                    },\n"
				+ "                    \"state\": {\n"
				+ "                        \"key\": 257.0,\n"
				+ "                        \"code\": \"MH\",\n"
				+ "                        \"value\": \"MAHARASHTRA\"\n"
				+ "                    },\n"
				+ "                    \"country\": {\n"
				+ "                        \"key\": 91.0,\n"
				+ "                        \"code\": \"IND\",\n"
				+ "                        \"value\": \"India\"\n"
				+ "                    },\n"
				+ "                    \"preferredFlag\": true,\n"
				+ "                    \"addressSource\": \"JOURNEY\"\n"
				+ "                },\n"
				+ "                {\n"
				+ "                    \"addressKey\": \"23551\",\n"
				+ "                    \"addressType\": {\n"
				+ "                        \"key\": 50.0,\n"
				+ "                        \"code\": \"CURRENT\",\n"
				+ "                        \"value\": \"Current Address\"\n"
				+ "                    },\n"
				+ "                    \"resiType\": null,\n"
				+ "                    \"addressLine1\": \"null\",\n"
				+ "                    \"addressLine2\": \"null\",\n"
				+ "                    \"pincode\": \"411014\",\n"
				+ "                    \"city\": {\n"
				+ "                        \"key\": 1784.0,\n"
				+ "                        \"code\": \"1948\",\n"
				+ "                        \"value\": \"PUNE\"\n"
				+ "                    },\n"
				+ "                    \"state\": {\n"
				+ "                        \"key\": 257.0,\n"
				+ "                        \"code\": \"MH\",\n"
				+ "                        \"value\": \"MAHARASHTRA\"\n"
				+ "                    },\n"
				+ "                    \"country\": {\n"
				+ "                        \"key\": 91.0,\n"
				+ "                        \"code\": \"IND\",\n"
				+ "                        \"value\": \"India\"\n"
				+ "                    },\n"
				+ "                    \"preferredFlag\": false,\n"
				+ "                    \"addressSource\": \"JOURNEY\"\n"
				+ "                }\n"
				+ "            ],\n"
				+ "            \"loanInformation\": {\n"
				+ "                \"loanAmount\": \"200000.0\",\n"
				+ "                \"loanTenure\": \"null\",\n"
				+ "                \"loanRoi\": \"21.0\",\n"
				+ "                \"fees\": [\n"
				+ "                    {\n"
				+ "                        \"feesKey\": 65993.0,\n"
				+ "                        \"appLoanPricingKey\": null,\n"
				+ "                        \"feesInPercent\": 0.0,\n"
				+ "                        \"feesInAmount\": 0.0,\n"
				+ "                        \"feeCode\": \"STAMPFEE\"\n"
				+ "                    },\n"
				+ "                    {\n"
				+ "                        \"feesKey\": 65994.0,\n"
				+ "                        \"appLoanPricingKey\": null,\n"
				+ "                        \"feesInPercent\": 0.0,\n"
				+ "                        \"feesInAmount\": 0.0,\n"
				+ "                        \"feeCode\": \"CONV\"\n"
				+ "                    },\n"
				+ "                    {\n"
				+ "                        \"feesKey\": 65995.0,\n"
				+ "                        \"appLoanPricingKey\": null,\n"
				+ "                        \"feesInPercent\": 2.0,\n"
				+ "                        \"feesInAmount\": 4000.0,\n"
				+ "                        \"feeCode\": \"PROCFEE\"\n"
				+ "                    }\n"
				+ "                ],\n"
				+ "                \"netDisbursementAmount\": \"196000.0\",\n"
				+ "                \"emiStartDate\": \"Thu Feb 02 00:00:00 IST 2023\"\n"
				+ "            },\n"
				+ "            \"bankInfo\": [\n"
				+ "                {\n"
				+ "                    \"bankDetailsKey\": 4151.0,\n"
				+ "                    \"accoutNumber\": \"026291800001191\",\n"
				+ "                    \"userAttributeKey\": \"11817\",\n"
				+ "                    \"branchKey\": \"97532\",\n"
				+ "                    \"impsStatus\": null,\n"
				+ "                    \"impsKey\": \"null\",\n"
				+ "                    \"source\": \"JOURNEY\",\n"
				+ "                    \"bankAccountTypeKey\": \"22\",\n"
				+ "                    \"impsNameMatch\": \"null\",\n"
				+ "                    \"finalMandateKey\": \"null\",\n"
				+ "                    \"systemSelectedMandateKey\": \"null\",\n"
				+ "                    \"bankAccountCatagory\": \"1\",\n"
				+ "                    \"beneficiaryType\": \"3\",\n"
				+ "                    \"preferedBank\": false,\n"
				+ "                    \"beneficiaryNames\": null,\n"
				+ "                    \"holderName\": \"Santanu Bhattacharjee\",\n"
				+ "                    \"bankMasterKey\": \"532\",\n"
				+ "                    \"mandateAddedBy\": null,\n"
				+ "                    \"paymentMode\": \"DD\",\n"
				+ "                    \"ifscCode\": \"YESB0000262\"\n"
				+ "                },\n"
				+ "                {\n"
				+ "                    \"bankDetailsKey\": 4150.0,\n"
				+ "                    \"accoutNumber\": \"026291800001191\",\n"
				+ "                    \"userAttributeKey\": \"11817\",\n"
				+ "                    \"branchKey\": \"97532\",\n"
				+ "                    \"impsStatus\": \"VALID\",\n"
				+ "                    \"impsKey\": \"26\",\n"
				+ "                    \"source\": \"journey\",\n"
				+ "                    \"bankAccountTypeKey\": \"22\",\n"
				+ "                    \"impsNameMatch\": \"1\",\n"
				+ "                    \"finalMandateKey\": \"9445\",\n"
				+ "                    \"systemSelectedMandateKey\": \"9445\",\n"
				+ "                    \"bankAccountCatagory\": \"2\",\n"
				+ "                    \"beneficiaryType\": \"3\",\n"
				+ "                    \"preferedBank\": false,\n"
				+ "                    \"beneficiaryNames\": null,\n"
				+ "                    \"holderName\": \"Santanu Bhattacharjee\",\n"
				+ "                    \"bankMasterKey\": \"532\",\n"
				+ "                    \"mandateAddedBy\": null,\n"
				+ "                    \"paymentMode\": \"DD\",\n"
				+ "                    \"ifscCode\": \"YESB0000262\"\n"
				+ "                }\n"
				+ "            ],\n"
				+ "            \"mandateInformation\": [\n"
				+ "                {\n"
				+ "                    \"mandateBitlyUrl\": null,\n"
				+ "                    \"transactionMessage\": null,\n"
				+ "                    \"mandateReference\": \"9445\",\n"
				+ "                    \"chanelMandateRefId\": \"9cebcb5b5e18575ae6\",\n"
				+ "                    \"chanelTransactionId\": null,\n"
				+ "                    \"modeofPayment\": null,\n"
				+ "                    \"status\": \"CREATED\",\n"
				+ "                    \"micrCode\": \"400532038\",\n"
				+ "                    \"authenticationTime\": null,\n"
				+ "                    \"umrn\": null,\n"
				+ "                    \"enachId\": null,\n"
				+ "                    \"authMode\": null,\n"
				+ "                    \"channel\": \"NUPAY\",\n"
				+ "                    \"mandateCategory\": null,\n"
				+ "                    \"limit\": 200000.0,\n"
				+ "                    \"availableLimit\": null,\n"
				+ "                    \"userInfo\": {\n"
				+ "                        \"name\": \"Santanu Bhattacharjee\",\n"
				+ "                        \"applicantKey\": \"534002\",\n"
				+ "                        \"mobileNumber\": 8.600832843E9,\n"
				+ "                        \"emailId\": \"vinod@gmail.com\"\n"
				+ "                    },\n"
				+ "                    \"destinationBankInfo\": {\n"
				+ "                        \"accountNumber\": \"026291800001191\",\n"
				+ "                        \"ifscCode\": \"YESB0000262\",\n"
				+ "                        \"accountType\": \"Savings\",\n"
				+ "                        \"bankName\": \"YES BANK LTD\"\n"
				+ "                    },\n"
				+ "                    \"mandateSchedule\": [\n"
				+ "                        {\n"
				+ "                            \"repaymentRefKey\": \"6349\",\n"
				+ "                            \"isRecurring\": true,\n"
				+ "                            \"frequency\": \"monthly\",\n"
				+ "                            \"firstCollectionDate\": \"2022-12-20 10:06:33.0\",\n"
				+ "                            \"status\": \"CREATED\",\n"
				+ "                            \"numberOfPayments\": 120.0,\n"
				+ "                            \"ammount\": 7394.0,\n"
				+ "                            \"validThrough\": \"2032-12-19 10:06:33.0\",\n"
				+ "                            \"productInfo\": {\n"
				+ "                                \"applicationKey\": \"1100000000011816\",\n"
				+ "                                \"productCategoryCode\": \"10002\",\n"
				+ "                                \"productCode\": \"11\",\n"
				+ "                                \"principal\": \"4\",\n"
				+ "                                \"productMasterKey\": \"69\"\n"
				+ "                            }\n"
				+ "                        }\n"
				+ "                    ],\n"
				+ "                    \"mandateExpiryDate\": \"2042-12-19 10:06:33.0\",\n"
				+ "                    \"mandateCreationSource\": \"JOURNEYEMANDATE\",\n"
				+ "                    \"mandateUpdateSource\": \"JOURNEYEMANDATE\",\n"
				+ "                    \"barcode\": null,\n"
				+ "                    \"channelRedirectionUrl\": \"https:\\/\\/uat.emandate.in\\/customers\\/9cebcb5b5e18575ae6\",\n"
				+ "                    \"finnOneECSId\": null,\n"
				+ "                    \"finnOneRepayMode\": null,\n"
				+ "                    \"finnOneSubRepayMode\": null,\n"
				+ "                    \"isActive\": 1.0,\n"
				+ "                    \"rejectionCode\": null,\n"
				+ "                    \"rejectionReason\": null\n"
				+ "                }\n"
				+ "            ],\n"
				+ "            \"bankInformation\": [\n"
				+ "                {\n"
				+ "                    \"bankAccountNumber\": \"026291800001191\",\n"
				+ "                    \"ifscCode\": \"YESB0000262\",\n"
				+ "                    \"micr\": \"400532038\",\n"
				+ "                    \"accountType\": {\n"
				+ "                        \"key\": 22.0,\n"
				+ "                        \"code\": \"SA\",\n"
				+ "                        \"value\": \"Savings Account\"\n"
				+ "                    },\n"
				+ "                    \"accountCategory\": {\n"
				+ "                        \"key\": 1.0,\n"
				+ "                        \"code\": \"Disbursement\",\n"
				+ "                        \"value\": \"DISBURSEMENT\"\n"
				+ "                    },\n"
				+ "                    \"appBankDetailKey\": \"4151\"\n"
				+ "                },\n"
				+ "                {\n"
				+ "                    \"bankAccountNumber\": \"026291800001191\",\n"
				+ "                    \"ifscCode\": \"SBIN0031356\",\n"
				+ "                    \"micr\": \"400532038\",\n"
				+ "                    \"accountType\": {\n"
				+ "                        \"key\": 22.0,\n"
				+ "                        \"code\": \"SA\",\n"
				+ "                        \"value\": \"Savings Account\"\n"
				+ "                    },\n"
				+ "                    \"accountCategory\": {\n"
				+ "                        \"key\": 2.0,\n"
				+ "                        \"code\": \"Repayment\",\n"
				+ "                        \"value\": \"REPAYMENT\"\n"
				+ "                    },\n"
				+ "                    \"appBankDetailKey\": \"4150\"\n"
				+ "                }\n"
				+ "            ],\n"
				+ "            \"productDetails\": {\n"
				+ "                \"productList\": [\n"
				+ "                    {\n"
				+ "                        \"description\": \"BFL Business Loan\",\n"
				+ "                        \"annualFee\": 0.0,\n"
				+ "                        \"feature\": \"\",\n"
				+ "                        \"rewardPoint\": null,\n"
				+ "                        \"promotionalOffer\": \"\",\n"
				+ "                        \"approvalChances\": null,\n"
				+ "                        \"cardTag\": \"Pre Approved\",\n"
				+ "                        \"isEligible\": 1.0,\n"
				+ "                        \"priorityOrder\": 2.0,\n"
				+ "                        \"productCode\": \"BFLBOL\",\n"
				+ "                        \"isSmallTicket\": null,\n"
				+ "                        \"productListingKey\": null,\n"
				+ "                        \"l3productCode\": \"BFLBOL\",\n"
				+ "                        \"roi\": null,\n"
				+ "                        \"emi\": null,\n"
				+ "                        \"feesList\": null,\n"
				+ "                        \"preApproved\": null,\n"
				+ "                        \"productSize\": null,\n"
				+ "                        \"bScore\": 10.0,\n"
				+ "                        \"l4ProductKey\": 108.0,\n"
				+ "                        \"l4ProductCode\": \"BFLBOLTL\",\n"
				+ "                        \"principalSelectedByCustomer\": null,\n"
				+ "                        \"loanTypeName\": null,\n"
				+ "                        \"perfiosRequiredFlag\": \"0\",\n"
				+ "                        \"statementToBeCollected\": 6.0,\n"
				+ "                        \"ctaName\": \"Accept Offer\",\n"
				+ "                        \"fppApplicable\": false,\n"
				+ "                        \"cvRequired\": null,\n"
				+ "                        \"riskoffertype\": \"BANKING\",\n"
				+ "                        \"isSelected\": \"N\",\n"
				+ "                        \"emailverificationrequiredflag\": null,\n"
				+ "                        \"requiredLoanAmount\": 200000.0,\n"
				+ "                        \"tenor\": 60.0,\n"
				+ "                        \"toBeDisplayedOnListingPage\": true,\n"
				+ "                        \"eligibilityAmount\": 2500000.0,\n"
				+ "                        \"principalKey\": 4.0,\n"
				+ "                        \"honouredPricingSource\": null,\n"
				+ "                        \"segmentReRunFlag\": null,\n"
				+ "                        \"gstRequiredflag\": true\n"
				+ "                    }\n"
				+ "                ]\n"
				+ "            },\n"
				+ "            \"appDocumentDetail\": [\n"
				+ "                {\n"
				+ "                    \"appdockey\": 163409.0,\n"
				+ "                    \"appattrbkey\": 11816.0,\n"
				+ "                    \"documenturl\": \"APPLICATION_1100000000011816\\/PAN_CARD_7817f615-3b3b-46b0-a942-02e135b6cf18_453000000.jpg\",\n"
				+ "                    \"documentid\": \"945951\",\n"
				+ "                    \"documenttype\": \"INDIVIDUAL_PAN\"\n"
				+ "                },\n"
				+ "                {\n"
				+ "                    \"appdockey\": 163410.0,\n"
				+ "                    \"appattrbkey\": 11816.0,\n"
				+ "                    \"documenturl\": \"APPLICATION_1100000000011816\\/AADHAR_CARD_9704f290-d291-4f07-bf1c-b1d63c890ba1_535000000.jpg,APPLICATION_1100000000011816\\/AADHAR_CARD_4791f8da-bcd1-486a-b975-48bca6a0b318_540000000.webp\",\n"
				+ "                    \"documentid\": \"945953\",\n"
				+ "                    \"documenttype\": \"AADHAR_CARD\"\n"
				+ "                }\n"
				+ "            ]\n"
				+ "        },\n"
				+ "        \"applicationId\": \"1100000000011834\",\n"
				+ "        \"transactionId\": \"11000000000118341674045209508\",\n"
				+ "        \"timestamp\": \"1674045209508\",\n"
				+ "        \"source\": \"JOURNEY\",\n"
				+ "        \"preChecks\": {\n"
				+ "            \"disbursementAcctFlag\": true,\n"
				+ "            \"mandateFlag\": true,\n"
				+ "            \"permanentAddressFlag\": true,\n"
				+ "            \"currentAddressFlag\": true,\n"
				+ "            \"esignFlag\": false,\n"
				+ "            \"repaymentAcctFlag\": true,\n"
				+ "            \"creditApprovalFlag\": true\n"
				+ "        }\n"
				+ "    },\n"
				+ "    \"messageFilterAttributes\": null,\n"
				+ "    \"eventName\": \"ambit-initiate-disbursement\",\n"
				+ "    \"eventType\": \"ambit-initiate-disbursement\"\n"
				+ "}");
		eventListener.onMessage(message);

	}

	@Test
	public void onMessageTestException() throws Exception {
		SQSTextMessage message = new SQSTextMessage();
		message.setText("{\"message\"}");
		assertThrows(Exception.class, () -> {
			eventListener.onMessage(message);
		});
	}

	@Test
	public void onMessageTestJMSException() throws JMSException {
		Mockito.doThrow(new JMSException("error")).when(txtMessage).acknowledge();
		assertThrows(Exception.class, () -> {
			eventListener.onMessage(txtMessage);
		});
	}

}
