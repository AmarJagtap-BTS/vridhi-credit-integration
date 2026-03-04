package com.skaleup.credit.vridhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.SchemeType;


public interface SchemeTypeRepository extends JpaRepository<SchemeType, Long> {

	SchemeType findBySchemetypecdAndIsactive(String loscode,Integer isActive);
	
	SchemeType findBySchemetypevalue(String scheme);

	SchemeType findBySchemetypevalueAndIsactive(String scheme, Integer isactive);
}
