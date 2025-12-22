package com.xworkz.iplbidding.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
@Data
@AllArgsConstructor
@NoArgsConstructor

public class PlayerDetailsDTO implements Serializable ,Comparable {

    private String playerName;
    private int age;
    private String playerType;
    private String state;
    private double battingAvg;
    private double bowlingAvg;
    private int stumps;

    public PlayerDetailsDTO(String name, Integer age, String playerType, String state, double avg) {
        this.playerName=name;
        this.age=age;
        this.playerType =playerType;
        this.state=state;
        this.battingAvg=avg;
    }

    @Override
    public int compareTo(Object o) {
        return 0;
    }
}
