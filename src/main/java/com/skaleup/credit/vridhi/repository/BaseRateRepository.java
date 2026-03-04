package com.skaleup.credit.vridhi.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.BaseRate;

public interface BaseRateRepository extends JpaRepository<BaseRate, Long> {

	List<BaseRate> findByIsactive(Integer isActive);
}
