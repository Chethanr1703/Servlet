package com.xworkz.products;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/ironbox",loadOnStartup = 6)
public class IronBoxServlet extends GenericServlet {
    public IronBoxServlet(){
        System.out.println("Creating IronBoxServlet");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running IronBoxServlet");
    }
}
