package com.skaleup.credit.vridhi.bean;

import java.io.Serializable;

public class Nominee implements Serializable {

    private String age;

    private String dob;

    private String gender;

    private String guardianAge;

    private String guardianName;

    private String guardianRelationshipWithNominee;

    private String minor;

    private String name;

    private String relation;

    private String nomineeGuardianAge;

    private String nomineeGuardianName;

    private String nomineeGuardianRelationshipWithNominee;

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getGuardianAge() {
        return guardianAge;
    }

    public void setGuardianAge(String guardianAge) {
        this.guardianAge = guardianAge;
    }

    public String getGuardianName() {
        return guardianName;
    }

    public void setGuardianName(String guardianName) {
        this.guardianName = guardianName;
    }

    public String getGuardianRelationshipWithNominee() {
        return guardianRelationshipWithNominee;
    }

    public void setGuardianRelationshipWithNominee(String guardianRelationshipWithNominee) {
        this.guardianRelationshipWithNominee = guardianRelationshipWithNominee;
    }

    public String getMinor() {
        return minor;
    }

    public void setMinor(String minor) {
        this.minor = minor;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRelation() {
        return relation;
    }

    public void setRelation(String relation) {
        this.relation = relation;
    }

    public String getNomineeGuardianAge() {
        return nomineeGuardianAge;
    }

    public void setNomineeGuardianAge(String nomineeGuardianAge) {
        this.nomineeGuardianAge = nomineeGuardianAge;
    }

    public String getNomineeGuardianName() {
        return nomineeGuardianName;
    }

    public void setNomineeGuardianName(String nomineeGuardianName) {
        this.nomineeGuardianName = nomineeGuardianName;
    }

    public String getNomineeGuardianRelationshipWithNominee() {
        return nomineeGuardianRelationshipWithNominee;
    }

    public void setNomineeGuardianRelationshipWithNominee(String nomineeGuardianRelationshipWithNominee) {
        this.nomineeGuardianRelationshipWithNominee = nomineeGuardianRelationshipWithNominee;
    }

    @Override
    public String toString() {
        return "Nominee{" +
                "age='" + age + '\'' +
                ", dob='" + dob + '\'' +
                ", gender='" + gender + '\'' +
                ", guardianAge='" + guardianAge + '\'' +
                ", guardianName='" + guardianName + '\'' +
                ", guardianRelationshipWithNominee='" + guardianRelationshipWithNominee + '\'' +
                ", minor='" + minor + '\'' +
                ", name='" + name + '\'' +
                ", relation='" + relation + '\'' +
                ", nomineeGuardianAge='" + nomineeGuardianAge + '\'' +
                ", nomineeGuardianName='" + nomineeGuardianName + '\'' +
                ", nomineeGuardianRelationshipWithNominee='" + nomineeGuardianRelationshipWithNominee + '\'' +
                '}';
    }
}
