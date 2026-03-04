package com.skaleup.credit.vridhi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.TrancheLog;

public interface TrancheLogRepository extends JpaRepository<TrancheLog, Long> {
	
	List<TrancheLog> findByTrancheDetKeyAndIsActive(Long trancheDetKey,Integer isActive);

	List<TrancheLog> findByTrancheDetKeyAndIsActiveOrderByCreatedDtAsc(Long trancheDetKey, Integer isactive);

}
