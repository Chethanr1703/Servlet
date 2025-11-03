package com.xworkz.products;


import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/waterpurifer",loadOnStartup = 7)
public class WaterPurifierServlet extends GenericServlet {
    public WaterPurifierServlet(){
        System.out.println("Creating WaterPurifierServlet");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running WaterPurifierServlet");
    }
}
