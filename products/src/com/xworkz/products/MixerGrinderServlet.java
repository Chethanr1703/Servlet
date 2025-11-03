package com.xworkz.products;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
@WebServlet(urlPatterns = "/mixer",loadOnStartup = 1)
public class MixerGrinderServlet extends GenericServlet {
    public MixerGrinderServlet(){
        System.out.println("Creating MixerGrinderServlet");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running MixerGrinderServlet");
    }
}
