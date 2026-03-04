package com.skaleup.credit.vridhi.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.QmAssetCategory;

public interface QmAssetCategoryRepository extends JpaRepository<QmAssetCategory, Long> {

	QmAssetCategory findByLoscodeAndIsactive(String loscode,Integer isActive);
}
