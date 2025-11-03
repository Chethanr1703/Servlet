package com.xworkz.products;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/microOwen",loadOnStartup = 3)
public class MicrowaveServlet extends GenericServlet {
    public MicrowaveServlet(){
        System.out.println("Creating MicrowaveServlet");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running MicrowaveServlet");
    }
}
