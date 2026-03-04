package com.skaleup.credit.vridhi.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;

import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.CompletionPercentage;
import com.skaleup.credit.vridhi.bean.ErrorBean;
import com.skaleup.credit.vridhi.bean.InsuranceCompanyBean;
import com.skaleup.credit.vridhi.bean.InsuranceTypeBean;
import com.skaleup.credit.vridhi.bean.NegativeList;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;
import com.skaleup.credit.vridhi.model.BaseRate;
import com.skaleup.credit.vridhi.model.DisbursementCompletionPercentage;
import com.skaleup.credit.vridhi.model.InsuranceCompany;
import com.skaleup.credit.vridhi.model.InsurancePayment;
import com.skaleup.credit.vridhi.model.InsuranceType;
import com.skaleup.credit.vridhi.model.NegativeListModel;
import com.skaleup.credit.vridhi.model.RepaymentMode;
import com.skaleup.credit.vridhi.repository.BaseRateRepository;
import com.skaleup.credit.vridhi.repository.CompletionPercentageRepository;
import com.skaleup.credit.vridhi.repository.InsuranceCompanyRepository;
import com.skaleup.credit.vridhi.repository.InsurancePaymentRepository;
import com.skaleup.credit.vridhi.repository.InsuranceTypeRepository;
import com.skaleup.credit.vridhi.repository.NegativeListRepository;
import com.skaleup.credit.vridhi.repository.RepaymentModeRepository;

class MasterDataServiceImplTest {

    @Mock
    private InsuranceCompanyRepository repository;

    @Mock
    private BFLLoggerUtilExt logger;

    @InjectMocks
    private MasterDataServiceImpl service;

    @Mock
    private InsuranceTypeRepository insuranceTypeRepo;

    @Mock
    private InsurancePaymentRepository insurancePaymentRepo;

    @Mock
    private BaseRateRepository baseRateRepository;

    @Mock
    private RepaymentModeRepository repaymentModeRepository;
    
    @Mock
    CompletionPercentageRepository completionPercentageRepository;

