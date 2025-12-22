package com.xworkz.iplbidding.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SearchDTO {
    private String email;
    private  String companyName;

    public SearchDTO(String email) {
        this.email=email;
    }



    public void getCompanyName(String company) {
    }
}
