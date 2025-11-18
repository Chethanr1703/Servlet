package com.xworkz.coffeejsp.servlet;

import com.xworkz.coffeejsp.dto.CoffeeDTO;
import com.xworkz.coffeejsp.service.CoffeeService;
import com.xworkz.coffeejsp.service.impl.CoffeeServiceImpl;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
@WebServlet(urlPatterns = "/coffee",loadOnStartup = 1)
public class CoffeeServlet extends HttpServlet {
    public CoffeeServlet(){
        System.out.println("Coffee Servlet Created");
    }

   @Override
   protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
      String type=req.getParameter("type");
      String price =req.getParameter("price");
      String quantity= req.getParameter("qty");
      String farmer= req.getParameter("farmer");
      String location = req.getParameter("location");

       System.out.println("setting the attribute before dispatch");

     req.setAttribute("coffeeType",type);
     req.setAttribute("coffeePrice",price);
     req.setAttribute("CoffeeQuantity",quantity);
     req.setAttribute("farmer",farmer);
     req.setAttribute("location",location);
       RequestDispatcher requestDispatcher = req.getRequestDispatcher("CoffeeResult.jsp");
        requestDispatcher.forward(req,resp);
       System.out.println("res and resp are dispatched to CoffeeResult.JSP");

       System.out.println("Creating and Printing DTO");
       CoffeeDTO coffeeDTO = new CoffeeDTO(type,Double.parseDouble(price),Integer.parseInt( quantity),farmer,location);
       System.out.println("Coffee DTO "+coffeeDTO);
       CoffeeService coffeeService = new CoffeeServiceImpl(coffeeDTO);
        coffeeService.validateAndSave(coffeeDTO);

   }
}
