package com.xworkz.dating.dto;

import lombok.*;

@AllArgsConstructor
@Setter
@Getter
@NoArgsConstructor
@ToString
public class SearchDTO {
    private long phoneNo;
    private  String name;

    public SearchDTO(long phoneNo){
        this.phoneNo=phoneNo;
    }

   public SearchDTO(String name){
       this.name=name;
   }
}
