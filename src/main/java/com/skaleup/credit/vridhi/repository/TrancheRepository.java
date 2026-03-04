package com.skaleup.credit.vridhi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.Tranche;

public interface TrancheRepository extends JpaRepository<Tranche , Long> {

	List<Tranche> findByDisbursementKeyAndIsActive(Long disbursementKey,Integer isActive);
	
	List<Tranche> findByDisbursementKeyAndStatusAndIsActive(Long disbursementKey,String status,Integer isActive);
	
	List<Tranche> findByDisbursementKeyAndIsActiveAndStatusNotIn(Long disbursementKey, Integer isActive, List<String> statuses);
	
	Tranche findByTrancheDetKeyAndStatusInAndIsActive(Long trancheDetKey, List<String> status, Integer isActive);
	
	Tranche findByTrancheDetKeyAndIsActive(Long trancheDetKey,Integer isActive);
	
	Tranche findByTrancheDetKeyAndDisbursementKeyAndIsActive(Long trancheDetKey,Long disbursmentKey,Integer isActive);
	
	List<Tranche> findByDisbursementKeyAndIsActiveOrderByTrancheDetKeyDesc(Long disbursementKey,Integer isActive);
}