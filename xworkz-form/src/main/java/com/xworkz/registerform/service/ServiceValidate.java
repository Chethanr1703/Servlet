package com.xworkz.registerform.service;

import com.xworkz.registerform.dto.FormDTO;
import com.xworkz.registerform.dto.SearchFormDTO;
import com.xworkz.registerform.exception.DataInvalidException;
import com.xworkz.registerform.exception.DataNotSavedException;

import java.util.Optional;

public interface ServiceValidate {
    void validateForm(FormDTO formDTO) throws DataInvalidException, DataNotSavedException;

    default Optional<FormDTO> searchByUSN(SearchFormDTO searchFormDTO)
    {
        return Optional.empty();
    }
}
