package com.xworkz.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/durga",loadOnStartup = 2)

public class DurgaParmeshvariServlet extends GenericServlet {
    public DurgaParmeshvariServlet(){
        System.out.println("Durgaparmeshvari servlet is created");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running the Durga Servlet");
    }
}
