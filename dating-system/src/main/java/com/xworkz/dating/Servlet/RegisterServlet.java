package com.xworkz.dating.Servlet;

import com.xworkz.dating.dto.FormDTO;
import com.xworkz.dating.dto.SearchDTO;
import com.xworkz.dating.exception.DataInValidException;
import com.xworkz.dating.exception.DataNotSavedException;
import com.xworkz.dating.service.ServiceValidateForm;
import com.xworkz.dating.service.impl.ServiceValidateFormImpl;
import lombok.val;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Optional;

@WebServlet(urlPatterns = "/dating-register",loadOnStartup = 1)

public class RegisterServlet extends HttpServlet {

    ServiceValidateForm serviceValidateForm = new ServiceValidateFormImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        String phoneNo = req.getParameter("phoneNo");
        String gender = req.getParameter("gender");
        String age = req.getParameter("age");
        String email = req.getParameter("email");
        String location = req.getParameter("location");
        String typeOfRelation = req.getParameter("typeOfRelation");

        FormDTO formDTO = new FormDTO(name,Long.parseLong(phoneNo),gender,Integer.parseInt(age),email,location,typeOfRelation);

        try{
            System.out.println("Validating DTO");
            serviceValidateForm.serviceValidateForm(formDTO);
            req.setAttribute("dto",formDTO);

            req.setAttribute("Success","All Data is Valid");
            req.getRequestDispatcher("FormResult.jsp").forward(req,resp);


        } catch (DataInValidException | DataNotSavedException e) {
            System.out.println("Data is Not Valid");
            req.setAttribute("fail","Data is Invalid");
            req.getRequestDispatcher("DatingForm.jsp").forward(req,resp);

            e.printStackTrace();
        }



    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String submit = req.getParameter("submit");

        if("clear".equalsIgnoreCase(submit)){
            req.setAttribute("formDTO",null);
            System.out.println("hi");
        }else {
            System.out.println("heloo");
            String phoneNumber = req.getParameter("phoneNo");
            SearchDTO searchDTO = new SearchDTO(Long.parseLong(phoneNumber));
            Optional<FormDTO> optionalFormDTO = this.serviceValidateForm.searchByPhoneNo(searchDTO);
            if(optionalFormDTO.isPresent()){
                req.setAttribute("formDTO",optionalFormDTO.get());
            }else{
                req.setAttribute("message","Search Not Found");
            }

        }
        req.getRequestDispatcher("SearchForm.jsp").forward(req,resp);
    }
}
