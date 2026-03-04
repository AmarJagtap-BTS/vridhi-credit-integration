package com.skaleup.credit.vridhi.bean;

import java.io.Serializable;

public class Question implements Serializable {

    private String questionSetCd;

    private String questionCd;

    private String response;

    public String getQuestionSetCd() {
        return questionSetCd;
    }

    public void setQuestionSetCd(String questionSetCd) {
        this.questionSetCd = questionSetCd;
    }

    public String getQuestionCd() {
        return questionCd;
    }

    public void setQuestionCd(String questionCd) {
        this.questionCd = questionCd;
    }

    public String getResponse() {
        return response;
    }

    public void setResponse(String response) {
        this.response = response;
    }

    @Override
    public String toString() {
        return "Question{" +
                "questionSetCd='" + questionSetCd + '\'' +
                ", questionCd='" + questionCd + '\'' +
                ", response='" + response + '\'' +
                '}';
    }
}
