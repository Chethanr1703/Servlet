package com.xworkz.products;


import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/projector",loadOnStartup = 40)
public class ProjectorServlet extends GenericServlet {
    public ProjectorServlet(){
        System.out.println("Creating ProjectorServlet");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running ProjectorServlet");
    }
}
