package com.skaleup.credit.vridhi.service;

import org.springframework.http.HttpHeaders;

import com.skaleup.credit.vridhi.bean.BusinessDate;
import com.skaleup.credit.vridhi.bean.BusinessDateBean;
import com.skaleup.credit.vridhi.bean.BusinessDateResponse;
import com.skaleup.credit.vridhi.bean.TrancheCancellationReqBean;
import com.skaleup.credit.vridhi.bean.TrancheStatusRequestBean;
import com.skaleup.credit.vridhi.bean.TrancheStatusResponseBean;

public interface LosApiService {

	BusinessDateResponse saveBusinessDate(BusinessDateBean businessDateBean, HttpHeaders httpHeaders);

	TrancheStatusResponseBean updateTrancheStatus(TrancheStatusRequestBean trancheStatusRequestBean,
			HttpHeaders httpHeaders);

	BusinessDate fetchBusinessDate(HttpHeaders httpHeaders);
	
	String trancheOrLoanCancellation(TrancheCancellationReqBean trancheCancellationReqBean);
	
}
