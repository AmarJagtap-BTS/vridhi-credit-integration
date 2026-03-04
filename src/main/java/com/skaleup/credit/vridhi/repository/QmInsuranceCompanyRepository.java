package com.skaleup.credit.vridhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.QmInsuranceCompany;

public interface QmInsuranceCompanyRepository extends JpaRepository<QmInsuranceCompany, Long> {

	QmInsuranceCompany findByLoscodeAndIsactive(String loscode, Integer isActive);
	
}
