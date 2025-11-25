package com.xworkz.register.service;

import com.xworkz.register.dto.MatrimonyDTO;

public interface MatrimonyService {
    boolean validateAndSave(MatrimonyDTO matrimonyDTO);
}
