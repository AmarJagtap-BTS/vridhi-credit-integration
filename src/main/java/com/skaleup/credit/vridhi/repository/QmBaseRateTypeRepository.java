package com.skaleup.credit.vridhi.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.QmAddressType;
import com.skaleup.credit.vridhi.model.QmBaseRateType;

public interface QmBaseRateTypeRepository extends JpaRepository<QmBaseRateType, Long> {

	QmBaseRateType findByLoscodeAndIsactive(String loscode,Integer isActive);
}
