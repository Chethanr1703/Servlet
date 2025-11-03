package com.xworkz.servlet;


import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/pistol",loadOnStartup = 1)

public class PistolServlet  extends GenericServlet {
    public PistolServlet(){
        System.out.println("PistolServlet  is created");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("running PistolServlet ");
    }
}


