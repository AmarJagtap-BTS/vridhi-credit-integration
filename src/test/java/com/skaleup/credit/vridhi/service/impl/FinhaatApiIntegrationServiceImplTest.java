package com.skaleup.credit.vridhi.service.impl;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.skaleup.credit.vridhi.bean.*;
import com.skaleup.credit.vridhi.bean.finhaat.*;
import com.skaleup.credit.vridhi.model.QmGeo;
import com.skaleup.credit.vridhi.repository.QmGeoRepository;
import org.junit.Before;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.util.ReflectionTestUtils;

import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.google.gson.Gson;
import com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant;
import com.skaleup.credit.vridhi.helper.ApiCallHelper;
import com.skaleup.credit.vridhi.helper.DocumentUploadHelper;
import com.skaleup.credit.vridhi.helper.GenerateFinhaatToken;
import com.skaleup.credit.vridhi.model.Disbursement;
import com.skaleup.credit.vridhi.model.InsuranceApplicant;
import com.skaleup.credit.vridhi.model.InsuranceDetails;
import com.skaleup.credit.vridhi.repository.DisbursementRepository;
import com.skaleup.credit.vridhi.repository.InsuranceDetailsRepository;
import com.skaleup.credit.vridhi.repository.MongoDBRepository;

import main.java.com.finservmarkets.b2b.platform.multipartfile.BASE64DecodedMultipartFile;


@ExtendWith(MockitoExtension.class)
public class FinhaatApiIntegrationServiceImplTest {

    @InjectMocks
    private FinhaatApiIntegrationServiceImpl service;

    @Mock
    private BFLLoggerUtilExt logger;

    @Mock
    private ApiCallHelper apiCallHelper;

    @Mock
    private MongoDBRepository mongoDBRepository;

    @Mock
    private InsuranceDetailsRepository insuranceDetailsRepository;

    @Mock
    private DisbursementRepository disbursementRepository;

    @Mock
    @Qualifier("vridhiDisbursementMongoTemplate")
    private MongoOperations vridhiDisbursementMongoTemplate;

    @Mock
    private GenerateFinhaatToken generateFinhaatToken;

    @Mock
    private Gson gson = new Gson();

    @Mock
    private DocumentUploadHelper documentUploadHelper;
    
    @Mock
    private BASE64DecodedMultipartFile multipartFile;
    
    @Mock
    private ResponseEntity<byte[]> byteResponse;

    @Mock
    private QmGeoRepository qmGeoRepository;

    private String insurancePremiumAPIUrl = "insurancePremiumAPIUrl";

    @BeforeEach
    public void setup() {
        MockitoAnnotations.initMocks(this);
        ReflectionTestUtils.setField(service, "vridhiInsuranceCollectionName", "vridhiInsuranceCollectionName");
        ReflectionTestUtils.setField(service, "userId", "userId");
        ReflectionTestUtils.setField(service, "userName", "userName");
        ReflectionTestUtils.setField(service, "branchCode", "branchCode");
        ReflectionTestUtils.setField(service, "insuranceCompanyCodeMap", getMap());
        ReflectionTestUtils.setField(service, "insuranceCompanyIcMap", getMap());
        ReflectionTestUtils.setField(service, "masterPolicyNoMap", getMap());
        ReflectionTestUtils.setField(service, "insurancePremiunAPIUrl", "insurancePremiunAPIUrl");
        ReflectionTestUtils.setField(service, "createCoiLifeUrl", "createCoiLifeUrl");
        ReflectionTestUtils.setField(service, "createCoiAssetUrl", "createCoiAssetUrl");
        ReflectionTestUtils.setField(service, "createCoiEmiProtectUrl", "createCoiEmiProtectUrl");
        ReflectionTestUtils.setField(service, "cancelCoiUrl", "cancelCoiUrl");
        ReflectionTestUtils.setField(service, "fetchLifeDocumentUrl", "fetchLifeDocumentUrl");
        ReflectionTestUtils.setField(service, "fetchAssetDocumentUrl", "fetchAssetDocumentUrl");

    }

    @Before()
    public void setUp(){
        MockitoAnnotations.initMocks(this);
        ReflectionTestUtils.setField(service, "insuranceCompanyCodeMap", getMap());
        ReflectionTestUtils.setField(service, "insuranceCompanyIcMap", getMap());
    }

    @Test
    public void testCalculateInsurancePremimum() throws Exception {

        InsurancePremiumRequest insurancePremiunRequest = new InsurancePremiumRequest();
        insurancePremiunRequest.setApplicationId("1234");
        String insurancetype = "ICICI";

        InsurancePremiumResonse response = new InsurancePremiumResonse();
        response.setMessage("Success");

        when(generateFinhaatToken.generateFinhaatToken()).thenReturn("test");
        when(apiCallHelper.invokeRestEndpoint(any(), any(), any(), any(), any(), any())).thenReturn(new ResponseEntity(response, HttpStatus.OK));
        service.calculateInsurancePremimum(insurancePremiunRequest, insurancetype, new HttpHeaders());
    }

