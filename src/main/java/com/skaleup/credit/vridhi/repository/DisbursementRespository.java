package com.skaleup.credit.vridhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.Disbursement;

public interface DisbursementRespository extends JpaRepository<Disbursement, Long>{

	Disbursement findByApplicationkeyAndIsactive(Long applicationkey, Integer isactive);

}
