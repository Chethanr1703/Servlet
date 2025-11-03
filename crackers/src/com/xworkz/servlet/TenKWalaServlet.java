package com.xworkz.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/10k",loadOnStartup = 1)

public class TenKWalaServlet extends GenericServlet {
    public TenKWalaServlet(){
        System.out.println("TenKWalaServlet is created");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("running TenKWalaServlet ");
    }
}
