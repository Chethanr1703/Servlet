package com.xworkz.coffeejsp.dto;

import lombok.*;

import java.io.Serializable;

@Setter
@Getter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
public class CustomerDetailsDTO implements Serializable, Comparable {

    private String name;
    private long phone;
    private String flavour;
    private int qty;
    private String payment;

    @Override
    public int compareTo(Object o) {
        return 0;
    }
}
