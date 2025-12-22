package com.xworkz.iplbidding.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;


@WebServlet(urlPatterns = "/playerBidding",loadOnStartup = 1)

public class PlayerBiddingServlet extends HttpServlet {
    public PlayerBiddingServlet(){
        System.out.println("Player bidding servlet");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

    }
}
