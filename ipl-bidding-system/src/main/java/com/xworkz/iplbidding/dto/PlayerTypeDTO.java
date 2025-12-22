package com.xworkz.iplbidding.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlayerTypeDTO {
    private String playerType;
    private double battingAvg;
    private double bowlingAvg;
    private int noOfStumps;


    public PlayerTypeDTO(String playertype, double avg) {
        this.playerType = playertype;
        this.battingAvg = avg;
    }
}
