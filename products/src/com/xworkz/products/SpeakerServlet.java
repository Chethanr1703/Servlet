package com.xworkz.products;


import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/speaker",loadOnStartup = 19)
public class SpeakerServlet extends GenericServlet {
    public SpeakerServlet(){
        System.out.println("Creating SpeakerServlet");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running SpeakerServlet");
    }
}

