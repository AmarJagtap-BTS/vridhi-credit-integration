package com.skaleup.credit.vridhi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.TrancheFee;

public interface TrancheFeesRepository extends JpaRepository<TrancheFee, Long> {

	List<TrancheFee> findByTrancheDetKeyAndIsActive(Long trancheDetKey, Integer isActive);

	TrancheFee findByTrancheFeeDetKeyAndIsActive(Long trancheFeeDetKey, Integer isActive);
	
	TrancheFee findByLmsReceiptIdAndIsActive(String receiptNumber, Integer isActive);
}
