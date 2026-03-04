package com.skaleup.credit.vridhi.service.impl;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.Ignore;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;

import com.bajaj.bfsd.security.beans.CustomDefaultHeaders;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.InsuranceApplicantBean;
import com.skaleup.credit.vridhi.bean.InsuranceDetail;
import com.skaleup.credit.vridhi.bean.InsuranceQuestionnaireBean;
import com.skaleup.credit.vridhi.bean.NomineeDetails;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;
import com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant;
import com.skaleup.credit.vridhi.model.Disbursement;
import com.skaleup.credit.vridhi.model.InsuranceApplicant;
import com.skaleup.credit.vridhi.model.InsuranceCollateral;
import com.skaleup.credit.vridhi.model.InsuranceDetails;
import com.skaleup.credit.vridhi.model.InsuranceNomineeDetails;
import com.skaleup.credit.vridhi.model.InsuranceQuestionnaire;
import com.skaleup.credit.vridhi.model.LmsBusinessDateLogs;
import com.skaleup.credit.vridhi.repository.DisbursementRepository;
import com.skaleup.credit.vridhi.repository.InsuranceApplicantRepository;
import com.skaleup.credit.vridhi.repository.InsuranceDetailsRepository;
import com.skaleup.credit.vridhi.repository.InsuranceNomineeDetailsRepository;
import com.skaleup.credit.vridhi.repository.InsuranceQuestionarieRepo;
import com.skaleup.credit.vridhi.repository.LmsBusinessDateLogsRepository;

@ExtendWith(MockitoExtension.class)
public class InsuranceDetailsServiceImplTest {

	@InjectMocks
	private InsuranceDetailsServiceImpl serviceImpl;

	
	@Mock
	private InsuranceApplicantRepository insuranceApplicant;
	
	@Mock
	private InsuranceDetailsRepository insuranceRepository;
	
	@Mock
	private InsuranceQuestionarieRepo insuranceQuestionarieRepo;
	
	

	@Mock
	private InsuranceNomineeDetailsRepository nomineeRepository;
	@Mock
	private DisbursementRepository  disbursementRepository;

	
	
	@Mock
	private LmsBusinessDateLogsRepository lmsBusinessDateLogsRepository;

	@Mock
	private BFLLoggerUtilExt logger;

	@Mock
	CustomDefaultHeaders headers;

	@Mock
	HttpHeaders httpHeaders = new HttpHeaders();

	@BeforeEach
	public void setUp() {
		MockitoAnnotations.initMocks(this);
	}
	

	@Test
	public void testSaveInsurace() {

		InsuranceDetail insuranceDetails = new InsuranceDetail();
		insuranceDetails.setApplicationKey(1234567890l);
		insuranceDetails.setInsuranceCompanyName("tests");
		insuranceDetails.setInsuranceType("tests");
		Set<Long> l = new HashSet<>();
		l.add(1l);
		l.add(2l);
		//insuranceDetails.setApplicantIdList(l);
		insuranceDetails.setPropertyRefKeyList(l);
		List<NomineeDetails> insuranceNomineeDetailss = new ArrayList<>();
		NomineeDetails nomineeDetails = new NomineeDetails();
		nomineeDetails.setGuardianName("test");
		nomineeDetails.setGuardianRelationship("test");
		nomineeDetails.setNomineeName("test");
		nomineeDetails.setNomineeRelationship("test");
		insuranceNomineeDetailss.add(nomineeDetails);
		insuranceDetails.setNomineeDetailsList(insuranceNomineeDetailss);

		InsuranceDetails insuranceDetailrepo = new InsuranceDetails();
		insuranceDetailrepo.setInsurancedetkey(1l);
		List<InsuranceNomineeDetails> insuranceNominee = new ArrayList<>();
		InsuranceNomineeDetails nominee = new InsuranceNomineeDetails();

		nominee.setNomineename("test");
		nominee.setIsactive(1);
		nominee.setCreateddt(new Timestamp(System.currentTimeMillis()));
		nominee.setCreatedby(1l);
		nominee.setLstupdateby(1l);
		nominee.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
		// nominee.setInsuranceDetails(insurance);
		insuranceNominee.add(nominee);
		nominee.setNomineename("test");
		insuranceNominee.add(nominee);
		insuranceDetailrepo.setInsuranceNomineeDetails(insuranceNominee);
		
		List<InsuranceApplicantBean> insuranceApplicantlist = new ArrayList<>();
		InsuranceApplicantBean insuranceApplicantBean =new InsuranceApplicantBean();
		insuranceApplicantBean.setApplicantInsuranceKey(4321l);
		insuranceApplicantBean.setApplicantkey(87l);
		insuranceApplicantBean.setHeight(876d);
		insuranceApplicantBean.setWeight(8765d);
		insuranceApplicantlist.add(insuranceApplicantBean);
		insuranceDetails.setInsuranceApplicants(insuranceApplicantlist);
		
		
		List<InsuranceQuestionnaireBean> insuranceQuestionnairelist = new ArrayList<>();
		InsuranceQuestionnaireBean insuranceQuestionnaireBean=new InsuranceQuestionnaireBean();
		insuranceQuestionnaireBean.setAnswer("etrty");
		insuranceQuestionnaireBean.setInsurancequeskey(432l);
		//insuranceQuestionnaireBean.setInsurancequeskey(4321l);
		insuranceQuestionnaireBean.setQuesmastkey(543l);
		insuranceQuestionnairelist.add(insuranceQuestionnaireBean);
		insuranceDetails.setInsuranceQuestionaires(insuranceQuestionnairelist);
		
		InsuranceQuestionnaire savedInsuranceQuestionnaire =new InsuranceQuestionnaire();
		savedInsuranceQuestionnaire.setInsurancequeskey(8765l);
		savedInsuranceQuestionnaire.setAnswer("98765");
		savedInsuranceQuestionnaire.setQuesmastkey(8765l);
		savedInsuranceQuestionnaire.setRemark("mnbv");
				
		 when(insuranceQuestionarieRepo.save(any())).thenReturn(savedInsuranceQuestionnaire);

		when(insuranceRepository.save(Mockito.any())).thenReturn(insuranceDetailrepo);

		serviceImpl.saveInsurace(insuranceDetails, new HttpHeaders());
	}
	
