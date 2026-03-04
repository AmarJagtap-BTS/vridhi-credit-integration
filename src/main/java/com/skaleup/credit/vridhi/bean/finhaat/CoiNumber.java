package com.skaleup.credit.vridhi.bean.finhaat;

import java.io.Serializable;

public class CoiNumber implements Serializable {

    private String assetCoi;

    public String getAssetCoi() {
        return assetCoi;
    }

    public void setAssetCoi(String assetCoi) {
        this.assetCoi = assetCoi;
    }

    @Override
    public String toString() {
        return "CoiNumber{" +
                "assetCoi='" + assetCoi + '\'' +
                '}';
    }
}
