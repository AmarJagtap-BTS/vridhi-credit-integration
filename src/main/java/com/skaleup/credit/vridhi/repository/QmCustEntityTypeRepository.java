package com.skaleup.credit.vridhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.QmCustEntityType;


public interface QmCustEntityTypeRepository extends JpaRepository<QmCustEntityType, Long> {

	QmCustEntityType findByLoscodeAndIsactive(String loscode,Integer isActive);
}
