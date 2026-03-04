package com.skaleup.credit.vridhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.QmInsurancePaymentOption;



public interface QmInsurancePaymentOptionRepository extends JpaRepository<QmInsurancePaymentOption, Long> {

	QmInsurancePaymentOption findByLoscodeAndIsactive(String loscode, Integer isActive);
	
}
