package com.skaleup.credit.vridhi.bean;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

public class ImdMakerRequestbean {
	
	@NotNull(message="ReceiptNo cannot be null")
	private String receiptNo;

	@NotNull(message="ModeOfCollection cannot be null")
	@NotEmpty(message="ModeOfCollection cannot be Empty")
	private String modeOfCollection;
	
	@NotNull(message="ReceiptAmount cannot be null")
	@NotEmpty(message="ReceiptAmount cannot be Empty")
	private String receiptAmount;
	
//	@NotNull(message="ReceiptAmountWithoutGst cannot be null")
//	@NotEmpty(message="ReceiptAmountWithoutGst cannot be Empty")
//	private String receiptAmountWithoutGst;

	@Valid
	private Reference instrType;
	
	@NotNull(message="InstrDate cannot be null")
	@NotEmpty(message="InstrDate cannot be Empty")
	private String instrDate;
	
	private BankDetails bankDetails;
	
	@NotNull(message="Remarks cannot be null")
	@NotEmpty(message="Remarks cannot be Empty")
	private String remarks;
	
	@Valid
	private LocationInfo locationInfo;
	
	@Valid
	private String stage;
	
	private String utrNo;

	@NotNull(message="ChargeInfo cannot be null")
	private Reference chargeInfo;
	
	private String receiptType;
	private String receiptDate;
	private String allocateToEmiOnly;
	private String losReceiptNo;
	private Boolean isColending;
	private String feeCategory;
	private String scheme;

	public @Valid Reference getChargeInfo() {
		return chargeInfo;
	}

	public void setChargeInfo(@Valid Reference chargeInfo) {
		this.chargeInfo = chargeInfo;
	}

	public String getReceiptNo() {
		return receiptNo;
	}

	public void setReceiptNo(String receiptNo) {
		this.receiptNo = receiptNo;
	}

	public String getModeOfCollection() {
		return modeOfCollection;
	}

	public void setModeOfCollection(String modeOfCollection) {
		this.modeOfCollection = modeOfCollection;
	}

	public String getReceiptAmount() {
		return receiptAmount;
	}

	public void setReceiptAmount(String receiptAmount) {
		this.receiptAmount = receiptAmount;
	}

	public Reference getInstrType() {
		return instrType;
	}

	public void setInstrType(Reference instrType) {
		this.instrType = instrType;
	}

	public String getInstrDate() {
		return instrDate;
	}

	public void setInstrDate(String instrDate) {
		this.instrDate = instrDate;
	}

	public BankDetails getBankDetails() {
		return bankDetails;
	}

	public void setBankDetails(BankDetails bankDetails) {
		this.bankDetails = bankDetails;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public LocationInfo getLocationInfo() {
		return locationInfo;
	}

	public void setLocationInfo(LocationInfo locationInfo) {
		this.locationInfo = locationInfo;
	}
	
//	public String getReceiptAmountWithoutGst() {
//		return receiptAmountWithoutGst;
//	}
//
//	public void setReceiptAmountWithoutGst(String receiptAmountWithoutGst) {
//		this.receiptAmountWithoutGst = receiptAmountWithoutGst;
//	}
	public String getStage() {
		return stage;
	}

	public void setStage(String stage) {
		this.stage = stage;
	}

	public String getUtrNo() {
		return utrNo;
	}

	public void setUtrNo(String utrNo) {
		this.utrNo = utrNo;
	}

	public String getReceiptType() {
		return receiptType;
	}

	public void setReceiptType(String receiptType) {
		this.receiptType = receiptType;
	}

	public String getReceiptDate() {
		return receiptDate;
	}

	public void setReceiptDate(String receiptDate) {
		this.receiptDate = receiptDate;
	}

	public String getAllocateToEmiOnly() {
		return allocateToEmiOnly;
	}

	public void setAllocateToEmiOnly(String allocateToEmiOnly) {
		this.allocateToEmiOnly = allocateToEmiOnly;
	}

	public String getLosReceiptNo() {
		return losReceiptNo;
	}

	public void setLosReceiptNo(String losReceiptNo) {
		this.losReceiptNo = losReceiptNo;
	}

	public Boolean getIsColending() { return isColending; }

	public void setIsColending(Boolean isColending) { this.isColending = isColending; }

	public String getFeeCategory() {
		return feeCategory;
	}

	public void setFeeCategory(String feeCategory) {
		this.feeCategory = feeCategory;
	}
	
	public String getScheme() {
		return scheme;
	}

	public void setScheme(String scheme) {
		this.scheme = scheme;
	}

	@Override
	public String toString() {
		return "ImdMakerRequestbean [receiptNo=" + receiptNo + ", modeOfCollection=" + modeOfCollection
				+ ", receiptAmount=" + receiptAmount + ", instrType=" + instrType + ", instrDate=" + instrDate
				+ ", bankDetails=" + bankDetails + ", remarks=" + remarks + ", locationInfo=" + locationInfo
				+ ", stage=" + stage + ", utrNo=" + utrNo + ", chargeInfo=" + chargeInfo + ", receiptType="
				+ receiptType + ", receiptDate=" + receiptDate + ", allocateToEmiOnly=" + allocateToEmiOnly
				+ ", losReceiptNo=" + losReceiptNo + ", isColending=" + isColending + ", feeCategory=" + feeCategory
				+ "]";
	}
}
