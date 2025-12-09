package com.xworkz.dating.dto;

import lombok.*;

import java.io.Serializable;
@Getter
@NoArgsConstructor
@Setter
@AllArgsConstructor
@ToString

public class FormDTO implements Serializable ,Comparable{
    private String name;
    private long phoneNo;
    private String gender;
    private int age;
    private String email;
    private  String location;
    private String typeOfRelation;

    @Override
    public int compareTo(Object o) {
        return this.name.compareTo(name);
    }
}
