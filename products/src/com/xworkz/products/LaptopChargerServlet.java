package com.xworkz.products;


import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/laptopcharger",loadOnStartup = 24)
public class LaptopChargerServlet extends GenericServlet {
    public LaptopChargerServlet(){
        System.out.println("Creating LaptopChargerServlet");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running LaptopChargerServlet");
    }
}
