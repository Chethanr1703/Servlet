package com.xworkz.chats;



import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/kachori",loadOnStartup = 9)
public class KachoriServlet extends GenericServlet {
    public KachoriServlet(){
        System.out.println("Creating KachoriServlet");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running KachoriServlet");
    }
}