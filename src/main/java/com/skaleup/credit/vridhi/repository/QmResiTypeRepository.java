package com.skaleup.credit.vridhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.QmResiType;


public interface QmResiTypeRepository extends JpaRepository<QmResiType, Long> {

	QmResiType findByLoscodeAndIsactive(String loscode,Integer isActive);
}
