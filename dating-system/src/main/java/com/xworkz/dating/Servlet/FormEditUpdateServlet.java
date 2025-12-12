package com.xworkz.dating.Servlet;

import com.xworkz.dating.dto.FormDTO;
import com.xworkz.dating.exception.DataInValidException;
import com.xworkz.dating.service.ServiceValidateForm;
import com.xworkz.dating.service.impl.ServiceValidateFormImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(urlPatterns = "/updateForm",loadOnStartup = 1)



public class FormEditUpdateServlet extends HttpServlet {

    ServiceValidateForm serviceValidateForm = new ServiceValidateFormImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("In servlet and going to service");
        String name = req.getParameter("name");
        String phoneNo = req.getParameter("phoneNo");
        String gender = req.getParameter("gender");
        String age = req.getParameter("age");
        String email = req.getParameter("email");
        String location = req.getParameter("location");
        String typeOfRelation = req.getParameter("typeOfRelation");

        FormDTO formDTO = new FormDTO(name,Long.parseLong(phoneNo),gender,Integer.parseInt(age),email,location,typeOfRelation);
        System.out.println(formDTO);
        try {
            System.out.println("In servlet and going to service");
            serviceValidateForm.serviceUpdateForm(formDTO);
            req.setAttribute("dto",formDTO);
            req.getRequestDispatcher("FormResult.jsp").forward(req,resp);
            System.out.println("Got res");
        } catch (DataInValidException e) {
           e.printStackTrace();
        }

//        try{
//
//        }

    }
}
