package com.xworkz.chats;


import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/panipuri",loadOnStartup = 1)
public class PaniPuriServlet extends GenericServlet {
    public PaniPuriServlet(){
        System.out.println("Creating PaniPuriServlet");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running PaniPuriServlet");
    }
}