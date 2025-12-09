package com.xworkz.dating.service.impl;

import com.xworkz.dating.dao.RegisterDAO;
import com.xworkz.dating.dao.impl.RegisterDAOImpl;
import com.xworkz.dating.dto.FormDTO;
import com.xworkz.dating.dto.SearchDTO;
import com.xworkz.dating.exception.DataInValidException;
import com.xworkz.dating.exception.DataNotSavedException;
import com.xworkz.dating.service.ServiceValidateForm;

import java.util.Optional;

public class ServiceValidateFormImpl implements ServiceValidateForm {

    RegisterDAO registerDAO =  new RegisterDAOImpl();

    @Override
    public boolean serviceValidateForm(FormDTO formDTO) throws DataInValidException {
        boolean isValid = false;
        if(formDTO.getName()==null || formDTO.getName().length()<3){

            isValid = true;
        } else if (formDTO.getEmail()==null ) {
            System.out.println("valid email");
            isValid = true;
        } else if (formDTO.getPhoneNo()==0 ) {
            System.out.println("valid phone");
            isValid= true;
        }
        else if (formDTO.getAge()<18 ) {
            System.out.println("valid age");
            isValid= true;
        } else if (formDTO.getLocation()== null) {
            System.out.println("valid location");
            isValid=true;
        }else if(formDTO.getTypeOfRelation()== null){
            System.out.println("valid type");
            isValid= true;
        }

        if(isValid){
            throw new DataInValidException("The enter data is Not valid");
        }
        if(!registerDAO.phoneNumberCheck(formDTO)){
            System.out.println(isValid);

            registerDAO.save(formDTO);
            System.out.println("Started saving");
        }else {
            throw new DataNotSavedException("Data is already registered");
        }
        return isValid;
    }
    @Override
    public Optional<FormDTO> searchByPhoneNo(SearchDTO searchDTO) {
        long phoneNo = searchDTO.getPhoneNo();

        boolean inValid = false;
        if (phoneNo == 0 || String.valueOf(phoneNo).length() != 10) {
            inValid = true;
            System.out.println("invalid");
        }
        if (!inValid) {
            System.out.println("phone number is valid");
            Optional<FormDTO> optionalFormDTO = this.registerDAO.searchByPhoneNumber(phoneNo);
            System.out.println("optionalFormDTO   :" + optionalFormDTO.isPresent());
            return optionalFormDTO;
        }
        return ServiceValidateForm.super.searchByPhoneNo(searchDTO);
    }
}
