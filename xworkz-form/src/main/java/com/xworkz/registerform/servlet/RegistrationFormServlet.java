package com.xworkz.registerform.servlet;

import com.xworkz.registerform.dto.FormDTO;
import com.xworkz.registerform.dto.SearchFormDTO;
import com.xworkz.registerform.exception.DataInvalidException;
import com.xworkz.registerform.exception.DataNotSavedException;
import com.xworkz.registerform.service.Impl.ServiceValidateImpl;
import com.xworkz.registerform.service.ServiceValidate;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Optional;
import java.util.zip.DataFormatException;

@WebServlet(urlPatterns = "/x-workz",loadOnStartup = 1)

public class RegistrationFormServlet extends HttpServlet {

    public RegistrationFormServlet(){
        System.out.println("form sevlet created");
    }


    ServiceValidate serviceValidate = new ServiceValidateImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        String number = req.getParameter("number");
        String email = req.getParameter("email");
        String usn = req.getParameter("usn");
        String qualification = req.getParameter("qualification");
        String stream = req.getParameter("stream");
        String yop = req.getParameter("yop");

        FormDTO formDTO = new FormDTO(name,Long.parseLong(number),email,usn,qualification,stream,Integer.parseInt(yop));
        try {
            serviceValidate.validateForm(formDTO);
            req.setAttribute("Name", name);
            req.setAttribute("Phone", number);
            req.setAttribute("Email", email);
            req.setAttribute("USN", usn);
            req.setAttribute("Qualification", qualification);
            req.setAttribute("Stream", stream);
            req.setAttribute("YOP", yop);

        }catch (DataInvalidException | DataNotSavedException e){
            System.out.println("Data is not valid");
            req.setAttribute("fail","The Data is not valid");
            e.printStackTrace();
        }

    RequestDispatcher requestDispatcher =req.getRequestDispatcher("formResult.jsp");
        requestDispatcher.forward(req,resp);

    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String submit = req.getParameter("submit");

        if("clear".equalsIgnoreCase(submit)){
            req.setAttribute("dto",null);
        }else {
            String usn = req.getParameter("usn");
            SearchFormDTO searchFormDTO = new SearchFormDTO(usn);
            Optional<FormDTO> optionalFormDTO = this.serviceValidate.searchByUSN(searchFormDTO);
            if(optionalFormDTO.isPresent()){
                req.setAttribute("dto",optionalFormDTO.get());
            }else{
                req.setAttribute("message","Search Results not found");
            }
        }

        req.getRequestDispatcher("FormSearch.jsp").forward(req,resp);
    }
}
