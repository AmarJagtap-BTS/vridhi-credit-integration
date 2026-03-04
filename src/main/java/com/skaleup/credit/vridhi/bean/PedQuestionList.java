package com.skaleup.credit.vridhi.bean;

import java.io.Serializable;
import java.util.List;

public class PedQuestionList implements Serializable {

    private List<Question> some;

    public List<Question> getSome() {
        return some;
    }

    public void setSome(List<Question> some) {
        this.some = some;
    }

    @Override
    public String toString() {
        return "PedQuestionList{" +
                "some=" + some +
                '}';
    }
}
