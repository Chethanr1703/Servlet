package com.xworkz.chats;


import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/chips",loadOnStartup = 6)
public class ChipsMasalaServlet extends GenericServlet {
    public ChipsMasalaServlet(){
        System.out.println("Creating ChipsMasalaServlet");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running ChipsMasalaServlet");
    }
}