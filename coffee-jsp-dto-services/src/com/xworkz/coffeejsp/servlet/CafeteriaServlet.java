package com.xworkz.coffeejsp.servlet;

import com.xworkz.coffeejsp.dto.CafeteriaDTO;
import com.xworkz.coffeejsp.service.CafeteriaService;
import com.xworkz.coffeejsp.service.impl.CafeteriaServiceImpl;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
@WebServlet(urlPatterns = "/cafeteria",loadOnStartup = 1)

public class CafeteriaServlet extends HttpServlet {
    public CafeteriaServlet(){
        System.out.println("CafeteriaServlet is created");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
       String name = req.getParameter("name");
        String location= req.getParameter("location");
        String cafeteriaType= req.getParameter("type");
        String price = req.getParameter("price");
        String franchise= req.getParameter("franchise");
        String owner= req.getParameter("owner");
        String gst= req.getParameter("gst");

        req.setAttribute("Name",name);
        req.setAttribute("location",location);
        req.setAttribute("CafeteriaType",cafeteriaType);
        req.setAttribute("Price",price);
        req.setAttribute("Franchise",franchise);
        req.setAttribute("Owner",owner);
        req.setAttribute("GSTNO",gst);

        RequestDispatcher requestDispatcher = req.getRequestDispatcher("CafeteriaResult.jsp");
        requestDispatcher.forward(req,resp);

        CafeteriaDTO cafeteriaDTO = new CafeteriaDTO(name,location,cafeteriaType,Double.parseDouble( price),franchise,owner,Long.parseLong(gst));
        System.out.println("Cafeteria DTO is   :"+cafeteriaDTO);
        CafeteriaService cafeteriaService = new CafeteriaServiceImpl();
        cafeteriaService.validateAndSaveCafeteria();
        System.out.println("Printing all the service");

    }
}
