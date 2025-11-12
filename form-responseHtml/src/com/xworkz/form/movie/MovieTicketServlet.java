package com.xworkz.form.movie;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
@WebServlet(urlPatterns = "/movieticket",loadOnStartup = 1)

public class MovieTicketServlet extends HttpServlet {

    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String phone = req.getParameter("phonenumber");
        String seat = req.getParameter("seat");
        String date = req.getParameter("date");
        String  theater = req.getParameter("theater");
        String text = req.getParameter("textarea");
        String check = req.getParameter("check");

        resp.setContentType("text/html");
        PrintWriter writer = resp.getWriter();
        writer.println("<html>");
        writer.println("<body>");
        writer.println("<h1 style='color:green'>All data received Successfully<h1>");
        writer.println("<pre>");
        writer.println("Phone Number :  "+phone);
        writer.println("No Of Seat  :"+seat);
        writer.println("date  :"+date);
        writer.println("theater   :"+theater);
        writer.println("text   :"+text);
        writer.println("Allow Cancellation   :"+check);
        writer.println("</pre>");
        writer.println("</body>");
        writer.println("</html>");

    }
    }
