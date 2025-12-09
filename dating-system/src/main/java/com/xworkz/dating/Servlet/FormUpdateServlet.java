package com.xworkz.dating.Servlet;

import com.xworkz.dating.dto.FormDTO;
import com.xworkz.dating.dto.SearchDTO;
import com.xworkz.dating.service.ServiceValidateForm;
import com.xworkz.dating.service.impl.ServiceValidateFormImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Optional;

@WebServlet(urlPatterns = "/edit",loadOnStartup = 1)

public class FormUpdateServlet extends HttpServlet {

    ServiceValidateForm serviceValidateForm = new ServiceValidateFormImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("Getting the details DAO to Update");
        String phoneNo = req.getParameter("phoneNo");
        SearchDTO searchDTO = new SearchDTO(Long.parseLong(phoneNo));
        Optional<FormDTO> optionalFormDTO = serviceValidateForm.searchByPhoneNo(searchDTO);
        req.setAttribute("editDTO",optionalFormDTO.get());
        req.getRequestDispatcher("UpdateForm.jsp").forward(req,resp);
    }
}
