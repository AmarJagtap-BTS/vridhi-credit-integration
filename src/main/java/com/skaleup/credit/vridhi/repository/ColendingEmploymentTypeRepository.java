package com.skaleup.credit.vridhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.ColendingEmploymentType;

public interface ColendingEmploymentTypeRepository extends JpaRepository<ColendingEmploymentType, Long> {

	ColendingEmploymentType findByLoscodeAndPartneridAndIsactive(String loscode, String partnerId, Integer isActive);
}