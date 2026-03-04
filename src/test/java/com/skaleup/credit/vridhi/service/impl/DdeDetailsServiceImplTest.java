package com.skaleup.credit.vridhi.service.impl;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.Ignore;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpHeaders;

import com.bajaj.bfsd.security.beans.CustomDefaultHeaders;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.mongodb.MongoClientException;
import com.skaleup.credit.vridhi.bean.CopyOverDdeDetailsBean;
import com.skaleup.credit.vridhi.bean.DdeApplicationBean;
import com.skaleup.credit.vridhi.bean.DdeApplicationDetailsBean;
import com.skaleup.credit.vridhi.bean.DdeFields;
import com.skaleup.credit.vridhi.bean.DdeFieldsBean;
import com.skaleup.credit.vridhi.bean.DdeSaveRequestBean;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;
import com.skaleup.credit.vridhi.constant.VridhiIntegrationConstant;
import com.skaleup.credit.vridhi.repository.MongoDBRepository;

@ExtendWith(MockitoExtension.class)
public class DdeDetailsServiceImplTest {
	
	@InjectMocks
	DdeDetailsServiceImpl ddeDetailsServiceImpl;
	
	@Mock
	private HttpHeaders httpHeaders;
	
	@Mock
	private MongoDBRepository mongoDBRepository;
	
	@Mock
	private BFLLoggerUtilExt logger;
	
	@Mock
	private CustomDefaultHeaders customDefaultHeaders;

	@BeforeEach
	public void setup() {
		MockitoAnnotations.initMocks(this);
	}

	@Test
	public void fetchDdeDetailsTest_Success() {
		Mockito.when(mongoDBRepository.fetchSingleObjectFromMongo(Mockito.any(), Mockito.any(), Mockito.any())).thenReturn(null);
		ddeDetailsServiceImpl.fetchDdeDetails("123", httpHeaders);
	}
	
	@Test
	public void fetchDdeDetailsTest_Exception() {
		Mockito.when(mongoDBRepository.fetchSingleObjectFromMongo(Mockito.any(), Mockito.any(), Mockito.any()))
				.thenThrow(MongoClientException.class);
		assertThrows(VridhiIntegrationServiceException.class, () -> {
			ddeDetailsServiceImpl.fetchDdeDetails("123", httpHeaders);
		});
	}
	
	@Test
	public void saveDdeDetailsTest_Exception_InvalidBody() {
		DdeSaveRequestBean ddeSaveRequestBean = new DdeSaveRequestBean();
		DdeApplicationDetailsBean ddeApplicationDetailsBean = new DdeApplicationDetailsBean();
		ddeSaveRequestBean.setDdeApplicationDetailsBean(ddeApplicationDetailsBean);
		assertThrows(VridhiIntegrationServiceException.class, () -> {
			ddeDetailsServiceImpl.saveDdeDetails(ddeSaveRequestBean, "123", null, httpHeaders);
		});
	}
	
//	@Ignore
//	@Test
//	public void saveDdeDetailsTest_Exception_Mandatory_EndUse() {
//		DdeSaveRequestBean ddeSaveRequestBean = new DdeSaveRequestBean();
//		DdeApplicationDetailsBean ddeApplicationDetailsBean = new DdeApplicationDetailsBean();
//		ddeApplicationDetailsBean.setL3prodcode(VridhiIntegrationConstant.LAP);
//		ddeSaveRequestBean.setDdeApplicationDetailsBean(ddeApplicationDetailsBean);
//		DdeFieldsBean ddeFieldsBean = new DdeFieldsBean();
//		DdeFields ddeFields = new DdeFields();
//		ddeFieldsBean.setApplicantType("1");
//		ddeFieldsBean.setDdeFields(ddeFields);
//
//		ddeSaveRequestBean.setDdeFieldsBean(ddeFieldsBean);
//		assertThrows(VridhiIntegrationServiceException.class, () -> {
//			ddeDetailsServiceImpl.saveDdeDetails(ddeSaveRequestBean, "123", null, httpHeaders);
//		});
//	}
	
//	@Ignore
//	@Test
//	public void saveDdeDetailsTest_Exception_Mandatory_AuthorizedSignatory() {
//		DdeSaveRequestBean ddeSaveRequestBean = new DdeSaveRequestBean();
//		DdeApplicationDetailsBean ddeApplicationDetailsBean = new DdeApplicationDetailsBean();
//		ddeApplicationDetailsBean.setOccupationCode("abc");
//		ddeSaveRequestBean.setDdeApplicationDetailsBean(ddeApplicationDetailsBean);
//		DdeFieldsBean ddeFieldsBean = new DdeFieldsBean();
//		DdeFields ddeFields = new DdeFields();
//		ddeFieldsBean.setDdeFields(ddeFields);
//
//		ddeSaveRequestBean.setDdeFieldsBean(ddeFieldsBean);
//		assertThrows(VridhiIntegrationServiceException.class, () -> {
//
//			ddeDetailsServiceImpl.saveDdeDetails(ddeSaveRequestBean, "123", null, httpHeaders);
//		});
//	}
	
//	@Ignore
//	@Test
//	public void saveDdeDetailsTest_Exception_Mandatory_BaseRate() {
//		DdeSaveRequestBean ddeSaveRequestBean = new DdeSaveRequestBean();
//		DdeApplicationDetailsBean ddeApplicationDetailsBean = new DdeApplicationDetailsBean();
//		ddeSaveRequestBean.setDdeApplicationDetailsBean(ddeApplicationDetailsBean);
//		DdeFieldsBean ddeFieldsBean = new DdeFieldsBean();
//		ddeFieldsBean.setApplicantType("1");
//		DdeFields ddeFields = new DdeFields();
//		DdeApplicationBean ddeApplicationBean = new DdeApplicationBean();
////		ddeApplicationBean.setTypeOfROI(VridhiIntegrationConstant.FLOATING);
//		ddeFields.setDdeApplicationBean(ddeApplicationBean);
//		ddeFieldsBean.setDdeFields(ddeFields);
//
//		ddeSaveRequestBean.setDdeFieldsBean(ddeFieldsBean);
//		assertThrows(VridhiIntegrationServiceException.class, () -> {
//			ddeDetailsServiceImpl.saveDdeDetails(ddeSaveRequestBean, "123", null, httpHeaders);
//		});
//	}
	
//	@Ignore
//	@Test
//	public void saveDdeDetailsTest_Exception_Mandatory_Spread() {
//		DdeSaveRequestBean ddeSaveRequestBean = new DdeSaveRequestBean();
//		DdeApplicationDetailsBean ddeApplicationDetailsBean = new DdeApplicationDetailsBean();
//		ddeSaveRequestBean.setDdeApplicationDetailsBean(ddeApplicationDetailsBean);
//		DdeFieldsBean ddeFieldsBean = new DdeFieldsBean();
//		ddeFieldsBean.setApplicantType("1");
//		DdeFields ddeFields = new DdeFields();
//		DdeApplicationBean ddeApplicationBean = new DdeApplicationBean();
////		ddeApplicationBean.setTypeOfROI(VridhiIntegrationConstant.FLOATING);
////		ddeApplicationBean.setBaseRate("1.1");
//		ddeFields.setDdeApplicationBean(ddeApplicationBean);
//		ddeFieldsBean.setDdeFields(ddeFields);
//
//		ddeSaveRequestBean.setDdeFieldsBean(ddeFieldsBean);
//		assertThrows(VridhiIntegrationServiceException.class, () -> {
//			ddeDetailsServiceImpl.saveDdeDetails(ddeSaveRequestBean, "123", null, httpHeaders);
//		});
//	}
	
