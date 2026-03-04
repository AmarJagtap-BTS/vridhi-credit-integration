package com.skaleup.credit.vridhi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.DisbursementStage;

public interface DisbursementStageRepository extends JpaRepository<DisbursementStage, Long>{

//	DisbursementStage findByDisbursementkeyAndApinameAndIsactive(Long disbursementkey, String apiname, Integer isactive);
	
	List<DisbursementStage> findByDisbursementkeyAndApinameAndIsactive(Long disbursementkey, String apiname, Integer isactive);

	List<DisbursementStage> findByTranchekeyAndApinameAndIsactiveOrderByCreateddtDesc(Long tranchekey, String apiname, Integer isactive);
	
	List<DisbursementStage> findByDisbursementkeyAndTranchekeyAndApinameAndStatusAndIsactive(Long disbursementkey,
			Long trancheKey, String apiName, String status, Integer isactive);

	List<DisbursementStage> findByDisbursementkeyAndTranchekeyAndApinameAndIsactive(Long disbursementKey,
			Long trancheKey, String apiName, Integer isactive);

	List<DisbursementStage> findByDisbursementkeyAndApinameAndStatusAndIsactive(Long disbursementkey,
			String preDisbursalApi, String s, Integer isactive);

//	List<DisbursementStage> findByTranchekeyOrDisbursementkeyAndApinameInOrderByCreateddtDesc(
//			 Long tranchekey, Long disbursementkey, List<String> apiname);
//
//	List<DisbursementStage> findByDisbursementkeyAndApinameInOrderByCreateddtDesc(
//			Long disbursementkey, List<String> apiname);

	List<DisbursementStage> findByTranchekeyOrDisbursementkeyAndIsactiveOrderByCreateddtDesc(Long tranchekey,
			Long disbursementkey, Integer isactive);

	List<DisbursementStage> findByDisbursementkeyAndIsactiveOrderByCreateddtDesc(Long disbursementkey,
			Integer isactive);
	

}
