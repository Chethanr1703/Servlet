package com.xworkz.coffeejsp.servlet;

import com.xworkz.coffeejsp.dto.CustomerFeedbackDTO;
import com.xworkz.coffeejsp.service.CustomerFeedbackService;
import com.xworkz.coffeejsp.service.impl.CustomerFeedbackServiceImpl;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
@WebServlet(urlPatterns = "/customerfeedback",loadOnStartup = 1)
public class CustomerFeedbackServlet extends HttpServlet {
    public  CustomerFeedbackServlet(){
        System.out.println("Customer feedback servlet is created");
    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String comments = req.getParameter("comments");
        String rating = req.getParameter("rating");

        req.setAttribute("Name",name);
        req.setAttribute("Email",email);
        req.setAttribute("Comments",comments);
        req.setAttribute("Rating",rating);

        RequestDispatcher requestDispatcher = req.getRequestDispatcher("CustomerFeedbackResult.jsp");
        requestDispatcher.forward(req,resp);

        CustomerFeedbackDTO customerFeedbackDTO = new CustomerFeedbackDTO(name,email,comments,Integer.parseInt(rating));
        System.out.println("Customer Feedback DTO :   "+customerFeedbackDTO);

        CustomerFeedbackService customerFeedbackService = new CustomerFeedbackServiceImpl();
        customerFeedbackService.validateAndSaveCustomerFeedback();


    }
}
