package com.skaleup.credit.vridhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.ColendingResidenceType;

public interface ColendingResidenceTypeRepository extends JpaRepository<ColendingResidenceType, Long> {

	ColendingResidenceType findByLoscodeAndPartneridAndIsactive(String loscode, String partnerId, Integer isActive);
}
