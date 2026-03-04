package com.skaleup.credit.vridhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.QmGeo;


public interface QmGeoRepository extends JpaRepository<QmGeo, Long> {

	QmGeo findByLoscodeAndIsactive(String loscode,Integer isActive);
}
