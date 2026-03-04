package com.skaleup.credit.vridhi.bean;

import java.util.List;

public class CustomerBasicInfo {

	private DemographicInformation demographicInformation;
	private List<AddressInfo> addressInfo;

	public DemographicInformation getDemographicInformation() {
		return demographicInformation;
	}

	public void setDemographicInformation(DemographicInformation demographicInformation) {
		this.demographicInformation = demographicInformation;
	}

	public List<AddressInfo> getAddressInfo() {
		return addressInfo;
	}

	public void setAddressInfo(List<AddressInfo> addressInfo) {
		this.addressInfo = addressInfo;
	}

	@Override
	public String toString() {
		return "CustomerBasicInfo [demographicInformation=" + demographicInformation + ", addressInfo=" + addressInfo
				+ "]";
	}

}
