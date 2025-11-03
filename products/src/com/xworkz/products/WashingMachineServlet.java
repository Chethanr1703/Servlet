package com.xworkz.products;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/watchingmachine",loadOnStartup = 2)
public class WashingMachineServlet extends GenericServlet {
    public WashingMachineServlet(){
        System.out.println("Creating WashingMachineServlet");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running WashingMachineServlet");
    }
}