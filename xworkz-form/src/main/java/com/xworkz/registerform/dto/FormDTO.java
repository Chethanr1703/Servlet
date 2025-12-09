package com.xworkz.registerform.dto;

import lombok.*;

import java.io.Serializable;

@AllArgsConstructor
@NoArgsConstructor@Getter
@EqualsAndHashCode
@ToString@Setter

public class FormDTO implements Serializable,Comparable {

    private String name;
    private long phoneNumber;
    private String email;
    private String usn;
    private String qualification;
    private String stream;
    private int yearOfPassing;

    @Override
    public int compareTo(Object o) {
        return 0;
    }
}
