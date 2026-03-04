package com.skaleup.credit.vridhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.QmThirdPartyType;


public interface QmThirdPartyTypeRepository extends JpaRepository<QmThirdPartyType, Long> {

	QmThirdPartyType findByLoscodeAndIsactive(String loscode,Integer isActive);
}
