package com.skaleup.credit.vridhi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.InsuranceType;

public interface InsuranceTypeRepository extends JpaRepository<InsuranceType,Boolean> {

	List<InsuranceType> findByIsactive(int b);

}
