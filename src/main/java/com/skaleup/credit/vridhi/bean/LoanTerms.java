package com.skaleup.credit.vridhi.bean;

import org.json.simple.JSONObject;

public class LoanTerms {
	public String case_id;
	public int loan_percentage;
	public float cust_roi;
	public int tenure;
	public int moratorium;
	public int set_to;
	public int emi_day;
	public String roi_type;
	public int dsra_count;
//	public Charges charges;
	public JSONObject charges;
	
	public int getEmi_day() {
		return emi_day;
	}

	public void setEmi_day(int emi_day) {
		this.emi_day = emi_day;
	}

	public String getRoi_type() {
		return roi_type;
	}

	public void setRoi_type(String roi_type) {
		this.roi_type = roi_type;
	}

	public int getDsra_count() {
		return dsra_count;
	}

	public void setDsra_count(int dsra_count) {
		this.dsra_count = dsra_count;
	}

	public float getCust_roi() {
		return cust_roi;
	}

	public void setCust_roi(float cust_roi) {
		this.cust_roi = cust_roi;
	}

	public String getCase_id() {
		return case_id;
	}

	public void setCase_id(String case_id) {
		this.case_id = case_id;
	}

	public int getLoan_percentage() {
		return loan_percentage;
	}

	public void setLoan_percentage(int loan_percentage) {
		this.loan_percentage = loan_percentage;
	}


	public int getTenure() {
		return tenure;
	}

	public void setTenure(int tenure) {
		this.tenure = tenure;
	}

	public int getMoratorium() {
		return moratorium;
	}

	public void setMoratorium(int moratorium) {
		this.moratorium = moratorium;
	}

	public int getSet_to() {
		return set_to;
	}

	public void setSet_to(int set_to) {
		this.set_to = set_to;
	}

//	public Charges getCharges() {
//		return charges;
//	}
//
//	public void setCharges(Charges charges) {
//		this.charges = charges;
//	}

	
	
	@Override
	public String toString() {
		return "LoanTerms [case_id=" + case_id + ", loan_percentage=" + loan_percentage + ", cust_roi=" + cust_roi
				+ ", tenure=" + tenure + ", moratorium=" + moratorium + ", set_to=" + set_to + ", emi_day=" + emi_day
				+ ", roi_type=" + roi_type + ", dsra_count=" + dsra_count + ", charges=" + charges + "]";
	}

	public JSONObject getCharges() {
		return charges;
	}

	public void setCharges(JSONObject charges) {
		this.charges = charges;
	}

}