package com.skaleup.credit.vridhi.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.QmApplicantType;

public interface QmApplicantTypeRepository extends JpaRepository<QmApplicantType, Long> {

	QmApplicantType findByLoscodeAndIsactive(String loscode,Integer isActive);
}
