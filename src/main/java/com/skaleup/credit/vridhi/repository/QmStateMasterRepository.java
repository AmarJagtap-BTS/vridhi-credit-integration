package com.skaleup.credit.vridhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.QmStateMaster;


public interface QmStateMasterRepository extends JpaRepository<QmStateMaster, Long> {

	QmStateMaster findByLoscodeAndIsactive(String loscode, Integer isActive);
}
