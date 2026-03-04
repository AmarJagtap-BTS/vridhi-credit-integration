package com.skaleup.credit.vridhi.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.QmRepaymentMode;

public interface QmRepaymentModeRepository extends JpaRepository<QmRepaymentMode, Long> {

	QmRepaymentMode findByLoscodeAndIsactive(String loscode,Integer isActive);
}
