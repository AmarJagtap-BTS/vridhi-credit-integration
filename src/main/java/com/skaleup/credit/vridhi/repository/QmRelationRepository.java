package com.skaleup.credit.vridhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.QmRelation;


public interface QmRelationRepository extends JpaRepository<QmRelation, Long> {

	QmRelation findByLoscodeAndIsactive(String loscode,Integer isActive);
}
