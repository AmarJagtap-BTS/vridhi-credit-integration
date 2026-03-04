package com.skaleup.credit.vridhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.QmReligion;


public interface QmReligionRepository extends JpaRepository<QmReligion, Long> {

	QmReligion findByLoscodeAndIsactive(String loscode,Integer isActive);
}
