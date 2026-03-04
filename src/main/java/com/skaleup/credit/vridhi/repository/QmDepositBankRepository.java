package com.skaleup.credit.vridhi.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.QmDepositBank;

public interface QmDepositBankRepository extends JpaRepository<QmDepositBank, Long> {

	QmDepositBank findByLoscodeAndIsactive(String loscode,Integer isActive);
}
