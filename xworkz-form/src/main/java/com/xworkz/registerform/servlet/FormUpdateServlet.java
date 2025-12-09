package com.xworkz.registerform.servlet;

import com.xworkz.registerform.dto.FormDTO;
import com.xworkz.registerform.dto.SearchFormDTO;
import com.xworkz.registerform.service.Impl.ServiceValidateImpl;
import com.xworkz.registerform.service.ServiceValidate;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Optional;

@WebServlet(urlPatterns = "/edit",loadOnStartup = 1)

public class FormUpdateServlet extends HttpServlet {


        private ServiceValidate serviceValidate=new ServiceValidateImpl();
        public FormUpdateServlet()
        {
            System.out.println("Created  ");
        }

        @Override
        protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
            System.out.println("Running doGet in FormUpdateServlet");
            System.out.println("forwarding to RegisterForm.jsp");
            //get the data from DB
            String usn=req.getParameter("usn");
             SearchFormDTO searchFormDTO =new SearchFormDTO(usn);
            Optional<FormDTO> optionalFormDTO= serviceValidate.searchByUSN(searchFormDTO);
            req.setAttribute("editDTO",optionalFormDTO.get());
            req.getRequestDispatcher("FormUpdate.jsp").forward(req,resp);

        }
    }


