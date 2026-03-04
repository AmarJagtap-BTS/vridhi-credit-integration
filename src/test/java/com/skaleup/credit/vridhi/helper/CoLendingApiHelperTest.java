package com.skaleup.credit.vridhi.helper;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ResourceUtils;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import com.finservmarkets.b2b.platform.loging.BFLLoggerUtil;
import com.skaleup.credit.vridhi.bean.DocumentAttachment;
import com.skaleup.credit.vridhi.bean.QualificationMaster;
import com.skaleup.credit.vridhi.bean.bhn.BHNResponse;
import com.skaleup.credit.vridhi.bean.bhn.BankMaster;
import com.skaleup.credit.vridhi.bean.bhn.DocumentUploadRequest;
import com.skaleup.credit.vridhi.bean.bhn.LoginResponse;
import com.skaleup.credit.vridhi.bean.bhn.PincodeMaster;

@ExtendWith(MockitoExtension.class)
public class CoLendingApiHelperTest {

	@InjectMocks
	private CoLendingApiHelper coLendingApiHelper;

	@Mock
	private BFLLoggerUtil logger;

	@Mock
	private RestTemplate restTemplate;

	@Mock
	private ApiCallHelper apiCallHelper;

	@Test
	@SuppressWarnings("unchecked")
	void test_getToken() {
		when(apiCallHelper.invokeRestEndpoint(Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(),
				Mockito.any())).thenReturn(new ResponseEntity(getLoginResponse(), HttpStatus.OK));
		assertNotNull(coLendingApiHelper.getToken());
	}

	@Test
	@SuppressWarnings("unchecked")
	void test_getPincode() {
		when(apiCallHelper.invokeRestEndpoint(Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(),
				Mockito.any())).thenReturn(new ResponseEntity(getLoginResponse(), HttpStatus.OK))
				.thenReturn(new ResponseEntity(getBHNResponseWithPincodeMaster(), HttpStatus.OK));
		assertNotNull(coLendingApiHelper.getPincode("411014"));
	}

	@Test
	@SuppressWarnings("unchecked")
	void test_getBank() {
		when(apiCallHelper.invokeRestEndpoint(Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(),
				Mockito.any())).thenReturn(new ResponseEntity(getLoginResponse(), HttpStatus.OK))
				.thenReturn(new ResponseEntity(getBankMaster(), HttpStatus.OK));
		assertNotNull(coLendingApiHelper.getBank("SBIN0001234"));
	}

	@Test
	void test_getQualificationMaster() {
		when(apiCallHelper.invokeRestEndpoint(Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(),
				Mockito.any())).thenReturn(new ResponseEntity(getLoginResponse(), HttpStatus.OK))
				.thenReturn(new ResponseEntity(getBHNResponseWithQualificationMaster(), HttpStatus.OK));
		assertNotNull(coLendingApiHelper.getQualificationMaster("Test"));
	}
	
	
	
	
	@Test
	@SuppressWarnings("unchecked")
	void test_uploadDocument() throws IOException {
		File file = ResourceUtils.getFile("classpath:Test.pdf");
		DocumentUploadRequest request = new DocumentUploadRequest();
		request.setCaseId("deb08281-fc3e-495b-9d95-75f5e1f143b6");
		request.setApplicantId("446597");
		request.setDocumentType("adhaar");
		request.setDocumentFor("applicant");
		request.setDocumentLink("file://" + file.getAbsolutePath());
		
		String str = "{\n"
				+ "    \"status\": \"success\",\n"
				+ "    \"data\": {\n"
				+ "        \"document_id\": 22761\n"
				+ "    },\n"
				+ "    \"message\": \"success\"\n"
				+ "}";
		
		
		when(apiCallHelper.invokeRestEndpoint(Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(),
				Mockito.any())).thenReturn(new ResponseEntity(getLoginResponse(), HttpStatus.OK));
		when(apiCallHelper.excuteDocumentPushRestCall(Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any()))
		.thenReturn(new ResponseEntity(str, HttpStatus.OK));
		DocumentAttachment attachment = new DocumentAttachment();
		attachment.setDocumentName("123");
		attachment.setDocumentFormat("123");
		assertNotNull(coLendingApiHelper.uploadDocument(request, attachment));
	}

	private LoginResponse getLoginResponse() {
		return new LoginResponse().setToken("test").setTokenType("Bearer").setExpiresInMinutes(60);
	}

	private BHNResponse getBHNResponseWithPincodeMaster() {
		PincodeMaster pincodeMaster = new PincodeMaster().setCityId(20061).setCityName("Pune").setDistrict("Pune")
				.setIsAspire(0).setLocationName("Pune").setPincode("411014").setStateId(19771)
				.setStateName("Maharashtra").setStateShortCode("MH").setTaluka("Kharadi").setTier(1);
		return new BHNResponse().setStatus("success").setData(pincodeMaster).setMessage("success");
	}

	
	private BHNResponse getBHNResponseWithQualificationMaster() {
		QualificationMaster qualificationMaster = new QualificationMaster();
		qualificationMaster.setName("Test");
		return new BHNResponse().setStatus("success").setData(List.of(qualificationMaster)).setMessage("success");
	}
	
	
	private BankMaster getBankMaster() {
		return new BankMaster().setBankId(74).setBank("Yes Bank").setBranch("Lower Parel")
				.setAddress("Ground Floor, Lodha Supremus, Senapati Bapat Marg, Lower Parel, Mumbai – 400013")
				.setCity("GREATER BOMBAY").setDistrict("MUMBAI").setState("Maharashtra");
	}
	
