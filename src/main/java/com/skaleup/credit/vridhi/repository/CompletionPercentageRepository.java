package com.skaleup.credit.vridhi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.DisbursementCompletionPercentage;


public interface CompletionPercentageRepository extends JpaRepository<DisbursementCompletionPercentage, Long> {
	
	List<DisbursementCompletionPercentage> findByIsactive(Integer isactive);

	List<DisbursementCompletionPercentage> findTop1ByIsactiveAndPropertycomppercentageGreaterThanEqual(
			int isactive,double percentage);



}
