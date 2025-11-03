package com.xworkz.products;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/vaccumcleaner",loadOnStartup = 4)
public class VacuumCleanerServlet extends GenericServlet {
    public VacuumCleanerServlet(){
        System.out.println("Creating VacuumCleanerServlet");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running VacuumCleanerServlet");
    }
}