	private BHNResponse getBHNResponseWithDocumentId() {
		return new BHNResponse().setStatus("success").setData("{\"document_id\": 22761}").setMessage("success");
	}
	
	
	@Test
	@SuppressWarnings("unchecked")
	void uploadBureauDocument_returnsResponseForValidRequest() {
		DocumentUploadRequest request = new DocumentUploadRequest();
		request.setCaseId("case123");
		request.setApplicantId("applicant456");
		request.setDocumentType("type789");
		request.setDocumentFor("applicant");
		request.setDocumentLink("<html>Test Document</html>");

		String responseJson = "{\n" + "    \"status\": \"success\",\n" + "    \"data\": {\n"
				+ "        \"document_id\": 12345\n" + "    },\n" + "    \"message\": \"success\"\n" + "}";

		when(apiCallHelper.invokeRestEndpoint(Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(),
				Mockito.any())).thenReturn(new ResponseEntity(getLoginResponse(), HttpStatus.OK));

		when(apiCallHelper.excuteDocumentPushRestCall(Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any()))
				.thenReturn(new ResponseEntity(responseJson, HttpStatus.OK));

		BHNResponse response = coLendingApiHelper.uploadBureauDocument(request, "application123");
		assertNotNull(response);
		assertEquals("success", response.getStatus());
	}

	@Test
	void uploadBureauDocument_Exception() {
		DocumentUploadRequest request = new DocumentUploadRequest();
		request.setCaseId("case123");
		request.setApplicantId("applicant456");
		request.setDocumentType("type789");
		request.setDocumentFor("applicant");
		request.setDocumentLink("<html>Test Document</html>");
		BHNResponse response = coLendingApiHelper.uploadBureauDocument(request, "application123");
		assertNull(response);
	}
	
	@Test
	void convertHtmlToMultipartFile_createsValidMultipartFile() throws IOException {
	    String htmlString = "<html><body>Test Content</body></html>";
	    String fileName = "testFile";

	    MultipartFile result = CoLendingApiHelper.convertHtmlToMultipartFile(htmlString, fileName);

	    assertNotNull(result);
	    assertEquals(fileName + ".html", result.getOriginalFilename());
	    assertEquals("text/html", result.getContentType());
	    assertArrayEquals(htmlString.getBytes(StandardCharsets.UTF_8), result.getBytes());
	}

	@Test
	void convertHtmlToMultipartFile_handlesEmptyHtmlString() throws IOException {
	    String htmlString = "";
	    String fileName = "emptyFile";

	    MultipartFile result = CoLendingApiHelper.convertHtmlToMultipartFile(htmlString, fileName);

	    assertNotNull(result);
	    assertEquals(fileName + ".html", result.getOriginalFilename());
	    assertEquals("text/html", result.getContentType());
	    assertArrayEquals(htmlString.getBytes(StandardCharsets.UTF_8), result.getBytes());
	}


	@Test
	void convertHtmlToMultipartFile_handlesSpecialCharactersInHtmlString() throws IOException {
	    String htmlString = "<html><body>Special & Characters</body></html>";
	    String fileName = "specialFile";

	    MultipartFile result = CoLendingApiHelper.convertHtmlToMultipartFile(htmlString, fileName);

	    assertNotNull(result);
	    assertEquals(fileName + ".html", result.getOriginalFilename());
	    assertEquals("text/html", result.getContentType());
	    assertArrayEquals(htmlString.getBytes(StandardCharsets.UTF_8), result.getBytes());
	}
	
	@Test
	void testGetcharges() {
		when(apiCallHelper.invokeRestEndpoint(Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(),
				Mockito.any())).thenReturn(new ResponseEntity(getLoginResponse(), HttpStatus.OK))
				.thenReturn(new ResponseEntity(getcharges(), HttpStatus.OK));
		coLendingApiHelper.getcharges("1234", "1234");
	}
	
	private BHNResponse getcharges() {
		return new BHNResponse().setStatus("success")
				.setData("[\n" + "    {\n" + "        \"id\": 7,\n" + "        \"name\": \"CERSAI Charges\",\n"
						+ "        \"iden_key\": \"cersai_charges\",\n" + "        \"is_penalty\": 0,\n"
						+ "        \"charges_at_time\": \"approval\",\n"
						+ "        \"display_at_time\": \"approval\",\n"
						+ "        \"created_at\": \"2022-07-29T11:47:45.000000Z\",\n"
						+ "        \"updated_at\": \"2022-10-20T07:38:50.000000Z\",\n" + "        \"hfc_share\": 0,\n"
						+ "        \"ahfc_share\": 100,\n" + "        \"apr_status\": null\n" + "    }\n" + "]")
				.setMessage("success");
	} 
	
}