	@Test
	public void testSaveInsurace_else() {

		InsuranceDetail insuranceDetails = new InsuranceDetail();
		insuranceDetails.setApplicationKey(1234567890l);
		insuranceDetails.setInsuranceCompanyName("tests");
		insuranceDetails.setInsuranceType("tests");
		Set<Long> l = new HashSet<>();
		l.add(1l);
		l.add(2l);
		//insuranceDetails.setApplicantIdList(l);
		insuranceDetails.setPropertyRefKeyList(l);
		insuranceDetails.setInsuranceType("Life");
		List<NomineeDetails> insuranceNomineeDetailss = new ArrayList<>();
		NomineeDetails nomineeDetails = new NomineeDetails();
		nomineeDetails.setGuardianName("test");
		nomineeDetails.setGuardianRelationship("test");
		nomineeDetails.setNomineeName("test");
		nomineeDetails.setNomineeRelationship("test");
		insuranceNomineeDetailss.add(nomineeDetails);
		insuranceDetails.setNomineeDetailsList(insuranceNomineeDetailss);

		InsuranceDetails insuranceDetailrepo = new InsuranceDetails();
		insuranceDetailrepo.setInsurancedetkey(1l);
		insuranceDetailrepo.setInsurancetype("Life");
		List<InsuranceNomineeDetails> insuranceNominee = new ArrayList<>();
		InsuranceNomineeDetails nominee = new InsuranceNomineeDetails();

		nominee.setNomineename("test");
		nominee.setIsactive(1);
		nominee.setCreateddt(new Timestamp(System.currentTimeMillis()));
		nominee.setCreatedby(1l);
		nominee.setLstupdateby(1l);
		nominee.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
		// nominee.setInsuranceDetails(insurance);
		insuranceNominee.add(nominee);
		nominee.setNomineename("test");
		insuranceNominee.add(nominee);
		insuranceDetailrepo.setInsuranceNomineeDetails(insuranceNominee);
		
		List<InsuranceApplicantBean> insuranceApplicantlist = new ArrayList<>();
		InsuranceApplicantBean insuranceApplicantBean =new InsuranceApplicantBean();
		insuranceApplicantBean.setApplicantInsuranceKey(4321l);
		insuranceApplicantBean.setApplicantkey(87l);
		insuranceApplicantBean.setHeight(876d);
		insuranceApplicantBean.setWeight(8765d);
		insuranceApplicantlist.add(insuranceApplicantBean);
		insuranceDetails.setInsuranceApplicants(insuranceApplicantlist);
		
		
		List<InsuranceQuestionnaireBean> insuranceQuestionnairelist = new ArrayList<>();
		InsuranceQuestionnaireBean insuranceQuestionnaireBean=new InsuranceQuestionnaireBean();
		insuranceQuestionnaireBean.setAnswer("etrty");
		insuranceQuestionnaireBean.setInsurancequeskey(432l);
		//insuranceQuestionnaireBean.setInsurancequeskey(4321l);
		insuranceQuestionnaireBean.setQuesmastkey(543l);
		insuranceQuestionnairelist.add(insuranceQuestionnaireBean);
		insuranceDetails.setInsuranceQuestionaires(insuranceQuestionnairelist);
		
		InsuranceQuestionnaire savedInsuranceQuestionnaire =new InsuranceQuestionnaire();
		savedInsuranceQuestionnaire.setInsurancequeskey(8765l);
		savedInsuranceQuestionnaire.setAnswer("98765");
		savedInsuranceQuestionnaire.setQuesmastkey(8765l);
		savedInsuranceQuestionnaire.setRemark("mnbv");
				
		 when(insuranceQuestionarieRepo.save(any())).thenReturn(savedInsuranceQuestionnaire);

		when(insuranceRepository.save(Mockito.any())).thenReturn(insuranceDetailrepo);

		serviceImpl.saveInsurace(insuranceDetails, new HttpHeaders());
	}

