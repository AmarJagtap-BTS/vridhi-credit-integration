package com.skaleup.credit.vridhi.bean;

import java.io.Serializable;

public class CustomerCreateSwapResponse implements Serializable {

    private String newCustId;

    private String oldCustId;

    private CreateCustomerResponse createCustomerResponse;

    private CustomerSwapResponseBean customerSwapResponseBean;

    public String getNewCustId() {
        return newCustId;
    }

    public void setNewCustId(String newCustId) {
        this.newCustId = newCustId;
    }

    public String getOldCustId() {
        return oldCustId;
    }

    public void setOldCustId(String oldCustId) {
        this.oldCustId = oldCustId;
    }

    public CreateCustomerResponse getCreateCustomerResponse() {
        return createCustomerResponse;
    }

    public void setCreateCustomerResponse(CreateCustomerResponse createCustomerResponse) {
        this.createCustomerResponse = createCustomerResponse;
    }

    public CustomerSwapResponseBean getCustomerSwapResponseBean() {
        return customerSwapResponseBean;
    }

    public void setCustomerSwapResponseBean(CustomerSwapResponseBean customerSwapResponseBean) {
        this.customerSwapResponseBean = customerSwapResponseBean;
    }

    @Override
    public String toString() {
        return "CustomerCreateSwapResponse{" +
                "newCustId='" + newCustId + '\'' +
                ", oldCustId='" + oldCustId + '\'' +
                ", createCustomerResponse=" + createCustomerResponse +
                ", customerSwapResponseBean=" + customerSwapResponseBean +
                '}';
    }
}
