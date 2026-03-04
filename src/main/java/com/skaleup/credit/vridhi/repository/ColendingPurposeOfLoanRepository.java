package com.skaleup.credit.vridhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.ColendingPurposeOfLoan;

public interface ColendingPurposeOfLoanRepository extends JpaRepository<ColendingPurposeOfLoan, Long> {

	ColendingPurposeOfLoan findByLoscodeAndPartneridAndIsactive(String loscode, String partnerId, Integer isActive);
	
}