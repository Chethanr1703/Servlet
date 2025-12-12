package com.xworkz.dating.Servlet;

import com.xworkz.dating.dto.FormDTO;
import com.xworkz.dating.dto.SearchDTO;
import com.xworkz.dating.service.ServiceValidateForm;
import com.xworkz.dating.service.impl.ServiceValidateFormImpl;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

import java.util.List;


@WebServlet(urlPatterns = "/nameSearch",loadOnStartup = 1)

public class NameSearchServlet extends HttpServlet {

    ServiceValidateForm serviceValidateForm = new ServiceValidateFormImpl();

    public NameSearchServlet() {
        System.out.println("Search by Name is Invoked");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String submit = req.getParameter("submit");

        if ("clear".equalsIgnoreCase(submit)) {
            req.setAttribute("formDTO", null);
            System.out.println("Clearing ");
            RequestDispatcher requestDispatcher = req.getRequestDispatcher("SearchForm1.jsp");
            requestDispatcher.forward(req,resp);
        } else {
            System.out.println("heloo");
            String name = req.getParameter("name");

            SearchDTO searchDTO = new SearchDTO(name);

            List<FormDTO> optionalFormDTO = serviceValidateForm.searchByName(searchDTO);

            if(!optionalFormDTO.isEmpty() || optionalFormDTO!=null){
                req.setAttribute("formDTO",optionalFormDTO);
            }else {
                req.setAttribute("error","No Record Found");
            }
            RequestDispatcher requestDispatcher = req.getRequestDispatcher("SearchForm1.jsp");
            requestDispatcher.forward(req,resp);


        }

    }
}