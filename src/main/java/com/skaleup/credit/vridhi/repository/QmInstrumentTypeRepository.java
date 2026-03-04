package com.skaleup.credit.vridhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.QmInstrumentType;



public interface QmInstrumentTypeRepository extends JpaRepository<QmInstrumentType, Long> {

	QmInstrumentType findByLoscodeAndIsactive(String loscode,Integer isActive);
}
