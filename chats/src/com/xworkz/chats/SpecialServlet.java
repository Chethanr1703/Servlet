package com.xworkz.chats;



import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/special",loadOnStartup = 10)
public class SpecialServlet extends GenericServlet {
    public SpecialServlet(){
        System.out.println("Creating SpecialServlet");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running SpecialServlet");
    }
}
