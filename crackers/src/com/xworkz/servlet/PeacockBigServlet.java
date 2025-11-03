package com.xworkz.servlet;



import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/bpeacock",loadOnStartup = 1)

public class PeacockBigServlet  extends GenericServlet {
    public PeacockBigServlet(){
        System.out.println("PeacockBig Servlet is created");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("running PeacockBig Servlet ");
    }
}

