package com.xworkz.chats;


import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/masala",loadOnStartup = 5)
public class MasalaPuriServlet extends GenericServlet {
    public MasalaPuriServlet(){
        System.out.println("Creating MasalaPuriServlet");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running MasalaPuriServlet");
    }
}
