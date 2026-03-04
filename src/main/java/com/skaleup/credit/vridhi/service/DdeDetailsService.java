package com.skaleup.credit.vridhi.service;

import org.springframework.http.HttpHeaders;

import com.skaleup.credit.vridhi.bean.CopyOverDdeDetailsBean;
import com.skaleup.credit.vridhi.bean.DdeFieldsResponseBean;
import com.skaleup.credit.vridhi.bean.DdeSaveRequestBean;
import com.skaleup.credit.vridhi.bean.StatusBean;

public interface DdeDetailsService {

	public DdeFieldsResponseBean fetchDdeDetails(String appAttrbKey, HttpHeaders headers);

	StatusBean saveDdeDetails(DdeSaveRequestBean ddeSaveRequestBean, String appattrbkey, String action,
			HttpHeaders headers);

	public void copyOverDdeDetails(CopyOverDdeDetailsBean detailsBean, HttpHeaders headers);
}
