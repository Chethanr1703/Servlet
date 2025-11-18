package com.xworkz.coffeejsp.service.impl;

import com.xworkz.coffeejsp.dto.CoffeeLandDTO;
import com.xworkz.coffeejsp.service.CoffeeLandService;

public class CoffeeLandServiceImpl implements CoffeeLandService {
    public CoffeeLandServiceImpl(CoffeeLandDTO coffeeLandDTO) {
    }

    @Override
    public void validateAndSaveCoffeeLand() {
        System.out.println("Validating Coffee land Dto ");

    }
}
