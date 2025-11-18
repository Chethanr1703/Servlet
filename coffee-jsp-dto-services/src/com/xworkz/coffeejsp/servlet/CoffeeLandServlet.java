package com.xworkz.coffeejsp.servlet;

import com.xworkz.coffeejsp.dto.CoffeeLandDTO;
import com.xworkz.coffeejsp.service.CoffeeLandService;
import com.xworkz.coffeejsp.service.impl.CoffeeLandServiceImpl;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
@WebServlet(urlPatterns = "/coffeeLand",loadOnStartup = 1)

public class CoffeeLandServlet extends HttpServlet {
    public CoffeeLandServlet() {
        System.out.println("Coffee Land Servlet is Created");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String size = req.getParameter("size");
        String plant = req.getParameter("plant");
        String yield = req.getParameter("yield");
        String expenditure = req.getParameter("expenditure");
        String profit = req.getParameter("profit");
        String fertilizer = req.getParameter("fertilizer");

        RequestDispatcher requestDispatcher =req.getRequestDispatcher("CoffeeLandResult.jsp");

        req.setAttribute("size",size);
        req.setAttribute("Plant",plant);
        req.setAttribute("Yield",yield);
        req.setAttribute("Expenditure",expenditure);
        req.setAttribute("Profit",profit);
        req.setAttribute("fertilizer",fertilizer);


        requestDispatcher.forward(req,resp);

        CoffeeLandDTO coffeeLandDTO = new CoffeeLandDTO(size,Long.parseLong(plant),Long.parseLong(yield),Double.parseDouble(expenditure),Double.parseDouble( profit),Long.parseLong(fertilizer));
        CoffeeLandService coffeeLandService = new CoffeeLandServiceImpl(coffeeLandDTO);
        coffeeLandService.validateAndSaveCoffeeLand();
        System.out.println("Coffee Land DTO :   "+coffeeLandDTO);

    }
}
