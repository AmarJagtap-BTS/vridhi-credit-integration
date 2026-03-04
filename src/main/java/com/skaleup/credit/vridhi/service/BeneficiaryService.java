package com.skaleup.credit.vridhi.service;

import java.util.List;

import com.skaleup.credit.vridhi.bean.BeneficiaryDetails;

public interface BeneficiaryService {
	
	public List<BeneficiaryDetails> saveBeneficiaries(Long trancheKey, List<BeneficiaryDetails> beneficiaryDetails);
	
	public List<BeneficiaryDetails> updateBeneficiaries(Long trancheKey, List<BeneficiaryDetails> beneficiaryDetails);
	
	public void deleteBeneficiary(Long trancheKey, Long beneficiaryKey);
	
	public List<BeneficiaryDetails> getBeneficiaries(Long trancheKey);
}
