package com.xworkz.products;


import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/smartphone",loadOnStartup = 18)
public class SmartPhoneServlet extends GenericServlet {
    public SmartPhoneServlet(){
        System.out.println("Creating SmartPhoneServlet");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running SmartPhoneServlet");
    }
}
