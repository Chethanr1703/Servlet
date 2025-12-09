package com.xworkz.registerform.service.Impl;

import com.xworkz.registerform.dao.RegisterFormDAO;
import com.xworkz.registerform.dao.impl.RegisterFormDAOImpl;
import com.xworkz.registerform.dto.FormDTO;
import com.xworkz.registerform.dto.SearchFormDTO;
import com.xworkz.registerform.exception.DataInvalidException;
import com.xworkz.registerform.exception.DataNotSavedException;
import com.xworkz.registerform.service.ServiceValidate;

import java.util.Optional;

public class ServiceValidateImpl implements ServiceValidate {

    RegisterFormDAO registerFormDAO = new RegisterFormDAOImpl();

    @Override
    public void validateForm(FormDTO formDTO) throws DataInvalidException, DataNotSavedException {
        boolean isValidate = false;

        if(formDTO.getName()==null || formDTO.getName().length()<3){
            isValidate=true;
        } else if (formDTO.getPhoneNumber()==0) {
            isValidate=true;
        }else if(formDTO.getEmail()==null){
            isValidate=true;
        } else if ( formDTO.getUsn()==null || formDTO.getUsn().length()!=10 ) {
            isValidate =true;
        } else if (formDTO.getQualification()==null || formDTO.getQualification().length()<2) {
            isValidate=true;
        } else if (formDTO.getStream()==null) {
            isValidate= true;
        }else if(formDTO.getYearOfPassing()<2022){
            isValidate= true;
        }else {
            isValidate=false;
        }
        if (isValidate== true){
                throw new DataInvalidException("THE DATE IS INVALID");
        }else {
               if(!registerFormDAO.emailAndUSNCheck(formDTO)){
                   registerFormDAO.save(formDTO);
                   System.out.println("Saving Form DTO");
               }else {
                   System.out.println("Email and USN is already Registered");
                   throw new DataNotSavedException("Data is not Saved");
               }
        }

    }
    @Override
    public Optional<FormDTO> searchByUSN(SearchFormDTO searchFormDTO){
        String usn = searchFormDTO.getUsn();

        boolean inValid= false;
        if(usn==null || usn.length()<10){
            inValid= true;
        }
        if(!inValid){
            System.out.println("USN is valid");
            Optional<FormDTO> optionalFormDTO = this.registerFormDAO.searchByUSN(usn);
            System.out.println("optionalFormDTO   :"+optionalFormDTO.isPresent());
            return  optionalFormDTO;
        }
        return ServiceValidate.super.searchByUSN(searchFormDTO);
    }
}