	@Test
	public void testGetInsuranceData() {
		List<InsuranceDetails> list = new ArrayList<>();
		InsuranceDetails insuranceDetails = new InsuranceDetails();

		insuranceDetails.setApplicationkey(1234l);
		insuranceDetails.setIsactive(1);
		List<InsuranceApplicant> insuranceApplicants = new ArrayList();
		InsuranceApplicant applicant = new InsuranceApplicant();
		applicant.setApplicantkey(123l);
		applicant.setIsactive(1);
		applicant.setCreateddt(new Timestamp(System.currentTimeMillis()));
		applicant.setCreatedby(1l);
		applicant.setLstupdateby(1l);
		applicant.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
		insuranceApplicants.add(applicant);
		applicant.setApplicantkey(124l);
		applicant.setIsactive(1);
		applicant.setCreateddt(new Timestamp(System.currentTimeMillis()));
		applicant.setCreatedby(1l);
		applicant.setLstupdateby(1l);
		applicant.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
		insuranceApplicants.add(applicant);
		insuranceDetails.setInsuranceApplicants(insuranceApplicants);
		
		List<InsuranceQuestionnaire> insuranceQuestionnairelist = new ArrayList<>();
		InsuranceQuestionnaire insuranceQuestionnaireBean=new 	InsuranceQuestionnaire();
		insuranceQuestionnaireBean.setAnswer("etrty");
		insuranceQuestionnaireBean.setInsurancedetkey(432l);
		insuranceQuestionnaireBean.setInsurancequeskey(4321l);
		insuranceQuestionnaireBean.setIsactive(1);
		insuranceQuestionnaireBean.setQuesmastkey(543l);
		insuranceQuestionnairelist.add(insuranceQuestionnaireBean);
		insuranceDetails.setInsuranceQuestionnaires(insuranceQuestionnairelist);
		
		
		List<InsuranceDetails> InsuranceList = new ArrayList<>();
		InsuranceDetails disbursement=new InsuranceDetails();
		disbursement.setApplicationkey(1234l);
		disbursement.setIsactive(1);
		disbursement.setInsurancetype("Life");
		
		InsuranceList.add(disbursement);
		//	when(insuranceRepository.findByApplicationkey(any())).thenReturn(InsuranceList);


		
		List<InsuranceCollateral> insuranceCollaterals = new ArrayList<>();
		InsuranceCollateral insuranceCollateral = new InsuranceCollateral();
		insuranceCollateral.setIsactive(1);
		insuranceCollateral.setLstupdateby(123l); // get from header
		insuranceCollateral.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
		insuranceCollaterals.add(insuranceCollateral);
		insuranceDetails.setInsuranceCollaterals(insuranceCollaterals);

		List<InsuranceNomineeDetails> insuranceNomineeDetailss = new ArrayList<>();
		InsuranceNomineeDetails nominee = new InsuranceNomineeDetails();

		nominee.setNomineename("test");
		nominee.setIsactive(1);
		nominee.setCreateddt(new Timestamp(System.currentTimeMillis()));
		nominee.setCreatedby(1l);
		nominee.setLstupdateby(1l);
		nominee.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
		// nominee.setInsuranceDetails(insurance);
		insuranceNomineeDetailss.add(nominee);
		nominee.setNomineename("test");
		insuranceNomineeDetailss.add(nominee);
		insuranceDetails.setInsuranceNomineeDetails(insuranceNomineeDetailss);
		insuranceDetails.setInsurancetype("Life");

		list.add(insuranceDetails);
		
		LmsBusinessDateLogs lmsBusinessDateLogs = new LmsBusinessDateLogs();
		lmsBusinessDateLogs.setBusinessdate(new Date().toString());
		
		when(insuranceRepository.findByApplicationkeyAndIsactive(1234l,1)).thenReturn(list);
		when(lmsBusinessDateLogsRepository.findTop1ByLmsblockedflagAndEodstartdatetimeLessThanAndIsactiveOrderByEodstartdatetimeDesc(false, list.get(0).getLstupdatedt(), 1)).thenReturn(lmsBusinessDateLogs);
		serviceImpl.getInsuranceData(1234l,"fc");
	}
	
	
	

