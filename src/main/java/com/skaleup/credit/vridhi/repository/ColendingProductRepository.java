package com.skaleup.credit.vridhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.ColendingProduct;

public interface ColendingProductRepository extends JpaRepository<ColendingProduct, Long> {

	ColendingProduct findByLoscodeAndPartneridAndIsactive(String loscode, String partnerId, Integer isActive);
}
