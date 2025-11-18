package com.xworkz.coffeejsp.dto;

import lombok.*;

import java.io.Serializable;
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@Getter
@ToString
@Setter
public class CustomerFeedbackDTO implements Serializable ,Comparable {

    private String name;
    private String email;
    private String comments;
    private int rating;
    @Override
    public int compareTo(Object o) {
        return this.name.compareTo(name);
    }
}
