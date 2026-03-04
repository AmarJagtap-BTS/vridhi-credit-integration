package com.skaleup.credit.vridhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.QmRelationship;



public interface QmRelationshipRepository extends JpaRepository<QmRelationship, Long> {

	QmRelationship findByLoscodeAndIsactive(String loscode,Integer isActive);
}
