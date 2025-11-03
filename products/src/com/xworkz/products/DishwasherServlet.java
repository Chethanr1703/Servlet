package com.xworkz.products;


import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/dishwasher",loadOnStartup = 39)
public class DishwasherServlet extends GenericServlet {
    public DishwasherServlet(){
        System.out.println("Creating DishwasherServlet");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running DishwasherServlet");
    }
}