package com.xworkz.coffeejsp.dto;

import lombok.*;

import java.io.Serializable;

@AllArgsConstructor
@Setter@Getter
@ToString
@EqualsAndHashCode
@NoArgsConstructor

public class CafeteriaDTO implements Serializable,Comparable {

    private String cafeteriaName;
    private String location;
    private String cafeteriaType;
    private double price;
    private String franchiseName;
    private String ownerName;
    private long gstNo;

    @Override
    public int compareTo(Object o) {
        return this.cafeteriaName.compareTo(cafeteriaName);
    }
}
