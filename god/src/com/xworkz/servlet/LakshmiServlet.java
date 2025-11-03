package com.xworkz.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/lak",loadOnStartup = 2)

public class LakshmiServlet extends GenericServlet {
    public LakshmiServlet(){
        System.out.println("Lakshmi servlet is created");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running the Lakshmi Servlet");
    }
}
