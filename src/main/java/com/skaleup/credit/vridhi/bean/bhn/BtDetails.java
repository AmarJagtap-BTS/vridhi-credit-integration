package com.skaleup.credit.vridhi.bean.bhn;

import com.fasterxml.jackson.annotation.JsonProperty;

public class BtDetails {

	@JsonProperty("bt_bank_id")
	private String btBankId;

	@JsonProperty("bt_outstanding")
	private String btOutstanding;

	@JsonProperty("bt_top_up_amount")
	private String btTopUpAmount;

	@JsonProperty("bt_top_up_tenure")
	private String btTopUpTenure;

	public String getBtBankId() {
		return btBankId;
	}

	public BtDetails setBtBankId(String btBankId) {
		this.btBankId = btBankId;
		return this;
	}

	public String getBtOutstanding() {
		return btOutstanding;
	}

	public BtDetails setBtOutstanding(String btOutstanding) {
		this.btOutstanding = btOutstanding;
		return this;
	}

	public String getBtTopUpAmount() {
		return btTopUpAmount;
	}

	public BtDetails setBtTopUpAmount(String btTopUpAmount) {
		this.btTopUpAmount = btTopUpAmount;
		return this;
	}

	public String getBtTopUpTenure() {
		return btTopUpTenure;
	}

	public BtDetails setBtTopUpTenure(String btTopUpTenure) {
		this.btTopUpTenure = btTopUpTenure;
		return this;
	}

}
