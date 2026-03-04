package com.skaleup.credit.vridhi.bean;

public class InsuranceQuestionnaireBean {

	private Long insurancequeskey;
	private Long quesmastkey;
	private String answer;
	private String remark;

	

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public Long getInsurancequeskey() {
		return insurancequeskey;
	}

	public void setInsurancequeskey(Long insurancequeskey) {
		this.insurancequeskey = insurancequeskey;
	}

	public Long getQuesmastkey() {
		return quesmastkey;
	}

	public void setQuesmastkey(Long quesmastkey) {
		this.quesmastkey = quesmastkey;
	}

	public String getAnswer() {
		return answer;
	}

	public void setAnswer(String answer) {
		this.answer = answer;
	}

	@Override
	public String toString() {
		return "InsuranceQuestionnaireBean [insurancequeskey=" + insurancequeskey + ", quesmastkey=" + quesmastkey
				+ ", answer=" + answer + ", remark=" + remark + "]";
	}
	

//	@Override
//	public String toString() {
//		return "InsuranceQuestionnaireBean [insurancequeskey=" + insurancequeskey + ", quesmastkey=" + quesmastkey
//				+ ", answer=" + answer + "]";
//	}

}
