package com.xworkz.coffeejsp.service.impl;

import com.xworkz.coffeejsp.dto.CoffeeDTO;
import com.xworkz.coffeejsp.service.CoffeeService;

public class CoffeeServiceImpl implements CoffeeService{
    public CoffeeServiceImpl(CoffeeDTO coffeeDTO) {
    }

    public  void  validateAndSave(CoffeeDTO coffeeDTO){
      System.out.println("Validating the Coffee Dto ");
  }
}
