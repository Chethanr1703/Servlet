package com.xworkz.chats;



import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/samosa",loadOnStartup = 8)
public class SamosaChaatServlet extends GenericServlet {
    public SamosaChaatServlet(){
        System.out.println("Creating SamosaChaatServlet");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running SamosaChaatServlet");
    }
}
