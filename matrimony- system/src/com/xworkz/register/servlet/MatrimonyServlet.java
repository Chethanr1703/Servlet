package com.xworkz.register.servlet;

import com.xworkz.register.dto.MatrimonyDTO;
import com.xworkz.register.service.MatrimonyService;
import com.xworkz.register.service.MatrimonyServiceImpl;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
@WebServlet(urlPatterns = "/matrimony",loadOnStartup = 1)

public class MatrimonyServlet extends HttpServlet {

    public MatrimonyServlet(){
        System.out.println("MatrimonyServlet is created");
    }


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("getting value from form");
        String email = req.getParameter("email");
        String forWhom = req.getParameter("for");
        String gender =req.getParameter("gender");
        String  dateOfBirth =req.getParameter("dob");
        String motherTongue = req.getParameter("motherTougue");
        String religion =req.getParameter("religion");
        String status = req.getParameter("martialStatus");
        String height = req.getParameter("height");

        MatrimonyDTO matrimonyDTO = new MatrimonyDTO(email,forWhom,gender,dateOfBirth,motherTongue,religion,status,Integer.parseInt(height));
        System.out.println("the details are  "+matrimonyDTO);



        req.setAttribute("Email",email);
        req.setAttribute("ForWhom",forWhom);
        req.setAttribute("Gender",gender);
        req.setAttribute("DOB",dateOfBirth);
        req.setAttribute("MotherTongue",motherTongue);
        req.setAttribute("Religion",religion);
        req.setAttribute("Status",status);
        req.setAttribute("Height",height);

        RequestDispatcher requestDispatcher = req.getRequestDispatcher("matrimonyResult.jsp");
        requestDispatcher.forward(req,resp);


    }
}
