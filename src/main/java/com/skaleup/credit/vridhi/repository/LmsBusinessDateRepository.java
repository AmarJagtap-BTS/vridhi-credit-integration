package com.skaleup.credit.vridhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.skaleup.credit.vridhi.model.LmsBusinessDate;

@Repository
public interface LmsBusinessDateRepository extends JpaRepository<LmsBusinessDate, Long> {
	
	LmsBusinessDate findByBusinessdateAndIsactive(String businessdate, Integer isactive);
	
	LmsBusinessDate findByBusinessdateAndLmsblockedflagAndIsactive(String businessdate,Boolean lmsblockedflag, Integer isactive);
	
	LmsBusinessDate findByLmsblockedflagAndIsactive(Boolean lmsblockedflag, Integer isactive);
	
	LmsBusinessDate findByIsactive(Integer isactive);
	
	@Query("select a.businessdate from LmsBusinessDate a where a.isactive =1")
	String findBusinessdateByIsactive();
}
