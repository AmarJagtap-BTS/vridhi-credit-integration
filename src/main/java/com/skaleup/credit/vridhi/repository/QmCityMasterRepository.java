package com.skaleup.credit.vridhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.QmCityMaster;


public interface QmCityMasterRepository extends JpaRepository<QmCityMaster, Long> {

	QmCityMaster findByLoscodeAndIsactive(String loscode, Integer isActive);
}
