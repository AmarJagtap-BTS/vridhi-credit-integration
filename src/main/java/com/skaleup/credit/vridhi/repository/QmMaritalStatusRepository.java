package com.skaleup.credit.vridhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.QmMaritalStatus;


public interface QmMaritalStatusRepository extends JpaRepository<QmMaritalStatus, Long> {

	QmMaritalStatus findByLoscodeAndIsactive(String loscode,Integer isActive);
}
