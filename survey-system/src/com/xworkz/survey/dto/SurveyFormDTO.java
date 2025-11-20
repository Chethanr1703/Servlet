package com.xworkz.survey.dto;

import lombok.*;

import java.io.Serializable;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SurveyFormDTO implements Serializable,Comparable {
    private String name;
    private int age;
    private String dob;
    private String nativePlace;
    private String motherTongue;
    private String complexion;
    private long mobileNo;
    private String email;
    private long aadharNo;
    private String panNo;
    private String voterId;
    private String passportNo;
    private String rationCardNo;
    private String fatherName;
    private String motherName;
    private String married;
    private String spouseName;
    private int  noOfChildren;
    private int noOfFamilyMember;
    private String education;
    private String occupation;
    private double income;
    private String govrnmentEmpolyee;
    private int height;
    private int weight;
    private String bloodGroup;
    private String disease;
    private String disabled;
    private String bikeNo;
    private String carNo;
    private int noOfCycle;
    private int land;
    private int noOfSites;
    private int rtcNo;
    private String taxPaid;
    private String accNo;
    private String insuranceCompany;
    private String  insuranceNo;
    private String loanNo;
    private double loanBalance;
    private String loanType;
    private String shareHolding;
    private String laptopModel;
   private String tvModel;
    private int numberOfShoes;
    private int shoeSize;
    private String electricityBillNo;
    private String waterBillNo;
    private String buildingOwnerName;
    private String friendsNames;
    private String crop;
    private int goldInGrams;
    private int silverInGrames;
    private String petName;
    private int noofCows;


    @Override
    public int compareTo(Object o) {
        return this.name.compareTo(name);
    }
}
