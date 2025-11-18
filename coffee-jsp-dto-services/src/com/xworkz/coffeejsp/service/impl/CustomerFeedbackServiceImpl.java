package com.xworkz.coffeejsp.service.impl;

import com.xworkz.coffeejsp.service.CustomerFeedbackService;

public class CustomerFeedbackServiceImpl implements CustomerFeedbackService {
    public  CustomerFeedbackServiceImpl(){

    }

    @Override
    public void validateAndSaveCustomerFeedback() {
        System.out.println("Validating and Saving all the service");
    }
}
