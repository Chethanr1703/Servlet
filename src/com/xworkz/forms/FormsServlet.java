package com.xworkz.forms;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/forms", loadOnStartup = 1)

public class FormsServlet extends GenericServlet {
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Forms Servlet is Running");
        String fName = servletRequest.getParameter("firstName");
        String lName = servletRequest.getParameter("lastName");
        String email = servletRequest.getParameter("email");
        String age = servletRequest.getParameter("age");

        System.out.println("First Name :"+fName);
        System.out.println("Last Name :"+lName);
        System.out.println("Email :"+email);
        System.out.println("Age :"+age);

    }
}
