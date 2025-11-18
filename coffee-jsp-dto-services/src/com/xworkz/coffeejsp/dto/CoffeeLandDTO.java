package com.xworkz.coffeejsp.dto;

import lombok.*;

import java.io.Serializable;

@ToString
@EqualsAndHashCode
@Getter@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CoffeeLandDTO implements Serializable,Comparable {
    private String sizeOfLand;
    private long totalPlants;
    private long totalYield;
    private double expenditure;
    private double profitMade;
    private long fertilizerQuantity;

    @Override
    public int compareTo(Object o) {
        return this.sizeOfLand.compareTo(sizeOfLand);
    }
}
