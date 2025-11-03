package com.xworkz.products;


import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/bluetooth",loadOnStartup = 21)
public class BluetoothServlet extends GenericServlet {
    public BluetoothServlet(){
        System.out.println("Creating BluetoothServlet");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running BluetoothServlet");
    }
}
