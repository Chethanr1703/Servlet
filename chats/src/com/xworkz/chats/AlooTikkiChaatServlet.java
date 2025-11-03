package com.xworkz.chats;



import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/alloo",loadOnStartup = 7)
public class AlooTikkiChaatServlet extends GenericServlet {
    public AlooTikkiChaatServlet(){
        System.out.println("Creating AlooTikkiChaatServlet");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running AlooTikkiChaatServlet");
    }
}