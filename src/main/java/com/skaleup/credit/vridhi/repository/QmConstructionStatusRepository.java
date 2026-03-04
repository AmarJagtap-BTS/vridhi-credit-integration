package com.skaleup.credit.vridhi.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.QmAssetCategory;
import com.skaleup.credit.vridhi.model.QmConstructionStatus;

public interface QmConstructionStatusRepository extends JpaRepository<QmConstructionStatus, Long> {

	QmConstructionStatus findByLoscodeAndIsactive(String loscode,Integer isActive);
}
