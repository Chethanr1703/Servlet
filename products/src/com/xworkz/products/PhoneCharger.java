package com.xworkz.products;


import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/phonecharger",loadOnStartup = 25)
public class PhoneCharger extends GenericServlet {
    public PhoneCharger(){
        System.out.println("Creating PhoneCharger");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running PhoneCharger");
    }
}
