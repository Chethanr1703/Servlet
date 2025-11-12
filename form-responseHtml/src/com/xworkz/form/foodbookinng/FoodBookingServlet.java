package com.xworkz.form.foodbookinng;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
@WebServlet(urlPatterns = "/food",loadOnStartup = 1)

public class FoodBookingServlet extends HttpServlet {
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {


        String phone = req.getParameter("phonenumber");
        String address = req.getParameter("address");
        String food = req.getParameter("food");
        String payment = req.getParameter("payment");
        String text = req.getParameter("textarea");
        String radio = req.getParameter("radio");

        resp.setContentType("text/html");
        PrintWriter writer = resp.getWriter();
        writer.println("<html>");
        writer.println("<body>");
        writer.println("<h1 style='color:green'>All data received Successfully<h1>");
        writer.println("<pre>");
        writer.println("Phone Number :  " + phone);
        writer.println("Food  :" + food);
        writer.println("Source  :" + address);
        writer.println("Payment   :" + payment);
        writer.println("text   :" + text);
        writer.println("Allow Cancellation   :" + radio);

        writer.println("</pre>");
        writer.println("</body>");
        writer.println("</html>");

    }
}