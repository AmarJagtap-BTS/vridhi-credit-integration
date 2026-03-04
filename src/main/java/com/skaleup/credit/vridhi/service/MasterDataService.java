package com.skaleup.credit.vridhi.service;

import java.util.List;

import com.skaleup.credit.vridhi.bean.BaseRateResponse;
import com.skaleup.credit.vridhi.bean.CompletionPercentage;
import com.skaleup.credit.vridhi.bean.InsuranceCompanyBean;
import com.skaleup.credit.vridhi.bean.InsurancePaymentBean;
import com.skaleup.credit.vridhi.bean.InsuranceTypeBean;
import com.skaleup.credit.vridhi.bean.NegativeList;
import com.skaleup.credit.vridhi.bean.RepaymentModeResponse;

public interface MasterDataService {

	List<InsuranceCompanyBean> getCompanyData();

	List<InsuranceTypeBean> getInsuranceType();

	List<InsurancePaymentBean> getInsurancePayment();

	List<BaseRateResponse> getBaseRate();

	List<RepaymentModeResponse> getRepaymentMode();

	List<NegativeList> getNegativeList(String name, String currentaddr, String permanentaddr, String officeaddr);

	List<CompletionPercentage> getCompletionPercentage(double percentage);

}
