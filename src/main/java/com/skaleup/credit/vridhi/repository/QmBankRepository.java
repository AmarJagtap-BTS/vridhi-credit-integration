package com.skaleup.credit.vridhi.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.QmBank;

public interface QmBankRepository extends JpaRepository<QmBank, Long> {

	QmBank findByLoscodeAndIsactive(String loscode,Integer isActive);
}
