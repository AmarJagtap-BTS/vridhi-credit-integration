package com.skaleup.credit.vridhi.service.impl;

import static org.junit.Assert.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.google.gson.Gson;
import com.skaleup.credit.vridhi.bean.CoLendingMongoBean;
import com.skaleup.credit.vridhi.bean.Document;
import com.skaleup.credit.vridhi.bean.DocumentAttachment;
import com.skaleup.credit.vridhi.bean.Documents;
import com.skaleup.credit.vridhi.bean.LoanParameter;
import com.skaleup.credit.vridhi.bean.QualificationMaster;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;
import com.skaleup.credit.vridhi.bean.bhn.ApplicantResponse;
import com.skaleup.credit.vridhi.bean.bhn.BHNResponse;
import com.skaleup.credit.vridhi.bean.bhn.BankMaster;
import com.skaleup.credit.vridhi.bean.bhn.CreateApplicationResponse;
import com.skaleup.credit.vridhi.bean.bhn.PincodeMaster;
import com.skaleup.credit.vridhi.bean.bhn.Reference;
import com.skaleup.credit.vridhi.bean.colending.Address;
import com.skaleup.credit.vridhi.bean.colending.ApplicantData;
import com.skaleup.credit.vridhi.bean.colending.ApplicationData;
import com.skaleup.credit.vridhi.bean.colending.ApplicationDataMongoBean;
import com.skaleup.credit.vridhi.bean.colending.BankDetail;
import com.skaleup.credit.vridhi.bean.colending.FeeDetail;
import com.skaleup.credit.vridhi.bean.colending.InsuranceDetail;
import com.skaleup.credit.vridhi.bean.colending.Mortgagefeedetail;
import com.skaleup.credit.vridhi.bean.colending.PropertyDetail;
import com.skaleup.credit.vridhi.helper.ApiCallHelper;
import com.skaleup.credit.vridhi.helper.CoLendingApiHelper;
import com.skaleup.credit.vridhi.model.ColendingEmploymentType;
import com.skaleup.credit.vridhi.model.ColendingMaritalStatus;
import com.skaleup.credit.vridhi.model.ColendingProduct;
import com.skaleup.credit.vridhi.model.ColendingProductType;
import com.skaleup.credit.vridhi.model.ColendingPurposeOfLoan;
import com.skaleup.credit.vridhi.model.ColendingQualification;
import com.skaleup.credit.vridhi.model.ColendingResidenceType;
import com.skaleup.credit.vridhi.repository.ColendingEmploymentTypeRepository;
import com.skaleup.credit.vridhi.repository.ColendingMaritalStatusRepository;
import com.skaleup.credit.vridhi.repository.ColendingProductRepository;
import com.skaleup.credit.vridhi.repository.ColendingProductTypeRepository;
import com.skaleup.credit.vridhi.repository.ColendingPurposeOfLoanRepository;
import com.skaleup.credit.vridhi.repository.ColendingQualificationRepository;
import com.skaleup.credit.vridhi.repository.ColendingResidenceTypeRepository;
import com.skaleup.credit.vridhi.repository.MongoDBRepository;

@ExtendWith(MockitoExtension.class)
public class ColendingApiServiceImplTest {

	@InjectMocks
	private ColendingApiServiceImpl colendingApiServiceImpl;

	@Mock
	private BFLLoggerUtilExt logger;

	@Mock
	CoLendingApiHelper coLendingApiHelper;

	@Mock
	ApiCallHelper apiCallHelper;

	@Mock
	private MongoOperations vridhiDisbursementMongoTemplate;
	
	@Mock
	private ColendingProductRepository productRepository;

	@Mock
	private ColendingProductTypeRepository productTypeRepository;

	@Mock
	private ColendingPurposeOfLoanRepository purposeOfLoanRepository;

	@Mock
	private ColendingQualificationRepository qualificationRepository;

	@Mock
	private ColendingResidenceTypeRepository residenceTypeRepository;

	@Mock
	private ColendingEmploymentTypeRepository employmentTypeRepository;

	@Mock
	private ColendingMaritalStatusRepository maritalStatusRepository;

	@Mock
	private MongoDBRepository mongoDBRepository;
	
