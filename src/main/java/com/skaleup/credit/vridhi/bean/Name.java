package com.skaleup.credit.vridhi.bean;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

public class Name {

	@NotNull(message="firstName cannot be null")
	@NotEmpty(message="firstName cannot be Empty")
	private String firstName;

	private String middleName;

	@NotNull(message="lastName cannot be null")
	@NotEmpty(message="lastName cannot be Empty")
	private String lastName;

//	@NotNull(message="salutationKey cannot be null")
//	@NotEmpty(message="salutationKey cannot be Empty")
	private Long salutationKey;

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getMiddleName() {
		return middleName;
	}

	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public Long getSalutationKey() {
		return salutationKey;
	}

	public void setSalutationKey(Long salutationKey) {
		this.salutationKey = salutationKey;
	}

	@Override
	public String toString() {
		return "Name [firstName=" + firstName + ", middleName=" + middleName + ", lastName=" + lastName
				+ ", salutationKey=" + salutationKey + "]";
	}
}