	@Test
	public void testUpdateInsuraceDetails() {
		InsuranceDetail insuranceDetails = new InsuranceDetail();
		insuranceDetails.setApplicationKey(1234567890l);
		insuranceDetails.setInsuranceCompanyName("tests");
		insuranceDetails.setInsuranceType("tests");
		Set<Long> l = new HashSet<>();
		l.add(1l);
		l.add(2l);
		insuranceDetails.setPropertyRefKeyList(l);

		List<InsuranceApplicant> insuranceApplicants = new ArrayList();
		InsuranceApplicant applicant = new InsuranceApplicant();
		applicant.setApplicantinskey(1234l);
		applicant.setApplicantkey(123l);
		applicant.setIsactive(1);
		applicant.setCreateddt(new Timestamp(System.currentTimeMillis()));
		applicant.setCreatedby(1l);
		applicant.setLstupdateby(1l);
		applicant.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
		insuranceApplicants.add(applicant);
		applicant.setApplicantkey(124l);
		applicant.setIsactive(1);
		applicant.setCreateddt(new Timestamp(System.currentTimeMillis()));
		applicant.setCreatedby(1l);
		applicant.setLstupdateby(1l);
		applicant.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
		insuranceApplicants.add(applicant);
		
		List<InsuranceApplicantBean> applicantBeanslist = new ArrayList();

		InsuranceApplicantBean insuranceApplicantBean= new InsuranceApplicantBean();
		insuranceApplicantBean.setApplicantInsuranceKey(1234l);
		insuranceApplicantBean.setApplicantkey(4567l);
		insuranceApplicantBean.setHeight(456d);
		insuranceApplicantBean.setWeight(765d);
		applicantBeanslist.add(insuranceApplicantBean);

		insuranceDetails.setInsuranceApplicants(applicantBeanslist);
		Set<Long> propertyRefKeyList = new HashSet<>();
		propertyRefKeyList.add(1l);
		propertyRefKeyList.add(2l);
		propertyRefKeyList.add(3l);
		insuranceDetails.setPropertyRefKeyList(propertyRefKeyList);

		List<NomineeDetails> insuranceNomineeDetailss = new ArrayList<>();
		NomineeDetails nomineeDetails = new NomineeDetails();
		nomineeDetails.setNomineeDetKey(1l);
		nomineeDetails.setGuardianName("test");
		nomineeDetails.setGuardianRelationship("test");
		nomineeDetails.setNomineeName("test");
		nomineeDetails.setNomineeRelationship("test");
		insuranceNomineeDetailss.add(nomineeDetails);

		NomineeDetails nomineeDetailss = new NomineeDetails();
		nomineeDetailss.setGuardianName("test");
		nomineeDetailss.setGuardianRelationship("test");
		nomineeDetailss.setNomineeName("test");
		nomineeDetailss.setNomineeRelationship("test");
		insuranceNomineeDetailss.add(nomineeDetailss);

		insuranceDetails.setNomineeDetailsList(insuranceNomineeDetailss);

		InsuranceDetails insuranceDetails2 = new InsuranceDetails();
		insuranceDetails2.setInsuranceApplicants(insuranceApplicants);
		List<InsuranceCollateral> insuranceCollaterals = new ArrayList<>();
		InsuranceCollateral insuranceCollateral = new InsuranceCollateral();
		insuranceCollateral.setIsactive(1);
		insuranceCollateral.setLstupdateby(123l); // get from header
		insuranceCollateral.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
		insuranceCollaterals.add(insuranceCollateral);
		insuranceDetails2.setInsuranceCollaterals(insuranceCollaterals);

		List<InsuranceNomineeDetails> insuranceNomineeDetails2 = new ArrayList<>();
		InsuranceNomineeDetails dd = new InsuranceNomineeDetails();
		dd.setNomineedetkey(123l);
		InsuranceNomineeDetails d = new InsuranceNomineeDetails();
		dd.setNomineedetkey(123l);
		insuranceNomineeDetails2.add(d);
		insuranceNomineeDetails2.add(dd);
		insuranceDetails2.setInsuranceNomineeDetails(insuranceNomineeDetails2);
		insuranceDetails2.setInsurancedetkey(1l);

		List<InsuranceQuestionnaireBean> insuranceQuestionnairelist = new ArrayList<>();
		InsuranceQuestionnaireBean insuranceQuestionnaireBean=new 	InsuranceQuestionnaireBean();
		insuranceQuestionnaireBean.setAnswer("etrty");
		insuranceQuestionnaireBean.setInsurancequeskey(null);
		insuranceQuestionnaireBean.setQuesmastkey(543l);
		insuranceQuestionnairelist.add(insuranceQuestionnaireBean);
		insuranceDetails.setInsuranceQuestionaires(insuranceQuestionnairelist);
		List<InsuranceQuestionnaire> list = new ArrayList<>();
		list.add(new InsuranceQuestionnaire());
		insuranceDetails2.setInsuranceQuestionnaires(list);
		
		when(insuranceRepository.findByInsurancedetkeyAndIsactive(1l, 1)).thenReturn(insuranceDetails2);
		when(insuranceRepository.save(Mockito.any())).thenReturn(insuranceDetails2);
		insuranceDetails.setInsuranceDetKey(1l);
		insuranceDetails.setInsuranceType("Life");
		serviceImpl.updateInsuraceDetails(1l, insuranceDetails);
	}
	
