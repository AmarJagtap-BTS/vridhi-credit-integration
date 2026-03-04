package com.skaleup.credit.vridhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.QmInsuranceType;

public interface QmInsuranceTypeRepository extends JpaRepository<QmInsuranceType, Long> {

	QmInsuranceType findByLoscodeAndIsactive(String loscode, Integer isActive);
	
}