    @Mock
    private NegativeListRepository negativeListRepository;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        service = new MasterDataServiceImpl();
        service.repository = repository;
        service.logger = logger;
        service.insuranceTypeRepo = insuranceTypeRepo;
        service.insurancePaymentRepo = insurancePaymentRepo;
        service.baseRateRepository = baseRateRepository;
        service.repaymentModeRepository = repaymentModeRepository;
        service.negativeListRepository = negativeListRepository;
        service.completionPercentageRepository = completionPercentageRepository;
        
    }

    @Test
    void testGetCompanyData_ReturnsListOfInsuranceCompanyBeans() {
        // Arrange
        List<InsuranceCompany> insuranceCompanies = new ArrayList<>();
        InsuranceCompany company1 = new InsuranceCompany();
        company1.setInscomkey(1L);
        company1.setInsurancecompanydetails("Company Details 1");
        company1.setInsurancetype("Type 1");
        company1.setIsactive(1);
        insuranceCompanies.add(company1);

        InsuranceCompany company2 = new InsuranceCompany();
        company2.setInscomkey(2L);
        company2.setInsurancecompanydetails("Company Details 2");
        company2.setInsurancetype("Type 2");
        company2.setIsactive(1);
        insuranceCompanies.add(company2);

        when(repository.findByIsactive(1)).thenReturn(insuranceCompanies);

        // Act
        List<InsuranceCompanyBean> result = service.getCompanyData();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());

        InsuranceCompanyBean bean1 = result.get(0);
        assertEquals(1L, bean1.getInscomkey());
        assertEquals("Company Details 1", bean1.getInsurancecompanydetails());
        assertEquals("Type 1", bean1.getInsurancetype());

        InsuranceCompanyBean bean2 = result.get(1);
        assertEquals(2L, bean2.getInscomkey());
        assertEquals("Company Details 2", bean2.getInsurancecompanydetails());
        assertEquals("Type 2", bean2.getInsurancetype());

    }

    @Test
    void testGetCompanyData_ThrowsExceptionWhenNoDataFound() {
        // Arrange
        when(repository.findByIsactive(1)).thenReturn(new ArrayList<>());

        // Act & Assert
        VridhiIntegrationServiceException exception = assertThrows(VridhiIntegrationServiceException.class,
                () -> service.getCompanyData());

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, exception.getCode());
        ErrorBean errorBean = exception.getErrorBean();
        assertNotNull(errorBean);
        assertEquals(String.valueOf("Technical exception occured in deleteInsuraceDetails() method"), errorBean.getErrorCode());

    }

    @Test
    void testGetCompanyData_ThrowsExceptionOnTechnicalError() {
        // Arrange
        when(repository.findByIsactive(1)).thenThrow(RuntimeException.class);

        // Act & Assert
        VridhiIntegrationServiceException exception = assertThrows(VridhiIntegrationServiceException.class,
                () -> service.getCompanyData());

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, exception.getCode());
        ErrorBean errorBean = exception.getErrorBean();
        assertNotNull(errorBean);
        assertEquals("Technical exception occured in deleteInsuraceDetails() method", errorBean.getErrorCode());
        assertTrue(errorBean.getErrorMessage().contains("Technical exception occured in deleteInsuraceDetails() method"));

        verify(logger).debug(anyString(), any(), anyString());
        verify(logger).error(anyString(), any(), anyString());
    }

    @Test
    void testGetInsuranceType(){
        List<InsuranceTypeBean> insuranceTypeBeanList = new ArrayList<>();
        List<InsuranceType> insuranceTypes = new ArrayList<>();
        InsuranceType insuranceType = new InsuranceType();
        insuranceType.setInsurancetype("LIFE");
        insuranceType.setInsurancetypekey(123l);
        insuranceType.setInsurancetypecode("12344");
        insuranceType.setIsactive(1);
        insuranceTypes.add(insuranceType);
        when(insuranceTypeRepo.findByIsactive(1)).thenReturn(insuranceTypes);
        service.getInsuranceType();
    }

    @Test
    void testGetInsuranceType_Exception() {
        // Arrange
        when(insuranceTypeRepo.findByIsactive(1)).thenThrow(RuntimeException.class);

        // Act & Assert
        VridhiIntegrationServiceException exception = assertThrows(VridhiIntegrationServiceException.class,
                () -> service.getInsuranceType());

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, exception.getCode());
        ErrorBean errorBean = exception.getErrorBean();
        assertNotNull(errorBean);
        assertEquals("Technical exception occured in getInsuranceType() method", errorBean.getErrorCode());
        assertTrue(errorBean.getErrorMessage().contains("Technical exception occured in getInsuranceType() method"));

        verify(logger).debug(anyString(), any(), anyString());
        verify(logger).error(anyString(), any(), anyString());
    }

    @Test
    void testGetInsurancePayment(){
        List<InsurancePayment> insurancePayments =  new ArrayList<>();
        InsurancePayment insurancePayment = new InsurancePayment();
        insurancePayment.setInsurancepayment("123");
        insurancePayment.setInsurancepaymentcode("12345");
        insurancePayment.setInsurancepaymentkey(1l);
        insurancePayment.setIsactive(1);
        insurancePayments.add(insurancePayment);
        when(insurancePaymentRepo.findByIsactive(1)).thenReturn(insurancePayments);
        service.getInsurancePayment();
    }

    @Test
    void testGetInsurancePayment_Exception() {
        // Arrange
        when(insurancePaymentRepo.findByIsactive(1)).thenThrow(RuntimeException.class);

        // Act & Assert
        VridhiIntegrationServiceException exception = assertThrows(VridhiIntegrationServiceException.class,
                () -> service.getInsurancePayment());

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, exception.getCode());
        ErrorBean errorBean = exception.getErrorBean();
        assertNotNull(errorBean);
        assertEquals("Technical exception occured in getInsurancePaymentOption() method", errorBean.getErrorCode());
        assertTrue(errorBean.getErrorMessage().contains("Technical exception occured in getInsurancePaymentOption() method"));

        verify(logger).debug(anyString(), any(), anyString());
        verify(logger).error(anyString(), any(), anyString());
    }

    @Test
    void testGetBaseRate(){
        List< BaseRate > baseRates = new ArrayList<>();
        BaseRate baseRate = new BaseRate();
        baseRate.setBaseratecd("123");
        baseRate.setBaseratekey(12345L);
        baseRate.setBaseratevalue("1234");
        baseRate.setIsactive(1);
        baseRates.add(baseRate);
        when(baseRateRepository.findByIsactive(1)).thenReturn(baseRates);
        service.getBaseRate();
    }

    @Test
    void testGetBaseRate_Exception() {
        // Arrange
        when(baseRateRepository.findByIsactive(1)).thenThrow(RuntimeException.class);

        // Act & Assert
        VridhiIntegrationServiceException exception = assertThrows(VridhiIntegrationServiceException.class,
                () -> service.getBaseRate());

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, exception.getCode());
        ErrorBean errorBean = exception.getErrorBean();
        assertNotNull(errorBean);
        assertEquals("Technical exception occured in getBaseRate() method", errorBean.getErrorCode());
        assertTrue(errorBean.getErrorMessage().contains("Technical exception occured in getBaseRate() method"));

        verify(logger).debug(anyString(), any(), anyString());
        verify(logger).error(anyString(), any(), anyString());
    }

    @Test
    void testGetRepaymentMode(){
        List<RepaymentMode> repaymentModes =  new ArrayList<>();
        RepaymentMode repaymentMode = new RepaymentMode();
        repaymentMode.setRepyamentmodekey(123L);
        repaymentMode.setRepyamentmodecd("1234");
        repaymentMode.setRepyamentmodevalue("2341");
        repaymentModes.add(repaymentMode);
        when(repaymentModeRepository.findByIsactive(1)).thenReturn(repaymentModes);
        service.getRepaymentMode();
    }

    @Test
    void testGetNegativeList(){
        String name = "test";
        String currentaddr = "test";
        String permanentaddr = "test";
        String officeaddr = "test";

        List<NegativeList> negativeList = new ArrayList<>();
        List<NegativeListModel> negativeListModels = new ArrayList<>();

        when(negativeListRepository.findByBorrowername(name)).thenReturn(negativeListModels);
        service.getNegativeList(name,currentaddr,permanentaddr,officeaddr);
    }
    
    
    @Test
    void testGetCompletionPercentage_ZeroPercentage() {
        List<DisbursementCompletionPercentage> mockList=new ArrayList<>();
        DisbursementCompletionPercentage aa=new DisbursementCompletionPercentage();
        aa.setDisbeligibilitykey(765);
        aa.setDisbeligibilitycd(635l);
        aa.setMaxdisbursalpercentage(22d);
        aa.setPropertycomppercentage(30);
        mockList.add(aa);
        when(completionPercentageRepository.findByIsactive(1)).thenReturn(mockList);
        
        List<CompletionPercentage> result = service.getCompletionPercentage(0.0);
        
        assertEquals(1, result.size());
    }
    
    @Test
    void testGetCompletionPercentage_NonZeroPercentage() {
    	
    	 List<DisbursementCompletionPercentage> mockList=new ArrayList<>();
         DisbursementCompletionPercentage aa=new DisbursementCompletionPercentage();
         aa.setDisbeligibilitykey(765);
         aa.setDisbeligibilitycd(635l);
         aa.setMaxdisbursalpercentage(22d);
         aa.setPropertycomppercentage(30);
         mockList.add(aa);
        
        when(completionPercentageRepository.findTop1ByIsactiveAndPropertycomppercentageGreaterThanEqual(1, 20.0))
            .thenReturn(mockList);
        
        List<CompletionPercentage> result = service.getCompletionPercentage(20.0);
        
        assertEquals(1, result.size());
    }
    
    @Test
    void testGetCompletionPercentage_Exception() {
        when(completionPercentageRepository.findByIsactive(1))
            .thenThrow(new RuntimeException("Database error"));
        
        VridhiIntegrationServiceException exception = assertThrows(
            VridhiIntegrationServiceException.class,
            () -> service.getCompletionPercentage(0.0)
        );
    }

}
