package com.xworkz.form.fightBooking;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
@WebServlet(urlPatterns = "/fightticket",loadOnStartup =1 )

public class FightTicketBookingServlet extends HttpServlet {
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String phone = req.getParameter("phonenumber");
        String source = req.getParameter("source");
        String destination = req.getParameter("destination");
        String date = req.getParameter("date");
        String text = req.getParameter("textarea");
        String seat = req.getParameter("seat");
        String radio = req.getParameter("radio");

        resp.setContentType("text/html");
        PrintWriter writer = resp.getWriter();
        writer.println("<html>");
        writer.println("<body>");
        writer.println("<h1 style='color:green'>All data received Successfully<h1>");
        writer.println("<pre>");
        writer.println("Phone Number :  "+phone);
        writer.println("Source  :"+source);
        writer.println("Destination  :"+destination);
        writer.println("Date   :"+date);
        writer.println("text   :"+text);
        writer.println("Seat Type   :"+seat);
        writer.println("Allow Cancellation   :"+radio);

        writer.println("</pre>");
        writer.println("</body>");
        writer.println("</html>");


    }
    }
