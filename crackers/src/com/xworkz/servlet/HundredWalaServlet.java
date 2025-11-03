package com.xworkz.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/100wala",loadOnStartup = 1)

public class HundredWalaServlet extends GenericServlet {
    public HundredWalaServlet(){
        System.out.println("HundredWalaServlet is created");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("HundredWalaServlet Servlet ");
    }
}
