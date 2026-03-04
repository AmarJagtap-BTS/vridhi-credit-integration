package com.skaleup.credit.vridhi.repository;

import java.sql.Timestamp;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.InsuranceDetails;

public interface InsuranceDetailsRepository extends JpaRepository<InsuranceDetails, Long> {

	public InsuranceDetails findByInsurancedetkeyAndIsactive(Long insurancedetkey, Integer isactive);

	public List<InsuranceDetails> findByApplicationkey(Long applicationkey);

	public List<InsuranceDetails> findByApplicationkeyAndIsactive(Long applicationkey, Integer isactive);
	
	InsuranceDetails findByInsurancedetkey(Long aLong);

	List<InsuranceDetails> findByCoistatusAndLstupdatedtBetween(String coistatus, Timestamp startDate, Timestamp endDate);

}
