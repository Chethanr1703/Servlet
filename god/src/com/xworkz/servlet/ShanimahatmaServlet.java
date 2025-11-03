package com.xworkz.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/shanimahatma",loadOnStartup = 1)

public class ShanimahatmaServlet extends GenericServlet {
    public ShanimahatmaServlet(){
        System.out.println("Shanimahatma servlet is created");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running the Shanimahatma Servlet");
    }
}
