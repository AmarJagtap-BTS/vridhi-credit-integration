package com.skaleup.credit.vridhi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.InsurancePayment;

public interface InsurancePaymentRepository extends JpaRepository<InsurancePayment, Boolean>{

	
	List<InsurancePayment> findByIsactive(int a);

}
