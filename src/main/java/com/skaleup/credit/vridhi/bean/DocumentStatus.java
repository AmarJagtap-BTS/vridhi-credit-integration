package com.skaleup.credit.vridhi.bean;

import java.io.Serializable;

public class DocumentStatus implements Serializable {

	private static final long serialVersionUID = -8720424606892800420L;
	private Long userFunctionCode;
	private String userFunction;
	private String docStatusCode;
	private String docStatus;
	private String docFormat;
	private Long docFormatCode;
	private Long makerCheckerFlag;
	private String remarks;
	private Boolean isVisible;
	private Boolean isEditable;

	public Long getUserFunctionCode() {
		return userFunctionCode;
	}

	public void setUserFunctionCode(Long userFunctionCode) {
		this.userFunctionCode = userFunctionCode;
	}

	public String getUserFunction() {
		return userFunction;
	}

	public void setUserFunction(String userFunction) {
		this.userFunction = userFunction;
	}

	public String getDocStatusCode() {
		return docStatusCode;
	}

	public void setDocStatusCode(String docStatusCode) {
		this.docStatusCode = docStatusCode;
	}

	public String getDocStatus() {
		return docStatus;
	}

	public void setDocStatus(String docStatus) {
		this.docStatus = docStatus;
	}

	public String getDocFormat() {
		return docFormat;
	}

	public void setDocFormat(String docFormat) {
		this.docFormat = docFormat;
	}

	public Long getDocFormatCode() {
		return docFormatCode;
	}

	public void setDocFormatCode(Long docFormatCode) {
		this.docFormatCode = docFormatCode;
	}

	public Long getMakerCheckerFlag() {
		return makerCheckerFlag;
	}

	public void setMakerCheckerFlag(Long makerCheckerFlag) {
		this.makerCheckerFlag = makerCheckerFlag;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public Boolean getIsVisible() {
		return isVisible;
	}

	public void setIsVisible(Boolean isVisible) {
		this.isVisible = isVisible;
	}

	public Boolean getIsEditable() {
		return isEditable;
	}

	public void setIsEditable(Boolean isEditable) {
		this.isEditable = isEditable;
	}

}
