package com.skaleup.credit.vridhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.QmGender;


public interface QmGenderRepository extends JpaRepository<QmGender, Long> {

	QmGender findByLoscodeAndIsactive(String loscode,Integer isActive);
}
