package com.xworkz.products;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/tab",loadOnStartup = 13)
public class TabletServlet extends GenericServlet {
    public TabletServlet(){
        System.out.println("Creating TabletServlet");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running TabletServlet");
    }
}
