package com.skaleup.credit.vridhi.bean.finhaat;

import com.skaleup.credit.vridhi.bean.MemberDetail;

import java.io.Serializable;
import java.util.List;

public class FetchPolicyResponse implements Serializable {

    private String succsess;

    private String message;

    private String loanAccountNumber;

    private List<MemberDetail> memberDetails;

    public String getSuccsess() {
        return succsess;
    }

    public void setSuccsess(String succsess) {
        this.succsess = succsess;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getLoanAccountNumber() {
        return loanAccountNumber;
    }

    public void setLoanAccountNumber(String loanAccountNumber) {
        this.loanAccountNumber = loanAccountNumber;
    }

    public List<MemberDetail> getMemberDetails() {
        return memberDetails;
    }

    public void setMemberDetails(List<MemberDetail> memberDetails) {
        this.memberDetails = memberDetails;
    }

    @Override
    public String toString() {
        return "FetchPolicyResponse{" +
                "succsess='" + succsess + '\'' +
                ", message='" + message + '\'' +
                ", loanAccountNumber='" + loanAccountNumber + '\'' +
                ", memberDetails=" + memberDetails +
                '}';
    }
}