	@Test
	public void saveDdeDetailsTest_Success() {
		DdeSaveRequestBean ddeSaveRequestBean = new DdeSaveRequestBean();
		DdeApplicationDetailsBean ddeApplicationDetailsBean = new DdeApplicationDetailsBean();
		ddeSaveRequestBean.setDdeApplicationDetailsBean(ddeApplicationDetailsBean);
		DdeFieldsBean ddeFieldsBean = new DdeFieldsBean();
		DdeFields ddeFields = new DdeFields();
		ddeFieldsBean.setDdeFields(ddeFields);
		ddeFieldsBean.setApplicantType("1");
		ddeSaveRequestBean.setDdeFieldsBean(ddeFieldsBean);
		ddeDetailsServiceImpl.saveDdeDetails(ddeSaveRequestBean, "123", null, httpHeaders);
	}

//	@Ignore
//	@Test
//	public void saveDdeDetailsTest_NullApplicationBean() {
//		DdeSaveRequestBean ddeSaveRequestBean = new DdeSaveRequestBean();
//		DdeApplicationDetailsBean ddeApplicationDetailsBean = new DdeApplicationDetailsBean();
//		ddeSaveRequestBean.setDdeApplicationDetailsBean(ddeApplicationDetailsBean);
//		DdeFieldsBean ddeFieldsBean = new DdeFieldsBean();
//		DdeFields ddeFields = new DdeFields();
//		ddeFields.setDdeApplicationBean(new DdeApplicationBean());
//		ddeFieldsBean.setDdeFields(ddeFields);
//		ddeFieldsBean.setApplicantType("2");
//		ddeSaveRequestBean.setDdeFieldsBean(ddeFieldsBean);
//		assertThrows(VridhiIntegrationServiceException.class, () -> {
//			ddeDetailsServiceImpl.saveDdeDetails(ddeSaveRequestBean, "123", null, httpHeaders);
//		});
//	}
	
	@Test
	public void copyOverDdeDetailsTest() {
		CopyOverDdeDetailsBean ddeDetailsBean = new CopyOverDdeDetailsBean();
		ddeDetailsBean.setDestinationId("123");
		Map<String, String> map = new HashMap<String, String>();
		map.put("123", "123");
		ddeDetailsBean.setParentChildAppAttrbKey(map);
		List<DdeFieldsBean> ddeFieldsBeans = new ArrayList<DdeFieldsBean>();
		DdeFieldsBean bean = new DdeFieldsBean();
		bean.setAppattrbkey("123");
		ddeFieldsBeans.add(bean);
		Mockito.when(mongoDBRepository.fetchMultipleObjectFromMongo(any(),any(),any())).thenReturn(ddeFieldsBeans);
		ddeDetailsServiceImpl.copyOverDdeDetails(ddeDetailsBean, httpHeaders);
	}
	
}
