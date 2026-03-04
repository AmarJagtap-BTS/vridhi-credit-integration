package com.skaleup.credit.vridhi.bean;

import java.io.Serializable;

public class ResponseBean implements Serializable {
	private static final long serialVersionUID = 1L;
	private transient Object payload;
	private ErrorBean errorBean;
	private String status;

	public ResponseBean() {
		super();
	}

	public ResponseBean(Object payload, ErrorBean errorBean) {
		super();
		this.payload = payload;
		this.errorBean = errorBean;
	}

	public ResponseBean(Object payload) {
		super();
		this.payload = payload;
	}

	public ResponseBean(ErrorBean errorBean) {
		super();
		this.errorBean = errorBean;
	}

	public Object getPayload() {
		return payload;
	}

	public void setPayload(Object payload) {
		this.payload = payload;
	}

	public ErrorBean getErrorBean() {
		return errorBean;
	}

	public void setErrorBean(ErrorBean errorBean) {
		this.errorBean = errorBean;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "ResponseBean [payload=" + payload + ", errorBean=" + errorBean + "]";
	}

}
