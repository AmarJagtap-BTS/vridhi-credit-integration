package com.skaleup.credit.vridhi.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.QmBankBranch;

public interface QmBankBranchRepository extends JpaRepository<QmBankBranch, Long> {

	QmBankBranch findByLoscodeAndIsactive(String loscode,Integer isActive);
}
