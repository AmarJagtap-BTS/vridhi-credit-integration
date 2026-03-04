package com.skaleup.credit.vridhi.bean;

import javax.validation.Valid;

public class DdeFields {

	@Valid
	private DdeApplicationBean ddeApplicationBean;

	@Valid
	private DdeBorrowersBean ddeBorrowersBean;

	public DdeApplicationBean getDdeApplicationBean() {
		return ddeApplicationBean;
	}

	public void setDdeApplicationBean(DdeApplicationBean ddeApplicationBean) {
		this.ddeApplicationBean = ddeApplicationBean;
	}

	public DdeBorrowersBean getDdeBorrowersBean() {
		return ddeBorrowersBean;
	}

	public void setDdeBorrowersBean(DdeBorrowersBean ddeBorrowersBean) {
		this.ddeBorrowersBean = ddeBorrowersBean;
	}

}
