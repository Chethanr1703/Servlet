package com.xworkz.products;


import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/trouser",loadOnStartup = 36)
public class TrouserServlet extends GenericServlet {
    public TrouserServlet(){
        System.out.println("Creating TrouserServlet");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running TrouserServlet");
    }
}