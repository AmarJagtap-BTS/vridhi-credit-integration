package com.skaleup.credit.vridhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.QmAddressType;

public interface QmAddressTypeRepository extends JpaRepository<QmAddressType, Long> {

	QmAddressType findByLoscodeAndIsactive(String loscode,Integer isActive);
}
