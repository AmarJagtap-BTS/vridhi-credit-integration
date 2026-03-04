package com.skaleup.credit.vridhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.ColendingQualification;

public interface ColendingQualificationRepository extends JpaRepository<ColendingQualification, Long> {

	ColendingQualification findByLoscodeAndPartneridAndIsactive(String loscode, String partnerId, Integer isActive);
}
