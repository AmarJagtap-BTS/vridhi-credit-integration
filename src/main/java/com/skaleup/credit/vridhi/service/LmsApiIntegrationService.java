package com.skaleup.credit.vridhi.service;

import javax.validation.Valid;

import org.json.JSONObject;
import org.springframework.http.HttpHeaders;

import com.skaleup.credit.vridhi.bean.ApplicationInformationBean;
import com.skaleup.credit.vridhi.bean.AssetInsuranceRequestBean;
import com.skaleup.credit.vridhi.bean.AssetInsuranceResponseBean;
import com.skaleup.credit.vridhi.bean.ChargeCreationDetailsResponse;
import com.skaleup.credit.vridhi.bean.ChargeCreationRequestBean;
import com.skaleup.credit.vridhi.bean.CreateCustomerResponse;
import com.skaleup.credit.vridhi.bean.CustomerCreateSwapResponse;
import com.skaleup.credit.vridhi.bean.CustomerDetailsRequestBean;
import com.skaleup.credit.vridhi.bean.CustomerDetailsResponseBean;
import com.skaleup.credit.vridhi.bean.CustomerSwapRequestBean;
import com.skaleup.credit.vridhi.bean.CustomerSwapResponseBean;
import com.skaleup.credit.vridhi.bean.DocumentDetailsResponseBean;
import com.skaleup.credit.vridhi.bean.DocumentRequestBean;
import com.skaleup.credit.vridhi.bean.FinancialHealthRequestBean;
import com.skaleup.credit.vridhi.bean.GetEmiDetailsWithDueDays;
import com.skaleup.credit.vridhi.bean.GetEmiRequestBean;
import com.skaleup.credit.vridhi.bean.ImdMakerRequestbean;
import com.skaleup.credit.vridhi.bean.ImdResponse;
import com.skaleup.credit.vridhi.bean.NachGenerationRequestBean;
import com.skaleup.credit.vridhi.bean.NachGenerationResponseBean;
import com.skaleup.credit.vridhi.bean.NewLoanResponse;
import com.skaleup.credit.vridhi.bean.PaymentDetailsResponseBean;
import com.skaleup.credit.vridhi.bean.PaymentHistoryRequestBean;
import com.skaleup.credit.vridhi.bean.PdeRequest;
import com.skaleup.credit.vridhi.bean.PersonalInsuranceRequestBean;
import com.skaleup.credit.vridhi.bean.PersonalInsuranceResponseBean;
import com.skaleup.credit.vridhi.bean.ReceiptCancellationRequestBean;
import com.skaleup.credit.vridhi.bean.ReceiptCancellationResponseBean;
import com.skaleup.credit.vridhi.bean.RepaymentScheduleRequestBean;
import com.skaleup.credit.vridhi.bean.RepaymentScheduleResponseBean;
import com.skaleup.credit.vridhi.bean.RpsDetailsResponse;
import com.skaleup.credit.vridhi.bean.RpsRequestBean;

public interface LmsApiIntegrationService {

	NewLoanResponse saveNewLoanDetails(ApplicationInformationBean applicationInformationBean, HttpHeaders httpHeaders);

	RpsDetailsResponse fetchRpsCalculatorDetails(RpsRequestBean rpsRequestBean, Long applicationkey, String module,
			HttpHeaders httpHeaders);

	ImdResponse saveImdMakerDetails(ImdMakerRequestbean imdMakerRequestbean, Long applicationkey,
			HttpHeaders headers);


	ChargeCreationDetailsResponse saveChargeCreationDetails(ChargeCreationRequestBean chargeCreationRequestBean,
			Long applicationId, HttpHeaders httpHeaders);

	RepaymentScheduleResponseBean fetchRepaymentSchedule(RepaymentScheduleRequestBean repaymentScheduleRequestBean,
			HttpHeaders httpHeaders);

	
	CustomerSwapResponseBean customerSwap(String applicationId, CustomerSwapRequestBean customerSwapRequestBean,
			HttpHeaders httpHeaders);

	CustomerDetailsResponseBean getCustomerDetails(String applicationId,
			CustomerDetailsRequestBean customerDetailsRequestBean, HttpHeaders httpHeaders);
	
	void initiateVridhiDisbursement(JSONObject jsonPayload, String authToken);

	PersonalInsuranceResponseBean savePersonalInsuranceInfo(
			@Valid PersonalInsuranceRequestBean personalInsuranceRequestBean, String applicationId,
			HttpHeaders httpHeaders);

	AssetInsuranceResponseBean saveAssetInsuranceInfo(AssetInsuranceRequestBean assetInsuranceRequestBean, String applicationId,
			HttpHeaders httpheaders);
	
	CreateCustomerResponse saveCreateCustomerDetails(@Valid ApplicationInformationBean applicationInformationBean,
			HttpHeaders httpHeaders);
	
	ReceiptCancellationResponseBean cancelIMD(ReceiptCancellationRequestBean requestBean, Long applicationkey,
			HttpHeaders headers);

	public CustomerCreateSwapResponse callCustomerCreateAndSwapAPI(ApplicationInformationBean applicationInformationBean, Long applicationkey, HttpHeaders headers);

	String getFinancialHealth(FinancialHealthRequestBean financialHealthRequestBean, Long applicationId,
			HttpHeaders httpHeaders);
	
	Object getFinancialHealthDetails(FinancialHealthRequestBean financialHealthRequestBean,
			HttpHeaders httpHeaders);

	String callPdeApi(PdeRequest pdeRequest, Long applicationId, HttpHeaders httpHeaders);
	
	PaymentDetailsResponseBean getPaymentHistoryDetails(PaymentHistoryRequestBean paymentHistoryRequestBean, Long applicationId,
			HttpHeaders httpHeaders);
	
	GetEmiDetailsWithDueDays getEmiDetails(GetEmiRequestBean getEmiRequestBean,Long applicationId,
			HttpHeaders httpHeaders);

	DocumentDetailsResponseBean getDocumentDetails(@Valid DocumentRequestBean documentRequestBean, Long applicationId,
			HttpHeaders httpHeaders);
	
	public NachGenerationResponseBean generateNach(String applicationId, NachGenerationRequestBean nachGenerationRequestBean);

	ImdResponse saveImdMakerDetailsUsingProspectCode(@Valid ImdMakerRequestbean imdMakerRequestBean, String prospectcode, HttpHeaders httpHeaders);
}
