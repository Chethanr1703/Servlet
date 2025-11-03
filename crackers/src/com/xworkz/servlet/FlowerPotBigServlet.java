package com.xworkz.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/flowerpotBig",loadOnStartup = 1)

public class FlowerPotBigServlet extends GenericServlet {
    public FlowerPotBigServlet(){
        System.out.println("FlowerpotBig Servlet is created");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("running flower potbig Servlet ");
    }
}
