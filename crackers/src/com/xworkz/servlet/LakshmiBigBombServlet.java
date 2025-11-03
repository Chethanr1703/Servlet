package com.xworkz.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/lbbomb",loadOnStartup = 1)

public class LakshmiBigBombServlet extends GenericServlet {
    public LakshmiBigBombServlet(){
        System.out.println("LakshmiBigBomb Servlet is created");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("running LakshmiBigBomb Servlet ");
    }
}
