package com.skaleup.credit.vridhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.QmLoanCharge;


public interface QmLoanChargeRepository extends JpaRepository<QmLoanCharge, Long> {

	QmLoanCharge findByLoscodeAndIsactive(String loscode,Integer isActive);
}
