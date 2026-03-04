package com.skaleup.credit.vridhi.bean;

import java.sql.Date;

public class NomineeDetails {

	private Long nomineeDetKey;

	private String nomineeName;

	private Date nomineeDob;

	private String nomineeRelationship;
	
	private String nomineeGender;

	private Date guardianDob;

	private String guardianRelationship;

	private String guardianName;

	public Long getNomineeDetKey() {
		return nomineeDetKey;
	}

	public void setNomineeDetKey(Long nomineeDetKey) {
		this.nomineeDetKey = nomineeDetKey;
	}

	public String getNomineeName() {
		return nomineeName;
	}

	public void setNomineeName(String nomineeName) {
		this.nomineeName = nomineeName;
	}

	public Date getNomineeDob() {
		return nomineeDob;
	}

	public void setNomineeDob(Date nomineeDob) {
		this.nomineeDob = nomineeDob;
	}

	public String getNomineeRelationship() {
		return nomineeRelationship;
	}

	public void setNomineeRelationship(String nomineeRelationship) {
		this.nomineeRelationship = nomineeRelationship;
	}

	public Date getGuardianDob() {
		return guardianDob;
	}

	public void setGuardianDob(Date guardianDob) {
		this.guardianDob = guardianDob;
	}

	public String getGuardianRelationship() {
		return guardianRelationship;
	}

	public void setGuardianRelationship(String guardianRelationship) {
		this.guardianRelationship = guardianRelationship;
	}

	public String getGuardianName() {
		return guardianName;
	}

	public void setGuardianName(String guardianName) {
		this.guardianName = guardianName;
	}

	public String getNomineeGender() {
		return nomineeGender;
	}

	public void setNomineeGender(String nomineeGender) {
		this.nomineeGender = nomineeGender;
	}

}
