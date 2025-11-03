package com.xworkz.products;


import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/smartwatch",loadOnStartup = 17)
public class SmartWatchServlet extends GenericServlet {
    public SmartWatchServlet(){
        System.out.println("Creating SmartWatchServlet");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running SmartWatchServlet");
    }
}