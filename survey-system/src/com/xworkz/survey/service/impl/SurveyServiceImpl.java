package com.xworkz.survey.service.impl;

import com.xworkz.survey.dto.SurveyFormDTO;
import com.xworkz.survey.exception.DataInvalidException;
import com.xworkz.survey.service.SurveyService;

public class SurveyServiceImpl implements SurveyService {
    @Override
    public void validateAndSave(SurveyFormDTO surveyFormDTO) throws DataInvalidException {
        boolean inValid = false;

//        if (surveyFormDTO.getName() == null || surveyFormDTO.getName().length() < 3) {
//            inValid = true;
//        } else if (surveyFormDTO.getAge() == 0 || surveyFormDTO.getAge() < 10) {
//            inValid = true;
//        }


        if (surveyFormDTO.getName() == null || surveyFormDTO.getName().length() < 3) {
            inValid = true;
        } else if (surveyFormDTO.getAge() <= 0 || surveyFormDTO.getAge() < 10) {
            inValid = true;
        } else if (surveyFormDTO.getDob() == null) {
            inValid = true;
        } else if (surveyFormDTO.getNativePlace() == null || surveyFormDTO.getNativePlace().length() < 3) {
            inValid = true;
        } else if (surveyFormDTO.getMotherTongue() == null || surveyFormDTO.getMotherTongue().length() < 4) {
            inValid = true;
        } else if (surveyFormDTO.getComplexion() == null ) {
            inValid = true;
        }

        else if (surveyFormDTO.getMobileNo() <= 0 || String.valueOf(surveyFormDTO.getMobileNo()).length() != 10) {
            inValid = true;
        } else if (surveyFormDTO.getEmail() == null || !surveyFormDTO.getEmail().contains("@")) {
            inValid = true;
        } else if (surveyFormDTO.getAadharNo() <= 0 || String.valueOf(surveyFormDTO.getAadharNo()).length() != 12) {
            inValid = true;
        } else if (surveyFormDTO.getPanNo() == null || surveyFormDTO.getPanNo().length() != 10) {
            inValid = true;
        } else if (surveyFormDTO.getVoterId() == null || surveyFormDTO.getVoterId().length() < 5) {
            inValid = true;
        } else if (surveyFormDTO.getPassportNo() == null || surveyFormDTO.getPassportNo().length() < 6) {
            inValid = true;
        } else if (surveyFormDTO.getRationCardNo() == null || surveyFormDTO.getRationCardNo().length() < 5) {
            inValid = true;
        } else if (surveyFormDTO.getFatherName() == null || surveyFormDTO.getFatherName().length() < 3) {
            inValid = true;
        } else if (surveyFormDTO.getMotherName() == null || surveyFormDTO.getMotherName().length() < 3) {
            inValid = true;
        } else if (surveyFormDTO.getMarried() == null) {
            inValid = true;
        } else if (surveyFormDTO.getNoOfChildren() < 0) {
            inValid = true;
        } else if (surveyFormDTO.getNoOfFamilyMember() <= 0) {
            inValid = true;
        } else if (surveyFormDTO.getEducation() == null || surveyFormDTO.getEducation().length() < 2) {
            inValid = true;
        } else if (surveyFormDTO.getOccupation() == null || surveyFormDTO.getOccupation().length() < 2) {
            inValid = true;
        } else if (surveyFormDTO.getIncome() <= 0) {
            inValid = true;
        } else if (surveyFormDTO.getGovrnmentEmpolyee() == null) {
            inValid = true;
        } else if (surveyFormDTO.getHeight() <= 0) {
            inValid = true;
        } else if (surveyFormDTO.getWeight() <= 0) {
            inValid = true;
        } else if (surveyFormDTO.getBloodGroup() == null || surveyFormDTO.getBloodGroup().length() < 0) {
            inValid = true;
        } else if (surveyFormDTO.getDisease() == null || surveyFormDTO.getDisease().length() < 3) {
            inValid = true;
        } else if (surveyFormDTO.getDisabled() == null) {
            inValid = true;
        } else if (surveyFormDTO.getBikeNo() == null || surveyFormDTO.getBikeNo().length() < 5) {
            inValid = true;
        } else if (surveyFormDTO.getCarNo() == null || surveyFormDTO.getCarNo().length() < 5) {
            inValid = true;
        } else if (surveyFormDTO.getNoOfCycle() < 0) {
            inValid = true;
        } else if (surveyFormDTO.getLand() < 0) {
            inValid = true;
        } else if (surveyFormDTO.getNoOfSites() < 0) {
            inValid = true;
        } else if (surveyFormDTO.getRtcNo() <= 0) {
            inValid = true;
        } else if (surveyFormDTO.getTaxPaid() == null) {
            inValid = true;
        } else if (surveyFormDTO.getAccNo() == null || surveyFormDTO.getAccNo().length() < 5) {
            inValid = true;
        } else if (surveyFormDTO.getInsuranceCompany() == null || surveyFormDTO.getInsuranceCompany().length() < 2) {
            inValid = true;
        } else if (surveyFormDTO.getInsuranceNo() == null || surveyFormDTO.getInsuranceNo().length() < 5) {
            inValid = true;
        } else if (surveyFormDTO.getLoanNo() == null || surveyFormDTO.getLoanNo().length() < 5) {
            inValid = true;
        } else if (surveyFormDTO.getLoanBalance() < 0) {
            inValid = true;
        } else if (surveyFormDTO.getLoanType() == null || surveyFormDTO.getLoanType().length() < 3) {
            inValid = true;
        } else if (surveyFormDTO.getShareHolding() == null) {
            inValid = true;
        } else if (surveyFormDTO.getLaptopModel() == null || surveyFormDTO.getLaptopModel().length() < 2) {
            inValid = true;
        } else if (surveyFormDTO.getTvModel() == null || surveyFormDTO.getTvModel().length() < 2) {
            inValid = true;
        } else if (surveyFormDTO.getNumberOfShoes() < 0) {
            inValid = true;
        } else if (surveyFormDTO.getShoeSize() <= 0) {
            inValid = true;
        } else if (surveyFormDTO.getElectricityBillNo() == null || surveyFormDTO.getElectricityBillNo().length() < 3) {
            inValid = true;
        } else if (surveyFormDTO.getWaterBillNo() == null || surveyFormDTO.getWaterBillNo().length() < 3) {
            inValid = true;
        } else if (surveyFormDTO.getBuildingOwnerName() == null || surveyFormDTO.getBuildingOwnerName().length() < 3) {
            inValid = true;
        } else if (surveyFormDTO.getFriendsNames() == null) {
            inValid = true;
        } else if (surveyFormDTO.getCrop() == null || surveyFormDTO.getCrop().length() < 3) {
            inValid = true;
        } else if (surveyFormDTO.getGoldInGrams() < 0) {
            inValid = true;
        } else if (surveyFormDTO.getSilverInGrames() < 0) {
            inValid = true;
        } else if (surveyFormDTO.getPetName() == null || surveyFormDTO.getPetName().length() < 2) {
            inValid = true;
        } else if (surveyFormDTO.getNoofCows() < 0) {
            inValid = true;
        }


        if (inValid) {
            throw new DataInvalidException("Data is not valid and it is stored");
        }
    }
}
