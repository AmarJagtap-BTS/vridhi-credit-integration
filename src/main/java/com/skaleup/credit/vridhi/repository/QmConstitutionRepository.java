package com.skaleup.credit.vridhi.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.QmConstitution;

public interface QmConstitutionRepository extends JpaRepository<QmConstitution, Long> {

	QmConstitution findByLoscodeAndIsactive(String loscode,Integer isActive);
}
