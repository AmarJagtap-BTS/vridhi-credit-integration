package com.skaleup.credit.vridhi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.Beneficiary;

public interface BeneficiaryDetailsRepository extends JpaRepository<Beneficiary, Long> {

	List<Beneficiary> findByTrancheDetKeyAndIsActive(Long trancheDetKey, Integer isActive);
	
	Beneficiary findByTrancheDetKeyAndBeneficiaryDetKeyAndIsActive(Long tranchekey, Long beneficiaryDetKey,Integer isActive);
	
	
	List<Beneficiary> findByTrancheDetKeyAndIsActiveAndBeneficiaryTypeNot(Long trancheDetKey, Integer isActive, String beneficiaryType);

}
