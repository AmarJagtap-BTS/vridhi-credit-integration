package com.skaleup.credit.vridhi.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.RepaymentMode;

public interface RepaymentModeRepository extends JpaRepository<RepaymentMode, Long> {

	List<RepaymentMode> findByIsactive(Integer isActive);
}