	@Mock
	private static ObjectMapper mapper = new ObjectMapper().configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES,
			false);

	private Gson gson = new Gson();


	@Test
	@SuppressWarnings("unchecked")
	void test_createApplication_Success() {
		when(coLendingApiHelper.getToken()).thenReturn("token");
		when(mongoDBRepository.fetchSingleObjectFromMongo(Mockito.any(), Mockito.any(), Mockito.any()))
				.thenReturn(List.of(new ApplicationDataMongoBean().setApplicationData(getApplicationData())));
		when(coLendingApiHelper.getPincode(Mockito.any())).thenReturn(getPincodeMaster());
		when(coLendingApiHelper.getBank(Mockito.any())).thenReturn(getBankMaster());
		when(apiCallHelper.invokeRestEndpoint(Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(),
				Mockito.any())).thenReturn(new ResponseEntity(getCreateApplicationBHNResonse(), HttpStatus.OK));
		List<CoLendingMongoBean> coLendingMongoBeans = new ArrayList<>();
		CoLendingMongoBean bean = new CoLendingMongoBean();
		bean.set_id("1234");
		coLendingMongoBeans.add(bean);
		
		when(productRepository.findByLoscodeAndPartneridAndIsactive(any(), any(), any())).thenReturn(new ColendingProduct());
		when(productTypeRepository.findByLoscodeAndPartneridAndIsactive(any(), any(), any())).thenReturn(new ColendingProductType());
		when(purposeOfLoanRepository.findByLoscodeAndPartneridAndIsactive(any(), any(), any())).thenReturn(new ColendingPurposeOfLoan());
		when(qualificationRepository.findByLoscodeAndPartneridAndIsactive(any(), any(), any())).thenReturn(new ColendingQualification());
		when(residenceTypeRepository.findByLoscodeAndPartneridAndIsactive(any(), any(), any())).thenReturn(new ColendingResidenceType());
		when(employmentTypeRepository.findByLoscodeAndPartneridAndIsactive(any(), any(), any())).thenReturn(new ColendingEmploymentType());
		when(maritalStatusRepository.findByLoscodeAndPartneridAndIsactive(any(), any(), any())).thenReturn(new ColendingMaritalStatus());
		when(coLendingApiHelper.getQualificationMaster(any())).thenReturn(new QualificationMaster());
		
		when(mongoDBRepository.fetchObjectByApplicationIdAndLosIdentifierAndApiName(any(), any(), any(), any()))
				.thenReturn(coLendingMongoBeans);
		colendingApiServiceImpl.createApplication("1234");
	}

	@Test
	@SuppressWarnings("unchecked")
	void test_createApplication_ApplicationDataMongoBean_NotFound_Exception() {
		when(mongoDBRepository.fetchSingleObjectFromMongo(Mockito.any(), Mockito.any(), Mockito.any()))
				.thenReturn(null);
		assertThrows(VridhiIntegrationServiceException.class, () -> colendingApiServiceImpl.createApplication("1234"));
	}

	@Test
	@SuppressWarnings("unchecked")
	void test_createApplication_ApplicationData_NotFound_Exception() {
		when(mongoDBRepository.fetchSingleObjectFromMongo(Mockito.any(), Mockito.any(), Mockito.any()))
				.thenReturn(List.of(new ApplicationDataMongoBean()));
		assertThrows(VridhiIntegrationServiceException.class, () -> colendingApiServiceImpl.createApplication("1234"));
	}

	@Test
	@SuppressWarnings("unchecked")
	void test_createApplication_VridhiIntegrationServiceException() throws JsonProcessingException {
		when(coLendingApiHelper.getToken()).thenReturn("token");
		when(mongoDBRepository.fetchSingleObjectFromMongo(Mockito.any(), Mockito.any(), Mockito.any()))
				.thenReturn(List.of(new ApplicationDataMongoBean().setApplicationData(getApplicationData())));
		when(coLendingApiHelper.getPincode(Mockito.any())).thenReturn(getPincodeMaster());
		when(coLendingApiHelper.getBank(Mockito.any())).thenReturn(getBankMaster());
		String str = "{\n" + "    \"status\": \"error\",\n" + "    \"errors\": {\n" + "        \"bank_details\": [\n"
				+ "            \"The bank details field is required.\"\n" + "        ]\n" + "    },\n"
				+ "    \"message\": \"Errors\",\n" + "    \"error_id\": 422\n" + "}";
		when(apiCallHelper.invokeRestEndpoint(Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(),
				Mockito.any())).thenThrow(new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, str));
		List<CoLendingMongoBean> coLendingMongoBeans = new ArrayList<>();
		when(productRepository.findByLoscodeAndPartneridAndIsactive(any(), any(), any()))
				.thenReturn(new ColendingProduct());
		when(productTypeRepository.findByLoscodeAndPartneridAndIsactive(any(), any(), any()))
				.thenReturn(new ColendingProductType());
		when(purposeOfLoanRepository.findByLoscodeAndPartneridAndIsactive(any(), any(), any()))
				.thenReturn(new ColendingPurposeOfLoan());
		when(qualificationRepository.findByLoscodeAndPartneridAndIsactive(any(), any(), any()))
				.thenReturn(new ColendingQualification());
		when(residenceTypeRepository.findByLoscodeAndPartneridAndIsactive(any(), any(), any()))
				.thenReturn(new ColendingResidenceType());
		when(employmentTypeRepository.findByLoscodeAndPartneridAndIsactive(any(), any(), any()))
				.thenReturn(new ColendingEmploymentType());
		when(maritalStatusRepository.findByLoscodeAndPartneridAndIsactive(any(), any(), any()))
				.thenReturn(new ColendingMaritalStatus());
		when(coLendingApiHelper.getQualificationMaster(any())).thenReturn(new QualificationMaster());
		CoLendingMongoBean bean = new CoLendingMongoBean();
		bean.set_id("1234");
		coLendingMongoBeans.add(bean);
		when(mongoDBRepository.fetchObjectByApplicationIdAndLosIdentifierAndApiName(any(), any(), any(), any()))
				.thenReturn(coLendingMongoBeans);
		assertThrows(VridhiIntegrationServiceException.class, () -> colendingApiServiceImpl.createApplication("1234"));
	}

	@Test
	@SuppressWarnings("unchecked")
	void test_createApplication_Exception() throws JsonProcessingException {
		when(coLendingApiHelper.getToken()).thenReturn("token");
		when(productRepository.findByLoscodeAndPartneridAndIsactive(any(), any(), any()))
				.thenReturn(new ColendingProduct());
		when(productTypeRepository.findByLoscodeAndPartneridAndIsactive(any(), any(), any()))
				.thenReturn(new ColendingProductType());
		when(purposeOfLoanRepository.findByLoscodeAndPartneridAndIsactive(any(), any(), any()))
				.thenReturn(new ColendingPurposeOfLoan());
		when(qualificationRepository.findByLoscodeAndPartneridAndIsactive(any(), any(), any()))
				.thenReturn(new ColendingQualification());
		when(residenceTypeRepository.findByLoscodeAndPartneridAndIsactive(any(), any(), any()))
				.thenReturn(new ColendingResidenceType());
		when(employmentTypeRepository.findByLoscodeAndPartneridAndIsactive(any(), any(), any()))
				.thenReturn(new ColendingEmploymentType());
		when(maritalStatusRepository.findByLoscodeAndPartneridAndIsactive(any(), any(), any()))
				.thenReturn(new ColendingMaritalStatus());
		when(coLendingApiHelper.getQualificationMaster(any())).thenReturn(new QualificationMaster());
		when(mongoDBRepository.fetchSingleObjectFromMongo(Mockito.any(), Mockito.any(), Mockito.any()))
				.thenReturn(List.of(new ApplicationDataMongoBean().setApplicationData(getApplicationData())));
		when(coLendingApiHelper.getPincode(Mockito.any())).thenReturn(getPincodeMaster());
		when(coLendingApiHelper.getBank(Mockito.any())).thenReturn(getBankMaster());
		when(apiCallHelper.invokeRestEndpoint(Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(),
				Mockito.any())).thenThrow(new RuntimeException("Something Went Wrong"));
		assertThrows(Exception.class, () -> colendingApiServiceImpl.createApplication("1234"));
	}

	@Test
	@SuppressWarnings("unchecked")
	void test_callColendingApis_Success() {
		when(coLendingApiHelper.getToken()).thenReturn("token");
		List<CoLendingMongoBean> coLendingMongoBeans = new ArrayList<>();
		CoLendingMongoBean bean = new CoLendingMongoBean();
		bean.set_id("1234");
		bean.setResponse(getCreateApplicationBHNResonse());
		coLendingMongoBeans.add(bean);
		LoanParameter loanParameter = new LoanParameter();
		loanParameter.setTypeOfROI("Fixed");
		when(mongoDBRepository.fetchObjectFromPdeByApplicationId(Mockito.any(), Mockito.any(), Mockito.any()))
				.thenReturn(Arrays.asList(loanParameter));
		when(mongoDBRepository.fetchSingleObjectFromMongo(Mockito.any(), Mockito.any(), Mockito.any()))
				.thenReturn(List.of(new ApplicationDataMongoBean().setApplicationData(getApplicationData())));
		when(mongoDBRepository.fetchObjectByApplicationIdAndLosIdentifierAndApiName(any(), any(), any(), any()))
				.thenReturn(coLendingMongoBeans);
		when(coLendingApiHelper.getPincode(Mockito.any())).thenReturn(getPincodeMaster());
		ColendingPurposeOfLoan colendingPurposeOfLoan = new ColendingPurposeOfLoan();
		colendingPurposeOfLoan.setAssetstatus("test");
		when(purposeOfLoanRepository.findByLoscodeAndPartneridAndIsactive(any(), any(), any()))
				.thenReturn(colendingPurposeOfLoan);
		Documents documents = new Documents();
		Document document = new Document();
		document.setDocumentCatCode("BUREAU_REPORT_VRIDHI");
		DocumentAttachment attachment = new DocumentAttachment();
		attachment.setCategorization("APPLICATION");
		attachment.setCategorizationid("1");
		attachment.setDocumentLink("test");
		attachment.setDocumentType("test");
		document.setDocumentAttachments(List.of(attachment));
		documents.setDocumentList(List.of(document));
		when(coLendingApiHelper.getAllDocuments(any(), any())).thenReturn(documents);
		when(apiCallHelper.invokeRestEndpoint(Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(),
				Mockito.any())).thenReturn(new ResponseEntity(getaddSanctionBHNResonse(), HttpStatus.OK))
				.thenReturn(new ResponseEntity(getaddAssetBHNResonse(), HttpStatus.OK))
				.thenReturn(new ResponseEntity(getaddLoanTermsBHNResonse(), HttpStatus.OK));
		colendingApiServiceImpl.callColendingApis("1234",new HttpHeaders());
	}

	@Test
	@SuppressWarnings("unchecked")
	void test_callColendingApis_addSanction_VridhiIntegrationServiceException() throws JsonProcessingException {
		when(coLendingApiHelper.getToken()).thenReturn("token");
		List<CoLendingMongoBean> coLendingMongoBeans = new ArrayList<>();
		CoLendingMongoBean bean = new CoLendingMongoBean();
		bean.set_id("1234");
		bean.setResponse(getCreateApplicationBHNResonse());
		coLendingMongoBeans.add(bean);
		when(mongoDBRepository.fetchSingleObjectFromMongo(Mockito.any(), Mockito.any(), Mockito.any()))
				.thenReturn(List.of(new ApplicationDataMongoBean().setApplicationData(getApplicationData())));
		when(mongoDBRepository.fetchObjectByApplicationIdAndLosIdentifierAndApiName(any(), any(), any(), any()))
				.thenReturn(coLendingMongoBeans);
		String str = "{\n" + "    \"status\": \"error\",\n" + "    \"errors\": {\n" + "        \"bank_details\": [\n"
				+ "            \"The bank details field is required.\"\n" + "        ]\n" + "    },\n"
				+ "    \"message\": \"Errors\",\n" + "    \"error_id\": 422\n" + "}";
		when(apiCallHelper.invokeRestEndpoint(any(), any(), any(), any(), any(), any()))
				.thenThrow(new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, str));
		assertThrows(VridhiIntegrationServiceException.class, () -> colendingApiServiceImpl.callColendingApis("1234",new HttpHeaders()));
	}

	@Test
	@SuppressWarnings("unchecked")
	void test_callColendingApis_addSanction_Exception() throws JsonProcessingException {
		when(coLendingApiHelper.getToken()).thenReturn("token");
		List<CoLendingMongoBean> coLendingMongoBeans = new ArrayList<>();
		CoLendingMongoBean bean = new CoLendingMongoBean();
		bean.set_id("1234");
		bean.setResponse(getCreateApplicationBHNResonse());
		coLendingMongoBeans.add(bean);
		when(mongoDBRepository.fetchSingleObjectFromMongo(Mockito.any(), Mockito.any(), Mockito.any()))
		.thenReturn(List.of(new ApplicationDataMongoBean().setApplicationData(getApplicationData())));
		when(mongoDBRepository.fetchObjectByApplicationIdAndLosIdentifierAndApiName(any(), any(), any(), any()))
				.thenReturn(coLendingMongoBeans);
		when(apiCallHelper.invokeRestEndpoint(Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(),
				Mockito.any())).thenThrow(new RuntimeException("Something went wrong"));
		assertThrows(Exception.class, () -> colendingApiServiceImpl.callColendingApis("1234",new HttpHeaders()));
	}

	@Test
	@SuppressWarnings("unchecked")
	void test_callColendingApis_addAsset_VridhiIntegrationServiceException() throws JsonProcessingException {
		when(coLendingApiHelper.getToken()).thenReturn("token");
		List<CoLendingMongoBean> coLendingMongoBeans = new ArrayList<>();
		CoLendingMongoBean bean = new CoLendingMongoBean();
		bean.set_id("1234");
		bean.setResponse(getCreateApplicationBHNResonse());
		coLendingMongoBeans.add(bean);
		ColendingPurposeOfLoan colendingPurposeOfLoan = new ColendingPurposeOfLoan();
		colendingPurposeOfLoan.setAssetstatus("test");
		when(purposeOfLoanRepository.findByLoscodeAndPartneridAndIsactive(any(), any(), any()))
				.thenReturn(colendingPurposeOfLoan);
		when(mongoDBRepository.fetchSingleObjectFromMongo(Mockito.any(), Mockito.any(), Mockito.any()))
				.thenReturn(List.of(new ApplicationDataMongoBean().setApplicationData(getApplicationData())));
		when(mongoDBRepository.fetchObjectByApplicationIdAndLosIdentifierAndApiName(any(), any(), any(), any()))
				.thenReturn(coLendingMongoBeans);
		String str = "{\n" + "    \"status\": \"error\",\n" + "    \"errors\": {\n" + "        \"bank_details\": [\n"
				+ "            \"The bank details field is required.\"\n" + "        ]\n" + "    },\n"
				+ "    \"message\": \"Errors\",\n" + "    \"error_id\": 422\n" + "}";
		when(coLendingApiHelper.getPincode(Mockito.any())).thenReturn(getPincodeMaster());
		when(apiCallHelper.invokeRestEndpoint(Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(),
				Mockito.any())).thenReturn(new ResponseEntity(getaddSanctionBHNResonse(), HttpStatus.OK))
				.thenThrow(new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, str));
		assertThrows(VridhiIntegrationServiceException.class, () -> colendingApiServiceImpl.callColendingApis("1234",new HttpHeaders()));
	}
	
	
	@Test
	@SuppressWarnings("unchecked")
	void test_callColendingApis_addAsset_VridhiIntegrationServiceException_repo() throws JsonProcessingException {
		when(coLendingApiHelper.getToken()).thenReturn("token");
		List<CoLendingMongoBean> coLendingMongoBeans = new ArrayList<>();
		CoLendingMongoBean bean = new CoLendingMongoBean();
		bean.set_id("1234");
		bean.setResponse(getCreateApplicationBHNResonse());
		coLendingMongoBeans.add(bean);
		when(mongoDBRepository.fetchSingleObjectFromMongo(Mockito.any(), Mockito.any(), Mockito.any()))
				.thenReturn(List.of(new ApplicationDataMongoBean().setApplicationData(getApplicationData())));
		when(mongoDBRepository.fetchObjectByApplicationIdAndLosIdentifierAndApiName(any(), any(), any(), any()))
				.thenReturn(coLendingMongoBeans);
//		String str = "{\n" + "    \"status\": \"error\",\n" + "    \"errors\": {\n" + "        \"bank_details\": [\n"
//				+ "            \"The bank details field is required.\"\n" + "        ]\n" + "    },\n"
//				+ "    \"message\": \"Errors\",\n" + "    \"error_id\": 422\n" + "}";
//		when(coLendingApiHelper.getPincode(Mockito.any())).thenReturn(getPincodeMaster());
		when(apiCallHelper.invokeRestEndpoint(Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(),
				Mockito.any())).thenReturn(new ResponseEntity(getaddSanctionBHNResonse(), HttpStatus.OK));
//				.thenThrow(new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, str));
		assertThrows(Exception.class, () -> colendingApiServiceImpl.callColendingApis("1234",new HttpHeaders()));
	}

	@Test
	@SuppressWarnings("unchecked")
	void test_callColendingApis_addAsset_Exception() throws JsonProcessingException {
		when(coLendingApiHelper.getToken()).thenReturn("token");
		List<CoLendingMongoBean> coLendingMongoBeans = new ArrayList<>();
		CoLendingMongoBean bean = new CoLendingMongoBean();
		bean.set_id("1234");
		bean.setResponse(getCreateApplicationBHNResonse());
		coLendingMongoBeans.add(bean);
		ColendingPurposeOfLoan colendingPurposeOfLoan = new ColendingPurposeOfLoan();
		colendingPurposeOfLoan.setAssetstatus("test");
		when(purposeOfLoanRepository.findByLoscodeAndPartneridAndIsactive(any(), any(), any()))
				.thenReturn(colendingPurposeOfLoan);
		when(mongoDBRepository.fetchSingleObjectFromMongo(Mockito.any(), Mockito.any(), Mockito.any()))
				.thenReturn(List.of(new ApplicationDataMongoBean().setApplicationData(getApplicationData())));
		when(mongoDBRepository.fetchObjectByApplicationIdAndLosIdentifierAndApiName(any(), any(), any(), any()))
				.thenReturn(coLendingMongoBeans);
		when(coLendingApiHelper.getPincode(Mockito.any())).thenReturn(getPincodeMaster());
		when(apiCallHelper.invokeRestEndpoint(Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(),
				Mockito.any())).thenReturn(new ResponseEntity(getaddSanctionBHNResonse(), HttpStatus.OK))
				.thenThrow(new RuntimeException("Something went wrong"));
		assertThrows(Exception.class, () -> colendingApiServiceImpl.callColendingApis("1234",new HttpHeaders()));
	}

	@Test
	@SuppressWarnings("unchecked")
	void test_callColendingApis_addLoanTerms_VridhiIntegrationServiceException() throws JsonProcessingException {
		when(coLendingApiHelper.getToken()).thenReturn("token");
		List<CoLendingMongoBean> coLendingMongoBeans = new ArrayList<>();
		CoLendingMongoBean bean = new CoLendingMongoBean();
		bean.set_id("1234");
		bean.setResponse(getCreateApplicationBHNResonse());
		coLendingMongoBeans.add(bean);
		ColendingPurposeOfLoan colendingPurposeOfLoan = new ColendingPurposeOfLoan();
		colendingPurposeOfLoan.setAssetstatus("test");
		when(purposeOfLoanRepository.findByLoscodeAndPartneridAndIsactive(any(), any(), any()))
				.thenReturn(colendingPurposeOfLoan);
		when(mongoDBRepository.fetchSingleObjectFromMongo(Mockito.any(), Mockito.any(), Mockito.any()))
				.thenReturn(List.of(new ApplicationDataMongoBean().setApplicationData(getApplicationData())));
		when(mongoDBRepository.fetchObjectByApplicationIdAndLosIdentifierAndApiName(any(), any(), any(), any()))
				.thenReturn(coLendingMongoBeans);
		LoanParameter loanParameter = new LoanParameter();
		loanParameter.setTypeOfROI("Fixed");
		when(mongoDBRepository.fetchObjectFromPdeByApplicationId(Mockito.any(), Mockito.any(), Mockito.any()))
				.thenReturn(Arrays.asList(loanParameter));
		String str = "{\n" + "    \"status\": \"error\",\n" + "    \"errors\": {\n" + "        \"bank_details\": [\n"
				+ "            \"The bank details field is required.\"\n" + "        ]\n" + "    },\n"
				+ "    \"message\": \"Errors\",\n" + "    \"error_id\": 422\n" + "}";
		when(coLendingApiHelper.getPincode(Mockito.any())).thenReturn(getPincodeMaster());
		when(apiCallHelper.invokeRestEndpoint(Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(),
				Mockito.any())).thenReturn(new ResponseEntity(getaddSanctionBHNResonse(), HttpStatus.OK))
				.thenReturn(new ResponseEntity(getaddAssetBHNResonse(), HttpStatus.OK))
				.thenThrow(new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR,
						str));
		assertThrows(VridhiIntegrationServiceException.class,
				() -> colendingApiServiceImpl.callColendingApis("1234",new HttpHeaders()));
	}

	@Test
	@SuppressWarnings("unchecked")
	void test_callColendingApis_addLoanTerms_Exception() throws JsonProcessingException {
		when(coLendingApiHelper.getToken()).thenReturn("token");
		List<CoLendingMongoBean> coLendingMongoBeans = new ArrayList<>();
		CoLendingMongoBean bean = new CoLendingMongoBean();
		bean.set_id("1234");
		bean.setResponse(getCreateApplicationBHNResonse());
		coLendingMongoBeans.add(bean);
		ColendingPurposeOfLoan colendingPurposeOfLoan = new ColendingPurposeOfLoan();
		colendingPurposeOfLoan.setAssetstatus("test");
		when(purposeOfLoanRepository.findByLoscodeAndPartneridAndIsactive(any(), any(), any()))
				.thenReturn(colendingPurposeOfLoan);
		when(mongoDBRepository.fetchSingleObjectFromMongo(Mockito.any(), Mockito.any(), Mockito.any()))
				.thenReturn(List.of(new ApplicationDataMongoBean().setApplicationData(getApplicationData())));
		when(mongoDBRepository.fetchObjectByApplicationIdAndLosIdentifierAndApiName(any(), any(), any(), any()))
				.thenReturn(coLendingMongoBeans);
		when(coLendingApiHelper.getPincode(Mockito.any())).thenReturn(getPincodeMaster());
		when(apiCallHelper.invokeRestEndpoint(Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(),
				Mockito.any())).thenReturn(new ResponseEntity(getaddSanctionBHNResonse(), HttpStatus.OK))
				.thenReturn(new ResponseEntity(getaddAssetBHNResonse(), HttpStatus.OK))
				.thenThrow(new RuntimeException("Something went wrong"));
		assertThrows(Exception.class, () -> colendingApiServiceImpl.callColendingApis("1234",new HttpHeaders()));
	}
	
	
	@Test
	@SuppressWarnings("unchecked")
	void test_callDocumentApi_Vridhi_Ex() {
		when(coLendingApiHelper.getToken()).thenReturn("token");
		List<CoLendingMongoBean> coLendingMongoBeans = new ArrayList<>();
		CoLendingMongoBean bean = new CoLendingMongoBean();
		bean.set_id("1234");
		bean.setResponse(getCreateApplicationBHNResonse());
		coLendingMongoBeans.add(bean);
		when(mongoDBRepository.fetchSingleObjectFromMongo(Mockito.any(), Mockito.any(), Mockito.any()))
				.thenReturn(List.of(new ApplicationDataMongoBean().setApplicationData(getApplicationData())));
		when(mongoDBRepository.fetchObjectByApplicationIdAndLosIdentifierAndApiName(any(), any(), any(), any()))
				.thenReturn(coLendingMongoBeans);
		when(coLendingApiHelper.getPincode(Mockito.any())).thenReturn(getPincodeMaster());

		ColendingPurposeOfLoan colendingPurposeOfLoan = new ColendingPurposeOfLoan();
		colendingPurposeOfLoan.setAssetstatus("test");
		when(purposeOfLoanRepository.findByLoscodeAndPartneridAndIsactive(any(), any(), any()))
				.thenReturn(colendingPurposeOfLoan);
//		Documents documents = new Documents();
//		Document document = new Document();
//		document.setDocumentCatCode("BUREAU_REPORT_VRIDHI");
//		DocumentAttachment attachment = new DocumentAttachment();
//		attachment.setCategorization("APPLICATION");
//		attachment.setDocumentLink("test");
//		attachment.setDocumentType("test");
//		document.setDocumentAttachments(List.of(attachment));
//		documents.setDocumentList(List.of(document));
		String str = "{\n" + "    \"status\": \"error\",\n" + "    \"errors\": {\n" + "        \"bank_details\": [\n"
				+ "            \"The bank details field is required.\"\n" + "        ]\n" + "    },\n"
				+ "    \"message\": \"Errors\",\n" + "    \"error_id\": 422\n" + "}";
		when(coLendingApiHelper.getAllDocuments(any(), any()))
				.thenThrow(new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, str));
		LoanParameter loanParameter = new LoanParameter();
		loanParameter.setTypeOfROI("Fixed");
		when(mongoDBRepository.fetchObjectFromPdeByApplicationId(Mockito.any(), Mockito.any(), Mockito.any()))
				.thenReturn(Arrays.asList(loanParameter));
		when(apiCallHelper.invokeRestEndpoint(Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(),
				Mockito.any())).thenReturn(new ResponseEntity(getaddSanctionBHNResonse(), HttpStatus.OK))
				.thenReturn(new ResponseEntity(getaddAssetBHNResonse(), HttpStatus.OK))
				.thenReturn(new ResponseEntity(getaddLoanTermsBHNResonse(), HttpStatus.OK));
		assertThrows(VridhiIntegrationServiceException.class, () -> colendingApiServiceImpl.callColendingApis("1234",new HttpHeaders()));
	}
	
	@Test
	@SuppressWarnings("unchecked")
	void test_callDocumentApi_Ex() {
		when(coLendingApiHelper.getToken()).thenReturn("token");
		List<CoLendingMongoBean> coLendingMongoBeans = new ArrayList<>();
		CoLendingMongoBean bean = new CoLendingMongoBean();
		bean.set_id("1234");
		bean.setResponse(getCreateApplicationBHNResonse());
		coLendingMongoBeans.add(bean);
		when(mongoDBRepository.fetchSingleObjectFromMongo(Mockito.any(), Mockito.any(), Mockito.any()))
				.thenReturn(List.of(new ApplicationDataMongoBean().setApplicationData(getApplicationData())));
		when(mongoDBRepository.fetchObjectByApplicationIdAndLosIdentifierAndApiName(any(), any(), any(), any()))
				.thenReturn(coLendingMongoBeans);
		when(coLendingApiHelper.getPincode(Mockito.any())).thenReturn(getPincodeMaster());
		ColendingPurposeOfLoan colendingPurposeOfLoan = new ColendingPurposeOfLoan();
		colendingPurposeOfLoan.setAssetstatus("test");
		when(purposeOfLoanRepository.findByLoscodeAndPartneridAndIsactive(any(), any(), any()))
				.thenReturn(colendingPurposeOfLoan);
		LoanParameter loanParameter = new LoanParameter();
		loanParameter.setTypeOfROI("Fixed");
		when(mongoDBRepository.fetchObjectFromPdeByApplicationId(Mockito.any(), Mockito.any(), Mockito.any()))
				.thenReturn(Arrays.asList(loanParameter));
		when(coLendingApiHelper.getAllDocuments(any(), any()))
				.thenThrow(new RuntimeException("Something went wrong"));
		when(apiCallHelper.invokeRestEndpoint(Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(),
				Mockito.any())).thenReturn(new ResponseEntity(getaddSanctionBHNResonse(), HttpStatus.OK))
				.thenReturn(new ResponseEntity(getaddAssetBHNResonse(), HttpStatus.OK))
				.thenReturn(new ResponseEntity(getaddLoanTermsBHNResonse(), HttpStatus.OK));
		assertThrows(Exception.class, () -> colendingApiServiceImpl.callColendingApis("1234",new HttpHeaders()));
	}
	
	private BHNResponse getCreateApplicationBHNResonse() {
		return new BHNResponse().setData(getCreateApplicationResponse());
	}

	private BHNResponse getaddSanctionBHNResonse() {
		return new BHNResponse().setData(null);
	}

	private BHNResponse getaddAssetBHNResonse() {
		return new BHNResponse().setData(null);
	}

	private BHNResponse getaddLoanTermsBHNResonse() {
		return new BHNResponse().setData(null);
	}

	private CreateApplicationResponse getCreateApplicationResponse() {
		CreateApplicationResponse applicationResponse = new CreateApplicationResponse();
		applicationResponse.setAhfcPriReference("ApplcationId");
		applicationResponse.setAhfcSecReference("ProspectCode");
		applicationResponse.setCaseId("CaseId");
		ApplicantResponse applicantResponse = new ApplicantResponse();
		applicantResponse.setAhfcRefIds(List.of(1, 2));
		applicantResponse.setApplicantIds(List.of(1, 2));
		applicantResponse.setApplicantTypes(List.of("primary", "co-applicant"));
		applicationResponse.setApplicants(applicantResponse);
		ApplicantResponse applicantResponseGua = new ApplicantResponse();
		applicantResponseGua.setGuarantorIds(List.of(1, 2));
		applicantResponseGua.setAhfcRefIds(List.of(1, 2));
		applicationResponse.setGuarantors(applicantResponseGua);
		applicationResponse.setReferences(
				new Reference().setReferenceDetailIds(List.of("referenceDetailIdOne", "referenceDetailIdTwo")));
		applicationResponse.setBankDetails(new com.skaleup.credit.vridhi.bean.bhn.BankDetail()
				.setBankDetailIds(List.of("bankDetailsIdOne", "bankDetailsIdTwo")));
		return applicationResponse;

	}

	private PincodeMaster getPincodeMaster() {
		return new PincodeMaster().setCityId(20061).setCityName("Pune").setDistrict("Pune").setIsAspire(0)
				.setLocationName("Pune").setPincode("411014").setStateId(19771).setStateName("Maharashtra")
				.setStateShortCode("MH").setTaluka("Kharadi").setTier(1);
	}

	private BankMaster getBankMaster() {
		return new BankMaster().setBankId(1);
	}

	private ApplicationData getApplicationData() {
		ApplicationData applicationData = new ApplicationData();
		applicationData.setApplicationkey("1100000000044099").setBranch("Kengri").setLoanType("home_loan")
				.setLoanSubCategory("hl").setLoanPurpose("purchase").setLoanAmount("1000000").setRoi("15.5")
				.setTenure("60").setLoanRefNo("VHF100000003127").setApplicantList(getApplicantList()).setBtDetail(null)
				.setSanctionConditions(List.of("Condition One", "Condition Two", "Condition Three")).setReferences(null)
				.setPropertyDetails(getPropertyDetails()).setFeesDetails(getFeeDetails()).setPartnerPercentage("20");
		return applicationData;
	}

	private List<FeeDetail> getFeeDetails() {
		FeeDetail detail = new FeeDetail();
		InsuranceDetail insuranceDetail = new InsuranceDetail();
		insuranceDetail.setHealthInsuranceAmount(1234);
		insuranceDetail.setLifeInsuranceAmount(1234);
		insuranceDetail.setProcessingFees(1234);
		insuranceDetail.setProcessingFeesPaid(1234);
		insuranceDetail.setPropertyInsurance(1234);
		insuranceDetail.setAdminFee(1234);
		Mortgagefeedetail mortgagefeedetail = new Mortgagefeedetail();
		mortgagefeedetail.setCersaiCharges(1234);
		mortgagefeedetail.setOtherInsuranceCharges(1234);
		mortgagefeedetail.setOthercharges(1234);
		detail.setMortgagefeedetail(mortgagefeedetail);
		detail.setInsurancedetail(insuranceDetail);
		return List.of(detail);
	}

	private List<ApplicantData> getApplicantList() {
		ApplicantData primaryApplicant = getPrimaryApplicant();
		ApplicantData coApplicant = getCoApplicant();
		ApplicantData guarantor = getGuarantor();
		return List.of(primaryApplicant, coApplicant, guarantor);
	}

	private ApplicantData getPrimaryApplicant() {
		return new ApplicantData().setAdhaar("1100").setApplicantType(1).setAttributeKey("1100")
				.setBankDetails(getBankDetails()).setCkyc("1234").setCompanyBusinessName("Bajaj")
				.setCurrentAddress(getCurrentAddress()).setCurrentWorkExperience(24).setDob("1990-03-03")
				.setEmail("applicant@bajaj.com").setEmploymentType("Salaried").setGender("Male").setIncomeConsidered(1)
				.setMaritalStatus("Married").setMobile("8144001100").setNetMonthlyIncome("15000").setCaste("obc").setReligion("hindu")
				.setGrossMonthlyIncome("20000").setFirstName("Primary").setLastName("Applicant").setPan("ALAPB1100H")
				.setResidentialAddress(getResidentAddress()).setTotalWorkExperience(36)
				.setWorkAddress(getWorkAddress());
	}

	private ApplicantData getCoApplicant() {
		return new ApplicantData().setAdhaar("1200").setApplicantType(2).setAttributeKey("1200")
				.setBankDetails(getBankDetails()).setCkyc("4567").setCompanyBusinessName("Bajaj")
				.setCurrentAddress(getCurrentAddress()).setCurrentWorkExperience(24).setDob("1990-03-03")
				.setEmail("coapplicant@bajaj.com").setEmploymentType("Self-Employed").setGender("Female")
				.setBusinessSince("2004-02-02").setGstn("test").setIncomeConsidered(1).setMaritalStatus("Married")
				.setMobile("8144001200").setNetMonthlyIncome("15000").setGrossMonthlyIncome("20000").setCaste("obc").setReligion("hindu")
				.setFirstName("CoApplicant").setLastName("One").setPan("ALAPB1200H")
				.setRelationshipwithPrimary("Brother").setResidentialAddress(getResidentAddress())
				.setTotalWorkExperience(36).setWorkAddress(getWorkAddress());
	}

	private ApplicantData getGuarantor() {
		return new ApplicantData().setAdhaar("1300").setApplicantType(3).setAttributeKey("1300")
				.setBankDetails(getBankDetails()).setCkyc("7890").setCompanyBusinessName("Bajaj")
				.setCurrentAddress(getCurrentAddress()).setCurrentWorkExperience(24).setDob("1990-03-03")
				.setEmail("guarantor@bajaj.com").setEmploymentType("Salaried").setGender("Female")
				.setIncomeConsidered(1).setMaritalStatus("Married").setMobile("8144001300").setNetMonthlyIncome("15000")
				.setGrossMonthlyIncome("20000").setFirstName("Guarantor").setLastName("One").setPan("ALAPB1300H").setCaste("obc").setReligion("hindu")
				.setRelationshipwithPrimary("Father").setResidentialAddress(getResidentAddress())
				.setTotalWorkExperience(36).setWorkAddress(getWorkAddress());
	}

	private List<BankDetail> getBankDetails() {
		return List.of(new BankDetail().setBankName("STATE BANK OF INDIA").setAccountNumber("1234567890")
				.setBranchIFSCCode("SBIN0001234"));
	}

	private List<Address> getCurrentAddress() {
		return List.of(new Address().setAddressLineOne("Anand Heights").setAddressLineTwo("Wadgaon Sheri")
				.setCity("Pune").setState("Maharashtra").setPincode("411014").setResidenceType("self owned")
				.setResidenceDuration("3"));
	}

	
	private List<Address> getResidentAddress() {
		return List.of(new Address().setAddressLineOne("Smart City").setAddressLineTwo("Wakad").setCity("Pune")
				.setState("Maharashtra").setPincode("411014").setResidenceType("self owned").setResidenceDuration("6"));
	}

	private List<Address> getWorkAddress() {
		return List.of(new Address().setAddressLineOne("Cerebrum B1").setAddressLineTwo("KalyaniNagar").setCity("Pune")
				.setState("Maharashtra").setPincode("411014"));
	}

	private List<PropertyDetail> getPropertyDetails() {
		PropertyDetail propertyDetail = new PropertyDetail().setAddressLineOne("Cerebrum B1")
				.setAddressLineTwo("Kalyani Nagar").setAgreementvalue("100000").setAreaConsidered("1000")
				.setAssetType("Flat").setBuildername("Builder").setBuiltupArea("900").setCity("Pune")
				.setCostofProperty("200000").setFairMarketValue("200000").setFloors("2").setMortgageType("Equitable")
				.setPincode("411014").setProjectname("Project")
				.setPropertyowners(List.of("1", "2")).setState("Maharashtra");
		return List.of(propertyDetail);
	}

}
