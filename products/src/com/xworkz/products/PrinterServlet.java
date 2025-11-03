package com.xworkz.products;


import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/printer",loadOnStartup = 22)
public class PrinterServlet extends GenericServlet {
    public PrinterServlet() {
        System.out.println("Creating PrinterServlet");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running PrinterServlet");
    }
}
