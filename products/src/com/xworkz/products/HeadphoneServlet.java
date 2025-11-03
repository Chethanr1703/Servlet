package com.xworkz.products;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/headphone",loadOnStartup = 16)
public class HeadphoneServlet extends GenericServlet {
    public HeadphoneServlet(){
        System.out.println("Creating HeadphoneServlet");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running HeadphoneServlet");
    }
}
