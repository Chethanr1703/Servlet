package com.xworkz.registerform.dao;

import com.xworkz.registerform.dto.FormDTO;

import java.util.Optional;

public interface RegisterFormDAO {

    void save(FormDTO formDTO);

     boolean emailAndUSNCheck (FormDTO formDTO);

    default Optional<FormDTO> searchByUSN(String usn)
    {
        return Optional.empty();
    }

}
