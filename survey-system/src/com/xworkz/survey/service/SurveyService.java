package com.xworkz.survey.service;

import com.xworkz.survey.dto.SurveyFormDTO;
import com.xworkz.survey.exception.DataInvalidException;

public interface SurveyService {

    void validateAndSave(SurveyFormDTO surveyFormDTO)throws DataInvalidException;
}
