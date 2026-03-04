package com.skaleup.credit.vridhi.bean;

import java.io.Serializable;

public class AssetDetail implements Serializable {
    private static final long serialVersionUID = 1L;
    private String partnerRefNo;
    private int buildingAge;
    private String constructionType;
    private String basementRisk;
    private String floor;
    private String hypothecation;
    private int basisforsumInsured;
    private String mobile;
    private String country;
    private String state;
    private String city;
    private String address1;
    private String address2;
    private String pincode;

    public String getPartnerRefNo() {
        return partnerRefNo;
    }

    public void setPartnerRefNo(String partnerRefNo) {
        this.partnerRefNo = partnerRefNo;
    }

    public int getBuildingAge() {
        return buildingAge;
    }

    public void setBuildingAge(int buildingAge) {
        this.buildingAge = buildingAge;
    }

    public String getConstructionType() {
        return constructionType;
    }

    public void setConstructionType(String constructionType) {
        this.constructionType = constructionType;
    }

    public String getBasementRisk() {
        return basementRisk;
    }

    public void setBasementRisk(String basementRisk) {
        this.basementRisk = basementRisk;
    }

    public String getFloor() {
        return floor;
    }

    public void setFloor(String floor) {
        this.floor = floor;
    }

    public String getHypothecation() {
        return hypothecation;
    }

    public void setHypothecation(String hypothecation) {
        this.hypothecation = hypothecation;
    }

    public int getBasisforsumInsured() {
        return basisforsumInsured;
    }

    public void setBasisforsumInsured(int basisforsumInsured) {
        this.basisforsumInsured = basisforsumInsured;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getAddress1() {
        return address1;
    }

    public void setAddress1(String address1) {
        this.address1 = address1;
    }

    public String getAddress2() {
        return address2;
    }

    public void setAddress2(String address2) {
        this.address2 = address2;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    @Override
    public String toString() {
        return "AssetDetail{" +
                "partnerRefNo='" + partnerRefNo + '\'' +
                ", buildingAge=" + buildingAge +
                ", constructionType='" + constructionType + '\'' +
                ", basementRisk='" + basementRisk + '\'' +
                ", floor='" + floor + '\'' +
                ", hypothecation='" + hypothecation + '\'' +
                ", basisforsumInsured=" + basisforsumInsured +
                ", mobile='" + mobile + '\'' +
                ", country='" + country + '\'' +
                ", state='" + state + '\'' +
                ", city='" + city + '\'' +
                ", address1='" + address1 + '\'' +
                ", address2='" + address2 + '\'' +
                ", pincode='" + pincode + '\'' +
                '}';
    }
}
