package com.skaleup.credit.vridhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.skaleup.credit.vridhi.model.EventDetail;

import java.util.List;


@Repository
public interface EventDetailRepository extends JpaRepository<EventDetail, Long> {
	List <EventDetail> findByReferenceIdAndEvntTypeOrderByCreatedDtDesc(String referenceId,String evntType);
	List<EventDetail> findByReferenceIdAndIsActive(String referenceId,Integer isactive);

	
}
