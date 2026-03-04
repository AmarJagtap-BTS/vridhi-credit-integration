package com.skaleup.credit.vridhi.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.QmAccountType;

public interface QmAccountTypeRepository extends JpaRepository<QmAccountType, Long> {

	QmAccountType findByLoscodeAndIsactive(String loscode,Integer isActive);
}