	@Test
	public void testUpdateInsuraceDetails_elsenominee() {
		InsuranceDetail insuranceDetails = new InsuranceDetail();
		insuranceDetails.setApplicationKey(1234567890l);
		insuranceDetails.setInsuranceCompanyName("tests");
		insuranceDetails.setInsuranceType("tests");
		Set<Long> l = new HashSet<>();
		l.add(1l);
		l.add(2l);
		insuranceDetails.setPropertyRefKeyList(l);

		List<InsuranceApplicant> insuranceApplicants = new ArrayList();
		InsuranceApplicant applicant = new InsuranceApplicant();
		applicant.setApplicantinskey(1234l);
		applicant.setApplicantkey(123l);
		applicant.setIsactive(1);
		applicant.setCreateddt(new Timestamp(System.currentTimeMillis()));
		applicant.setCreatedby(1l);
		applicant.setLstupdateby(1l);
		applicant.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
		insuranceApplicants.add(applicant);
		applicant.setApplicantkey(124l);
		applicant.setIsactive(1);
		applicant.setCreateddt(new Timestamp(System.currentTimeMillis()));
		applicant.setCreatedby(1l);
		applicant.setLstupdateby(1l);
		applicant.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
		insuranceApplicants.add(applicant);
		
		List<InsuranceApplicantBean> applicantBeanslist = new ArrayList();

		InsuranceApplicantBean insuranceApplicantBean= new InsuranceApplicantBean();
		insuranceApplicantBean.setApplicantInsuranceKey(1234l);
		insuranceApplicantBean.setApplicantkey(4567l);
		insuranceApplicantBean.setHeight(456d);
		insuranceApplicantBean.setWeight(765d);
		applicantBeanslist.add(insuranceApplicantBean);

		insuranceDetails.setInsuranceApplicants(applicantBeanslist);
		Set<Long> propertyRefKeyList = new HashSet<>();
		propertyRefKeyList.add(1l);
		propertyRefKeyList.add(2l);
		propertyRefKeyList.add(3l);
		insuranceDetails.setPropertyRefKeyList(propertyRefKeyList);

		List<NomineeDetails> insuranceNomineeDetailss = new ArrayList<>();
		NomineeDetails nomineeDetails = new NomineeDetails();
		nomineeDetails.setNomineeDetKey(123l);
		nomineeDetails.setGuardianName("test");
		nomineeDetails.setGuardianRelationship("test");
		nomineeDetails.setNomineeName("test");
		nomineeDetails.setNomineeRelationship("test");
		insuranceNomineeDetailss.add(nomineeDetails);

		NomineeDetails nomineeDetailss = new NomineeDetails();
		nomineeDetailss.setNomineeDetKey(123l);
		nomineeDetailss.setGuardianName("test");
		nomineeDetailss.setGuardianRelationship("test");
		nomineeDetailss.setNomineeName("test");
		nomineeDetailss.setNomineeRelationship("test");
		insuranceNomineeDetailss.add(nomineeDetailss);

		insuranceDetails.setNomineeDetailsList(insuranceNomineeDetailss);

		InsuranceDetails insuranceDetails2 = new InsuranceDetails();
		insuranceDetails2.setInsuranceApplicants(insuranceApplicants);
		List<InsuranceCollateral> insuranceCollaterals = new ArrayList<>();
		InsuranceCollateral insuranceCollateral = new InsuranceCollateral();
		insuranceCollateral.setIsactive(1);
		insuranceCollateral.setLstupdateby(123l); // get from header
		insuranceCollateral.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
		insuranceCollaterals.add(insuranceCollateral);
		insuranceDetails2.setInsuranceCollaterals(insuranceCollaterals);

		List<InsuranceNomineeDetails> insuranceNomineeDetails2 = new ArrayList<>();
		InsuranceNomineeDetails dd = new InsuranceNomineeDetails();
		dd.setNomineedetkey(123l);
		InsuranceNomineeDetails d = new InsuranceNomineeDetails();
		dd.setNomineedetkey(123l);
		insuranceNomineeDetails2.add(d);
		insuranceNomineeDetails2.add(dd);
		insuranceDetails2.setInsuranceNomineeDetails(insuranceNomineeDetails2);
		insuranceDetails2.setInsurancedetkey(1l);

		List<InsuranceQuestionnaireBean> insuranceQuestionnairelist = new ArrayList<>();
		InsuranceQuestionnaireBean insuranceQuestionnaireBean=new 	InsuranceQuestionnaireBean();
		insuranceQuestionnaireBean.setAnswer("etrty");
		insuranceQuestionnaireBean.setInsurancequeskey(null);
		insuranceQuestionnaireBean.setQuesmastkey(543l);
		insuranceQuestionnairelist.add(insuranceQuestionnaireBean);
		insuranceDetails.setInsuranceQuestionaires(insuranceQuestionnairelist);
		List<InsuranceQuestionnaire> list = new ArrayList<>();
		InsuranceQuestionnaire insuranceQuestionnaire =new InsuranceQuestionnaire();
		insuranceDetails2.setInsuranceQuestionnaires(list);
		
		
		when(insuranceRepository.findByInsurancedetkeyAndIsactive(1l, 1)).thenReturn(insuranceDetails2);
		when(insuranceRepository.save(Mockito.any())).thenReturn(insuranceDetails2);
		insuranceDetails.setInsuranceDetKey(1l);
		insuranceDetails.setInsuranceType("Life");
		serviceImpl.updateInsuraceDetails(1l, insuranceDetails);
	}
	
	
	@Test
	public void testUpdateInsuraceDetails_elseque() {
		InsuranceDetail insuranceDetails = new InsuranceDetail();
		insuranceDetails.setApplicationKey(1234567890l);
		insuranceDetails.setInsuranceCompanyName("tests");
		insuranceDetails.setInsuranceType("tests");
		Set<Long> l = new HashSet<>();
		l.add(1l);
		l.add(2l);
		insuranceDetails.setPropertyRefKeyList(l);

		List<InsuranceApplicant> insuranceApplicants = new ArrayList();
		InsuranceApplicant applicant = new InsuranceApplicant();
		applicant.setApplicantinskey(1234l);
		applicant.setApplicantkey(123l);
		applicant.setIsactive(1);
		applicant.setCreateddt(new Timestamp(System.currentTimeMillis()));
		applicant.setCreatedby(1l);
		applicant.setLstupdateby(1l);
		applicant.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
		insuranceApplicants.add(applicant);
		applicant.setApplicantkey(124l);
		applicant.setIsactive(1);
		applicant.setCreateddt(new Timestamp(System.currentTimeMillis()));
		applicant.setCreatedby(1l);
		applicant.setLstupdateby(1l);
		applicant.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
		insuranceApplicants.add(applicant);
		
		List<InsuranceApplicantBean> applicantBeanslist = new ArrayList();

		InsuranceApplicantBean insuranceApplicantBean= new InsuranceApplicantBean();
		insuranceApplicantBean.setApplicantInsuranceKey(1234l);
		insuranceApplicantBean.setApplicantkey(4567l);
		insuranceApplicantBean.setHeight(456d);
		insuranceApplicantBean.setWeight(765d);
		applicantBeanslist.add(insuranceApplicantBean);

		insuranceDetails.setInsuranceApplicants(applicantBeanslist);
		Set<Long> propertyRefKeyList = new HashSet<>();
		propertyRefKeyList.add(1l);
		propertyRefKeyList.add(2l);
		propertyRefKeyList.add(3l);
		insuranceDetails.setPropertyRefKeyList(propertyRefKeyList);

		List<NomineeDetails> insuranceNomineeDetailss = new ArrayList<>();
		NomineeDetails nomineeDetails = new NomineeDetails();
		nomineeDetails.setNomineeDetKey(123l);
		nomineeDetails.setGuardianName("test");
		nomineeDetails.setGuardianRelationship("test");
		nomineeDetails.setNomineeName("test");
		nomineeDetails.setNomineeRelationship("test");
		insuranceNomineeDetailss.add(nomineeDetails);

		NomineeDetails nomineeDetailss = new NomineeDetails();
		nomineeDetailss.setNomineeDetKey(123l);
		nomineeDetailss.setGuardianName("test");
		nomineeDetailss.setGuardianRelationship("test");
		nomineeDetailss.setNomineeName("test");
		nomineeDetailss.setNomineeRelationship("test");
		insuranceNomineeDetailss.add(nomineeDetailss);

		insuranceDetails.setNomineeDetailsList(insuranceNomineeDetailss);

		InsuranceDetails insuranceDetails2 = new InsuranceDetails();
		insuranceDetails2.setInsuranceApplicants(insuranceApplicants);
		List<InsuranceCollateral> insuranceCollaterals = new ArrayList<>();
		InsuranceCollateral insuranceCollateral = new InsuranceCollateral();
		insuranceCollateral.setIsactive(1);
		insuranceCollateral.setLstupdateby(123l); // get from header
		insuranceCollateral.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
		insuranceCollaterals.add(insuranceCollateral);
		insuranceDetails2.setInsuranceCollaterals(insuranceCollaterals);

		List<InsuranceNomineeDetails> insuranceNomineeDetails2 = new ArrayList<>();
		InsuranceNomineeDetails dd = new InsuranceNomineeDetails();
		dd.setNomineedetkey(123l);
		InsuranceNomineeDetails d = new InsuranceNomineeDetails();
		dd.setNomineedetkey(123l);
		insuranceNomineeDetails2.add(d);
		insuranceNomineeDetails2.add(dd);
		insuranceDetails2.setInsuranceNomineeDetails(insuranceNomineeDetails2);
		insuranceDetails2.setInsurancedetkey(1l);

		List<InsuranceQuestionnaireBean> insuranceQuestionnairelist = new ArrayList<>();
		InsuranceQuestionnaireBean insuranceQuestionnaireBean=new 	InsuranceQuestionnaireBean();
		insuranceQuestionnaireBean.setAnswer("etrty");
		insuranceQuestionnaireBean.setInsurancequeskey(12300l);
		insuranceQuestionnaireBean.setQuesmastkey(543l);
		insuranceQuestionnairelist.add(insuranceQuestionnaireBean);
		insuranceDetails.setInsuranceQuestionaires(insuranceQuestionnairelist);
		List<InsuranceQuestionnaire> list = new ArrayList<>();
		InsuranceQuestionnaire insuranceQuestionnaire =new InsuranceQuestionnaire();
		insuranceQuestionnaire.setInsurancequeskey(12300l);
		list.add(insuranceQuestionnaire);
		insuranceDetails2.setInsuranceQuestionnaires(list);
		
		
		when(insuranceRepository.findByInsurancedetkeyAndIsactive(1l, 1)).thenReturn(insuranceDetails2);
		when(insuranceRepository.save(Mockito.any())).thenReturn(insuranceDetails2);
		insuranceDetails.setInsuranceDetKey(1l);
		insuranceDetails.setInsuranceType("Life");
		serviceImpl.updateInsuraceDetails(1l, insuranceDetails);
	}
	
