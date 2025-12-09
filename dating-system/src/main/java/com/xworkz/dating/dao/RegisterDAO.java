package com.xworkz.dating.dao;

import com.xworkz.dating.dto.FormDTO;

import java.util.Optional;

public interface RegisterDAO {

    void save(FormDTO formDTO);

    boolean phoneNumberCheck (FormDTO formDTO);

    default Optional<FormDTO> searchByPhoneNumber(long phoneNo){
        return Optional.empty();
    }
}
