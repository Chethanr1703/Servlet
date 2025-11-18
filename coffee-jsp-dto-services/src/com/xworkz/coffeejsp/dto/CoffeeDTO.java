package com.xworkz.coffeejsp.dto;

import lombok.*;

import java.io.Serializable;

@AllArgsConstructor
@Setter
@NoArgsConstructor
@Getter
@ToString
@EqualsAndHashCode

public class CoffeeDTO implements Serializable,Comparable {
    private String typeOfCoffee;
    private double price;
    private int qty;
    private String farmerName;
    private String location;

    @Override
    public int compareTo(Object o) {
        return this.typeOfCoffee.compareTo(typeOfCoffee);
    }

}
