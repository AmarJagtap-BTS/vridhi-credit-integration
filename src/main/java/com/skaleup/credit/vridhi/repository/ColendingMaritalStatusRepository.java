package com.skaleup.credit.vridhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.ColendingMaritalStatus;

public interface ColendingMaritalStatusRepository extends JpaRepository<ColendingMaritalStatus, Long> {

	ColendingMaritalStatus findByLoscodeAndPartneridAndIsactive(String loscode, String partnerId, Integer isActive);
}
