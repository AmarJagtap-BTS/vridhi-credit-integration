package com.skaleup.credit.vridhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.ColendingProductType;

public interface ColendingProductTypeRepository extends JpaRepository<ColendingProductType, Long> {

	ColendingProductType findByLoscodeAndPartneridAndIsactive(String loscode, String partnerId, Integer isActive);
}
