package com.skaleup.credit.vridhi.repository;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.TrancheVerificationDetails;


public interface TrancheVerificationRepository extends JpaRepository<TrancheVerificationDetails, Long> {
	
	List<TrancheVerificationDetails> findBytranchedetkeyAndIsActive(Long trancheDetKey,Integer isActive);

	List<TrancheVerificationDetails> findBytranchedetkeyInAndIsActive(List<Long> trancheKeys, Integer isActive);

}
