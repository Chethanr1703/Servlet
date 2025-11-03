package com.xworkz.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/naraSimha",loadOnStartup = 1)

public class NaraSimhaSwamyServlet extends GenericServlet {

    public NaraSimhaSwamyServlet(){
        System.out.println("NaraSimhaSwamy servlet is created");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running NaraSimhaSwamy Servlet");
    }
}
