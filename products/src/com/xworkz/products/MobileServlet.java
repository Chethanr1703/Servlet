package com.xworkz.products;

 import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/mobile",loadOnStartup = 11)
public class MobileServlet extends GenericServlet {
    public MobileServlet(){
        System.out.println("Creating MobileServlet");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running MobileServlet");
    }
}