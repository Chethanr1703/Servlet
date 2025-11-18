package com.xworkz.coffeejsp.customer;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
@WebServlet(urlPatterns = "/customer",loadOnStartup = 1)
public class CustomerServlet extends HttpServlet {
    public CustomerServlet(){
        System.out.println("Customer Servelt is Created");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        String phone = req.getParameter("phone");
        String flovour = req.getParameter("flavour");
        String qty = req.getParameter("qty");
        String payment = req.getParameter("pay");

        req.setAttribute("Name",name);
        req.setAttribute("Phone",phone);
        req.setAttribute("Flavour",flovour);
        req.setAttribute("Quantity",qty);
        req.setAttribute("Pay",payment);

        RequestDispatcher requestDispatcher = req.getRequestDispatcher("CustomerResult.jsp");
        requestDispatcher.forward(req,resp);
    }
}
