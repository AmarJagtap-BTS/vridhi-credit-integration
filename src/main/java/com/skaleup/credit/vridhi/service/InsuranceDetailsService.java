package com.skaleup.credit.vridhi.service;

import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;

import com.skaleup.credit.vridhi.bean.InsuranceDetail;
import com.skaleup.credit.vridhi.bean.InsuranceDetailsResponse;

public interface InsuranceDetailsService {

	InsuranceDetail saveInsurace(InsuranceDetail detailRequest, HttpHeaders httpHeaders);

	InsuranceDetailsResponse getInsuranceData(Long id,String source);

	InsuranceDetail updateInsuraceDetails(Long id, InsuranceDetail detailRequest);

	ResponseEntity<?> deleteInsuraceDetails(Long insuranceId);

	ResponseEntity<?> deleteInsuraceNomineeDetails(Long insuranceId, Long nomineeId);

}
