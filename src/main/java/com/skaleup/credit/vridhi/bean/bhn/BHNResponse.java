package com.skaleup.credit.vridhi.bean.bhn;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class BHNResponse implements Serializable{

	private static final long serialVersionUID = 1L;
	private String status;
	private Object data;
	private Object errors;
	private String message;

	@JsonProperty("error_id")
	private Object errorId;

	public String getStatus() {
		return status;
	}

	public BHNResponse setStatus(String status) {
		this.status = status;
		return this;
	}

	public Object getData() {
		return data;
	}

	public BHNResponse setData(Object data) {
		this.data = data;
		return this;
	}

	public Object getErrors() {
		return errors;
	}

	public BHNResponse setErrors(Object errors) {
		this.errors = errors;
		return this;
	}

	public String getMessage() {
		return message;
	}

	public BHNResponse setMessage(String message) {
		this.message = message;
		return this;
	}

	public Object getErrorId() {
		return errorId;
	}

	public BHNResponse setErrorId(Object errorId) {
		this.errorId = errorId;
		return this;
	}

	@Override
	public String toString() {
		return "BHNResponse [status=" + status + ", data=" + data + ", errors=" + errors + ", message=" + message
				+ ", errorId=" + errorId + "]";
	}
	

}
