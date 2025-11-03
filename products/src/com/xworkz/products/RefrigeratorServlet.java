package com.xworkz.products;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/refrige",loadOnStartup = 1)
public class RefrigeratorServlet extends GenericServlet {
    public RefrigeratorServlet(){
        System.out.println("Creating RefrigeratorServlet");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running RefrigeratorServlet");
    }
}
