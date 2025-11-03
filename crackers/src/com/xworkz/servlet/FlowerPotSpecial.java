package com.xworkz.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/special",loadOnStartup = 1)

public class FlowerPotSpecial extends GenericServlet {
    public FlowerPotSpecial(){
        System.out.println("Flowerpot Special Servlet is created");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("running flower pot  Special Servlet ");
    }
}
