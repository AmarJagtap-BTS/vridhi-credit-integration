package com.skaleup.credit.vridhi.bean;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

public class ChargeCreationRequestDetails {

	@Valid
	private Reference appfee;

	@NotNull(message = "ActualChargeAmount cannot be null")
	@NotEmpty(message = "ActualChargeAmount cannot be Empty")
	private String actualChargeAmount;

	@NotNull(message = "AdjustWithImd cannot be null")
	@NotEmpty(message = "AdjustWithImd cannot be Empty")
	private String adjustWithImd;

	@NotNull(message = "AmountTobeWaived cannot be null")
	@NotEmpty(message = "AmountTobeWaived cannot be Empty")
	private String amountTobeWaived;

	@NotNull(message = "AmountTobeDeducted cannot be null")
	@NotEmpty(message = "AmountTobeDeducted cannot be Empty")
	private String amountTobeDeducted;

	public Reference getAppfee() {
		return appfee;
	}

	public void setAppfee(Reference appfee) {
		this.appfee = appfee;
	}

	public String getActualChargeAmount() {
		return actualChargeAmount;
	}

	public void setActualChargeAmount(String actualChargeAmount) {
		this.actualChargeAmount = actualChargeAmount;
	}

	public String getAdjustWithImd() {
		return adjustWithImd;
	}

	public void setAdjustWithImd(String adjustWithImd) {
		this.adjustWithImd = adjustWithImd;
	}

	public String getAmountTobeWaived() {
		return amountTobeWaived;
	}

	public void setAmountTobeWaived(String amountTobeWaived) {
		this.amountTobeWaived = amountTobeWaived;
	}

	public String getAmountTobeDeducted() {
		return amountTobeDeducted;
	}

	public void setAmountTobeDeducted(String amountTobeDeducted) {
		this.amountTobeDeducted = amountTobeDeducted;
	}

	@Override
	public String toString() {
		return "ChargeCreationRequestDetails [appfee=" + appfee + ", actualChargeAmount=" + actualChargeAmount
				+ ", adjustWithImd=" + adjustWithImd + ", amountTobeWaived=" + amountTobeWaived
				+ ", amountTobeDeducted=" + amountTobeDeducted + "]";
	}

}
