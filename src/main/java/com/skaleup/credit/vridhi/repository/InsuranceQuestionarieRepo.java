package com.skaleup.credit.vridhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.InsuranceNomineeDetails;
import com.skaleup.credit.vridhi.model.InsuranceQuestionnaire;
import java.util.List;


public interface InsuranceQuestionarieRepo extends JpaRepository<InsuranceQuestionnaire, Long> {
	
	

}
