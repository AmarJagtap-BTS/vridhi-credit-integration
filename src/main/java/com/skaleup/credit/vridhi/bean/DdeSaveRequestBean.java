package com.skaleup.credit.vridhi.bean;

import javax.validation.Valid;

public class DdeSaveRequestBean {

	@Valid
	private DdeFieldsBean ddeFieldsBean;

	@Valid
	private DdeApplicationDetailsBean ddeApplicationDetailsBean;

	public DdeFieldsBean getDdeFieldsBean() {
		return ddeFieldsBean;
	}

	public void setDdeFieldsBean(DdeFieldsBean ddeFieldsBean) {
		this.ddeFieldsBean = ddeFieldsBean;
	}

	public DdeApplicationDetailsBean getDdeApplicationDetailsBean() {
		return ddeApplicationDetailsBean;
	}

	public void setDdeApplicationDetailsBean(DdeApplicationDetailsBean ddeApplicationDetailsBean) {
		this.ddeApplicationDetailsBean = ddeApplicationDetailsBean;
	}

}