	@Test
	public void testUpdateInsuraceDetails_else() {
		InsuranceDetail insuranceDetails = new InsuranceDetail();
		InsuranceDetails insuranceDetails2 = new InsuranceDetails();
		insuranceDetails.setApplicationKey(1234567890l);
		insuranceDetails.setInsuranceCompanyName("tests");
		insuranceDetails.setInsuranceType("tests");
		Set<Long> l = new HashSet<>();
		l.add(1l);
		l.add(2l);
		insuranceDetails.setPropertyRefKeyList(l);

		List<InsuranceApplicant> insuranceApplicants = new ArrayList();
		InsuranceApplicant applicant = new InsuranceApplicant();
		applicant.setApplicantinskey(1234l);
		applicant.setApplicantkey(123l);
		applicant.setIsactive(1);
		applicant.setCreateddt(new Timestamp(System.currentTimeMillis()));
		applicant.setCreatedby(1l);
		applicant.setLstupdateby(1l);
		applicant.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
		insuranceApplicants.add(applicant);
		applicant.setApplicantkey(124l);
		applicant.setIsactive(1);
		applicant.setCreateddt(new Timestamp(System.currentTimeMillis()));
		applicant.setCreatedby(1l);
		applicant.setLstupdateby(1l);
		applicant.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
		insuranceApplicants.add(applicant);
		
		List<InsuranceApplicantBean> applicantBeanslist = new ArrayList();

		InsuranceApplicantBean insuranceApplicantBean= new InsuranceApplicantBean();
		insuranceApplicantBean.setApplicantInsuranceKey(1234l);
		insuranceApplicantBean.setApplicantkey(4567l);
		insuranceApplicantBean.setHeight(456d);
		insuranceApplicantBean.setWeight(765d);
		applicantBeanslist.add(insuranceApplicantBean);

		insuranceDetails.setInsuranceApplicants(applicantBeanslist);
		Set<Long> propertyRefKeyList = new HashSet<>();
		propertyRefKeyList.add(1l);
		propertyRefKeyList.add(2l);
		propertyRefKeyList.add(3l);
		insuranceDetails.setPropertyRefKeyList(propertyRefKeyList);
		
			
		
		
		List<NomineeDetails> insuranceNomineeDetailss = new ArrayList<>();
		NomineeDetails nomineeDetails = new NomineeDetails();
		nomineeDetails.setNomineeDetKey(4567l);
		nomineeDetails.setGuardianName("test");
		nomineeDetails.setGuardianRelationship("test");
		nomineeDetails.setNomineeName("test");
		nomineeDetails.setNomineeRelationship("test");
		insuranceNomineeDetailss.add(nomineeDetails);
		
		NomineeDetails nomineeDetailss = new NomineeDetails();
		nomineeDetailss.setGuardianName("test");
		nomineeDetailss.setGuardianRelationship("test");
		nomineeDetailss.setNomineeName("test");
		nomineeDetailss.setNomineeRelationship("test");
		nomineeDetailss.setNomineeDetKey(4567l);
		insuranceNomineeDetailss.add(nomineeDetailss);

		insuranceDetails.setNomineeDetailsList(insuranceNomineeDetailss);
		
		List<InsuranceNomineeDetails> list = new ArrayList<>();
		InsuranceNomineeDetails insuranceNomineeDetails=new InsuranceNomineeDetails();
		insuranceNomineeDetails.setNomineedetkey(4567l);
		list.add(insuranceNomineeDetails);
		insuranceDetails2.setInsuranceNomineeDetails(list);

		
		insuranceDetails2.setInsuranceApplicants(insuranceApplicants);
		List<InsuranceCollateral> insuranceCollaterals = new ArrayList<>();
		InsuranceCollateral insuranceCollateral = new InsuranceCollateral();
		insuranceCollateral.setIsactive(1);
		insuranceCollateral.setLstupdateby(123l); // get from header
		insuranceCollateral.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
		insuranceCollaterals.add(insuranceCollateral);
		insuranceDetails2.setInsuranceCollaterals(insuranceCollaterals);

		List<InsuranceNomineeDetails> insuranceNomineeDetails2 = new ArrayList<>();
		InsuranceNomineeDetails dd = new InsuranceNomineeDetails();
		dd.setNomineedetkey(4567l);
		InsuranceNomineeDetails d = new InsuranceNomineeDetails();
		dd.setNomineedetkey(4567l);
		insuranceNomineeDetails2.add(d);
		insuranceNomineeDetails2.add(dd);
		insuranceDetails2.setInsuranceNomineeDetails(insuranceNomineeDetails2);
		insuranceDetails2.setInsurancedetkey(1l);

		List<InsuranceQuestionnaireBean> insuranceQuestionnairelist = new ArrayList<>();
		InsuranceQuestionnaireBean insuranceQuestionnaireBean=new 	InsuranceQuestionnaireBean();
		insuranceQuestionnaireBean.setAnswer("etrty");
		insuranceQuestionnaireBean.setInsurancequeskey(432l);
		insuranceQuestionnaireBean.setQuesmastkey(543l);
		insuranceQuestionnairelist.add(insuranceQuestionnaireBean);
		insuranceDetails.setInsuranceQuestionaires(insuranceQuestionnairelist);
		
		List<InsuranceQuestionnaire> Quelist = new ArrayList<>();
		InsuranceQuestionnaire insuranceQuestionnaire=new  InsuranceQuestionnaire();
		insuranceQuestionnaire.setInsurancequeskey(432l);
		Quelist.add(insuranceQuestionnaire);
		insuranceDetails2.setInsuranceQuestionnaires(Quelist);
		
		when(insuranceRepository.findByInsurancedetkeyAndIsactive(1l, 1)).thenReturn(insuranceDetails2);
		when(insuranceRepository.save(Mockito.any())).thenReturn(insuranceDetails2);
		insuranceDetails.setInsuranceDetKey(1l);
		
		serviceImpl.updateInsuraceDetails(1l, insuranceDetails);
	}


