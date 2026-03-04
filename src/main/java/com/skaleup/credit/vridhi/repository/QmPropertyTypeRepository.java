package com.skaleup.credit.vridhi.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.QmPropertyType;

public interface QmPropertyTypeRepository extends JpaRepository<QmPropertyType, Long> {

	QmPropertyType findByLoscodeAndIsactive(String loscode,Integer isActive);
}
