package com.skaleup.credit.vridhi.bean;

public class Charges {

	private int id;
	private String name;
	private String iden_key;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getIden_key() {
		return iden_key;
	}

	public void setIden_key(String iden_key) {
		this.iden_key = iden_key;
	}

	@Override
	public String toString() {
		return "Charges [id=" + id + ", name=" + name + ", iden_key=" + iden_key + "]";
	}

}