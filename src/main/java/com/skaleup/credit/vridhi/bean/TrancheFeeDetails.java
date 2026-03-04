package com.skaleup.credit.vridhi.bean;

public class TrancheFeeDetails {

	private String appFeeDetailsKey;

	private String paymentStatus;

	public String getAppFeeDetailsKey() {
		return appFeeDetailsKey;
	}

	public void setAppFeeDetailsKey(String appFeeDetailsKey) {
		this.appFeeDetailsKey = appFeeDetailsKey;
	}

	public String getPaymentStatus() {
		return paymentStatus;
	}

	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}

	@Override
	public String toString() {
		return "TrancheFeeDetails [appFeeDetailsKey=" + appFeeDetailsKey + ", paymentStatus=" + paymentStatus + "]";
	}

}
