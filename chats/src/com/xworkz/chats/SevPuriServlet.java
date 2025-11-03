package com.xworkz.chats;


import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/sev",loadOnStartup = 3)
public class SevPuriServlet extends GenericServlet {
    public SevPuriServlet(){
        System.out.println("Creating SevPuriServlet");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running SevPuriServlet");
    }
}
