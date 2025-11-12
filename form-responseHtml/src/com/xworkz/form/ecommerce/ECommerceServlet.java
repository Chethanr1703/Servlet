package com.xworkz.form.ecommerce;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/order", loadOnStartup = 1)

public class ECommerceServlet extends HttpServlet {

    public ECommerceServlet() {
        System.out.println("ECommerceServlet is created");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException, IOException {

        String customerName = req.getParameter("customerName");
        String email = req.getParameter("email");
        String product = req.getParameter("product");
        String quantity = req.getParameter("address");
        String paymentMethod = req.getParameter("payment");

        resp.setContentType("text/html");
        PrintWriter writer = resp.getWriter();

        writer.println("<html><body>");
        writer.println("<h1 style='color: green;'> Order Placed Successfully!</h1>");
        writer.println("<h3 style='color: blue;'>Your Order Details:</h3>");
        writer.println("<div>");
        writer.println("<p><strong>Customer Name:</strong> " + customerName + "</p>");
        writer.println("<p><strong>Email:</strong> " + email + "</p>");
        writer.println("<p><strong>Product Name:</strong> " + product + "</p>");
        writer.println("<p><strong>Quantity:</strong> " + quantity + "</p>");
        writer.println("<p><strong>Payment Method:</strong> " + paymentMethod + "</p>");
        writer.println("</div>");
        writer.println("</body></html>");
    }
}
