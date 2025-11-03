package com.xworkz.chats;


import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/bel",loadOnStartup = 2)
public class BhelPuriServlet extends GenericServlet {
    public BhelPuriServlet(){
        System.out.println("Creating BhelPuriServlet");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running BhelPuriServlet");
    }
}
