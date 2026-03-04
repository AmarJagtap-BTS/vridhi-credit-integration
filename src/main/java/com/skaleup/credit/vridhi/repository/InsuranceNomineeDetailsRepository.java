package com.skaleup.credit.vridhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.InsuranceNomineeDetails;

public interface InsuranceNomineeDetailsRepository extends JpaRepository<InsuranceNomineeDetails, Long> {

	public InsuranceNomineeDetails findByInsurancedetkeyAndNomineedetkeyAndIsactive(Long insurancedetkey,
			Long nomineedetkey, Integer isactive);

}
