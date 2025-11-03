package com.xworkz.products;


import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/camera",loadOnStartup = 16)
public class CameraServlet extends GenericServlet {
    public CameraServlet(){
        System.out.println("Creating CameraServlet");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running CameraServlet");
    }
}
