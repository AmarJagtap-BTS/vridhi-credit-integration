package com.skaleup.credit.vridhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.QmQualification;


public interface QmQualificationRepository extends JpaRepository<QmQualification, Long> {

	QmQualification findByLoscodeAndIsactive(String loscode,Integer isActive);
}
