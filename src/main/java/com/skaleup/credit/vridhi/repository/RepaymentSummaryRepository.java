package com.skaleup.credit.vridhi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.RepaymentSummary;

public interface RepaymentSummaryRepository extends JpaRepository<RepaymentSummary, Long> {

	List<RepaymentSummary> findByDisbursementkeyAndIsactive(Long disbursementkey, Integer isactive);

}
