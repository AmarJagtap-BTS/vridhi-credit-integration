package com.skaleup.credit.vridhi.service;

import com.skaleup.credit.vridhi.bean.finhaat.*;
import com.skaleup.credit.vridhi.bean.finhaat.CreateEmiProtectCoiResponse;
import com.skaleup.credit.vridhi.bean.*;
import org.springframework.http.HttpHeaders;

public interface FinhaatApiIntegrationService {

    InsurancePremiumResonse calculateInsurancePremimum(InsurancePremiumRequest insurancePremiunRequest, String insuranceCompanyCode, HttpHeaders httpHeaders);

    CreateLifeCoiResponse createCoiLifeInsurance(CreateCoiLifeRequest createCoiLifeRequest, HttpHeaders httpHeaders);

    CreateAssetCoiResponse createCoiAssetInsurance(CreateCoiAssetRequest createCoiAssetRequest, HttpHeaders httpHeaders);

    CancelCoiResaponse cancelCoi(CancelCoiRequest cancelCoiRequest, HttpHeaders httpHeaders);

    CreateEmiProtectCoiResponse createCoiEmiProtect(CreateCoiEmiProtectRequest createCoiEmiProtectRequest, HttpHeaders httpHeaders);

    DocUploadResObj fetchDocumentResponse(FetchCoiDocumentRequest fetchCoiDocumentRequest, String applicationId, HttpHeaders httpHeaders);
}
