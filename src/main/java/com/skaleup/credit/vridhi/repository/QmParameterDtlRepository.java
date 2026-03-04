package com.skaleup.credit.vridhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.QmParameterDtl;

public interface QmParameterDtlRepository extends JpaRepository<QmParameterDtl, Long> {

	QmParameterDtl findByLoscodeAndIsactive(String loscode, Integer isActive);
}
