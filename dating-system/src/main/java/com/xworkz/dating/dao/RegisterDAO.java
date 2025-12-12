package com.xworkz.dating.dao;

import com.xworkz.dating.dto.FormDTO;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public interface RegisterDAO {

    void save(FormDTO formDTO);



    boolean phoneNumberCheck (FormDTO formDTO);

    default Optional<FormDTO> searchByPhoneNumber(long phoneNo){
        return Optional.empty();
    }

    default List<FormDTO> searchByName(String name){
        return new ArrayList<>();
    }

    void update(FormDTO formDTO);
}
