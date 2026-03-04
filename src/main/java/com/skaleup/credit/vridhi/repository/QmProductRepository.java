package com.skaleup.credit.vridhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.QmProduct;


public interface QmProductRepository extends JpaRepository<QmProduct, Long> {

	QmProduct findByLoscodeAndIsactive(String loscode,Integer isActive);
}