	@Test
	public void testDeleteInsuraceDetails() {
		InsuranceDetails insuranceDetails = new InsuranceDetails();

		List<InsuranceApplicant> insuranceApplicants = new ArrayList();
		InsuranceApplicant applicant = new InsuranceApplicant();
		applicant.setApplicantkey(123l);
		applicant.setIsactive(1);
		applicant.setCreateddt(new Timestamp(System.currentTimeMillis()));
		applicant.setCreatedby(1l);
		applicant.setLstupdateby(1l);
		applicant.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
		insuranceApplicants.add(applicant);
		applicant.setApplicantkey(124l);
		applicant.setIsactive(1);
		applicant.setCreateddt(new Timestamp(System.currentTimeMillis()));
		applicant.setCreatedby(1l);
		applicant.setLstupdateby(1l);
		applicant.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
		insuranceApplicants.add(applicant);
		insuranceDetails.setInsuranceApplicants(insuranceApplicants);

		List<InsuranceCollateral> insuranceCollaterals = new ArrayList<>();
		InsuranceCollateral insuranceCollateral = new InsuranceCollateral();
		insuranceCollateral.setIsactive(1);
		insuranceCollateral.setLstupdateby(123l); // get from header
		insuranceCollateral.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
		insuranceCollaterals.add(insuranceCollateral);
		insuranceDetails.setInsuranceCollaterals(insuranceCollaterals);

		List<InsuranceNomineeDetails> insuranceNomineeDetailss = new ArrayList<>();
		InsuranceNomineeDetails nominee = new InsuranceNomineeDetails();

		nominee.setNomineename("test");
		nominee.setIsactive(1);
		nominee.setCreateddt(new Timestamp(System.currentTimeMillis()));
		nominee.setCreatedby(1l);
		nominee.setLstupdateby(1l);
		nominee.setLstupdatedt(new Timestamp(System.currentTimeMillis()));
		// nominee.setInsuranceDetails(insurance);
		insuranceNomineeDetailss.add(nominee);
		nominee.setNomineename("test");
		insuranceNomineeDetailss.add(nominee);
		insuranceDetails.setInsuranceNomineeDetails(insuranceNomineeDetailss);

		when(insuranceRepository.findByInsurancedetkeyAndIsactive(1l, 1)).thenReturn(insuranceDetails);
		serviceImpl.deleteInsuraceDetails(1l);
	}

