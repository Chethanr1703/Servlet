package com.xworkz.servlet;



import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/pencil",loadOnStartup = 1)

public class PencilServlet  extends GenericServlet {
    public PencilServlet(){
        System.out.println("PencilServlet  is created");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("running PencilServlet  ");
    }
}

