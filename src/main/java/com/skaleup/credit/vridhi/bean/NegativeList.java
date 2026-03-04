package com.skaleup.credit.vridhi.bean;

public class NegativeList {
	
	private Long defaulterlistkey;
	private String createddt;
	private String lstupdatedt;
	private String borrowername;
	private String constitution;
	private String directorname;
	private String address;
	private String negativelisttype;
	public Long getDefaulterlistkey() {
		return defaulterlistkey;
	}
	public void setDefaulterlistkey(Long defaulterlistkey) {
		this.defaulterlistkey = defaulterlistkey;
	}
	public String getCreateddt() {
		return createddt;
	}
	public void setCreateddt(String createddt) {
		this.createddt = createddt;
	}
	public String getLstupdatedt() {
		return lstupdatedt;
	}
	public void setLstupdatedt(String lstupdatedt) {
		this.lstupdatedt = lstupdatedt;
	}
	public String getBorrowername() {
		return borrowername;
	}
	public void setBorrowername(String borrowername) {
		this.borrowername = borrowername;
	}
	public String getConstitution() {
		return constitution;
	}
	public void setConstitution(String constitution) {
		this.constitution = constitution;
	}
	public String getDirectorname() {
		return directorname;
	}
	public void setDirectorname(String directorname) {
		this.directorname = directorname;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getNegativelisttype() {
		return negativelisttype;
	}
	public void setNegativelisttype(String negativelisttype) {
		this.negativelisttype = negativelisttype;
	}
	@Override
	public String toString() {
		return "NegativeList [defaulterlistkey=" + defaulterlistkey + ", createddt=" + createddt + ", lstupdatedt="
				+ lstupdatedt + ", borrowername=" + borrowername + ", constitution=" + constitution + ", directorname="
				+ directorname + ", address=" + address + ", negativelisttype=" + negativelisttype + "]";
	}
	
	
	
	
	

}
