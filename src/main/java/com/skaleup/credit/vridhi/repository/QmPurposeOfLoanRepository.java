package com.skaleup.credit.vridhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.QmPurposeOfLoan;


public interface QmPurposeOfLoanRepository extends JpaRepository<QmPurposeOfLoan, Long> {

	QmPurposeOfLoan findByLoscodeAndLmskeyAndIsactive(String loscode,String lmskey,Integer isActive);

	QmPurposeOfLoan findByLoscodeAndQmproductlmskeyAndIsactive(String loscode, String qmproductlmskey, Integer isactive);
}
