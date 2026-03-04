package com.skaleup.credit.vridhi.bean;

public class BHNresponse {

	String status;
	Object errors;
	String message;
	Object data;
	int error_id;

	
	
	public Object getData() {
		return data;
	}

	public void setData(Object data) {
		this.data = data;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Object getErrors() {
		return errors;
	}

	public void setErrors(Object errors) {
		this.errors = errors;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public int getError_id() {
		return error_id;
	}

	public void setError_id(int error_id) {
		this.error_id = error_id;
	}

	@Override
	public String toString() {
		return "BHNresponse [status=" + status + ", errors=" + errors + ", message=" + message + ", data=" + data
				+ ", error_id=" + error_id + "]";
	}

}