	@Test
	void testSaveInsurance_Exception() {
		InsuranceDetail request = new InsuranceDetail();
		assertThrows(VridhiIntegrationServiceException.class, () -> serviceImpl.saveInsurace(request, httpHeaders));

	}
	
	
//	@Ignore
//	@Test
//	void testGetInsuranceData_NotFound() {
//		Long insuranceId = 123L;
//		when(insuranceRepository.findByApplicationkey(eq(insuranceId))).thenReturn(null);
//		assertThrows(VridhiIntegrationServiceException.class, () -> serviceImpl.getInsuranceData(insuranceId, null));
//		verify(insuranceRepository).findByApplicationkey(eq(insuranceId));
//	}

	@Test
	void testUpdateInsuraceDetails_NotFound() {
		Long insuranceId = 123L;
		InsuranceDetail insuranceDetailRequest = new InsuranceDetail();

		when(insuranceRepository.findByInsurancedetkeyAndIsactive(eq(insuranceId), eq(1))).thenReturn(null);
		assertThrows(VridhiIntegrationServiceException.class,
				() -> serviceImpl.updateInsuraceDetails(insuranceId, insuranceDetailRequest));
		verify(insuranceRepository).findByInsurancedetkeyAndIsactive(eq(insuranceId), eq(1));
	}

	@Test
	void testDeleteInsuraceDetails_NotFound() {
		Long insuranceId = 123L;
		when(insuranceRepository.findByInsurancedetkeyAndIsactive(eq(insuranceId), eq(1))).thenReturn(null);
		assertThrows(VridhiIntegrationServiceException.class, () -> serviceImpl.deleteInsuraceDetails(insuranceId));
		verify(insuranceRepository).findByInsurancedetkeyAndIsactive(eq(insuranceId), eq(1));
	}

//	@Test
	void testDeleteInsuraceNomineeDetails_Exception() {
		serviceImpl.deleteInsuraceNomineeDetails(1l, 1l);
	}

//	@Test
	void testDeleteInsuraceNomineeDetails_NotFound() {	
		when(nomineeRepository
				.findByInsurancedetkeyAndNomineedetkeyAndIsactive(1l, 1l, 1)).thenReturn(null);
		serviceImpl.deleteInsuraceNomineeDetails(1l, 1l);
	}

	@Test
	void testDeleteInsuraceNomineeDetails() {

		InsuranceNomineeDetails nomineeDetails = new InsuranceNomineeDetails();

		when(nomineeRepository.findByInsurancedetkeyAndNomineedetkeyAndIsactive(1l, 1l, 1)).thenReturn(nomineeDetails);
		serviceImpl.deleteInsuraceNomineeDetails(1l, 1l);
	}

}
