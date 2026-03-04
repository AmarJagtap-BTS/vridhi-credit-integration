//package com.skaleup.credit.vridhi.helper;
//
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.MockitoAnnotations;
//import org.mockito.junit.jupiter.MockitoExtension;
//
//import com.finservmarkets.b2b.platform.loging.BFLLoggerUtil;
//
//@ExtendWith(MockitoExtension.class)
//public class LmsApiHelperTest {
//
//	@InjectMocks
//	private LmsApiHelper lmsApiHelper;
//	
//	@Mock
//	BFLLoggerUtil logger;
//
//	@BeforeEach
//	public void setup() {
//		MockitoAnnotations.initMocks(this);
//	}
//	
//	@Test
//	public void callLmsApiTest() {
//		String reqString = "{\n"
//				+ "    \"AUTHENTICATION\": {\n"
//				+ "        \"APP_NAME\": \"MIFIN\",\n"
//				+ "        \"USER_ID\": \"1000000023\",\n"
//				+ "        \"APP_PASS\": \"PASS@123\",\n"
//				+ "        \"IPADDRESS\": \"10.1.6.219\",\n"
//				+ "        \"DEVICE_ID\": \"CRM360\",\n"
//				+ "        \"LONGITUDE\": \"77.3877269\",\n"
//				+ "        \"LATITUDE\": \"28.6127356\",\n"
//				+ "        \"APP_VERSION\": \"\",\n"
//				+ "        \"UNIQUE_REQUEST_ID\": \"HL001020\"\n"
//				+ "    },\n"
//				+ "    \"BASICINFO\": {\n"
//				+ "        \"APPLICANT_CODE\": \"\",\n"
//				+ "        \"OFFHOUSENO\": \"OADDR1\",\n"
//				+ "        \"SEC_SOURCING_AGENT\": \"\",\n"
//				+ "        \"INDIVIDUAL_PERMEMAIL\": \"ABC@GMAIL.COM\",\n"
//				+ "        \"PERMPHONE\": \"\",\n"
//				+ "        \"SOCIAL_CATEGORY\": \"\",\n"
//				+ "        \"SEC_SOURCING_CHANNEL\": \"\",\n"
//				+ "        \"FATHER_MNAME\": \"M\",\n"
//				+ "        \"OFFCITY\": \"110\",\n"
//				+ "        \"LOANAMOUNT\": \"5000000\",\n"
//				+ "        \"RES_YROFSTAYATCURRAREA\": \"5\",\n"
//				+ "        \"DATE_OF_INCORPORATION\": \"\",\n"
//				+ "        \"TENOR\": \"60\",\n"
//				+ "        \"PERMCITY\": \"110\",\n"
//				+ "        \"OFFPHONE\": \"\",\n"
//				+ "        \"COMPANY_PAN\": \"\",\n"
//				+ "        \"OFF_YROFSTAYATCURRAREA\": \"4\",\n"
//				+ "        \"MAILING_ADDRESS\": \"P\",\n"
//				+ "        \"PERMLANDMARK\": \"PLANDMARK\",\n"
//				+ "        \"DESTINATION_ADDRESS\": \"P\",\n"
//				+ "        \"NAME_AS_PER_AADHAAR\": \"\",\n"
//				+ "        \"PERMDISTRICT\": \"PDISTRICT\",\n"
//				+ "        \"RESIHOUSENO\": \"RESADDR1\",\n"
//				+ "        \"OFFMOBILE\": \"8976656789\",\n"
//				+ "        \"CKYC_ID\": \"\",\n"
//				+ "        \"CONSTITUTION\": \"1000000020\",\n"
//				+ "        \"OFFPINCODE\": \"110001\",\n"
//				+ "        \"PERMAREANAME\": \"Presaddr3\",\n"
//				+ "        \"RESGSTINNO\": \"\",\n"
//				+ "        \"YEARSATRESI\": \"10\",\n"
//				+ "        \"SEGMENT\": \"1000000041\",\n"
//				+ "        \"RESIMOBILE2\": \"9205603722\",\n"
//				+ "        \"OFFAREANAME\": \"OADDR3\",\n"
//				+ "        \"NO_OF_OTHER_DEPENDENTS\": \"1\",\n"
//				+ "        \"FATHER_FNAME\": \"SAM\",\n"
//				+ "        \"NO_OF_DEP_CHILD\": \"2\",\n"
//				+ "        \"YEARSATPERM\": \"0\",\n"
//				+ "        \"KEY_CONTACT_PERSON\": \"\",\n"
//				+ "        \"ADHAAR_AS_KYC\": \"N\",\n"
//				+ "        \"FATHER_LNAME\": \"GILBERT\",\n"
//				+ "        \"PERMPINCODE\": \"110001\",\n"
//				+ "        \"PERMHOUSENO\": \"307\",\n"
//				+ "        \"OFFSTREETNO\": \"STREET2\",\n"
//				+ "        \"OFFDISTRICT\": \"ODISTRICT\",\n"
//				+ "        \"OFFCOMPANYNAME\": \"VRIDHI\",\n"
//				+ "        \"RESILANDMARK\": \"RESLANDMARK\",\n"
//				+ "        \"LNAME\": \"GILBERT\",\n"
//				+ "        \"ALIAS\": \"\",\n"
//				+ "        \"PERMSTREETNO\": \"STREET1\",\n"
//				+ "        \"OFFFAX\": \"\",\n"
//				+ "        \"SEC_SOURCING_CHANNEL_TYPE\": \"\",\n"
//				+ "        \"PURPOSEOFLOAN\": \"1000002361\",\n"
//				+ "        \"OFF_GSTINNO\": \"\",\n"
//				+ "        \"CLUSTER_VAL\": \"1000000199\",\n"
//				+ "        \"RELATIONSHIP_MGR\": \"1000000086\",\n"
//				+ "        \"RESIMOBILE\": \"9205603711\",\n"
//				+ "        \"OFFEXT\": \"\",\n"
//				+ "        \"RESIPHONE2\": \"\",\n"
//				+ "        \"OFFSTATE\": \"1000000029\",\n"
//				+ "        \"PERMACCOMODATIONTYPE\": \"1000000001\",\n"
//				+ "        \"OFFEMAIL\": \"OMAIL@GMAIL.COM\",\n"
//				+ "        \"RESISTREETNO\": \"RESADDR2\",\n"
//				+ "        \"CUST_CATEGORY\": \"\",\n"
//				+ "        \"PERMMOBILE\": \"9276578960\",\n"
//				+ "        \"PERMSTATE\": \"1000000029\",\n"
//				+ "        \"RESICITY\": \"110\",\n"
//				+ "        \"OFFACCOMODATIONTYPE\": \"1000000001\",\n"
//				+ "        \"SOURCING_CHANNEL\": \"\",\n"
//				+ "        \"PERM_GSTINNO\": \"\",\n"
//				+ "        \"SOURCING_AGENT\": \"\",\n"
//				+ "        \"CUSTOMER_CREDIT_INFO\": \"\",\n"
//				+ "        \"MNAME\": \"M\",\n"
//				+ "        \"AFFORD_EMI\": \"30000\",\n"
//				+ "        \"RESIACCOMODATIONTYPE\": \"1000000001\",\n"
//				+ "        \"AUTHORIZED_CAPITAL\": \"\",\n"
//				+ "        \"PRODUCT\": \"1000000047\",\n"
//				+ "        \"CUSTENTITYTYPE\": \"1000000001\",\n"
//				+ "        \"PROMOTIONSCHEME\": \"\",\n"
//				+ "        \"YEARSATOFFICE\": \"12\",\n"
//				+ "        \"SOURCING_CHANNEL_TYPE\": \"\",\n"
//				+ "        \"MARITAL_STATUS\": \"1000000002\",\n"
//				+ "        \"FNAME\": \"JERREMY\",\n"
//				+ "        \"MONTHSATRESI\": \"5\",\n"
//				+ "        \"EDUQULIFICATION\": \"1000000006\",\n"
//				+ "        \"MONTHSATPERM\": \"2\",\n"
//				+ "        \"MONTHSATOFFICE\": \"3\",\n"
//				+ "        \"PANNO\": \"DKMHY5647V\",\n"
//				+ "        \"TINNO\": \"\",\n"
//				+ "        \"CLUSTER_DESCRIPTION\": \"SERVICE\",\n"
//				+ "        \"RESIPHONE\": \"05942-233567\",\n"
//				+ "        \"GROUP_NAME\": \"\",\n"
//				+ "        \"SALUATION\": \"1000000003\",\n"
//				+ "        \"RESIPINCODE\": \"110001\",\n"
//				+ "        \"REGISTRATION_NO\": \"\",\n"
//				+ "        \"SCHEME\": \"1000000311\",\n"
//				+ "        \"USER_ID\": \"\",\n"
//				+ "        \"RESIEMAIL\": \"REMAIL@GMAIL.COM\",\n"
//				+ "        \"TYPE_OF_LOAN\": \"1000000032\",\n"
//				+ "        \"OFFLANDMARK\": \"OLANDMARK\",\n"
//				+ "        \"GST_APPLICABLE\": \"N\",\n"
//				+ "        \"BRANCH\": \"1000000079\",\n"
//				+ "        \"FORMNO\": \"100010020\",\n"
//				+ "        \"RESISTATE\": \"1000000029\",\n"
//				+ "        \"DATEOFBIRTH\": \"13-MAR-1994\",\n"
//				+ "        \"GENDER\": \"1000000002\",\n"
//				+ "        \"CIN\": \"\",\n"
//				+ "        \"TYPE_OF_BUSINESS\": \"1000000111\",\n"
//				+ "        \"RELATIONSHIP_MANAGER\": \"1000000049\",\n"
//				+ "        \"OFF_GST_APPLICABLE\": \"N\",\n"
//				+ "        \"PERM_GST_APPLICABLE\": \"N\",\n"
//				+ "        \"RES_GST_APPLICABLE\": \"N\",\n"
//				+ "        \"IS_PAN_AVAILABLE\": \"Y\",\n"
//				+ "        \"RESIDISTRICT\": \"RESDISTRICT\"\n"
//				+ "    },\n"
//				+ "    \"P_FORM60\": \"\"\n"
//				+ "}";
//		String url = "https://atlasuat.vridhihomefinance.in/miFinServices/api/newLoan.do";
//		lmsApiHelper.callLmsApi(reqString, url);
//	}
//}