    @Test
    public void testCalculateInsurancePremimum_InvalidToken() {

        InsurancePremiumRequest insurancePremiunRequest = new InsurancePremiumRequest();
        insurancePremiunRequest.setApplicationId("1234");
        String insurancetype = "LIFE";

        InsurancePremiumResonse response = new InsurancePremiumResonse();
        response.setMessage("Token not valid");
        response.setReturnCode("002");

        when(apiCallHelper.invokeRestEndpoint(any(), any(), any(), any(), any(), any())).thenThrow(new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean("test", "test")));
        
        assertThrows(VridhiIntegrationServiceException.class, () -> {
        	service.calculateInsurancePremimum(insurancePremiunRequest, insurancetype, new HttpHeaders());
        });

    }
    
    @Test
    public void testCalculateInsurancePremimum_Exception() {

        InsurancePremiumRequest insurancePremiunRequest = new InsurancePremiumRequest();
        insurancePremiunRequest.setApplicationId("1234");
        String insurancetype = "LIFE";

        InsurancePremiumResonse response = new InsurancePremiumResonse();
        response.setMessage("Token not valid");
        response.setReturnCode("002");

        when(apiCallHelper.invokeRestEndpoint(any(), any(), any(), any(), any(), any())).thenThrow(new RuntimeException("Unexpected error"));
        
        assertThrows(VridhiIntegrationServiceException.class, () -> {
        	service.calculateInsurancePremimum(insurancePremiunRequest, insurancetype, new HttpHeaders());
        });

    }

    @Test
    public void testCreateCoiLifeInsurance() {

        CreateCoiLifeRequest createCoiLifeRequest = new CreateCoiLifeRequest();
        createCoiLifeRequest.setApplicationId("1234");
        createCoiLifeRequest.setInsuranceRefId("1234");
        createCoiLifeRequest.setBranchCode("001");

        CreateLifeCoiResponse response = new CreateLifeCoiResponse();
        response.setMessage("created");
        response.setFinhaatRefNumber("234");

        InsuranceDetails insuranceDetails = new InsuranceDetails();
        insuranceDetails.setInsurancedetkey(1234l);

        QmGeo qmGeo = new QmGeo();
        qmGeo.setLmscode("001");

        when(generateFinhaatToken.generateFinhaatToken()).thenReturn("test");

        when(insuranceDetailsRepository.findByInsurancedetkeyAndIsactive(1234l,1)).thenReturn(insuranceDetails);
        when(apiCallHelper.invokeRestEndpoint(any(), any(), any(), any(), any(), any())).thenReturn(new ResponseEntity(response, HttpStatus.OK));
        when(qmGeoRepository.findByLoscodeAndIsactive(any(), any())).thenReturn(qmGeo);
        service.createCoiLifeInsurance(createCoiLifeRequest, new HttpHeaders());
    }

    @Test
    public void testCreateCoiLifeInsurance_InvalidToken() throws Exception{

        CreateCoiLifeRequest createCoiLifeRequest = new CreateCoiLifeRequest();
        createCoiLifeRequest.setApplicationId("1234");

        CreateLifeCoiResponse response = new CreateLifeCoiResponse();
        response.setMessage("Token not valid");
        response.setSuccessCode("002");

//        when(apiCallHelper.invokeRestEndpoint(any(), any(), any(), any(), any(), any())).thenThrow(new RuntimeException("Unexpected error"));
        
        assertThrows(VridhiIntegrationServiceException.class, () -> {
        	service.createCoiLifeInsurance(createCoiLifeRequest, new HttpHeaders());
        });
    }
    
    @Test
    public void testCreateCoiLifeInsurance_Exception() throws Exception{

        CreateCoiLifeRequest createCoiLifeRequest = new CreateCoiLifeRequest();
        createCoiLifeRequest.setApplicationId("1234");

        CreateLifeCoiResponse response = new CreateLifeCoiResponse();
        response.setMessage("Token not valid");
        response.setSuccessCode("002");

//        when(apiCallHelper.invokeRestEndpoint(any(), any(), any(), any(), any(), any())).thenThrow(new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean("test", "test")));
        
        assertThrows(VridhiIntegrationServiceException.class, () -> {
        	service.createCoiLifeInsurance(createCoiLifeRequest, new HttpHeaders());
        });
    }

    @Test
    public void testCreateCoiAssetInsurance() {

        CreateCoiAssetRequest createCoiAssetRequest = new CreateCoiAssetRequest();
        createCoiAssetRequest.setApplicationId("1234");
        createCoiAssetRequest.setInsuranceRefId("1234");
        createCoiAssetRequest.setBranchCode("001");

        CreateAssetCoiResponse response = new CreateAssetCoiResponse();
        response.setMessage("created");
        response.setFinhaatRefNumber("1234");

        InsuranceDetails insuranceDetails = new InsuranceDetails();
        insuranceDetails.setInsurancedetkey(1234l);

        QmGeo qmGeo = new QmGeo();
        qmGeo.setLmscode("001");

        when(generateFinhaatToken.generateFinhaatToken()).thenReturn("test");
        when(insuranceDetailsRepository.findByInsurancedetkeyAndIsactive(1234l,1)).thenReturn(insuranceDetails);
        when(apiCallHelper.invokeRestEndpoint(any(), any(), any(), any(), any(), any())).thenReturn(new ResponseEntity(response, HttpStatus.OK));
        when(qmGeoRepository.findByLoscodeAndIsactive(any(), any())).thenReturn(qmGeo);
        service.createCoiAssetInsurance(createCoiAssetRequest, new HttpHeaders());
    }

    @Test
    public void testCreateCoiEmiProtect() {

        CreateCoiEmiProtectRequest createEmiProtectCoiEmiProtectRequest = new CreateCoiEmiProtectRequest();
        createEmiProtectCoiEmiProtectRequest.setApplicationId("1234");
        createEmiProtectCoiEmiProtectRequest.setInsuranceRefId("1234");
        createEmiProtectCoiEmiProtectRequest.setBranchCode("001");

        CreateEmiProtectCoiResponse response = new CreateEmiProtectCoiResponse();
        response.setMessage("created");
        response.setFinhaatRefNumber("1234");

        InsuranceDetails insuranceDetails = new InsuranceDetails();
        insuranceDetails.setInsurancedetkey(1234l);

        QmGeo qmGeo = new QmGeo();
        qmGeo.setLmscode("001");

        when(generateFinhaatToken.generateFinhaatToken()).thenReturn("test");
        when(insuranceDetailsRepository.findByInsurancedetkeyAndIsactive(1234l,1)).thenReturn(insuranceDetails);
        when(apiCallHelper.invokeRestEndpoint(any(), any(), any(), any(), any(), any())).thenReturn(new ResponseEntity(response, HttpStatus.OK));
        when(qmGeoRepository.findByLoscodeAndIsactive(any(), any())).thenReturn(qmGeo);
        service.createCoiEmiProtect(createEmiProtectCoiEmiProtectRequest, new HttpHeaders());
    }

    @Test
    public void testCreateCoiEmiProtect_InvalidToken() throws Exception{

        CreateCoiEmiProtectRequest createEmiProtectCoiEmiProtectRequest = new CreateCoiEmiProtectRequest();
        createEmiProtectCoiEmiProtectRequest.setApplicationId("1234");
        createEmiProtectCoiEmiProtectRequest.setInsuranceRefId("1234");

        CreateEmiProtectCoiResponse response = new CreateEmiProtectCoiResponse();
        response.setMessage("Token not valid");
        response.setSuccessCode("002");

//        when(apiCallHelper.invokeRestEndpoint(any(), any(), any(), any(), any(), any())).thenThrow(new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean("test", "test")));
        assertThrows(VridhiIntegrationServiceException.class, () -> {
        	service.createCoiEmiProtect(createEmiProtectCoiEmiProtectRequest, new HttpHeaders());
        });
    }
    
    @Test
    public void testCreateCoiEmiProtect_Exception() throws Exception{

        CreateCoiEmiProtectRequest createEmiProtectCoiEmiProtectRequest = new CreateCoiEmiProtectRequest();
        createEmiProtectCoiEmiProtectRequest.setApplicationId("1234");
        createEmiProtectCoiEmiProtectRequest.setInsuranceRefId("1234");

        CreateEmiProtectCoiResponse response = new CreateEmiProtectCoiResponse();
        response.setMessage("Token not valid");
        response.setSuccessCode("002");

//        when(apiCallHelper.invokeRestEndpoint(any(), any(), any(), any(), any(), any())).thenThrow(new RuntimeException("Unexpected error"));
        assertThrows(VridhiIntegrationServiceException.class, () -> {
        	service.createCoiEmiProtect(createEmiProtectCoiEmiProtectRequest, new HttpHeaders());
        });
    }

    @Test
    public void testCreateCoiAssetInsurance_InvalidToken() throws Exception{

        CreateCoiAssetRequest createCoiAssetRequest = new CreateCoiAssetRequest();
        createCoiAssetRequest.setApplicationId("1234");

        CreateAssetCoiResponse response = new CreateAssetCoiResponse();
        response.setMessage("Token not valid");
        response.setSuccessCode("002");

//        when(apiCallHelper.invokeRestEndpoint(any(), any(), any(), any(), any(), any())).thenThrow(new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean("test", "test")));
        
        assertThrows(VridhiIntegrationServiceException.class, () -> {
        	service.createCoiAssetInsurance(createCoiAssetRequest, new HttpHeaders());
        });
    }

    @Test
    public void testCreateCoiAssetInsurance_Exeption() throws Exception{

        CreateCoiAssetRequest createCoiAssetRequest = new CreateCoiAssetRequest();
        createCoiAssetRequest.setApplicationId("1234");

        CreateAssetCoiResponse response = new CreateAssetCoiResponse();
        response.setMessage("Token not valid");
        response.setSuccessCode("002");

//        when(apiCallHelper.invokeRestEndpoint(any(), any(), any(), any(), any(), any())).thenThrow(new RuntimeException("Unexpected error"));
        
        assertThrows(VridhiIntegrationServiceException.class, () -> {
        	service.createCoiAssetInsurance(createCoiAssetRequest, new HttpHeaders());
        });
    }
    
    @Test
    public void testCalcelCoiLife() {

        CancelCoiRequest cancelCoiRequest = new CancelCoiRequest();
        cancelCoiRequest.setApplicationId("1234");
        cancelCoiRequest.setInsuranceRefId("1234");
        cancelCoiRequest.setInsuranceType("Life");

        CancelCoiResaponse response = new CancelCoiResaponse();
        response.setMessage("Succcess");

        InsuranceDetails insuranceDetails = new InsuranceDetails();
        insuranceDetails.setInsurancedetkey(1234l);

        Disbursement disbursement = new Disbursement();
        disbursement.setProspectcode("1234");

        when(generateFinhaatToken.generateFinhaatToken()).thenReturn("test");
        when(insuranceDetailsRepository.findByInsurancedetkeyAndIsactive(1234l,1)).thenReturn(insuranceDetails);
        when(disbursementRepository.findByApplicationkeyAndIsactive(1234l,1)).thenReturn(disbursement);
        when(apiCallHelper.invokeRestEndpoint(any(), any(), any(), any(), any(), any())).thenReturn(new ResponseEntity(response, HttpStatus.OK));
        service.cancelCoi(cancelCoiRequest, new HttpHeaders());
    }

    @Test
    public void testCalcelCoi_Asset() {

        CancelCoiRequest cancelCoiRequest = new CancelCoiRequest();
        cancelCoiRequest.setApplicationId("1234");
        cancelCoiRequest.setInsuranceRefId("1234");
        cancelCoiRequest.setInsuranceType("Asset");

        CancelCoiResaponse response = new CancelCoiResaponse();
        response.setMessage("Succcess");

        InsuranceDetails insuranceDetails = new InsuranceDetails();
        insuranceDetails.setInsurancedetkey(1234l);

        Disbursement disbursement = new Disbursement();
        disbursement.setProspectcode("1234");

        when(insuranceDetailsRepository.findByInsurancedetkeyAndIsactive(1234l,1)).thenReturn(insuranceDetails);
        when(disbursementRepository.findByApplicationkeyAndIsactive(1234l,1)).thenReturn(disbursement);
        when(apiCallHelper.invokeRestEndpoint(any(), any(), any(), any(), any(), any())).thenReturn(new ResponseEntity(response, HttpStatus.OK));
        service.cancelCoi(cancelCoiRequest, new HttpHeaders());
    }
    
    @Test
    public void testCalcelCoi_VridhiIntegrationServiceException() {

        CancelCoiRequest cancelCoiRequest = new CancelCoiRequest();
        cancelCoiRequest.setApplicationId("1234");
        cancelCoiRequest.setInsuranceRefId("1234");
        cancelCoiRequest.setInsuranceType("Asset");

        CancelCoiResaponse response = new CancelCoiResaponse();
        response.setMessage("Succcess");

        InsuranceDetails insuranceDetails = new InsuranceDetails();
        insuranceDetails.setInsurancedetkey(1234l);

        Disbursement disbursement = new Disbursement();
        disbursement.setProspectcode("1234");

        when(insuranceDetailsRepository.findByInsurancedetkeyAndIsactive(anyLong(),any())).thenThrow(new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean("test", "test")));
        
        assertThrows(VridhiIntegrationServiceException.class, () -> {
        	service.cancelCoi(cancelCoiRequest, new HttpHeaders());
        });
        
    }

    @Test
    public void testCalcelCoi_InvalidToken() throws Exception{

        CancelCoiRequest cancelCoiRequest = new CancelCoiRequest();
        cancelCoiRequest.setApplicationId("1234");
        
        assertThrows(VridhiIntegrationServiceException.class, () -> {
        	service.cancelCoi(cancelCoiRequest, new HttpHeaders());
        });
    }
    
    
    @Test()
    public void testFetchDocumentResponse_Life() throws Exception{
        FetchCoiDocumentRequest fetchCoiDocumentRequest = new FetchCoiDocumentRequest();
        fetchCoiDocumentRequest.setPartnerRefNo("1234");
        fetchCoiDocumentRequest.setApplicationId("1234");

    	InsuranceDetails insuranceDetails = setMockLifeInsuranceDetails();
    	insuranceDetails.setInsurancecompanyname("ICICI");    	
    	Disbursement disbursement = new Disbursement();
        disbursement.setProspectcode("1234");

        CreateCoiLifeRequest mockResponse = setMockLifeResponseDetails();
        List<Person> personList = new ArrayList();
        Person person = new Person();
        person.setMasterPolicyNumber("ICICI");
        Insured insured = new Insured();
        CoiPolicyDoc coiPolicyDoc = new CoiPolicyDoc();
        coiPolicyDoc.setGtl("http://test.com");
        insured.setCoipolicyDoc(coiPolicyDoc);
        person.setInsured(insured);
        personList.add(person);
        mockResponse.setPersons(personList);
        
        byte[] sampleData = "Sample Response".getBytes();
        byteResponse = ResponseEntity.ok().body(sampleData);
        
        DocUploadResObj docResponse = new DocUploadResObj();
        List<DMSResponseBean> objectUploadDetails = new ArrayList<>();
        DMSResponseBean dmsResponseBean = new DMSResponseBean();
        dmsResponseBean.setDocumentCategory("INSURANCE_DOCUMENT_VRIDHI");
        objectUploadDetails.add(dmsResponseBean);
        docResponse.setObjectUploadDetails(objectUploadDetails);        
        
        
        when(insuranceDetailsRepository.findByInsurancedetkeyAndIsactive(anyLong(),any())).thenReturn(insuranceDetails);
    	when(disbursementRepository.findByApplicationkeyAndIsactive(any(),any())).thenReturn(disbursement);
        when(apiCallHelper.invokeRestEndpoint(any(), any(), any(), any(), any(), any())).thenReturn(new ResponseEntity(mockResponse, HttpStatus.OK));
        when(apiCallHelper.convertedPdfIntoByteArray(anyString())).thenReturn(byteResponse);
        when(documentUploadHelper.saveCoiDocumentUploadFileToS3(any(), any())).thenReturn(docResponse);
        service.fetchDocumentResponse(fetchCoiDocumentRequest, "1234", new HttpHeaders());
    }
    
    @Test()
    public void testFetchDocumentResponse_Life_Exeption() throws Exception{
        FetchCoiDocumentRequest fetchCoiDocumentRequest = new FetchCoiDocumentRequest();
        fetchCoiDocumentRequest.setPartnerRefNo("1234");
        fetchCoiDocumentRequest.setApplicationId("1234");

    	InsuranceDetails insuranceDetails = setMockLifeInsuranceDetails();
    	insuranceDetails.setInsurancecompanyname("ICICI");    	
    	Disbursement disbursement = new Disbursement();
        disbursement.setProspectcode("1234");

        CreateCoiLifeRequest mockResponse = setMockLifeResponseDetails();
        List<Person> personList = new ArrayList();
        Person person = new Person();
        person.setMasterPolicyNumber("ICICI");
        Insured insured = new Insured();
        CoiPolicyDoc coiPolicyDoc = new CoiPolicyDoc();
        coiPolicyDoc.setGepi("http://test.com");
        insured.setCoipolicyDoc(coiPolicyDoc);
        person.setInsured(insured);
        personList.add(person);
        mockResponse.setPersons(personList);
        
        byte[] sampleData = "Sample Response".getBytes();
        byteResponse = ResponseEntity.ok().body(sampleData);
        
        when(insuranceDetailsRepository.findByInsurancedetkeyAndIsactive(anyLong(),any())).thenThrow(new RuntimeException("Unxepected Error"));
        
        assertThrows(VridhiIntegrationServiceException.class, () -> {
        	service.fetchDocumentResponse(fetchCoiDocumentRequest, "1234", new HttpHeaders());
        });
    }
    
    @Test()
    public void testFetchDocumentResponse_Life_VridhiIntegrationServiceException() throws Exception{
        FetchCoiDocumentRequest fetchCoiDocumentRequest = new FetchCoiDocumentRequest();
        fetchCoiDocumentRequest.setPartnerRefNo("1234");
        fetchCoiDocumentRequest.setApplicationId("1234");

    	InsuranceDetails insuranceDetails = setMockLifeInsuranceDetails();
    	Disbursement disbursement = new Disbursement();
        disbursement.setProspectcode("1234");

        CreateCoiLifeRequest mockResponse = setMockLifeResponseDetails();
        
        byte[] sampleData = "Sample Response".getBytes();
        byteResponse = ResponseEntity.ok().body(sampleData);
        
        when(insuranceDetailsRepository.findByInsurancedetkeyAndIsactive(anyLong(),any())).thenThrow(new VridhiIntegrationServiceException(HttpStatus.INTERNAL_SERVER_ERROR, new ErrorBean("test", "test")));
        
        assertThrows(VridhiIntegrationServiceException.class, () -> {
        	service.fetchDocumentResponse(fetchCoiDocumentRequest, "1234", new HttpHeaders());
        });
    }
    
    @Test()
    public void testFetchDocumentResponse_EMI() throws Exception{
        FetchCoiDocumentRequest fetchCoiDocumentRequest = new FetchCoiDocumentRequest();
        fetchCoiDocumentRequest.setPartnerRefNo("1234");
        fetchCoiDocumentRequest.setApplicationId("1234");

    	InsuranceDetails insuranceDetails = setMockEMIInsuranceDetails();
    	insuranceDetails.setInsurancecompanyname("ICICI");    	
    	Disbursement disbursement = new Disbursement();
        disbursement.setProspectcode("1234");

        CreateCoiLifeRequest mockResponse = setMockEMIResponseDetails();
        
        byte[] sampleData = "Sample Response".getBytes();
        byteResponse = ResponseEntity.ok().body(sampleData);
        
        DocUploadResObj docResponse = new DocUploadResObj();
        List<DMSResponseBean> objectUploadDetails = new ArrayList<>();
        DMSResponseBean dmsResponseBean = new DMSResponseBean();
        dmsResponseBean.setDocumentCategory("INSURANCE_DOCUMENT_VRIDHI");
        objectUploadDetails.add(dmsResponseBean);
        docResponse.setObjectUploadDetails(objectUploadDetails);
        
        when(insuranceDetailsRepository.findByInsurancedetkeyAndIsactive(anyLong(),any())).thenReturn(insuranceDetails);
    	when(disbursementRepository.findByApplicationkeyAndIsactive(any(),any())).thenReturn(disbursement);
        when(apiCallHelper.invokeRestEndpoint(any(), any(), any(), any(), any(), any())).thenReturn(new ResponseEntity(mockResponse, HttpStatus.OK));
        when(apiCallHelper.convertedPdfIntoByteArray(anyString())).thenReturn(byteResponse);
        when(documentUploadHelper.saveCoiDocumentUploadFileToS3(any(), any())).thenReturn(docResponse);
        service.fetchDocumentResponse(fetchCoiDocumentRequest, "1234", new HttpHeaders());
    }
    
    
    @Test()
    public void testFetchDocumentResponse_ASSET() throws Exception{
        FetchCoiDocumentRequest fetchCoiDocumentRequest = new FetchCoiDocumentRequest();
        fetchCoiDocumentRequest.setPartnerRefNo("1234");
        fetchCoiDocumentRequest.setApplicationId("1234");

    	InsuranceDetails insuranceDetails = setMockAssetInsuranceDetails();
    	Disbursement disbursement = new Disbursement();
        disbursement.setProspectcode("1234");

        FetchAssetCoiDocumentRes mockResponse = setMockAssetResponseDetails();
        
        byte[] sampleData = "Sample Response".getBytes();
        byteResponse = ResponseEntity.ok().body(sampleData);
        
        DocUploadResObj docResponse = new DocUploadResObj();
        List<DMSResponseBean> objectUploadDetails = new ArrayList<>();
        DMSResponseBean dmsResponseBean = new DMSResponseBean();
        dmsResponseBean.setDocumentCategory("INSURANCE_DOCUMENT_VRIDHI");
        objectUploadDetails.add(dmsResponseBean);
        docResponse.setObjectUploadDetails(objectUploadDetails);
        
        when(insuranceDetailsRepository.findByInsurancedetkeyAndIsactive(anyLong(),any())).thenReturn(insuranceDetails);
    	when(disbursementRepository.findByApplicationkeyAndIsactive(any(),any())).thenReturn(disbursement);
        when(apiCallHelper.invokeRestEndpoint(any(), any(), any(), any(), any(), any())).thenReturn(new ResponseEntity(mockResponse, HttpStatus.OK));
        when(apiCallHelper.convertedPdfIntoByteArray(anyString())).thenReturn(byteResponse);
        when(documentUploadHelper.saveCoiDocumentUploadFileToS3(any(), any())).thenReturn(docResponse);
        service.fetchDocumentResponse(fetchCoiDocumentRequest, "1234", new HttpHeaders());
        
    }

    private static CreateCoiLifeRequest setMockLifeResponseDetails() {
        CreateCoiLifeRequest mockResponse = new CreateCoiLifeRequest();
        List<Person> personList = new ArrayList<>();
        Person person = new Person();
        person.setMasterPolicyNumber("masterPolicyNoLife");
        Insured insured = new Insured();
        CoiPolicyDoc coiPolicyDoc = new CoiPolicyDoc();
        coiPolicyDoc.setGtl("https://docaccessuat.finhaatinsurance.com:9094/view/partner/GTL-TEST344101847");
        insured.setCoipolicyDoc(coiPolicyDoc);
        person.setInsured(insured);
        personList.add(person);
        mockResponse.setPersons(personList);
        mockResponse.setSuccessCode(200);
        return mockResponse;
    }

    private InsuranceDetails setMockLifeInsuranceDetails() {
		InsuranceDetails insuranceDetails = new InsuranceDetails();
    	insuranceDetails.setInsurancedetkey(1234l);
    	insuranceDetails.setInsurancetype(VridhiIntegrationConstant.LIFE);
    	List<InsuranceApplicant> insuranceApplicants = new ArrayList<>();
    	InsuranceApplicant insuranceApplicant = new InsuranceApplicant();
    	insuranceApplicant.setApplicantinskey(1234l);
    	insuranceApplicants.add(insuranceApplicant);
    	insuranceDetails.setInsuranceApplicants(insuranceApplicants);
    	return insuranceDetails;
	}
    
    private InsuranceDetails setMockEMIInsuranceDetails() {
		InsuranceDetails insuranceDetails = new InsuranceDetails();
    	insuranceDetails.setInsurancedetkey(1234l);
    	insuranceDetails.setInsurancetype(VridhiIntegrationConstant.EMI_COVER);
    	List<InsuranceApplicant> insuranceApplicants = new ArrayList<>();
    	InsuranceApplicant insuranceApplicant = new InsuranceApplicant();
    	insuranceApplicant.setApplicantinskey(1234l);
    	insuranceApplicants.add(insuranceApplicant);
    	insuranceDetails.setInsuranceApplicants(insuranceApplicants);
    	return insuranceDetails;
	}
    
    private static CreateCoiLifeRequest setMockEMIResponseDetails() {
        CreateCoiLifeRequest mockResponse = new CreateCoiLifeRequest();
        List<Person> personList = new ArrayList<>();
        Person person = new Person();
        person.setMasterPolicyNumber("ICICI");
        Insured insured = new Insured();
        CoiPolicyDoc coiPolicyDoc = new CoiPolicyDoc();
        coiPolicyDoc.setGepi("https://docaccessuat.finhaatinsurance.com:9094/view/partner/GTL-TEST344101847");
        insured.setCoipolicyDoc(coiPolicyDoc);
        person.setInsured(insured);
        personList.add(person);
        mockResponse.setPersons(personList);
        mockResponse.setSuccessCode(202);
        return mockResponse;
    }
    
    private static FetchAssetCoiDocumentRes setMockAssetResponseDetails() {
    	
    	FetchAssetCoiDocumentRes mockResponse = new FetchAssetCoiDocumentRes();
    	
        List<Person> personList = new ArrayList<>();
        CoiPolicyDoc coiPolicyDoc = new CoiPolicyDoc();
        coiPolicyDoc.setAssestCoi("https://docaccessuat.finhaatinsurance.com:9094/view/partner/GTL-TEST344101847");
        List<AssetdetailsRes> assetdetailsResList = new ArrayList<>();
        AssetdetailsRes assetdetailsRes = new AssetdetailsRes();
        assetdetailsRes.setCoipolicyDoc(coiPolicyDoc);
        assetdetailsResList.add(assetdetailsRes);
        mockResponse.setSuccessCode(200);
        mockResponse.setAssetDetails(assetdetailsResList);
        
        return mockResponse;
    }
    
    private InsuranceDetails setMockAssetInsuranceDetails() {
		InsuranceDetails insuranceDetails = new InsuranceDetails();
    	insuranceDetails.setInsurancedetkey(1234l);
    	insuranceDetails.setInsurancetype(VridhiIntegrationConstant.ASSET);
    	List<InsuranceApplicant> insuranceApplicants = new ArrayList<>();
    	InsuranceApplicant insuranceApplicant = new InsuranceApplicant();
    	insuranceApplicant.setApplicantinskey(1234l);
    	insuranceApplicants.add(insuranceApplicant);
    	insuranceDetails.setInsuranceApplicants(insuranceApplicants);
    	return insuranceDetails;
	}

    private HashMap<String,String> getMap(){
        HashMap<String, String> map = new HashMap<>();
        map.put("ICICI","ICICI");
        return map;
    }

    @Test
    public void testFetchDocumentResponse_InsuranceDetailsNull() {
        FetchCoiDocumentRequest fetchCoiDocumentRequest = new FetchCoiDocumentRequest();
        fetchCoiDocumentRequest.setPartnerRefNo("1234");
        fetchCoiDocumentRequest.setApplicationId("1234");

        when(insuranceDetailsRepository.findByInsurancedetkeyAndIsactive(anyLong(), any())).thenReturn(null);

        DocUploadResObj result = service.fetchDocumentResponse(fetchCoiDocumentRequest, "1234", new HttpHeaders());
        org.junit.jupiter.api.Assertions.assertNull(result);
    }
    @Test
    public void testProcessInsuranceDetail_UnknownType() {
        InsuranceDetails insuranceDetails = new InsuranceDetails();
        insuranceDetails.setInsurancetype("UNKNOWN");
        FetchCoiDocumentRequest fetchCoiDocumentRequest = new FetchCoiDocumentRequest();

        DocUploadResObj result = ReflectionTestUtils.invokeMethod(service, "processInsuranceDetail", insuranceDetails, fetchCoiDocumentRequest, new HttpHeaders());
        org.junit.jupiter.api.Assertions.assertNull(result);
    }
    @Test
    public void testValidatePolicyResponse_UnhandledCode() {
        String result = service.validatePolicyResponse(999);
        org.junit.jupiter.api.Assertions.assertEquals("Response Not Found", result);
    }
    @Test
    public void testPrepareDocumentRequest_NullResponseBody() {
        InsuranceDetails insuranceDetails = setMockLifeInsuranceDetails();
        String url = "http://test.com";
        when(apiCallHelper.convertedPdfIntoByteArray(anyString())).thenReturn(new ResponseEntity<>(null, HttpStatus.OK));
        when(documentUploadHelper.prepareDocumentUploadRequest(any(), any())).thenReturn(new DMSUploadBean());
        when(documentUploadHelper.saveCoiDocumentUploadFileToS3(any(), any())).thenReturn(new DocUploadResObj());

        DocUploadResObj result = ReflectionTestUtils.invokeMethod(service, "prepareDocumentRequest", insuranceDetails, url, new HttpHeaders());
        org.junit.jupiter.api.Assertions.assertNotNull(result);
    }
    @Test
    public void testSetTokenAndAccessDetailsForPremimum_NullInsuranceCompanyCode() {
        InsurancePremiumRequest request = new InsurancePremiumRequest();
        assertThrows(VridhiIntegrationServiceException.class, () -> {
            ReflectionTestUtils.invokeMethod(service, "setTokenAndAccessDetailsForPremimum", request, null);
        });
    }
    @Test
    public void testCreateCoiEmiProtect_GenericException() {
        CreateCoiEmiProtectRequest request = new CreateCoiEmiProtectRequest();
        request.setApplicationId("1234");
        request.setInsuranceRefId("1234");
        InsuranceDetails insuranceDetails = new InsuranceDetails();
        insuranceDetails.setInsurancedetkey(1234l);

        when(insuranceDetailsRepository.findByInsurancedetkeyAndIsactive(anyLong(), any())).thenReturn(insuranceDetails);
        when(generateFinhaatToken.generateFinhaatToken()).thenReturn("test");
        when(qmGeoRepository.findByLoscodeAndIsactive(any(), any())).thenReturn(new QmGeo());
        when(apiCallHelper.invokeRestEndpoint(any(), any(), any(), any(), any(), any())).thenThrow(new RuntimeException("Unexpected error"));

        assertThrows(VridhiIntegrationServiceException.class, () -> {
            service.createCoiEmiProtect(request, new HttpHeaders());
        });
    }
    @Test
    public void testProcessLifeOrEmiCoverInsurance_ElseBlock() {
        InsuranceDetails insuranceDetails = setMockLifeInsuranceDetails();
        FetchCoiDocumentRequest fetchCoiDocumentRequest = new FetchCoiDocumentRequest();
        CreateCoiLifeRequest mockResponse = new CreateCoiLifeRequest();
        mockResponse.setSuccessCode(302);
        List<Person> personList = new ArrayList<>();
        Person person = new Person();
        person.setMasterPolicyNumber("ICICI");
        Insured insured = new Insured();
        CoiPolicyDoc coiPolicyDoc = new CoiPolicyDoc();
        coiPolicyDoc.setGtl("http://test.com");
        insured.setCoipolicyDoc(coiPolicyDoc);
        person.setInsured(insured);
        personList.add(person);
        mockResponse.setPersons(personList);

        when(apiCallHelper.invokeRestEndpoint(any(), any(), any(), any(), any(), any())).thenReturn(new ResponseEntity(mockResponse, HttpStatus.OK));
        DocUploadResObj result = ReflectionTestUtils.invokeMethod(service, "processLifeOrEmiCoverInsurance", insuranceDetails, fetchCoiDocumentRequest, new HttpHeaders());
        org.junit.jupiter.api.Assertions.assertNotNull(result);
        org.junit.jupiter.api.Assertions.assertEquals(302, result.getResponseCode());
    }
}
