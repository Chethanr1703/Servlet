package com.xworkz.coffeejsp.service;

import com.xworkz.coffeejsp.dto.CoffeeDTO;

public interface CoffeeService {
    void validateAndSave(CoffeeDTO coffeeDTO);
}
