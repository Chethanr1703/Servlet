package com.xworkz.register.service;

import com.xworkz.register.dto.MatrimonyDTO;

public class MatrimonyServiceImpl implements MatrimonyService{
    @Override
    public boolean validateAndSave(MatrimonyDTO matrimonyDTO) {
        boolean isDataValid=false;
        
        if(matrimonyDTO.getEmail().endsWith("@gmail.com")&&matrimonyDTO.getEmail().endsWith("@outlook.com")&&matrimonyDTO.getEmail().endsWith(".in")){
            isDataValid=true;
        }

        return isDataValid;
    }
}
