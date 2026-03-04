package com.skaleup.credit.vridhi.bean.colending;

public class Mortgagefeedetail {
	
//	@JsonProperty("pddcharge")
	private Integer pddCharge;

//	@JsonProperty("cersaicharges")
	private Integer cersaiCharges;

//	@JsonProperty("valuationcharges")
	private Integer valuationCharges;

//	@JsonProperty("titleopinioncharges")
	private Integer titleOpinionCharges;

//	@JsonProperty("administrativecharges")
	private Integer administrativeCharges;
	
	private Integer othercharges;
	
//	@JsonProperty("otherinsurancecharges")
	private Integer otherInsuranceCharges;

	public Integer getPddCharge() {
		return pddCharge;
	}

	public Mortgagefeedetail setPddCharge(Integer pddCharge) {
		this.pddCharge = pddCharge;
		return this;
	}

	public Integer getCersaiCharges() {
		return cersaiCharges;
	}

	public Mortgagefeedetail setCersaiCharges(Integer cersaiCharges) {
		this.cersaiCharges = cersaiCharges;
		return this;
	}

	public Integer getValuationCharges() {
		return valuationCharges;
	}

	public Mortgagefeedetail setValuationCharges(Integer valuationCharges) {
		this.valuationCharges = valuationCharges;
		return this;
	}

	public Integer getTitleOpinionCharges() {
		return titleOpinionCharges;
	}

	public Mortgagefeedetail setTitleOpinionCharges(Integer titleOpinionCharges) {
		this.titleOpinionCharges = titleOpinionCharges;
		return this;
	}

	public Integer getAdministrativeCharges() {
		return administrativeCharges;
	}

	public Mortgagefeedetail setAdministrativeCharges(Integer administrativeCharges) {
		this.administrativeCharges = administrativeCharges;
		return this;
	}

	public Integer getOtherInsuranceCharges() {
		return otherInsuranceCharges;
	}

	public Mortgagefeedetail setOtherInsuranceCharges(Integer otherInsuranceCharges) {
		this.otherInsuranceCharges = otherInsuranceCharges;
		return this;
	}

	public Integer getOthercharges() {
		return othercharges;
	}

	public void setOthercharges(Integer othercharges) {
		this.othercharges = othercharges;
	}

}
