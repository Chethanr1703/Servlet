package com.xworkz.dating.service;

import com.xworkz.dating.dto.FormDTO;
import com.xworkz.dating.dto.SearchDTO;
import com.xworkz.dating.exception.DataInValidException;

import java.util.Optional;

public interface ServiceValidateForm {

    boolean serviceValidateForm(FormDTO formDTO)  throws DataInValidException;

    default Optional<FormDTO> searchByPhoneNo(SearchDTO searchDTO){
        return Optional.empty();
    }
}
